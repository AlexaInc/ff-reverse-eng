package com.google.android.gms.tasks;

/* loaded from: /home/user/ff_apk/classes.dex */
final class h extends v4.AbstractC3339a {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.tasks.C f19897a = new com.google.android.gms.tasks.C();

    h() {
    }

    @Override // v4.AbstractC3339a
    public final boolean a() {
        return this.f19897a.isComplete();
    }

    @Override // v4.AbstractC3339a
    public final v4.AbstractC3339a b(v4.InterfaceC3341c interfaceC3341c) {
        this.f19897a.addOnSuccessListener(com.google.android.gms.tasks.AbstractC1788b.f19885a, new com.google.android.gms.tasks.C1790d(this, interfaceC3341c));
        return this;
    }

    public final void c() {
        this.f19897a.e(null);
    }
}
