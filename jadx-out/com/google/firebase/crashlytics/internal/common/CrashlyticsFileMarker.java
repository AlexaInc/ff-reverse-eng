package com.google.firebase.crashlytics.internal.common;

/* loaded from: /home/user/ff_apk/classes3.dex */
class CrashlyticsFileMarker {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f22005a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.persistence.FileStore f22006b;

    public CrashlyticsFileMarker(java.lang.String str, com.google.firebase.crashlytics.internal.persistence.FileStore fileStore) {
        this.f22005a = str;
        this.f22006b = fileStore;
    }

    private java.io.File b() {
        return this.f22006b.g(this.f22005a);
    }

    public boolean a() {
        try {
            return b().createNewFile();
        } catch (java.io.IOException e9) {
            s5.f.f().e("Error creating marker: " + this.f22005a, e9);
            return false;
        }
    }

    public boolean c() {
        return b().exists();
    }

    public boolean d() {
        return b().delete();
    }
}
