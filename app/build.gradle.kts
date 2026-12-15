import java.util.Properties

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.compose") version "2.4.10"
}

// Local builds use the recorded version; CI supplies the allocated build identity.
val appVersion = Properties().apply {
    rootProject.file("version.properties").inputStream().use { load(it) }
}
val recordedVersionName = listOf("versionMajor", "versionMinor", "versionPatch", "versionBuild")
    .joinToString(".") { key -> requireNotNull(appVersion.getProperty(key)) { "Missing $key in version.properties" } }
val resolvedVersionName = providers.gradleProperty("versionName").orElse(recordedVersionName).get()
val resolvedVersionCode = providers.gradleProperty("versionCodeOverride")
    .orElse(providers.gradleProperty("versionCode"))
    .orElse(requireNotNull(appVersion.getProperty("versionCode")))
    .get().toInt()

android {
    namespace = "com.hereliesaz.wifihaqueur"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.hereliesaz.wifihaqueur"
        minSdk = 26
        targetSdk = 37
        versionCode = resolvedVersionCode
        versionName = resolvedVersionName

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }

    buildFeatures {
        compose = true
    }
    composeOptions {
        kotlinCompilerExtensionVersion = "2.4.10"
    }
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
    buildToolsVersion = "37.0.0"
    ndkVersion = "30.0.14904198 rc1"
}

dependencies {
    implementation("com.github.HereLiesAz.AzNavRail:aznavrail-updates:12.5")

    implementation("androidx.core:core-ktx:1.19.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.11.0")
    implementation("androidx.activity:activity-compose:1.13.0")
    implementation(platform("androidx.compose:compose-bom:2026.06.01"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended:1.7.8")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.11.0")
    implementation("androidx.navigation:navigation-compose:2.9.8")
    testImplementation("junit:junit:4.13.2")
    testImplementation("org.mockito:mockito-core:5.23.0")
    testImplementation("org.mockito.kotlin:mockito-kotlin:6.3.0")
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.11.0")
    testImplementation("org.robolectric:robolectric:4.16.1")
    testImplementation("androidx.test:core-ktx:1.7.0")
    testImplementation("androidx.test.ext:junit-ktx:1.3.0")
    androidTestImplementation("androidx.test.ext:junit:1.3.0")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.7.0")
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest:1.11.4")
    implementation("com.github.hereliesaz.aznavrail:aznavrail:11.0")
}
