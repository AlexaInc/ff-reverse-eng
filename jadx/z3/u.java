package z3;

import android.content.Context;
import android.util.SparseIntArray;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    private final SparseIntArray f24169a = new SparseIntArray();

    /* renamed from: b, reason: collision with root package name */
    private GoogleApiAvailabilityLight f24170b;

    public u(GoogleApiAvailabilityLight googleApiAvailabilityLight) {
        AbstractC2546k.l(googleApiAvailabilityLight);
        this.f24170b = googleApiAvailabilityLight;
    }

    public final int a(Context context, int i5) {
        int i6;
        synchronized (this.f24169a) {
            i6 = this.f24169a.get(i5, -1);
        }
        return i6;
    }

    public final int b(Context context, a.f fVar) {
        AbstractC2546k.l(context);
        AbstractC2546k.l(fVar);
        int i5 = 0;
        if (!fVar.j()) {
            return 0;
        }
        int k5 = fVar.k();
        int a5 = a(context, k5);
        if (a5 != -1) {
            return a5;
        }
        synchronized (this.f24169a) {
            int i6 = 0;
            while (true) {
                try {
                    if (i6 >= this.f24169a.size()) {
                        i5 = -1;
                        break;
                    }
                    int keyAt = this.f24169a.keyAt(i6);
                    if (keyAt > k5 && this.f24169a.get(keyAt) == 0) {
                        break;
                    }
                    i6++;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (i5 == -1) {
                i5 = this.f24170b.isGooglePlayServicesAvailable(context, k5);
            }
            this.f24169a.put(k5, i5);
        }
        return i5;
    }

    public final void c() {
        synchronized (this.f24169a) {
            this.f24169a.clear();
        }
    }
}
