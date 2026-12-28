package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class G3 extends D0 {
    G3() {
        super(null);
    }

    @Override // com.google.android.gms.internal.play_billing.D0
    final void a(H3 h32, H3 h33) {
        h32.f15215b = h33;
    }

    @Override // com.google.android.gms.internal.play_billing.D0
    final void b(H3 h32, Thread thread) {
        h32.f15214a = thread;
    }

    @Override // com.google.android.gms.internal.play_billing.D0
    final boolean c(J3 j32, C1199o2 c1199o2, C1199o2 c1199o22) {
        synchronized (j32) {
            try {
                if (j32.f15228b != c1199o2) {
                    return false;
                }
                j32.f15228b = c1199o22;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.D0
    final boolean d(J3 j32, Object obj, Object obj2) {
        synchronized (j32) {
            try {
                if (j32.f15227a != obj) {
                    return false;
                }
                j32.f15227a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.D0
    final boolean e(J3 j32, H3 h32, H3 h33) {
        synchronized (j32) {
            try {
                if (j32.f15229c != h32) {
                    return false;
                }
                j32.f15229c = h33;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
