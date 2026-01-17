plugins {
    id("com.android.application")
    id("kotlin-android")
    // Flutter plugin অবশ্যই শেষে দিতে হবে
    id("dev.flutter.flutter-gradle-plugin")
}

android {
    namespace = "com.example.currency_converter_app"

    // Flutter এর সাথে সিঙ্ক রাখতে dynamic ভ্যালু ব্যবহার করাই বেস্ট
    compileSdk = flutter.compileSdkVersion
    ndkVersion = "27.0.12077973" // ✅ Verified stable NDK version

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
        isCoreLibraryDesugaringEnabled = true
    }

    kotlinOptions {
        jvmTarget ="11"
    }

    defaultConfig {
        applicationId = "com.example.currency_converter_app"
        minSdk = flutter.minSdkVersion
        targetSdk = flutter.targetSdkVersion
        versionCode = flutter.versionCode
        versionName = flutter.versionName
    }

    buildTypes {
        release {
            // এই অংশটা রিলিজের জন্য পরে কাস্টম কী যুক্ত করে নিতে হবে
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    // ⚠️ চাইলে নিচেরটা যুক্ত করতে পারো, যদি Build Tools mismatch হয়
    // buildToolsVersion = "36.0.0"
}

flutter {
    source = "../.."
}

dependencies {
    implementation("com.google.android.material:material:1.11.0")
    implementation("androidx.core:core-ktx:1.12.0")
    coreLibraryDesugaring("com.android.tools:desugar_jdk_libs:2.0.4")


}
