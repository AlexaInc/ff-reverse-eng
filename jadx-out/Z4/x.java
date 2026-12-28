package Z4;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class x {

    /* renamed from: a, reason: collision with root package name */
    private static final java.util.logging.Logger f6011a = java.util.logging.Logger.getLogger(Z4.x.class.getName());

    /* renamed from: b, reason: collision with root package name */
    private static final java.util.concurrent.atomic.AtomicReference f6012b = new java.util.concurrent.atomic.AtomicReference(new Z4.j());

    /* renamed from: c, reason: collision with root package name */
    private static final java.util.concurrent.ConcurrentMap f6013c = new j$.util.concurrent.ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    private static final java.util.concurrent.ConcurrentMap f6014d = new j$.util.concurrent.ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    private static final java.util.concurrent.ConcurrentMap f6015e = new j$.util.concurrent.ConcurrentHashMap();

    /* renamed from: f, reason: collision with root package name */
    private static final java.util.concurrent.ConcurrentMap f6016f = new j$.util.concurrent.ConcurrentHashMap();

    class a implements Z4.x.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.crypto.tink.internal.d f6017a;

        a(com.google.crypto.tink.internal.d dVar) {
            this.f6017a = dVar;
        }
    }

    private interface b {
    }

    private static Z4.x.b a(com.google.crypto.tink.internal.d dVar) {
        return new Z4.x.a(dVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0052, code lost:
    
        r5 = (java.util.Map.Entry) r4.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0062, code lost:
    
        if (Z4.x.f6016f.containsKey(r5.getKey()) == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0089, code lost:
    
        throw new java.security.GeneralSecurityException("Attempted to register a new key template " + ((java.lang.String) r5.getKey()) + " from an existing key manager of type " + r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x008a, code lost:
    
        r3 = r4.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0096, code lost:
    
        if (r3.hasNext() == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0098, code lost:
    
        r4 = (java.util.Map.Entry) r3.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a8, code lost:
    
        if (Z4.x.f6016f.containsKey(r4.getKey()) != false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00c7, code lost:
    
        throw new java.security.GeneralSecurityException("Attempted overwrite of a registered key template " + ((java.lang.String) r4.getKey()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0042, code lost:
    
        if (((Z4.j) Z4.x.f6012b.get()).j(r3) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0044, code lost:
    
        r4 = r4.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0050, code lost:
    
        if (r4.hasNext() == false) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static synchronized void b(java.lang.String r3, java.util.Map r4, boolean r5) {
        /*
            java.lang.Class<Z4.x> r0 = Z4.x.class
            monitor-enter(r0)
            if (r5 == 0) goto L34
            java.util.concurrent.ConcurrentMap r1 = Z4.x.f6014d     // Catch: java.lang.Throwable -> L31
            boolean r2 = r1.containsKey(r3)     // Catch: java.lang.Throwable -> L31
            if (r2 == 0) goto L34
            java.lang.Object r1 = r1.get(r3)     // Catch: java.lang.Throwable -> L31
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Throwable -> L31
            boolean r1 = r1.booleanValue()     // Catch: java.lang.Throwable -> L31
            if (r1 == 0) goto L1a
            goto L34
        L1a:
            java.security.GeneralSecurityException r4 = new java.security.GeneralSecurityException     // Catch: java.lang.Throwable -> L31
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L31
            r5.<init>()     // Catch: java.lang.Throwable -> L31
            java.lang.String r1 = "New keys are already disallowed for key type "
            r5.append(r1)     // Catch: java.lang.Throwable -> L31
            r5.append(r3)     // Catch: java.lang.Throwable -> L31
            java.lang.String r3 = r5.toString()     // Catch: java.lang.Throwable -> L31
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L31
            throw r4     // Catch: java.lang.Throwable -> L31
        L31:
            r3 = move-exception
            goto Lc8
        L34:
            if (r5 == 0) goto Lca
            java.util.concurrent.atomic.AtomicReference r5 = Z4.x.f6012b     // Catch: java.lang.Throwable -> L31
            java.lang.Object r5 = r5.get()     // Catch: java.lang.Throwable -> L31
            Z4.j r5 = (Z4.j) r5     // Catch: java.lang.Throwable -> L31
            boolean r5 = r5.j(r3)     // Catch: java.lang.Throwable -> L31
            if (r5 == 0) goto L8a
            java.util.Set r4 = r4.entrySet()     // Catch: java.lang.Throwable -> L31
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L31
        L4c:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Throwable -> L31
            if (r5 == 0) goto Lca
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Throwable -> L31
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5     // Catch: java.lang.Throwable -> L31
            java.util.concurrent.ConcurrentMap r1 = Z4.x.f6016f     // Catch: java.lang.Throwable -> L31
            java.lang.Object r2 = r5.getKey()     // Catch: java.lang.Throwable -> L31
            boolean r1 = r1.containsKey(r2)     // Catch: java.lang.Throwable -> L31
            if (r1 == 0) goto L65
            goto L4c
        L65:
            java.security.GeneralSecurityException r4 = new java.security.GeneralSecurityException     // Catch: java.lang.Throwable -> L31
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L31
            r1.<init>()     // Catch: java.lang.Throwable -> L31
            java.lang.String r2 = "Attempted to register a new key template "
            r1.append(r2)     // Catch: java.lang.Throwable -> L31
            java.lang.Object r5 = r5.getKey()     // Catch: java.lang.Throwable -> L31
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L31
            r1.append(r5)     // Catch: java.lang.Throwable -> L31
            java.lang.String r5 = " from an existing key manager of type "
            r1.append(r5)     // Catch: java.lang.Throwable -> L31
            r1.append(r3)     // Catch: java.lang.Throwable -> L31
            java.lang.String r3 = r1.toString()     // Catch: java.lang.Throwable -> L31
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L31
            throw r4     // Catch: java.lang.Throwable -> L31
        L8a:
            java.util.Set r3 = r4.entrySet()     // Catch: java.lang.Throwable -> L31
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L31
        L92:
            boolean r4 = r3.hasNext()     // Catch: java.lang.Throwable -> L31
            if (r4 == 0) goto Lca
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L31
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4     // Catch: java.lang.Throwable -> L31
            java.util.concurrent.ConcurrentMap r5 = Z4.x.f6016f     // Catch: java.lang.Throwable -> L31
            java.lang.Object r1 = r4.getKey()     // Catch: java.lang.Throwable -> L31
            boolean r5 = r5.containsKey(r1)     // Catch: java.lang.Throwable -> L31
            if (r5 != 0) goto Lab
            goto L92
        Lab:
            java.security.GeneralSecurityException r3 = new java.security.GeneralSecurityException     // Catch: java.lang.Throwable -> L31
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L31
            r5.<init>()     // Catch: java.lang.Throwable -> L31
            java.lang.String r1 = "Attempted overwrite of a registered key template "
            r5.append(r1)     // Catch: java.lang.Throwable -> L31
            java.lang.Object r4 = r4.getKey()     // Catch: java.lang.Throwable -> L31
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L31
            r5.append(r4)     // Catch: java.lang.Throwable -> L31
            java.lang.String r4 = r5.toString()     // Catch: java.lang.Throwable -> L31
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L31
            throw r3     // Catch: java.lang.Throwable -> L31
        Lc8:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L31
            throw r3
        Lca:
            monitor-exit(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Z4.x.b(java.lang.String, java.util.Map, boolean):void");
    }

    static java.lang.Object c(Z4.g gVar, java.lang.Class cls) {
        return com.google.crypto.tink.internal.h.c().b(gVar, cls);
    }

    public static java.lang.Class d(java.lang.Class cls) {
        try {
            return com.google.crypto.tink.internal.h.c().a(cls);
        } catch (java.security.GeneralSecurityException unused) {
            return null;
        }
    }

    public static java.lang.Object e(java.lang.String str, com.google.crypto.tink.shaded.protobuf.AbstractC1818h abstractC1818h, java.lang.Class cls) {
        return ((Z4.j) f6012b.get()).c(str, cls).d(abstractC1818h);
    }

    public static java.lang.Object f(java.lang.String str, byte[] bArr, java.lang.Class cls) {
        return e(str, com.google.crypto.tink.shaded.protobuf.AbstractC1818h.f(bArr), cls);
    }

    public static java.lang.Object g(l5.y yVar, java.lang.Class cls) {
        return e(yVar.U(), yVar.V(), cls);
    }

    public static Z4.h h(java.lang.String str) {
        return ((Z4.j) f6012b.get()).f(str);
    }

    static synchronized java.util.Map i() {
        java.util.Map unmodifiableMap;
        synchronized (Z4.x.class) {
            unmodifiableMap = j$.util.DesugarCollections.unmodifiableMap(f6016f);
        }
        return unmodifiableMap;
    }

    public static synchronized com.google.crypto.tink.shaded.protobuf.O j(l5.C2897A c2897a) {
        com.google.crypto.tink.shaded.protobuf.O a9;
        synchronized (Z4.x.class) {
            Z4.h h9 = h(c2897a.U());
            if (!((java.lang.Boolean) f6014d.get(c2897a.U())).booleanValue()) {
                throw new java.security.GeneralSecurityException("newKey-operation not permitted for key type " + c2897a.U());
            }
            a9 = h9.a(c2897a.V());
        }
        return a9;
    }

    public static synchronized l5.y k(l5.C2897A c2897a) {
        l5.y b9;
        synchronized (Z4.x.class) {
            Z4.h h9 = h(c2897a.U());
            if (!((java.lang.Boolean) f6014d.get(c2897a.U())).booleanValue()) {
                throw new java.security.GeneralSecurityException("newKey-operation not permitted for key type " + c2897a.U());
            }
            b9 = h9.b(c2897a.V());
        }
        return b9;
    }

    public static synchronized void l(com.google.crypto.tink.internal.d dVar, boolean z9) {
        synchronized (Z4.x.class) {
            try {
                if (dVar == null) {
                    throw new java.lang.IllegalArgumentException("key manager must be non-null.");
                }
                java.util.concurrent.atomic.AtomicReference atomicReference = f6012b;
                Z4.j jVar = new Z4.j((Z4.j) atomicReference.get());
                jVar.g(dVar);
                java.lang.String d9 = dVar.d();
                b(d9, z9 ? dVar.f().c() : java.util.Collections.EMPTY_MAP, z9);
                if (!((Z4.j) atomicReference.get()).j(d9)) {
                    f6013c.put(d9, a(dVar));
                    if (z9) {
                        m(d9, dVar.f().c());
                    }
                }
                f6014d.put(d9, java.lang.Boolean.valueOf(z9));
                atomicReference.set(jVar);
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    private static void m(java.lang.String str, java.util.Map map) {
        for (java.util.Map.Entry entry : map.entrySet()) {
            f6016f.put((java.lang.String) entry.getKey(), Z4.l.a(str, ((com.google.crypto.tink.shaded.protobuf.O) ((com.google.crypto.tink.internal.d.a.C0267a) entry.getValue()).f21452a).toByteArray(), ((com.google.crypto.tink.internal.d.a.C0267a) entry.getValue()).f21453b));
        }
    }

    public static synchronized void n(Z4.w wVar) {
        synchronized (Z4.x.class) {
            com.google.crypto.tink.internal.h.c().e(wVar);
        }
    }

    public static java.lang.Object o(Z4.v vVar, java.lang.Class cls) {
        return com.google.crypto.tink.internal.h.c().f(vVar, cls);
    }
}
