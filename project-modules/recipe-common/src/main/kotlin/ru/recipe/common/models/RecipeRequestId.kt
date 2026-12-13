package ru.recipe.common.models

import kotlin.jvm.JvmInline

@JvmInline
value class RecipeRequestId(private val id: String) {
    fun asString() = id

    companion object {
        val NONE = RecipeRequestId("")
    }
}
