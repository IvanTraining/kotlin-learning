package ru.recipe.common.context

import ru.recipe.common.models.RecipeCommand
import ru.recipe.common.models.RecipeRequestId
import java.time.Instant

data class RecipeContext(
    var requestId: RecipeRequestId = RecipeRequestId.Companion.NONE,
    var timeStart: Instant = Instant.now(),
    var command: RecipeCommand = RecipeCommand.NONE,
    var userId: String = "",
    var errors: MutableList<String> = mutableListOf()
)
