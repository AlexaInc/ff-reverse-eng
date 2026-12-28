package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class P3 {

    /* renamed from: a, reason: collision with root package name */
    private final y.i f17506a;

    P3(y.i iVar) {
        this.f17506a = iVar;
    }

    public final java.lang.String a(android.net.Uri uri, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        y.i iVar = uri != null ? (y.i) this.f17506a.get(uri.toString()) : null;
        if (iVar == null) {
            return null;
        }
        return (java.lang.String) iVar.get("".concat(str3));
    }
}
