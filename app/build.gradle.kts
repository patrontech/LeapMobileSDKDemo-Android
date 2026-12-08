import com.android.build.gradle.internal.api.BaseVariantOutputImpl

plugins {
    alias(libs.plugins.androidApplication)
    alias(libs.plugins.kotlinCompose)
}

android {
    namespace = "com.example.kibasdkpoc"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.example.kibasdkpoc"
        minSdk = 29
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
		debug {
			isMinifyEnabled = false

			signingConfig = signingConfigs.getByName("debug")
			matchingFallbacks += listOf("debug")
		}
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            matchingFallbacks += listOf("release")
        }
    }
    compileOptions {
        isCoreLibraryDesugaringEnabled = true
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlin {
        jvmToolchain(17)
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(platform(libs.compose.bom))
    implementation(libs.androidx.coreKtx)
    implementation(libs.androidx.lifecycleRuntime)
    implementation(libs.compose.activity)
    implementation(libs.compose.material3)
    implementation(libs.compose.ui)
    implementation(libs.compose.uiGraphics)
    implementation(libs.compose.uiToolingPreview)

    implementation(libs.leapmobilesdk.core)
    implementation(libs.leapmobilesdk.fanaticsBundle)

    debugImplementation(libs.compose.uiTooling)

    coreLibraryDesugaring(libs.desugaringJdk)

	// Compose UI testing
	debugImplementation(libs.test.composeManifest)
}
