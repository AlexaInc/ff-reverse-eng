package com.google.android.gms.common.api;

/* loaded from: /home/user/ff_apk/classes.dex */
public class b extends java.lang.Exception {

    /* renamed from: a, reason: collision with root package name */
    private final y.C3465a f15817a;

    public b(y.C3465a c3465a) {
        this.f15817a = c3465a;
    }

    @Override // java.lang.Throwable
    public java.lang.String getMessage() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        boolean z9 = true;
        for (x3.C3419b c3419b : this.f15817a.keySet()) {
            com.google.android.gms.common.ConnectionResult connectionResult = (com.google.android.gms.common.ConnectionResult) z3.AbstractC3519k.l((com.google.android.gms.common.ConnectionResult) this.f15817a.get(c3419b));
            z9 &= !connectionResult.N2();
            arrayList.add(c3419b.b() + ": " + java.lang.String.valueOf(connectionResult));
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        if (z9) {
            sb.append("None of the queried APIs are available. ");
        } else {
            sb.append("Some of the queried APIs are unavailable. ");
        }
        sb.append(android.text.TextUtils.join("; ", arrayList));
        return sb.toString();
    }
}
