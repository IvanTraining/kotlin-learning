package ru.recipe.common.exceptions

import ru.recipe.common.models.RecipeCommand

class UnknownRecipeCommand(command: RecipeCommand) : Throwable("Wrong command $command at mapping toTransport stage")
