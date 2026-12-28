package com.google.firebase;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class l {
    public static final com.google.firebase.FirebaseApp a(com.google.firebase.c cVar) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cVar, "<this>");
        com.google.firebase.FirebaseApp firebaseApp = com.google.firebase.FirebaseApp.getInstance();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(firebaseApp, "getInstance()");
        return firebaseApp;
    }
}
