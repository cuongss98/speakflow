# Keep Kotlin serialization models
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.AnnotationsKt
-keepclassmembers class kotlinx.serialization.json.** {
    *** Companion;
}
-keepclasseswithmembers class kotlinx.serialization.json.** {
    kotlinx.serialization.KSerializer serializer(...);
}
-keep,includedescriptorclasses class com.speakflow.app.data.model.**$$serializer { *; }
-keepclassmembers class com.speakflow.app.data.model.** {
    *** Companion;
}

# Keep optional Sherpa-ONNX JNI classes when AAR is bundled
-keep class com.k2fsa.sherpa.onnx.** { *; }

# Keep MediaPipe GenAI classes
-keep class com.google.mediapipe.tasks.genai.** { *; }
