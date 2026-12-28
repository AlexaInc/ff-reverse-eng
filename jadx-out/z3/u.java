package z3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    private final android.util.SparseIntArray f33087a = new android.util.SparseIntArray();

    /* renamed from: b, reason: collision with root package name */
    private com.google.android.gms.common.GoogleApiAvailabilityLight f33088b;

    public u(com.google.android.gms.common.GoogleApiAvailabilityLight googleApiAvailabilityLight) {
        z3.AbstractC3519k.l(googleApiAvailabilityLight);
        this.f33088b = googleApiAvailabilityLight;
    }

    public final int a(android.content.Context context, int i9) {
        int i10;
        synchronized (this.f33087a) {
            i10 = this.f33087a.get(i9, -1);
        }
        return i10;
    }

    public final int b(android.content.Context context, com.google.android.gms.common.api.a.f fVar) {
        z3.AbstractC3519k.l(context);
        z3.AbstractC3519k.l(fVar);
        int i9 = 0;
        if (!fVar.j()) {
            return 0;
        }
        int k9 = fVar.k();
        int a9 = a(context, k9);
        if (a9 != -1) {
            return a9;
        }
        synchronized (this.f33087a) {
            int i10 = 0;
            while (true) {
                try {
                    if (i10 >= this.f33087a.size()) {
                        i9 = -1;
                        break;
                    }
                    int keyAt = this.f33087a.keyAt(i10);
                    if (keyAt > k9 && this.f33087a.get(keyAt) == 0) {
                        break;
                    }
                    i10++;
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
            if (i9 == -1) {
                i9 = this.f33088b.isGooglePlayServicesAvailable(context, k9);
            }
            this.f33087a.put(k9, i9);
        }
        return i9;
    }

    public final void c() {
        synchronized (this.f33087a) {
            this.f33087a.clear();
        }
    }
}
