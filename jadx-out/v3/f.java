package v3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class f extends java.lang.ClassLoader {
    @Override // java.lang.ClassLoader
    protected final java.lang.Class loadClass(java.lang.String str, boolean z9) {
        if (!j$.util.Objects.equals(str, "com.google.android.gms.iid.MessengerCompat")) {
            return super.loadClass(str, z9);
        }
        if (!android.util.Log.isLoggable("CloudMessengerCompat", 3) && (android.os.Build.VERSION.SDK_INT != 23 || !android.util.Log.isLoggable("CloudMessengerCompat", 3))) {
            return com.google.android.gms.cloudmessaging.zzd.class;
        }
        android.util.Log.d("CloudMessengerCompat", "Using renamed FirebaseIidMessengerCompat class");
        return com.google.android.gms.cloudmessaging.zzd.class;
    }
}
