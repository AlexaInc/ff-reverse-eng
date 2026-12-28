package com.google.firebase.analytics.connector.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class c implements q4.C3144a.InterfaceC0377a {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.firebase.analytics.connector.internal.d f21827a;

    public c(com.google.firebase.analytics.connector.internal.d dVar) {
        this.f21827a = dVar;
    }

    @Override // r4.N
    public final void a(java.lang.String str, java.lang.String str2, android.os.Bundle bundle, long j9) {
        o5.InterfaceC3044a.b bVar;
        com.google.firebase.analytics.connector.internal.d dVar = this.f21827a;
        if (dVar.f21828a.contains(str2)) {
            android.os.Bundle bundle2 = new android.os.Bundle();
            int i9 = com.google.firebase.analytics.connector.internal.b.f21826g;
            java.lang.String a9 = r4.J.a(str2);
            if (a9 != null) {
                str2 = a9;
            }
            bundle2.putString("events", str2);
            bVar = dVar.f21829b;
            bVar.a(2, bundle2);
        }
    }
}
