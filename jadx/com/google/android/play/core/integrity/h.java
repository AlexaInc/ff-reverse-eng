package com.google.android.play.core.integrity;

import V4.C0351g;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class h extends V4.A {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ byte[] f18185b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ Long f18186c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f18187d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ IntegrityTokenRequest f18188e;

    /* renamed from: f, reason: collision with root package name */
    final /* synthetic */ k f18189f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    h(k kVar, TaskCompletionSource taskCompletionSource, byte[] bArr, Long l5, Parcelable parcelable, TaskCompletionSource taskCompletionSource2, IntegrityTokenRequest integrityTokenRequest) {
        super(taskCompletionSource);
        this.f18189f = kVar;
        this.f18185b = bArr;
        this.f18186c = l5;
        this.f18187d = taskCompletionSource2;
        this.f18188e = integrityTokenRequest;
    }

    @Override // V4.A
    public final void a(Exception exc) {
        if (exc instanceof C0351g) {
            super.a(new C1445a(-9, exc));
        } else {
            super.a(exc);
        }
    }

    @Override // V4.A
    protected final void b() {
        V4.z zVar;
        try {
            ((V4.w) this.f18189f.f18198e.e()).A(k.a(this.f18189f, this.f18185b, this.f18186c, null), new j(this.f18189f, this.f18187d));
        } catch (RemoteException e5) {
            k kVar = this.f18189f;
            IntegrityTokenRequest integrityTokenRequest = this.f18188e;
            zVar = kVar.f18194a;
            zVar.b(e5, "requestIntegrityToken(%s)", integrityTokenRequest);
            this.f18187d.d(new C1445a(-100, e5));
        }
    }
}
