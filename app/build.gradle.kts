plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")

    id("com.google.devtools.ksp")

    id("com.google.dagger.hilt.android")

    id("org.jetbrains.kotlin.plugin.serialization")

    id("androidx.room")
}


android {

    namespace =
        "de.ffreisensburg.rolladencontrol"


    compileSdk =
        36



    defaultConfig {

        applicationId =
            "de.ffreisensburg.rolladencontrol"


        minSdk =
            31


        targetSdk =
            36


        versionCode =
            1


        versionName =
            "1.0"

    }

  compileOptions {

        sourceCompatibility =
            JavaVersion.VERSION_17

        targetCompatibility =
            JavaVersion.VERSION_17

    }



    buildFeatures {

        compose = true

    }



    kotlinOptions {

        jvmTarget =
            "17"

    }
room {
    schemaDirectory("$projectDir/schemas")
}


}




dependencies {


    implementation(
        platform(
            "androidx.compose:compose-bom:2026.01.00"
        )
    )

implementation("androidx.hilt:hilt-navigation-compose:1.2.0")

    implementation(
        "androidx.activity:activity-compose:1.10.1"
    )


    implementation(
        "androidx.compose.material3:material3"
    )


    implementation(
        "androidx.lifecycle:lifecycle-runtime-compose:2.9.0"
    )


    implementation(
        "androidx.lifecycle:lifecycle-viewmodel-compose:2.9.0"
    )


    implementation(
        "org.jetbrains.kotlinx:kotlinx-coroutines-android:1.10.1"
    )


    implementation(
        "com.squareup.okhttp3:okhttp:4.12.0"
    )


    implementation(
        "androidx.core:core-splashscreen:1.0.1"
    )


    implementation(
        "androidx.room:room-runtime:2.6.1"
    )


    implementation(
        "androidx.room:room-ktx:2.6.1"
    )
implementation(
    "androidx.navigation:navigation-compose:2.9.3"
)

implementation(
    "androidx.datastore:datastore-preferences:1.1.7"
)

implementation(
    "org.jetbrains.kotlinx:kotlinx-serialization-json:1.7.3"
)

implementation(
    "com.google.dagger:hilt-android:2.56.2"
)

ksp(
    "com.google.dagger:hilt-compiler:2.56.2"
)

ksp(
    "androidx.room:room-compiler:2.6.1"
)

}