package ru.recipe.mappers

import ru.recipe.api.v1.models.*
import ru.recipe.common.models.*

fun CreateRecipeRequest.toModel(): Recipe = Recipe(
    id = RecipeId.NONE,
    name = this.name,
    description = this.description,
    cookingTime = this.cookingTime,
    type = this.type.toRecipeType()
)

fun UpdateRecipeRequest.applyTo(recipe: Recipe): Recipe = recipe.copy(
    name = this.name ?: recipe.name,
    description = this.description ?: recipe.description,
    cookingTime = this.cookingTime ?: recipe.cookingTime
)

private fun DishType?.toRecipeType(): RecipeType = when (this) {
    DishType.SOUP -> RecipeType.SOUP
    DishType.MAIN_COURSE -> RecipeType.MAIN_COURSE
    DishType.APPETIZER -> RecipeType.APPETIZER
    DishType.DESSERT -> RecipeType.DESSERT
    DishType.SALAD -> RecipeType.SALAD
    DishType.BREAKFAST -> RecipeType.BREAKFAST
    null -> RecipeType.MAIN_COURSE
}