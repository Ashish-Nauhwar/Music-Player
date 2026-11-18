plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.music_app"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.music_app"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.core.ktx)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)

    //Glide for image loading
    implementation(libs.glide)
    annotationProcessor(libs.compiler)
    //for notification
    implementation(libs.androidx.media)
    //for storing objects in shared prefrences
    implementation(libs.gson)
}