package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.j0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C1172j0 extends AbstractC1162h0 {
    /* synthetic */ C1172j0(AbstractC1211r0 abstractC1211r0) {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1162h0
    final C1147e0 a(AbstractC1187m0 abstractC1187m0, C1147e0 c1147e0) {
        C1147e0 c1147e02;
        synchronized (abstractC1187m0) {
            try {
                c1147e02 = abstractC1187m0.f15531b;
                if (c1147e02 != c1147e0) {
                    abstractC1187m0.f15531b = c1147e0;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1147e02;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1162h0
    final C1182l0 b(AbstractC1187m0 abstractC1187m0, C1182l0 c1182l0) {
        C1182l0 c1182l02;
        synchronized (abstractC1187m0) {
            try {
                c1182l02 = abstractC1187m0.f15532c;
                if (c1182l02 != c1182l0) {
                    abstractC1187m0.f15532c = c1182l0;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1182l02;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1162h0
    final void c(C1182l0 c1182l0, C1182l0 c1182l02) {
        c1182l0.f15522b = c1182l02;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.AbstractC1162h0
    public final void d(C1182l0 c1182l0, Thread thread) {
        c1182l0.f15521a = thread;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1162h0
    final boolean e(AbstractC1187m0 abstractC1187m0, C1147e0 c1147e0, C1147e0 c1147e02) {
        synchronized (abstractC1187m0) {
            try {
                if (abstractC1187m0.f15531b != c1147e0) {
                    return false;
                }
                abstractC1187m0.f15531b = c1147e02;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1162h0
    final boolean f(AbstractC1187m0 abstractC1187m0, Object obj, Object obj2) {
        synchronized (abstractC1187m0) {
            try {
                if (abstractC1187m0.f15530a != obj) {
                    return false;
                }
                abstractC1187m0.f15530a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1162h0
    final boolean g(AbstractC1187m0 abstractC1187m0, C1182l0 c1182l0, C1182l0 c1182l02) {
        synchronized (abstractC1187m0) {
            try {
                if (abstractC1187m0.f15532c != c1182l0) {
                    return false;
                }
                abstractC1187m0.f15532c = c1182l02;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
