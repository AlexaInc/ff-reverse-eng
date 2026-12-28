package com.google.android.gms.auth.api.signin.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
final class b implements androidx.loader.app.a.InterfaceC0174a {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.auth.api.signin.internal.SignInHubActivity f15697a;

    /* synthetic */ b(com.google.android.gms.auth.api.signin.internal.SignInHubActivity signInHubActivity, t3.AbstractC3286v abstractC3286v) {
        this.f15697a = signInHubActivity;
    }

    @Override // androidx.loader.app.a.InterfaceC0174a
    public final v0.AbstractC3333b a(int i9, android.os.Bundle bundle) {
        return new t3.C3269e(this.f15697a, com.google.android.gms.common.api.c.b());
    }

    @Override // androidx.loader.app.a.InterfaceC0174a
    public final /* bridge */ /* synthetic */ void b(v0.AbstractC3333b abstractC3333b, java.lang.Object obj) {
        int i9;
        android.content.Intent intent;
        com.google.android.gms.auth.api.signin.internal.SignInHubActivity signInHubActivity = this.f15697a;
        i9 = signInHubActivity.f15695h1;
        intent = signInHubActivity.f15696i1;
        signInHubActivity.setResult(i9, intent);
        this.f15697a.finish();
    }

    @Override // androidx.loader.app.a.InterfaceC0174a
    public final void c(v0.AbstractC3333b abstractC3333b) {
    }
}
