package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
final class G3 extends com.google.android.gms.internal.play_billing.D0 {
    G3() {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.D0
    final void a(com.google.android.gms.internal.play_billing.H3 h32, com.google.android.gms.internal.play_billing.H3 h33) {
        h32.f18298b = h33;
    }

    @Override // com.google.android.gms.internal.play_billing.D0
    final void b(com.google.android.gms.internal.play_billing.H3 h32, java.lang.Thread thread) {
        h32.f18297a = thread;
    }

    @Override // com.google.android.gms.internal.play_billing.D0
    final boolean c(com.google.android.gms.internal.play_billing.J3 j32, com.google.android.gms.internal.play_billing.C1559o2 c1559o2, com.google.android.gms.internal.play_billing.C1559o2 c1559o22) {
        synchronized (j32) {
            try {
                if (j32.f18311b != c1559o2) {
                    return false;
                }
                j32.f18311b = c1559o22;
                return true;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.D0
    final boolean d(com.google.android.gms.internal.play_billing.J3 j32, java.lang.Object obj, java.lang.Object obj2) {
        synchronized (j32) {
            try {
                if (j32.f18310a != obj) {
                    return false;
                }
                j32.f18310a = obj2;
                return true;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.D0
    final boolean e(com.google.android.gms.internal.play_billing.J3 j32, com.google.android.gms.internal.play_billing.H3 h32, com.google.android.gms.internal.play_billing.H3 h33) {
        synchronized (j32) {
            try {
                if (j32.f18312c != h32) {
                    return false;
                }
                j32.f18312c = h33;
                return true;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
