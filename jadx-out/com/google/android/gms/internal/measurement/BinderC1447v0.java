package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.v0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class BinderC1447v0 extends com.google.android.gms.internal.measurement.A0 {

    /* renamed from: g, reason: collision with root package name */
    private final java.util.concurrent.atomic.AtomicReference f17991g = new java.util.concurrent.atomic.AtomicReference();

    /* renamed from: h, reason: collision with root package name */
    private boolean f17992h;

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0003, code lost:
    
        r3 = r3.get("r");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object N1(android.os.Bundle r3, java.lang.Class r4) {
        /*
            r0 = 0
            if (r3 == 0) goto L32
            java.lang.String r1 = "r"
            java.lang.Object r3 = r3.get(r1)
            if (r3 == 0) goto L32
            java.lang.Object r3 = r4.cast(r3)     // Catch: java.lang.ClassCastException -> L10
            return r3
        L10:
            r0 = move-exception
            java.lang.String r4 = r4.getCanonicalName()
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getCanonicalName()
            r1 = 2
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 0
            r1[r2] = r4
            r4 = 1
            r1[r4] = r3
            java.lang.String r3 = "Unexpected object type. Expected, Received: %s, %s"
            java.lang.String r3 = java.lang.String.format(r3, r1)
            java.lang.String r4 = "AM"
            android.util.Log.w(r4, r3, r0)
            throw r0
        L32:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.BinderC1447v0.N1(android.os.Bundle, java.lang.Class):java.lang.Object");
    }

    public final java.lang.String M1(long j9) {
        return (java.lang.String) N1(g(j9), java.lang.String.class);
    }

    @Override // com.google.android.gms.internal.measurement.B0
    public final void d(android.os.Bundle bundle) {
        java.util.concurrent.atomic.AtomicReference atomicReference = this.f17991g;
        synchronized (atomicReference) {
            try {
                try {
                    atomicReference.set(bundle);
                    this.f17992h = true;
                } finally {
                    this.f17991g.notify();
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public final android.os.Bundle g(long j9) {
        android.os.Bundle bundle;
        java.util.concurrent.atomic.AtomicReference atomicReference = this.f17991g;
        synchronized (atomicReference) {
            if (!this.f17992h) {
                try {
                    atomicReference.wait(j9);
                } catch (java.lang.InterruptedException unused) {
                    return null;
                }
            }
            bundle = (android.os.Bundle) this.f17991g.get();
        }
        return bundle;
    }

    public final java.lang.Long k(long j9) {
        return (java.lang.Long) N1(g(j9), java.lang.Long.class);
    }
}
