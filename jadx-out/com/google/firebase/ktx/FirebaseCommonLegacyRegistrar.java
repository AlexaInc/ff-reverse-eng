package com.google.firebase.ktx;

@androidx.annotation.Keep
@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class FirebaseCommonLegacyRegistrar implements com.google.firebase.components.ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    @org.jetbrains.annotations.NotNull
    public java.util.List<q5.c> getComponents() {
        return kotlin.collections.CollectionsKt.e(com.google.firebase.platforminfo.g.b("fire-core-ktx", "21.0.0"));
    }
}
