package com.vk.id.internal.auth.web;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class ContextUtils {

    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.internal.auth.web.ContextUtils INSTANCE = new com.vk.id.internal.auth.web.ContextUtils();

    private ContextUtils() {
    }

    private final android.app.Activity toActivitySafe(android.content.Context context) {
        boolean z9;
        while (true) {
            z9 = context instanceof android.app.Activity;
            if (z9 || !(context instanceof android.content.ContextWrapper)) {
                break;
            }
            context = ((android.content.ContextWrapper) context).getBaseContext();
        }
        if (z9) {
            return (android.app.Activity) context;
        }
        return null;
    }

    @org.jetbrains.annotations.NotNull
    public final android.content.Intent addNewTaskFlag(@org.jetbrains.annotations.NotNull android.content.Intent intent, @org.jetbrains.annotations.NotNull android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        if (toActivitySafe(context) == null) {
            intent.addFlags(268435456);
        }
        return intent;
    }
}
