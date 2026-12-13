plugins {
    id("myproject.jvm-conventions")
}

dependencies {
    implementation(project(":recipe-api"))
    implementation(project(":recipe-common"))
    //testImplementation(kotlin("test"))
    testImplementation(kotlin("test-junit5"))
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.2")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}