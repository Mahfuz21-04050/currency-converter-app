// ✅ Buildscript configuration
buildscript {
    val kotlin_version by extra("1.8.10") // ✅ Kotlin version (or newer)

    repositories {
        google()
        mavenCentral()
    }

    dependencies {
        classpath("com.android.tools.build:gradle:7.4.2")
        classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:$kotlin_version")
    }
}

// ✅ Global repositories
allprojects {
    repositories {
        google()
        mavenCentral()
    }
}

// ✅ Optional: Change default build directory (good for mono-repo or nesting)
val newBuildDir = rootProject.layout.buildDirectory.dir("../../build").get()
rootProject.layout.buildDirectory.value(newBuildDir)

subprojects {
    val newSubprojectBuildDir = newBuildDir.dir(project.name)
    project.layout.buildDirectory.value(newSubprojectBuildDir)
    project.evaluationDependsOn(":app")  // Ensures app evaluated first
}

// ✅ Clean task
tasks.register<Delete>("clean") {
    delete(rootProject.layout.buildDirectory)
}
