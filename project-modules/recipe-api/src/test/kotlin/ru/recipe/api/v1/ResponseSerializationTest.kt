package ru.recipe.api.v1

import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import ru.recipe.api.v1.models.*
import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertEquals

class ResponseSerializationTest {

    private val apiV1Mapper = jacksonObjectMapper()

    private val response = RecipeSingleResponse(
        data = RecipeDto(
            id = 1L,
            name = "Борщ",
            description = "Классический суп на основе говядины и овощей, красного цвета",
            type = DishType.SOUP,
            cookingTime = 60
        ),
        result = ResponseResult(
            status = "OK",
            message = "Success"
        )
    )

    @Test
    fun `serialize Response`() {
        val json = apiV1Mapper.writeValueAsString(response)

        assertContains(json, Regex("\"status\":\\s*\"OK\""))
        assertContains(json, Regex("\"name\":\\s*\"Борщ\""))
    }

    @Test
    fun `deserialize Response`() {
        val json = apiV1Mapper.writeValueAsString(response)
        val obj = apiV1Mapper.readValue(json, RecipeSingleResponse::class.java)

        assertEquals(response, obj)
    }
}