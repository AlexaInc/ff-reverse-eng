package com.google.firebase.iid.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface FirebaseInstanceIdInternal {

    public interface a {
        void a(java.lang.String str);
    }

    void a(java.lang.String str, java.lang.String str2);

    com.google.android.gms.tasks.Task b();

    void c(com.google.firebase.iid.internal.FirebaseInstanceIdInternal.a aVar);

    java.lang.String getToken();
}
