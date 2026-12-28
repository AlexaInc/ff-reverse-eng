package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
import w3.C2438a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class j extends V4.x {

    /* renamed from: g, reason: collision with root package name */
    private final V4.z f18191g = new V4.z("OnRequestIntegrityTokenCallback");

    /* renamed from: h, reason: collision with root package name */
    private final TaskCompletionSource f18192h;

    /* renamed from: i, reason: collision with root package name */
    final /* synthetic */ k f18193i;

    j(k kVar, TaskCompletionSource taskCompletionSource) {
        this.f18193i = kVar;
        this.f18192h = taskCompletionSource;
    }

    @Override // V4.y
    public final void o0(Bundle bundle) {
        v vVar;
        String str;
        this.f18193i.f18198e.v(this.f18192h);
        this.f18191g.c("onRequestIntegrityToken", new Object[0]);
        vVar = this.f18193i.f18197d;
        C2438a a5 = vVar.a(bundle);
        if (a5 != null) {
            this.f18192h.d(a5);
            return;
        }
        String string = bundle.getString("token");
        if (string == null) {
            this.f18192h.d(new C1445a(-100, null));
            return;
        }
        long j5 = bundle.getLong("request.token.sid");
        str = this.f18193i.f18195b;
        i iVar = new i(this, str, j5);
        TaskCompletionSource taskCompletionSource = this.f18192h;
        C1446b c1446b = new C1446b();
        c1446b.b(string);
        c1446b.a(iVar);
        taskCompletionSource.e(c1446b.c());
    }
}
