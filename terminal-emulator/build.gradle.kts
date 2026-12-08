plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "com.termux.terminal"
    compileSdk = 37
    ndkVersion = "27.3.13750724"

    defaultConfig {
        minSdk = 29

        externalNativeBuild {
            ndkBuild {
                cFlags("-std=c11", "-Wall", "-Wextra", "-Werror", "-Os", "-fno-stack-protector")
                arguments("APP_LDFLAGS+=-Wl,--gc-sections -Wl,-z,max-page-size=16384")
            }
        }
    }

    externalNativeBuild {
        ndkBuild {
            path = file("../external/termux-app/terminal-emulator/src/main/jni/Android.mk")
        }
    }

    sourceSets {
        getByName("main") {
            java.directories.add("../external/termux-app/terminal-emulator/src/main/java")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
