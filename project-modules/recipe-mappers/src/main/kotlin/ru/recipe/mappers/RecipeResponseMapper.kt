package ru.recipe.mappers

import ru.recipe.api.v1.models.*
import ru.recipe.common.models.*
import ru.recipe.common.models.RecipeType

fun Recipe.toResponse(): RecipeDto = RecipeDto(
    id = this.id.asLong(),
    name = this.name,
    description = this.description,
    cookingTime = this.cookingTime,
    type = this.type.toDishType()
)

private fun RecipeType.toDishType(): DishType = when (this) {
    RecipeType.SOUP -> DishType.SOUP
    RecipeType.MAIN_COURSE -> DishType.MAIN_COURSE
    RecipeType.APPETIZER -> DishType.APPETIZER
    RecipeType.DESSERT -> DishType.DESSERT
    RecipeType.SALAD -> DishType.SALAD
    RecipeType.BREAKFAST -> DishType.BREAKFAST
}