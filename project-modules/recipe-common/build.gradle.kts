plugins {
    id("myproject.jvm-conventions")
}

dependencies {
    implementation(kotlin("stdlib"))
    implementation("jakarta.persistence:jakarta.persistence-api:3.1.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.8.0")
}
