# ==============================================================================
# ProGuard & R8 Configuration Rules
# Application: Champions Hub (com.example)
# Build Type: Release & Minified Optimization
# ==============================================================================

# ------------------------------------------------------------------------------
# 1. General Optimization, Shrinking & Obfuscation
# ------------------------------------------------------------------------------
-repackageclasses ''
-allowaccessmodification
-mergeinterfacesaggressively

# Keep line numbers and source file names for production crash de-obfuscation (retrace)
-keepattributes SourceFile,LineNumberTable
-keepattributes *Annotation*,Signature,InnerClasses,EnclosingMethod,Exceptions
-renamesourcefileattribute SourceFile

# Strip verbose and debug logging in release builds to prevent data leakage
-assumenosideeffects class android.util.Log {
    public static boolean isLoggable(java.lang.String, int);
    public static int v(...);
    public static int d(...);
}

# ------------------------------------------------------------------------------
# 2. AndroidX & Jetpack Compose
# ------------------------------------------------------------------------------
-keep class androidx.compose.** { *; }
-dontwarn androidx.compose.**

# Keep Compose Runtime & Recomposition state markers
-keepclassmembers class * extends androidx.compose.runtime.State { *; }
-keepclassmembers class * implements androidx.compose.runtime.MutableState { *; }
-keepclassmembers class * {
    @androidx.compose.runtime.Composable *;
    @androidx.compose.runtime.ReadOnlyComposable *;
}

# Prevent R8 from removing synthetic lambda classes in Compose layouts
-keep class androidx.compose.ui.platform.** { *; }
-keep class androidx.compose.material3.** { *; }

# ------------------------------------------------------------------------------
# 3. Room Database (Persistence Layer)
# ------------------------------------------------------------------------------
# Keep Room entities, DAOs, and generated implementations
-keep class androidx.room.** { *; }
-dontwarn androidx.room.**

# Keep all entity models and their constructors/getters
-keep @androidx.room.Entity class * { *; }
-keepclassmembers @androidx.room.Entity class * {
    <fields>;
    <init>(...);
}

# Keep all DAO interfaces and their generated implementation classes
-keep @androidx.room.Dao interface * { *; }
-keep class * extends androidx.room.RoomDatabase { *; }
-keep class * extends androidx.room.RoomDatabase$Callback { *; }
-keep class * extends androidx.room.migration.Migration { *; }

# Type Converters
-keepclassmembers class * {
    @androidx.room.TypeConverter *;
}

# Keep project data models explicitly
-keep class com.example.data.model.** { *; }
-keepclassmembers class com.example.data.model.** { *; }

# ------------------------------------------------------------------------------
# 4. Kotlin Coroutines & Flow
# ------------------------------------------------------------------------------
-keep class kotlinx.coroutines.** { *; }
-dontwarn kotlinx.coroutines.**

# Keep continuation frames and state-machine classes
-keepclassmembers class * extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int label;
}
-keepclassmembernames class kotlinx.coroutines.internal.DispatchedContinuation {
    java.lang.Object _reusableCancellableContinuation;
}

# ------------------------------------------------------------------------------
# 5. ViewModel & AndroidX Lifecycle
# ------------------------------------------------------------------------------
-keepclassmembers class * extends androidx.lifecycle.ViewModel {
    <init>(...);
}
-keep class * extends androidx.lifecycle.AndroidViewModel {
    <init>(android.app.Application);
}
-keep class androidx.lifecycle.ViewModelLazy { *; }

# ------------------------------------------------------------------------------
# 6. Serialization & Networking (If Applicable)
# ------------------------------------------------------------------------------
-keepclassmembers class * implements java.io.Serializable {
    static final long serialVersionUID;
    private static final java.io.ObjectStreamField[] serialPersistentFields;
    private void writeObject(java.io.ObjectOutputStream);
    private void readObject(java.io.ObjectInputStream);
    java.lang.Object writeReplace();
    java.lang.Object readResolve();
}

# Keep generic Enum names for reflection and JSON serializers
-keepclassmembers enum * {
    public static **[] values();
    public static ** valueOf(java.lang.String);
}

# ------------------------------------------------------------------------------
# 7. Image Loading (Coil / Resource Drawables)
# ------------------------------------------------------------------------------
-dontwarn coil.**
-keep class coil.** { *; }
-keepclassmembers class coil.** { *; }
