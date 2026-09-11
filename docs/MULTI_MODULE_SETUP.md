# Multi-module data / domain / presentation setup

Step-by-step instructions for splitting GeoStudy into `:app`, `:domain`, `:data`, and `:presentation`. Apply these changes yourself in Android Studio / your editor. This document is a guide only — it does not modify the project for you.

**Scope:** module boundaries only. No Retrofit, Room, or backend API yet.

Your project today is a single Compose app at `app/` (`com.schmitzzr.geostudy`, AGP 9.3.2, Kotlin 2.2.10, version catalog in `gradle/libs.versions.toml`).

---

## Target shape

```
:app            thin shell: Application, MainActivity, later DI
:presentation   Compose UI, ViewModels (depends on :domain only)
:domain         entities, repository interfaces, use cases (depends on nothing in this project)
:data           later: Retrofit, Room, repository impls (depends on :domain only)
```

```mermaid
flowchart LR
  app[":app"] --> presentation[":presentation"]
  app --> data[":data"]
  presentation --> domain[":domain"]
  data --> domain
```

**Rules to keep this honest:**

- `:domain` never imports Android, Retrofit, Room, or Compose.
- `:presentation` never imports `:data`.
- `:data` implements interfaces defined in `:domain`.
- `:app` is the only module that sees both UI and data, so it can wire them together later (Hilt/Koin).

---

## Step 1: Add plugin aliases

### 1a. Edit `gradle/libs.versions.toml`

Replace the `[plugins]` section with:

```toml
[plugins]
android-application = { id = "com.android.application", version.ref = "agp" }
android-library = { id = "com.android.library", version.ref = "agp" }
kotlin-jvm = { id = "org.jetbrains.kotlin.jvm", version.ref = "kotlin" }
kotlin-compose = { id = "org.jetbrains.kotlin.plugin.compose", version.ref = "kotlin" }
```

You already have `android-application` and `kotlin-compose`. Add `android-library` and `kotlin-jvm`.

### 1b. Edit root `build.gradle.kts`

Register the new plugins with `apply false` so subprojects can use them:

```kotlin
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.kotlin.compose) apply false
}
```

Sync Gradle after this (File → Sync Project with Gradle Files).

---

## Step 2: Create `:domain` (pure Kotlin)

### Via Android Studio

**File → New → New Module → Java or Kotlin Library** (not Android Library).

- Module name: `domain`
- Package: `com.schmitzzr.geostudy.domain`
- Language: Kotlin

### Or by hand

Create `domain/build.gradle.kts`:

```kotlin
plugins {
    alias(libs.plugins.kotlin.jvm)
}

java {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_11)
    }
}
```

Put sources under:

`domain/src/main/kotlin/com/schmitzzr/geostudy/domain/`

(or `java/` — both work).

### Smoke-test types (optional; delete when you start real models)

Create `domain/src/main/kotlin/com/schmitzzr/geostudy/domain/Country.kt` (or similar):

```kotlin
package com.schmitzzr.geostudy.domain

data class Country(val name: String, val capital: String)

interface CountryRepository {
    fun getSampleCountry(): Country
}
```

**What belongs here later:** `Country`, `Capital`, repository interfaces like `CountryRepository`, use cases like `GetCountriesUseCase`.

**Must not have:** Android plugin, `AndroidManifest.xml`, Compose, Retrofit, or Room.

---

## Step 3: Create `:data` (Android library)

### Via Android Studio

**File → New → New Module → Android Library**.

- Module name: `data`
- Namespace / package: `com.schmitzzr.geostudy.data`
- Language: Kotlin
- Minimum SDK: `24` (match `app/build.gradle.kts`)

### `data/build.gradle.kts`

Should look like the app module **without** Compose and **without** `applicationId`:

```kotlin
plugins {
    alias(libs.plugins.android.library)
}

android {
    namespace = "com.schmitzzr.geostudy.data"
    compileSdk {
        version = release(37)
    }
    defaultConfig {
        minSdk = 24
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    implementation(project(":domain"))
    implementation(libs.androidx.core.ktx)
    testImplementation(libs.junit)
}
```

### Smoke-test implementation

Create `data/src/main/java/com/schmitzzr/geostudy/data/FakeCountryRepository.kt`:

```kotlin
package com.schmitzzr.geostudy.data

import com.schmitzzr.geostudy.domain.Country
import com.schmitzzr.geostudy.domain.CountryRepository

class FakeCountryRepository : CountryRepository {
    override fun getSampleCountry() = Country("France", "Paris")
}
```

If `:data` cannot resolve `:domain` types, the dependency line or `settings.gradle.kts` `include` is wrong.

**What belongs here later:** Retrofit API interfaces, DTOs, Room `@Entity` / `@Dao` / `@Database`, mappers from DTO/entity → domain `Country`, and `CountryRepositoryImpl`.

---

## Step 4: Create `:presentation` (Android library + Compose)

Same wizard as `:data`, with:

- Module name: `presentation`
- Namespace: `com.schmitzzr.geostudy.presentation`

### `presentation/build.gradle.kts`

```kotlin
plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.schmitzzr.geostudy.presentation"
    compileSdk {
        version = release(37)
    }
    defaultConfig {
        minSdk = 24
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(project(":domain"))
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    debugImplementation(libs.androidx.compose.ui.tooling)
}
```

### Move theme files

Cut/paste from:

`app/src/main/java/com/schmitzzr/geostudy/ui/theme/`

into:

`presentation/src/main/java/com/schmitzzr/geostudy/presentation/ui/theme/`

Update each file’s `package` line, for example:

```kotlin
package com.schmitzzr.geostudy.presentation.ui.theme
```

Files to move: `Theme.kt`, `Color.kt`, `Type.kt`.

### Add a root composable

Create something like `presentation/src/main/java/com/schmitzzr/geostudy/presentation/GeoStudyApp.kt`:

```kotlin
package com.schmitzzr.geostudy.presentation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun GeoStudyApp(modifier: Modifier = Modifier) {
    Text(text = "GeoStudy", modifier = modifier)
}
```

That composable may later take domain types or callbacks. It must **not** construct `FakeCountryRepository` itself if you want the architecture to stay clean.

Replace the old `Greeting` usage in `MainActivity` in Step 5.

---

## Step 5: Register modules and wire `:app`

### 5a. Edit `settings.gradle.kts`

```kotlin
rootProject.name = "GeoStudy"
include(":app")
include(":domain")
include(":data")
include(":presentation")
```

(Keep the existing `pluginManagement` / `dependencyResolutionManagement` blocks as they are.)

### 5b. Edit `app/build.gradle.kts`

Keep `com.android.application` + Compose (the app still hosts `MainActivity`). Add project dependencies:

```kotlin
dependencies {
    implementation(project(":presentation"))
    implementation(project(":data"))
    implementation(project(":domain"))

    // existing Compose / AndroidX deps stay until you finish moving UI
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
}
```

`:app` needs `:data` even if `MainActivity` does not import it yet. That is the module that will later provide `CountryRepository` to ViewModels.

### 5c. Slim `MainActivity.kt`

```kotlin
package com.schmitzzr.geostudy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.schmitzzr.geostudy.presentation.GeoStudyApp
import com.schmitzzr.geostudy.presentation.ui.theme.GeoStudyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GeoStudyTheme {
                GeoStudyApp()
            }
        }
    }
}
```

You can leave Compose dependencies on `:app` for now. Once the UI has moved, delete unused Compose libs from `:app` if the activity only calls one composable. **`activity-compose` must stay on `:app`.**

---

## Step 6: Sync, build, confirm the graph

1. **File → Sync Project with Gradle Files.**
2. **Build → Make Project.**
3. Gradle view should list `app`, `domain`, `data`, `presentation`.
4. In a presentation source file, try:

   ```kotlin
   import com.schmitzzr.geostudy.data.FakeCountryRepository
   ```

   It **must fail**. That failure means the architecture is working.
5. The same import inside `MainActivity` **must succeed**.

### Optional wiring check

In `MainActivity`, construct the fake repo and pass domain data into the UI (without presentation depending on data):

```kotlin
setContent {
    val country = FakeCountryRepository().getSampleCountry()
    GeoStudyTheme {
        GeoStudyApp() // later: pass country / a ViewModel factory from :app
    }
}
```

That proves: `app → data → domain` and `app → presentation → domain`, with no `presentation → data`.

---

## Where future pieces go (do not add them in this step)

| Piece | Module |
|---|---|
| `Country`, quiz value objects | `:domain` |
| `CountryRepository` interface | `:domain` |
| Use cases | `:domain` |
| Retrofit service, JSON DTOs, OkHttp | `:data` |
| Room entities, DAOs, database | `:data` |
| `CountryRepositoryImpl` (API + cache) | `:data` |
| Screens, ViewModels, navigation | `:presentation` |
| Hilt/Koin modules, `Application` class | `:app` |
| Your backend API project | separate repo / module, not inside these four |

When you add Retrofit/Room, put those libraries only in `:data`’s `dependencies { }`, never in `:domain` or `:presentation`.

---

## Common pitfalls

- Creating `:domain` as an Android Library works, but it lets Android types leak into the core. Prefer the Kotlin JVM module.
- Putting `implementation(project(":data"))` on `:presentation` undoes the split.
- Forgetting `alias(libs.plugins.android.library) apply false` in the root Gradle file causes “plugin not found” on the new modules.
- Library modules must not set `applicationId`.
- After moving theme files, update `package` declarations or imports will break.
- `org.gradle.configuration-cache=true` is already on in `gradle.properties`; a clean sync usually still works with this layout.

---

## Done when

Stop after a successful **Make Project** and the import check in Step 6. Next session: real domain models, then data (Retrofit + Room), then screens.
