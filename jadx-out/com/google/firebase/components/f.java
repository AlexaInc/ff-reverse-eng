package com.google.firebase.components;

/* loaded from: /home/user/ff_apk/classes3.dex */
class f implements com.google.firebase.inject.Provider {

    /* renamed from: b, reason: collision with root package name */
    private volatile java.util.Set f21870b = null;

    /* renamed from: a, reason: collision with root package name */
    private volatile java.util.Set f21869a = java.util.Collections.newSetFromMap(new j$.util.concurrent.ConcurrentHashMap());

    f(java.util.Collection collection) {
        this.f21869a.addAll(collection);
    }

    static com.google.firebase.components.f b(java.util.Collection collection) {
        return new com.google.firebase.components.f((java.util.Set) collection);
    }

    private synchronized void d() {
        try {
            java.util.Iterator it = this.f21869a.iterator();
            while (it.hasNext()) {
                this.f21870b.add(((com.google.firebase.inject.Provider) it.next()).get());
            }
            this.f21869a = null;
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a(com.google.firebase.inject.Provider provider) {
        try {
            if (this.f21870b == null) {
                this.f21869a.add(provider);
            } else {
                this.f21870b.add(provider.get());
            }
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }

    @Override // com.google.firebase.inject.Provider
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public java.util.Set get() {
        if (this.f21870b == null) {
            synchronized (this) {
                try {
                    if (this.f21870b == null) {
                        this.f21870b = java.util.Collections.newSetFromMap(new j$.util.concurrent.ConcurrentHashMap());
                        d();
                    }
                } finally {
                }
            }
        }
        return j$.util.DesugarCollections.unmodifiableSet(this.f21870b);
    }
}
