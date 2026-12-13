package ru.recipe.common.models

data class Recipe(
    var id : RecipeId = RecipeId.NONE,
    var name: String,
    var description: String,
    var cookingTime: Int,
    var type: RecipeType,
    )
