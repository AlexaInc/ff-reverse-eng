package com.google.firebase.iid;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class m implements com.google.firebase.iid.l {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f22199a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f22200b;

    m(java.lang.String str, java.lang.String str2) {
        this.f22199a = str;
        this.f22200b = str2;
    }

    @Override // com.google.firebase.iid.l
    public java.lang.String getToken() {
        return this.f22200b;
    }
}
