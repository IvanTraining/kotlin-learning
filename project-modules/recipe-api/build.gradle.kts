plugins {
    id("myproject.jvm-conventions")
    alias(libs.plugins.openapi.generator)
}

// Задаю папку, куда плагин положит сгенерированный код
val generatedDir = layout.buildDirectory.dir("generated/openapi").get().asFile

// Добавляем сгенерированную папку в исходники Kotlin
sourceSets {
    main {
        kotlin {
            srcDir(generatedDir.resolve("src/main/kotlin"))
        }
    }
}

/**
 * Настраиваем генерацию здесь
 */
openApiGenerate {
    generatorName.set("kotlin") // Это и есть активный генератор
    packageName.set("ru.recipe.api.v1")
    apiPackage.set("ru.recipe.api.v1.api")
    modelPackage.set("ru.recipe.api.v1.models")
    invokerPackage.set("ru.recipe.api.v1.invoker")

    inputSpec.set("${projectDir.parentFile}/openapi/recipe-api.yaml")  // Путь к YAML (на уровень выше, в папку openapi)
    outputDir.set(generatedDir.absolutePath)


    /**
     * Здесь указываем, что нам нужны только модели, все остальное не нужно
     * https://openapi-generator.tech/docs/globals
     */
    globalProperties.apply {
        put("models", "")
        put("modelDocs", "false")
    }

    /**
     * Настройка дополнительных параметров из документации по генератору
     * https://github.com/OpenAPITools/openapi-generator/blob/master/docs/generators/kotlin.md
     */
    configOptions.set(
        mapOf(
            "dateLibrary" to "string",
            "enumPropertyNaming" to "UPPERCASE",
            "serializationLibrary" to "jackson",
            "collectionType" to "list"
        )
    )
}

dependencies {
    implementation(kotlin("stdlib"))
    implementation(libs.jackson.kotlin)
    implementation(libs.jackson.datatype)
    testImplementation(kotlin("test-junit"))
}

tasks {
    compileKotlin {
        dependsOn(openApiGenerate)
    }
}
