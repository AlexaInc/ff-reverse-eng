package com.google.android.gms.common.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    private java.lang.Object f15999a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f16000b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.common.internal.AbstractC1176b f16001c;

    public s(com.google.android.gms.common.internal.AbstractC1176b abstractC1176b, java.lang.Object obj) {
        j$.util.Objects.requireNonNull(abstractC1176b);
        this.f16001c = abstractC1176b;
        this.f15999a = obj;
        this.f16000b = false;
    }

    protected abstract void a(java.lang.Object obj);

    public final void b() {
        java.lang.Object obj;
        synchronized (this) {
            try {
                obj = this.f15999a;
                if (this.f16000b) {
                    java.lang.String obj2 = toString();
                    java.lang.StringBuilder sb = new java.lang.StringBuilder(obj2.length() + 47);
                    sb.append("Callback proxy ");
                    sb.append(obj2);
                    sb.append(" being reused. This is not safe.");
                    android.util.Log.w("GmsClient", sb.toString());
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        if (obj != null) {
            a(obj);
        }
        synchronized (this) {
            this.f16000b = true;
        }
        c();
    }

    public final void c() {
        d();
        com.google.android.gms.common.internal.AbstractC1176b abstractC1176b = this.f16001c;
        synchronized (abstractC1176b.d0()) {
            abstractC1176b.d0().remove(this);
        }
    }

    public final void d() {
        synchronized (this) {
            this.f15999a = null;
        }
    }
}
