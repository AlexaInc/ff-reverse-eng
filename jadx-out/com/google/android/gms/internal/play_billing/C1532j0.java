package com.google.android.gms.internal.play_billing;

/* renamed from: com.google.android.gms.internal.play_billing.j0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1532j0 extends com.google.android.gms.internal.play_billing.AbstractC1522h0 {
    /* synthetic */ C1532j0(com.google.android.gms.internal.play_billing.AbstractC1571r0 abstractC1571r0) {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1522h0
    final com.google.android.gms.internal.play_billing.C1507e0 a(com.google.android.gms.internal.play_billing.AbstractC1547m0 abstractC1547m0, com.google.android.gms.internal.play_billing.C1507e0 c1507e0) {
        com.google.android.gms.internal.play_billing.C1507e0 c1507e02;
        synchronized (abstractC1547m0) {
            try {
                c1507e02 = abstractC1547m0.f18614b;
                if (c1507e02 != c1507e0) {
                    abstractC1547m0.f18614b = c1507e0;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return c1507e02;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1522h0
    final com.google.android.gms.internal.play_billing.C1542l0 b(com.google.android.gms.internal.play_billing.AbstractC1547m0 abstractC1547m0, com.google.android.gms.internal.play_billing.C1542l0 c1542l0) {
        com.google.android.gms.internal.play_billing.C1542l0 c1542l02;
        synchronized (abstractC1547m0) {
            try {
                c1542l02 = abstractC1547m0.f18615c;
                if (c1542l02 != c1542l0) {
                    abstractC1547m0.f18615c = c1542l0;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return c1542l02;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1522h0
    final void c(com.google.android.gms.internal.play_billing.C1542l0 c1542l0, com.google.android.gms.internal.play_billing.C1542l0 c1542l02) {
        c1542l0.f18605b = c1542l02;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.play_billing.AbstractC1522h0
    public final void d(com.google.android.gms.internal.play_billing.C1542l0 c1542l0, java.lang.Thread thread) {
        c1542l0.f18604a = thread;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1522h0
    final boolean e(com.google.android.gms.internal.play_billing.AbstractC1547m0 abstractC1547m0, com.google.android.gms.internal.play_billing.C1507e0 c1507e0, com.google.android.gms.internal.play_billing.C1507e0 c1507e02) {
        synchronized (abstractC1547m0) {
            try {
                if (abstractC1547m0.f18614b != c1507e0) {
                    return false;
                }
                abstractC1547m0.f18614b = c1507e02;
                return true;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1522h0
    final boolean f(com.google.android.gms.internal.play_billing.AbstractC1547m0 abstractC1547m0, java.lang.Object obj, java.lang.Object obj2) {
        synchronized (abstractC1547m0) {
            try {
                if (abstractC1547m0.f18613a != obj) {
                    return false;
                }
                abstractC1547m0.f18613a = obj2;
                return true;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1522h0
    final boolean g(com.google.android.gms.internal.play_billing.AbstractC1547m0 abstractC1547m0, com.google.android.gms.internal.play_billing.C1542l0 c1542l0, com.google.android.gms.internal.play_billing.C1542l0 c1542l02) {
        synchronized (abstractC1547m0) {
            try {
                if (abstractC1547m0.f18615c != c1542l0) {
                    return false;
                }
                abstractC1547m0.f18615c = c1542l02;
                return true;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
