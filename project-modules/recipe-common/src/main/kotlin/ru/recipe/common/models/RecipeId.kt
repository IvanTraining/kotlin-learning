package ru.recipe.common.models

import kotlin.jvm.JvmInline

@JvmInline
value class RecipeId(private val id: Long) {
    fun asLong() = id

    companion object{
        val NONE = RecipeId(0L)
    }
}
