package com.google.firebase.analytics.connector.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class e implements q4.C3144a.InterfaceC0377a {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.firebase.analytics.connector.internal.f f21832a;

    public e(com.google.firebase.analytics.connector.internal.f fVar) {
        this.f21832a = fVar;
    }

    @Override // r4.N
    public final void a(java.lang.String str, java.lang.String str2, android.os.Bundle bundle, long j9) {
        o5.InterfaceC3044a.b bVar;
        if (str == null || !com.google.firebase.analytics.connector.internal.b.c(str2)) {
            return;
        }
        android.os.Bundle bundle2 = new android.os.Bundle();
        bundle2.putString("name", str2);
        bundle2.putLong("timestampInMillis", j9);
        bundle2.putBundle("params", bundle);
        bVar = this.f21832a.f21833a;
        bVar.a(3, bundle2);
    }
}
