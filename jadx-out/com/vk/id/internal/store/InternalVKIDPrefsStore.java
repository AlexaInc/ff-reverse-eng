package com.vk.id.internal.store;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class InternalVKIDPrefsStore {

    @org.jetbrains.annotations.NotNull
    private final android.content.Context context;

    @org.jetbrains.annotations.NotNull
    private static final com.vk.id.internal.store.InternalVKIDPrefsStore.Companion Companion = new com.vk.id.internal.store.InternalVKIDPrefsStore.Companion(null);
    public static final int $stable = 8;

    @kotlin.Metadata
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public InternalVKIDPrefsStore(@org.jetbrains.annotations.NotNull android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    private final android.content.SharedPreferences getPrefs() {
        return androidx.preference.b.a(this.context);
    }

    public final void clear() {
        setState("");
        setCodeVerifier$vkid_release("");
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getCodeVerifier$vkid_release() {
        java.lang.String string = getPrefs().getString("pkce_code_verifier", "");
        if (string != null) {
            return string;
        }
        throw new java.lang.IllegalArgumentException("Required value was null.");
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getState() {
        java.lang.String string = getPrefs().getString("state", "");
        if (string != null) {
            return string;
        }
        throw new java.lang.IllegalArgumentException("Required value was null.");
    }

    public final void setCodeVerifier$vkid_release(@org.jetbrains.annotations.NotNull java.lang.String value) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
        getPrefs().edit().putString("pkce_code_verifier", value).apply();
    }

    public final void setState(@org.jetbrains.annotations.NotNull java.lang.String value) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
        getPrefs().edit().putString("state", value).apply();
    }
}
