package Q0;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C implements A {

    /* renamed from: b, reason: collision with root package name */
    private final A f1955b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f1956c;

    public C(A a5) {
        Intrinsics.checkNotNullParameter(a5, "delegate");
        this.f1955b = a5;
        this.f1956c = new Object();
    }

    @Override // Q0.A
    public C0324y a(Y0.n nVar) {
        C0324y a5;
        Intrinsics.checkNotNullParameter(nVar, "id");
        synchronized (this.f1956c) {
            a5 = this.f1955b.a(nVar);
        }
        return a5;
    }

    @Override // Q0.A
    public boolean b(Y0.n nVar) {
        boolean b5;
        Intrinsics.checkNotNullParameter(nVar, "id");
        synchronized (this.f1956c) {
            b5 = this.f1955b.b(nVar);
        }
        return b5;
    }

    @Override // Q0.A
    public /* synthetic */ C0324y c(Y0.w wVar) {
        return AbstractC0325z.a(this, wVar);
    }

    @Override // Q0.A
    public C0324y d(Y0.n nVar) {
        C0324y d5;
        Intrinsics.checkNotNullParameter(nVar, "id");
        synchronized (this.f1956c) {
            d5 = this.f1955b.d(nVar);
        }
        return d5;
    }

    @Override // Q0.A
    public List remove(String str) {
        List remove;
        Intrinsics.checkNotNullParameter(str, "workSpecId");
        synchronized (this.f1956c) {
            remove = this.f1955b.remove(str);
        }
        return remove;
    }
}
