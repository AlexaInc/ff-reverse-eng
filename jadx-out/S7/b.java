package S7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private S7.d[] f4205a;

    /* renamed from: b, reason: collision with root package name */
    private int f4206b;

    /* renamed from: c, reason: collision with root package name */
    private int f4207c;

    protected final S7.d d() {
        S7.d dVar;
        synchronized (this) {
            try {
                S7.d[] dVarArr = this.f4205a;
                if (dVarArr == null) {
                    dVarArr = g(2);
                    this.f4205a = dVarArr;
                } else if (this.f4206b >= dVarArr.length) {
                    java.lang.Object[] copyOf = java.util.Arrays.copyOf(dVarArr, dVarArr.length * 2);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
                    this.f4205a = (S7.d[]) copyOf;
                    dVarArr = (S7.d[]) copyOf;
                }
                int i9 = this.f4207c;
                do {
                    dVar = dVarArr[i9];
                    if (dVar == null) {
                        dVar = f();
                        dVarArr[i9] = dVar;
                    }
                    i9++;
                    if (i9 >= dVarArr.length) {
                        i9 = 0;
                    }
                    kotlin.jvm.internal.Intrinsics.d(dVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                } while (!dVar.a(this));
                this.f4207c = i9;
                this.f4206b++;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return dVar;
    }

    protected abstract S7.d f();

    protected abstract S7.d[] g(int i9);

    protected final void h(S7.d dVar) {
        int i9;
        v7.InterfaceC3351c[] b9;
        synchronized (this) {
            try {
                int i10 = this.f4206b - 1;
                this.f4206b = i10;
                if (i10 == 0) {
                    this.f4207c = 0;
                }
                kotlin.jvm.internal.Intrinsics.d(dVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                b9 = dVar.b(this);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        for (v7.InterfaceC3351c interfaceC3351c : b9) {
            if (interfaceC3351c != null) {
                s7.C3243p.a aVar = s7.C3243p.f30730b;
                interfaceC3351c.resumeWith(s7.C3243p.b(kotlin.Unit.f27331a));
            }
        }
    }

    protected final S7.d[] i() {
        return this.f4205a;
    }
}
