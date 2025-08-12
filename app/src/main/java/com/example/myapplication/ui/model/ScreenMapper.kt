package com.example.myapplication.ui.model

import com.example.myapplication.core.ListMapper
import com.example.myapplication.core.Mapper
import com.example.myapplication.remote.networkmodel.RepaymentOptionItem
import com.example.myapplication.remote.networkmodel.Screen
import javax.inject.Inject

class ScreenMapper @Inject constructor(
    private val componentsItemsListMapper: ComponentsItemsListMapper,
) : Mapper<Screen, ScreenData> {
    override fun map(input: Screen): ScreenData {
        return ScreenData(
            defaultText = input.actions.default.text,
            title = input.sections.items.get(0).title,
            subtitle = input.sections.items.get(0).subtitle,
            assetsIcon = input.sections.items.get(0).assets?.icon?.url,
            componentsItemsList = componentsItemsListMapper.map(input.sections.items.get(0).components.items),
        )
    }
}

class ComponentsItemsMapper @Inject constructor() : Mapper<RepaymentOptionItem, ComponentsItems> {
    override fun map(input: RepaymentOptionItem): ComponentsItems {
        return ComponentsItems(
            title = input.title,
            subtitle = input.subtitle,
            amount = input.meta.amount,
            displayAmount = input.meta.displayAmount,
            hint = input.meta.hint,
            info = input.meta.info,
            assetsIcon = input.assets?.icon?.url,
        )
    }
}

class ComponentsItemsListMapper @Inject constructor(
    private val componentsItemsMapper: ComponentsItemsMapper
) : ListMapper<RepaymentOptionItem, ComponentsItems> {

    override fun map(input: List<RepaymentOptionItem>): List<ComponentsItems> {
        return input.map { componentsItemsMapper.map(it) }
    }
}