package com.vk.id.internal.auth.app;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
/* synthetic */ class SilentAuthInfoUtils$calculateDigestHex$1 extends G7.k implements kotlin.jvm.functions.Function1<android.content.pm.Signature, java.lang.String> {
    SilentAuthInfoUtils$calculateDigestHex$1(java.lang.Object obj) {
        super(1, obj, com.vk.id.internal.auth.app.SilentAuthInfoUtils.class, "calculateDigestHex", "calculateDigestHex(Landroid/content/pm/Signature;)Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.String invoke(android.content.pm.Signature p02) {
        java.lang.String calculateDigestHex;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p02, "p0");
        calculateDigestHex = ((com.vk.id.internal.auth.app.SilentAuthInfoUtils) this.receiver).calculateDigestHex(p02);
        return calculateDigestHex;
    }
}
