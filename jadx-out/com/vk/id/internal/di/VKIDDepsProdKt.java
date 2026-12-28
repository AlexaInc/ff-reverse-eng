package com.vk.id.internal.di;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class VKIDDepsProdKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final int getIntOrThrow(android.os.Bundle bundle, java.lang.String str) {
        int i9 = bundle.getInt(str, -1);
        if (i9 != -1) {
            return i9;
        }
        java.lang.String format = java.lang.String.format("VKID initialization error. Missing %s parameter in manifest placeholders", java.util.Arrays.copyOf(new java.lang.Object[]{str}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        throw new java.lang.IllegalStateException(format);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.String getStringOrThrow(android.os.Bundle bundle, java.lang.String str) {
        java.lang.String string = bundle.getString(str);
        if (string != null) {
            return string;
        }
        java.lang.String format = java.lang.String.format("VKID initialization error. Missing %s parameter in manifest placeholders", java.util.Arrays.copyOf(new java.lang.Object[]{str}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        throw new java.lang.IllegalStateException(format);
    }
}
