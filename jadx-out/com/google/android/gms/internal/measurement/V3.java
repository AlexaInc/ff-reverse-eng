package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
final class V3 implements com.google.android.gms.internal.measurement.S3 {

    /* renamed from: d, reason: collision with root package name */
    private static com.google.android.gms.internal.measurement.V3 f17599d;

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f17600a;

    /* renamed from: b, reason: collision with root package name */
    private final android.database.ContentObserver f17601b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f17602c;

    private V3() {
        this.f17602c = false;
        this.f17600a = null;
        this.f17601b = null;
    }

    static com.google.android.gms.internal.measurement.V3 b(android.content.Context context) {
        com.google.android.gms.internal.measurement.V3 v32;
        synchronized (com.google.android.gms.internal.measurement.V3.class) {
            try {
                if (f17599d == null) {
                    f17599d = androidx.core.content.g.b(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new com.google.android.gms.internal.measurement.V3(context) : new com.google.android.gms.internal.measurement.V3();
                }
                com.google.android.gms.internal.measurement.V3 v33 = f17599d;
                if (v33 != null && v33.f17601b != null && !v33.f17602c) {
                    try {
                        context.getContentResolver().registerContentObserver(com.google.android.gms.internal.measurement.D3.f17333a, true, f17599d.f17601b);
                        ((com.google.android.gms.internal.measurement.V3) X4.h.h(f17599d)).f17602c = true;
                    } catch (java.lang.SecurityException e9) {
                        android.util.Log.e("GservicesLoader", "Unable to register Gservices content observer", e9);
                    }
                }
                v32 = (com.google.android.gms.internal.measurement.V3) X4.h.h(f17599d);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return v32;
    }

    static synchronized void e() {
        android.content.Context context;
        synchronized (com.google.android.gms.internal.measurement.V3.class) {
            try {
                com.google.android.gms.internal.measurement.V3 v32 = f17599d;
                if (v32 != null && (context = v32.f17600a) != null && v32.f17601b != null && v32.f17602c) {
                    context.getContentResolver().unregisterContentObserver(f17599d.f17601b);
                }
                f17599d = null;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.S3
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final java.lang.String a(final java.lang.String str) {
        android.content.Context context = this.f17600a;
        if (context != null && !com.google.android.gms.internal.measurement.K3.a(context)) {
            try {
                return (java.lang.String) com.google.android.gms.internal.measurement.Q3.a(new com.google.android.gms.internal.measurement.R3() { // from class: com.google.android.gms.internal.measurement.T3
                    @Override // com.google.android.gms.internal.measurement.R3
                    public final java.lang.Object zza() {
                        java.lang.String a9;
                        a9 = com.google.android.gms.internal.measurement.C3.a(((android.content.Context) X4.h.h(com.google.android.gms.internal.measurement.V3.this.f17600a)).getContentResolver(), str, null);
                        return a9;
                    }
                });
            } catch (java.lang.IllegalStateException | java.lang.NullPointerException | java.lang.SecurityException e9) {
                android.util.Log.e("GservicesLoader", "Unable to read GServices for: ".concat(str), e9);
            }
        }
        return null;
    }

    private V3(android.content.Context context) {
        this.f17602c = false;
        this.f17600a = context;
        this.f17601b = new com.google.android.gms.internal.measurement.U3(this, null);
    }
}
