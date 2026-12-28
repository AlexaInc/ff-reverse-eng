package com.google.android.gms.auth.api.signin.internal;

import android.content.Intent;
import android.os.Bundle;
import androidx.loader.app.a;
import com.google.android.gms.common.api.c;
import t3.AbstractC2397v;
import t3.C2380e;
import v0.AbstractC2421b;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class b implements a.InterfaceC0110a {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ SignInHubActivity f12614a;

    /* synthetic */ b(SignInHubActivity signInHubActivity, AbstractC2397v abstractC2397v) {
        this.f12614a = signInHubActivity;
    }

    @Override // androidx.loader.app.a.InterfaceC0110a
    public final AbstractC2421b a(int i5, Bundle bundle) {
        return new C2380e(this.f12614a, c.b());
    }

    @Override // androidx.loader.app.a.InterfaceC0110a
    public final /* bridge */ /* synthetic */ void b(AbstractC2421b abstractC2421b, Object obj) {
        int i5;
        Intent intent;
        SignInHubActivity signInHubActivity = this.f12614a;
        i5 = signInHubActivity.f12612h1;
        intent = signInHubActivity.f12613i1;
        signInHubActivity.setResult(i5, intent);
        this.f12614a.finish();
    }

    @Override // androidx.loader.app.a.InterfaceC0110a
    public final void c(AbstractC2421b abstractC2421b) {
    }
}
