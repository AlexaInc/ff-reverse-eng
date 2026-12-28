package com.vk.id.storage;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class InternalVKIDEncryptedSharedPreferencesStorage implements com.vk.id.storage.InternalVKIDPreferencesStorage {

    @org.jetbrains.annotations.NotNull
    private final s7.InterfaceC3236i sharedPreferences$delegate;

    @org.jetbrains.annotations.NotNull
    private static final com.vk.id.storage.InternalVKIDEncryptedSharedPreferencesStorage.Companion Companion = new com.vk.id.storage.InternalVKIDEncryptedSharedPreferencesStorage.Companion(null);
    public static final int $stable = 8;

    @kotlin.Metadata
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public InternalVKIDEncryptedSharedPreferencesStorage(@org.jetbrains.annotations.NotNull final android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        this.sharedPreferences$delegate = s7.AbstractC3237j.a(new kotlin.jvm.functions.Function0() { // from class: j7.b
            @Override // kotlin.jvm.functions.Function0
            public final java.lang.Object invoke() {
                android.content.SharedPreferences sharedPreferences_delegate$lambda$0;
                sharedPreferences_delegate$lambda$0 = com.vk.id.storage.InternalVKIDEncryptedSharedPreferencesStorage.sharedPreferences_delegate$lambda$0(com.vk.id.storage.InternalVKIDEncryptedSharedPreferencesStorage.this, context);
                return sharedPreferences_delegate$lambda$0;
            }
        });
    }

    private final android.content.SharedPreferences createSharedPreferences(android.content.Context context) {
        android.content.SharedPreferences a9 = androidx.security.crypto.a.a(context, "vkid_encrypted_shared_prefs", new androidx.security.crypto.c.b(context).b(androidx.security.crypto.c.EnumC0192c.AES256_GCM).a(), androidx.security.crypto.a.d.AES256_SIV, androidx.security.crypto.a.e.AES256_GCM);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(a9, "create(...)");
        return a9;
    }

    private final android.content.SharedPreferences getSharedPreferences() {
        return (android.content.SharedPreferences) this.sharedPreferences$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final android.content.SharedPreferences sharedPreferences_delegate$lambda$0(com.vk.id.storage.InternalVKIDEncryptedSharedPreferencesStorage internalVKIDEncryptedSharedPreferencesStorage, android.content.Context context) {
        try {
            return internalVKIDEncryptedSharedPreferencesStorage.createSharedPreferences(context);
        } catch (java.lang.Throwable unused) {
            if (android.os.Build.VERSION.SDK_INT >= 24) {
                context.deleteSharedPreferences("vkid_encrypted_shared_prefs");
            }
            return internalVKIDEncryptedSharedPreferencesStorage.createSharedPreferences(context);
        }
    }

    @Override // com.vk.id.storage.InternalVKIDPreferencesStorage
    public java.lang.String getString(@org.jetbrains.annotations.NotNull java.lang.String key) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        return getSharedPreferences().getString(key, null);
    }

    @Override // com.vk.id.storage.InternalVKIDPreferencesStorage
    public void set(@org.jetbrains.annotations.NotNull java.lang.String key, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        android.content.SharedPreferences.Editor edit = getSharedPreferences().edit();
        edit.putString(key, str);
        edit.commit();
    }
}
