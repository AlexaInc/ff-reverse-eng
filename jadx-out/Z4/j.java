package Z4;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class j {

    /* renamed from: b, reason: collision with root package name */
    private static final java.util.logging.Logger f5968b = java.util.logging.Logger.getLogger(Z4.j.class.getName());

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.ConcurrentMap f5969a;

    class a implements Z4.j.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.crypto.tink.internal.d f5970a;

        a(com.google.crypto.tink.internal.d dVar) {
            this.f5970a = dVar;
        }

        @Override // Z4.j.b
        public Z4.h a(java.lang.Class cls) {
            try {
                return new Z4.i(this.f5970a, cls);
            } catch (java.lang.IllegalArgumentException e9) {
                throw new java.security.GeneralSecurityException("Primitive type not supported", e9);
            }
        }

        @Override // Z4.j.b
        public Z4.h b() {
            com.google.crypto.tink.internal.d dVar = this.f5970a;
            return new Z4.i(dVar, dVar.b());
        }

        @Override // Z4.j.b
        public java.lang.Class c() {
            return this.f5970a.getClass();
        }

        @Override // Z4.j.b
        public java.util.Set d() {
            return this.f5970a.i();
        }
    }

    private interface b {
        Z4.h a(java.lang.Class cls);

        Z4.h b();

        java.lang.Class c();

        java.util.Set d();
    }

    j(Z4.j jVar) {
        this.f5969a = new j$.util.concurrent.ConcurrentHashMap(jVar.f5969a);
    }

    private static java.lang.Object a(java.lang.Object obj) {
        obj.getClass();
        return obj;
    }

    private static Z4.j.b b(com.google.crypto.tink.internal.d dVar) {
        return new Z4.j.a(dVar);
    }

    private synchronized Z4.j.b d(java.lang.String str) {
        if (!this.f5969a.containsKey(str)) {
            throw new java.security.GeneralSecurityException("No key manager found for key type " + str);
        }
        return (Z4.j.b) this.f5969a.get(str);
    }

    private Z4.h e(java.lang.String str, java.lang.Class cls) {
        Z4.j.b d9 = d(str);
        if (cls == null) {
            return d9.b();
        }
        if (d9.d().contains(cls)) {
            return d9.a(cls);
        }
        throw new java.security.GeneralSecurityException("Primitive type " + cls.getName() + " not supported by key manager of type " + d9.c() + ", supported primitives: " + i(d9.d()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0064, code lost:
    
        r5.f5969a.putIfAbsent(r0, r6);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private synchronized void h(Z4.j.b r6, boolean r7) {
        /*
            r5 = this;
            monitor-enter(r5)
            Z4.h r0 = r6.b()     // Catch: java.lang.Throwable -> L60
            java.lang.String r0 = r0.c()     // Catch: java.lang.Throwable -> L60
            java.util.concurrent.ConcurrentMap r1 = r5.f5969a     // Catch: java.lang.Throwable -> L60
            java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Throwable -> L60
            Z4.j$b r1 = (Z4.j.b) r1     // Catch: java.lang.Throwable -> L60
            if (r1 == 0) goto L62
            java.lang.Class r2 = r1.c()     // Catch: java.lang.Throwable -> L60
            java.lang.Class r3 = r6.c()     // Catch: java.lang.Throwable -> L60
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Throwable -> L60
            if (r2 == 0) goto L22
            goto L62
        L22:
            java.util.logging.Logger r7 = Z4.j.f5968b     // Catch: java.lang.Throwable -> L60
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L60
            r2.<init>()     // Catch: java.lang.Throwable -> L60
            java.lang.String r3 = "Attempted overwrite of a registered key manager for key type "
            r2.append(r3)     // Catch: java.lang.Throwable -> L60
            r2.append(r0)     // Catch: java.lang.Throwable -> L60
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L60
            r7.warning(r2)     // Catch: java.lang.Throwable -> L60
            java.security.GeneralSecurityException r7 = new java.security.GeneralSecurityException     // Catch: java.lang.Throwable -> L60
            java.lang.String r2 = "typeUrl (%s) is already registered with %s, cannot be re-registered with %s"
            java.lang.Class r1 = r1.c()     // Catch: java.lang.Throwable -> L60
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L60
            java.lang.Class r6 = r6.c()     // Catch: java.lang.Throwable -> L60
            java.lang.String r6 = r6.getName()     // Catch: java.lang.Throwable -> L60
            r3 = 3
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L60
            r4 = 0
            r3[r4] = r0     // Catch: java.lang.Throwable -> L60
            r0 = 1
            r3[r0] = r1     // Catch: java.lang.Throwable -> L60
            r0 = 2
            r3[r0] = r6     // Catch: java.lang.Throwable -> L60
            java.lang.String r6 = java.lang.String.format(r2, r3)     // Catch: java.lang.Throwable -> L60
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L60
            throw r7     // Catch: java.lang.Throwable -> L60
        L60:
            r6 = move-exception
            goto L71
        L62:
            if (r7 != 0) goto L6a
            java.util.concurrent.ConcurrentMap r7 = r5.f5969a     // Catch: java.lang.Throwable -> L60
            r7.putIfAbsent(r0, r6)     // Catch: java.lang.Throwable -> L60
            goto L6f
        L6a:
            java.util.concurrent.ConcurrentMap r7 = r5.f5969a     // Catch: java.lang.Throwable -> L60
            r7.put(r0, r6)     // Catch: java.lang.Throwable -> L60
        L6f:
            monitor-exit(r5)
            return
        L71:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L60
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Z4.j.h(Z4.j$b, boolean):void");
    }

    private static java.lang.String i(java.util.Set set) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        java.util.Iterator it = set.iterator();
        boolean z9 = true;
        while (it.hasNext()) {
            java.lang.Class cls = (java.lang.Class) it.next();
            if (!z9) {
                sb.append(", ");
            }
            sb.append(cls.getCanonicalName());
            z9 = false;
        }
        return sb.toString();
    }

    Z4.h c(java.lang.String str, java.lang.Class cls) {
        return e(str, (java.lang.Class) a(cls));
    }

    Z4.h f(java.lang.String str) {
        return d(str).b();
    }

    synchronized void g(com.google.crypto.tink.internal.d dVar) {
        if (!dVar.a().a()) {
            throw new java.security.GeneralSecurityException("failed to register key manager " + dVar.getClass() + " as it is not FIPS compatible.");
        }
        h(b(dVar), false);
    }

    boolean j(java.lang.String str) {
        return this.f5969a.containsKey(str);
    }

    j() {
        this.f5969a = new j$.util.concurrent.ConcurrentHashMap();
    }
}
