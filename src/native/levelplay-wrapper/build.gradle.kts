plugins {
    id("com.android.library") version "8.5.0"
}

android {
    namespace = "com.monogame.levelplay"
    compileSdk = 34

    defaultConfig {
        minSdk = 21
        // targetSdk = 34  // Note: Use testOptions.targetSdk for future Gradle 9.0+
        targetSdk = 34
        consumerProguardFiles("proguard-rules.pro")
    }

    testOptions {
        // Future-proof: use testOptions.targetSdk instead of defaultConfig.targetSdk in Gradle 9.0+
        targetSdk = 34
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

    lint {
        abortOnError = false
    }

    publishing {
        singleVariant("release") {
            withSourcesJar()
        }
    }
}

dependencies {
    // Core LevelPlay SDK
    implementation("com.unity3d.ads-mediation:mediation-sdk:9.2.0")
    implementation("com.google.android.gms:play-services-appset:16.0.0")
    implementation("com.google.android.gms:play-services-ads-identifier:18.1.0")
    implementation("com.google.android.gms:play-services-basement:18.1.0")

    // Note: Adapters are optional. Add them based on your needs:
    // implementation("com.ironsource.adapters:admob-adapter:VERSION")
    // implementation("com.ironsource.adapters:applovin-adapter:VERSION")
    // implementation("com.ironsource.adapters:facebook-adapter:VERSION")
    // implementation("com.ironsource.adapters:unityads-adapter:VERSION")
    // implementation("com.ironsource.adapters:liftoffmonetize-adapter:VERSION")
    // implementation("com.ironsource.adapters:inmobi-adapter:VERSION")
    // implementation("com.ironsource.adapters:pangle-adapter:VERSION")
}

