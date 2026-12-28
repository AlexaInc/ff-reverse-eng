package com.google.firebase.components;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class Lazy implements com.google.firebase.inject.Provider {

    /* renamed from: c, reason: collision with root package name */
    private static final java.lang.Object f21852c = new java.lang.Object();

    /* renamed from: a, reason: collision with root package name */
    private volatile java.lang.Object f21853a = f21852c;

    /* renamed from: b, reason: collision with root package name */
    private volatile com.google.firebase.inject.Provider f21854b;

    public Lazy(com.google.firebase.inject.Provider provider) {
        this.f21854b = provider;
    }

    @Override // com.google.firebase.inject.Provider
    public java.lang.Object get() {
        java.lang.Object obj;
        java.lang.Object obj2 = this.f21853a;
        java.lang.Object obj3 = f21852c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f21853a;
                if (obj == obj3) {
                    obj = this.f21854b.get();
                    this.f21853a = obj;
                    this.f21854b = null;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
