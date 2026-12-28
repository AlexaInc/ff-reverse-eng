package com.google.firebase.provider;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class FirebaseInitProvider extends android.content.ContentProvider {

    /* renamed from: a, reason: collision with root package name */
    private static com.google.firebase.m f22487a = com.google.firebase.m.e();

    /* renamed from: b, reason: collision with root package name */
    private static java.util.concurrent.atomic.AtomicBoolean f22488b = new java.util.concurrent.atomic.AtomicBoolean(false);

    private static void a(android.content.pm.ProviderInfo providerInfo) {
        z3.AbstractC3519k.m(providerInfo, "FirebaseInitProvider ProviderInfo cannot be null.");
        if ("com.google.firebase.firebaseinitprovider".equals(providerInfo.authority)) {
            throw new java.lang.IllegalStateException("Incorrect provider authority in manifest. Most likely due to a missing applicationId variable in application's build.gradle.");
        }
    }

    public static com.google.firebase.m b() {
        return f22487a;
    }

    public static boolean c() {
        return f22488b.get();
    }

    @Override // android.content.ContentProvider
    public void attachInfo(android.content.Context context, android.content.pm.ProviderInfo providerInfo) {
        a(providerInfo);
        super.attachInfo(context, providerInfo);
    }

    @Override // android.content.ContentProvider
    public int delete(android.net.Uri uri, java.lang.String str, java.lang.String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public java.lang.String getType(android.net.Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public android.net.Uri insert(android.net.Uri uri, android.content.ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        try {
            f22488b.set(true);
            if (com.google.firebase.FirebaseApp.initializeApp(getContext()) == null) {
                android.util.Log.i("FirebaseInitProvider", "FirebaseApp initialization unsuccessful");
            } else {
                android.util.Log.i("FirebaseInitProvider", "FirebaseApp initialization successful");
            }
            f22488b.set(false);
            return false;
        } catch (java.lang.Throwable th) {
            f22488b.set(false);
            throw th;
        }
    }

    @Override // android.content.ContentProvider
    public android.database.Cursor query(android.net.Uri uri, java.lang.String[] strArr, java.lang.String str, java.lang.String[] strArr2, java.lang.String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(android.net.Uri uri, android.content.ContentValues contentValues, java.lang.String str, java.lang.String[] strArr) {
        return 0;
    }
}
