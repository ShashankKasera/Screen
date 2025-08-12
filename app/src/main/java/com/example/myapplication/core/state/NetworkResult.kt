package com.example.myapplication.core.state

import com.example.myapplication.core.exeptions.ProjectException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import okhttp3.Headers
import retrofit2.Response

internal sealed interface Result<out T> {
    data class Success<T>(val data: T, val headers: Headers?) : Result<T>
    data class Error(val exception: Throwable? = null) : Result<Nothing>
    data object Loading : Result<Nothing>
}

internal fun <T> Flow<Response<T>>.asResult(): Flow<Result<T>> {
    return this.map {
        mapApiResponse(it)
    }.map {
        processResponse(it)
    }.onStart { emit(Result.Loading) }.catch {
        emit(Result.Error(it))
    }
}

@Throws(ProjectException::class)
internal fun <T> processResponse(response: Response<T>): Result<T> {
    val data = response.body() ?: throw ProjectException()
    return Result.Success(data, response.headers())
}

@Throws(ProjectException::class)
internal fun <T> mapApiResponse(response: Response<T>): Response<T> {
    if (response.isSuccessful) {
        return response
    } else {
        throw ProjectException("Failed to parse response to ErrorBody")
    }
}