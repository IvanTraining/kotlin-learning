package ru.recipe.mappers

import ru.recipe.api.v1.models.*
import ru.recipe.common.models.*
import kotlin.test.Test
import kotlin.test.assertEquals

class RecipeMapperTest {
    @Test
    fun `Map CreateRecipeRequest To Internal Model`() {
        val request = CreateRecipeRequest(
            name = "Борщ",
            description = "Классический суп на основе говядины и овощей, красного цвета",
            cookingTime = 60,
            type = DishType.SOUP
        )

        val model = request.toModel()

        //Проверка что данные перенеслись, а ID пустой
        assertEquals("Борщ", model.name)
        assertEquals(60, model.cookingTime)
        assertEquals(RecipeType.SOUP, model.type)
        assertEquals(RecipeId.NONE, model.id)
    }

    @Test
    fun `Check Update Correctly`() {
        val currentRecipe = Recipe(
            id = RecipeId(1L),
            name = "Борщ",
            description = "Классический суп на основе говядины и овощей, красного цвета",
            cookingTime = 60,
            type = RecipeType.SOUP
        )
        val updateRequest = UpdateRecipeRequest(
            description = "Вкусный суп"
        )

        val updatedRecipe = updateRequest.applyTo(currentRecipe)

        //Проверка что описание изменилось, но остальное осталось прежним
        assertEquals("Вкусный суп", updatedRecipe.description)
        assertEquals("Борщ", updatedRecipe.name)
        assertEquals(60, updatedRecipe.cookingTime)
        assertEquals(RecipeType.SOUP, updatedRecipe.type)
        assertEquals(RecipeId(1L), updatedRecipe.id)
    }

    @Test
    fun `Map internal Model To Response`() {
        val model = Recipe(
            id = RecipeId(42L),
            name = "Паста",
            description = "Итальянское блюдо",
            cookingTime = 25,
            type = RecipeType.MAIN_COURSE
        )

        val response = model.toResponse()

        assertEquals(42L, response.id)
        assertEquals("Паста", response.name)
        assertEquals(DishType.MAIN_COURSE, response.type) // Enum перевелся обратно
    }
}