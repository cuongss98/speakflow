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

# MediaPipe GenAI pulls in protobuf-lite and optional annotation classes
-keep class com.google.mediapipe.** { *; }
-keep class com.google.protobuf.** { *; }
-dontwarn com.google.mediapipe.proto.**
-dontwarn com.google.protobuf.**
-dontwarn javax.lang.model.**
-dontwarn com.google.auto.value.**
-dontwarn autovalue.shaded.**

# kotlinx.serialization: keep generated serializers of @Serializable models
-keepclassmembers class com.speakflow.app.data.model.** {
    *** Companion;
    kotlinx.serialization.KSerializer serializer(...);
}

# commons-compress (tar.bz2 model packs) references optional codecs that are not bundled;
# only BZip2 + tar are used, so the missing classes are never loaded.
-dontwarn org.tukaani.xz.**
-dontwarn com.github.luben.zstd.**
-dontwarn org.brotli.dec.**
-dontwarn org.objectweb.asm.**
-dontwarn org.apache.commons.compress.harmony.**
-dontwarn java.beans.**
