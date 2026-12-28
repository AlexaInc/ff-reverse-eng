package com.google.android.gms.measurement.internal;

/* renamed from: com.google.android.gms.measurement.internal.g2, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1651g2 {

    /* renamed from: g, reason: collision with root package name */
    private static final java.lang.Object f19268g = new java.lang.Object();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f19269a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.measurement.internal.InterfaceC1637e2 f19270b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Object f19271c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.Object f19272d = new java.lang.Object();

    /* renamed from: e, reason: collision with root package name */
    private volatile java.lang.Object f19273e = null;

    /* renamed from: f, reason: collision with root package name */
    private volatile java.lang.Object f19274f = null;

    /* synthetic */ C1651g2(java.lang.String str, java.lang.Object obj, java.lang.Object obj2, com.google.android.gms.measurement.internal.InterfaceC1637e2 interfaceC1637e2, r4.AbstractC3177d abstractC3177d) {
        this.f19269a = str;
        this.f19271c = obj;
        this.f19270b = interfaceC1637e2;
    }

    public final java.lang.Object a(java.lang.Object obj) {
        java.util.List<com.google.android.gms.measurement.internal.C1651g2> list;
        synchronized (this.f19272d) {
        }
        if (obj != null) {
            return obj;
        }
        if (com.google.android.gms.measurement.internal.AbstractC1644f2.f19250a == null) {
            return this.f19271c;
        }
        synchronized (f19268g) {
            try {
                if (com.google.android.gms.measurement.internal.C1641f.a()) {
                    return this.f19274f == null ? this.f19271c : this.f19274f;
                }
                try {
                    list = com.google.android.gms.measurement.internal.AbstractC1658h2.f19336a;
                    for (com.google.android.gms.measurement.internal.C1651g2 c1651g2 : list) {
                        if (com.google.android.gms.measurement.internal.C1641f.a()) {
                            throw new java.lang.IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        java.lang.Object obj2 = null;
                        try {
                            com.google.android.gms.measurement.internal.InterfaceC1637e2 interfaceC1637e2 = c1651g2.f19270b;
                            if (interfaceC1637e2 != null) {
                                obj2 = interfaceC1637e2.zza();
                            }
                        } catch (java.lang.IllegalStateException unused) {
                        }
                        synchronized (f19268g) {
                            c1651g2.f19274f = obj2;
                        }
                    }
                } catch (java.lang.SecurityException unused2) {
                }
                com.google.android.gms.measurement.internal.InterfaceC1637e2 interfaceC1637e22 = this.f19270b;
                if (interfaceC1637e22 != null) {
                    try {
                        return interfaceC1637e22.zza();
                    } catch (java.lang.IllegalStateException | java.lang.SecurityException unused3) {
                    }
                }
                return this.f19271c;
            } finally {
            }
        }
    }

    public final java.lang.String b() {
        return this.f19269a;
    }
}
