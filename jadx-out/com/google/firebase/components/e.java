package com.google.firebase.components;

/* loaded from: /home/user/ff_apk/classes3.dex */
class e implements com.google.firebase.events.Subscriber, K5.c {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Map f21866a = new java.util.HashMap();

    /* renamed from: b, reason: collision with root package name */
    private java.util.Queue f21867b = new java.util.ArrayDeque();

    /* renamed from: c, reason: collision with root package name */
    private final java.util.concurrent.Executor f21868c;

    e(java.util.concurrent.Executor executor) {
        this.f21868c = executor;
    }

    private synchronized java.util.Set g(K5.a aVar) {
        java.util.Map map;
        try {
            map = (java.util.Map) this.f21866a.get(aVar.b());
        } catch (java.lang.Throwable th) {
            throw th;
        }
        return map == null ? java.util.Collections.EMPTY_SET : map.entrySet();
    }

    @Override // com.google.firebase.events.Subscriber
    public synchronized void a(java.lang.Class cls, K5.b bVar) {
        q5.s.b(cls);
        q5.s.b(bVar);
        if (this.f21866a.containsKey(cls)) {
            j$.util.concurrent.ConcurrentHashMap concurrentHashMap = (j$.util.concurrent.ConcurrentHashMap) this.f21866a.get(cls);
            concurrentHashMap.remove(bVar);
            if (concurrentHashMap.isEmpty()) {
                this.f21866a.remove(cls);
            }
        }
    }

    @Override // com.google.firebase.events.Subscriber
    public void b(java.lang.Class cls, K5.b bVar) {
        c(cls, this.f21868c, bVar);
    }

    @Override // com.google.firebase.events.Subscriber
    public synchronized void c(java.lang.Class cls, java.util.concurrent.Executor executor, K5.b bVar) {
        try {
            q5.s.b(cls);
            q5.s.b(bVar);
            q5.s.b(executor);
            if (!this.f21866a.containsKey(cls)) {
                this.f21866a.put(cls, new j$.util.concurrent.ConcurrentHashMap());
            }
            ((j$.util.concurrent.ConcurrentHashMap) this.f21866a.get(cls)).put(bVar, executor);
        } catch (java.lang.Throwable th) {
            throw th;
        }
    }

    @Override // K5.c
    public void d(final K5.a aVar) {
        q5.s.b(aVar);
        synchronized (this) {
            try {
                java.util.Queue queue = this.f21867b;
                if (queue != null) {
                    queue.add(aVar);
                    return;
                }
                for (final java.util.Map.Entry entry : g(aVar)) {
                    ((java.util.concurrent.Executor) entry.getValue()).execute(new java.lang.Runnable() { // from class: com.google.firebase.components.d
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((K5.b) entry.getKey()).a(aVar);
                        }
                    });
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    void f() {
        java.util.Queue queue;
        synchronized (this) {
            try {
                queue = this.f21867b;
                if (queue != null) {
                    this.f21867b = null;
                } else {
                    queue = null;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        if (queue != null) {
            java.util.Iterator it = queue.iterator();
            while (it.hasNext()) {
                d((K5.a) it.next());
            }
        }
    }
}
