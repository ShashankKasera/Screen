package com.example.myapplication.ui

import android.os.Bundle
import android.util.Log
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.myapplication.core.state.ApiState
import com.example.myapplication.ui.model.ComponentsItems
import com.example.test.R
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch


@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private val screenViewModel: ScreenViewModel by viewModels()
    private lateinit var title: TextView
    private lateinit var subTitle: TextView
    private lateinit var assetsIcon: ImageView
    private lateinit var btnContinue: TextView
    lateinit var recyclerView: RecyclerView
    lateinit var componentsAdapter: ComponentsAdapter
    private var componentsList = mutableListOf<ComponentsItems>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        title=findViewById(R.id.tv_title)
        subTitle=findViewById(R.id.tv_subtitle)
        assetsIcon=findViewById(R.id.iv_assets_icon)
        btnContinue=findViewById(R.id.tv_continue)
        recyclerView=findViewById(R.id.recyclerView)
        setUpRecyclerView()
        screenViewModel.getUser()
        observeApiState()
    }
    private fun setUpRecyclerView() {
        componentsAdapter = ComponentsAdapter(
            this,
            componentsList,
        )
        recyclerView.layoutManager = LinearLayoutManager(this@MainActivity)
        recyclerView.adapter = componentsAdapter
    }

    private fun observeApiState() {
        lifecycleScope.launch {
            screenViewModel.apiState.collect { state ->
                when (state) {
                    is ApiState.Loading -> {
                        Log.i("erjkn", "observeApiState: Loading")
                    }

                    is ApiState.Error -> {
                        Log.i("erjkn", "observeApiState: Error")
                    }

                    is ApiState.Success -> {
                        lifecycleScope.launch {
                            screenViewModel.screenData.collectLatest { data ->
                                title.text=data.title
                                subTitle.text=data.subtitle
                                btnContinue.text=data.defaultText
                                data.componentsItemsList?.let {
                                    componentsList.addAll(it)
                                    componentsAdapter.notifyDataSetChanged()
                                }
                                Log.i("erjkn", "observeApiState: Success $data")
                            }
                        }
                    }
                }
            }
        }
    }
}