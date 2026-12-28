package x3;

import com.google.android.gms.common.internal.AbstractC0816b;

/* renamed from: x3.C, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C2456C implements AbstractC0816b.e {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ C2457D f23874a;

    C2456C(C2457D c2457d) {
        this.f23874a = c2457d;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0816b.e
    public final void a() {
        this.f23874a.f23887s.f23972n.post(new RunnableC2455B(this));
    }
}
