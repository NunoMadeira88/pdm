plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.navigation.safeargs) // gera as classes *Directions e *Args (Safe Args)
    alias(libs.plugins.ksp)                 // necessário para o Room
}

android {
    namespace = "com.example.a25445"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.example.a25445"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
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

    // fragment & navigation
    implementation(libs.androidx.fragment.ktx)
    implementation(libs.bundles.navigation)

    // room (database)
    implementation(libs.androidx.room.runtime)
    ksp(libs.androidx.room.compiler)

    // lifecycle (ViewModel & LiveData)
    implementation(libs.bundles.lifecycle)

    // listas
    implementation(libs.androidx.recyclerview)

    // others (nice-to-have)
    implementation(libs.circleimageview) // documentação em https://github.com/hdodenhof/CircleImageView

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    implementation(kotlin("test"))
}