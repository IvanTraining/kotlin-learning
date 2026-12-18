package ru.recipe.api.v1

import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import ru.recipe.api.v1.models.*
import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertEquals

class RequestSerializationTest {

    private val apiV1Mapper = jacksonObjectMapper()

    private val request = CreateRecipeRequest(
        name = "Борщ",
        description = "Классический суп на основе говядины и овощей, красного цвета",
        type = DishType.SOUP,
        cookingTime = 60
    )

    @Test
    fun `Serialize Request`() {
        val json = apiV1Mapper.writeValueAsString(request)

        assertContains(json, Regex("\"name\":\\s*\"Борщ\""))
        assertContains(json, Regex("\"type\":\\s*\"soup\""))
        assertContains(json, Regex("\"cookingTime\":\\s*60"))
    }

    @Test
    fun `Deserialize Request`() {
        val json = apiV1Mapper.writeValueAsString(request)
        val obj = apiV1Mapper.readValue(json, CreateRecipeRequest::class.java)

        // Объекты должны быть равны. Ничего не должно потеряться.
        assertEquals(request, obj)
    }
}