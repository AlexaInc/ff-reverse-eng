package m5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class i {

    /* renamed from: b, reason: collision with root package name */
    public static final m5.i f28865b = new m5.i(new m5.j.a());

    /* renamed from: c, reason: collision with root package name */
    public static final m5.i f28866c = new m5.i(new m5.j.e());

    /* renamed from: d, reason: collision with root package name */
    public static final m5.i f28867d = new m5.i(new m5.j.g());

    /* renamed from: e, reason: collision with root package name */
    public static final m5.i f28868e = new m5.i(new m5.j.f());

    /* renamed from: f, reason: collision with root package name */
    public static final m5.i f28869f = new m5.i(new m5.j.b());

    /* renamed from: g, reason: collision with root package name */
    public static final m5.i f28870g = new m5.i(new m5.j.d());

    /* renamed from: h, reason: collision with root package name */
    public static final m5.i f28871h = new m5.i(new m5.j.c());

    /* renamed from: a, reason: collision with root package name */
    private final m5.i.e f28872a;

    private static class b implements m5.i.e {

        /* renamed from: a, reason: collision with root package name */
        private final m5.j f28873a;

        @Override // m5.i.e
        public java.lang.Object a(java.lang.String str) {
            java.util.Iterator it = m5.i.b("GmsCore_OpenSSL", "AndroidOpenSSL").iterator();
            java.lang.Exception exc = null;
            while (it.hasNext()) {
                try {
                    return this.f28873a.a(str, (java.security.Provider) it.next());
                } catch (java.lang.Exception e9) {
                    if (exc == null) {
                        exc = e9;
                    }
                }
            }
            return this.f28873a.a(str, null);
        }

        private b(m5.j jVar) {
            this.f28873a = jVar;
        }
    }

    private static class c implements m5.i.e {

        /* renamed from: a, reason: collision with root package name */
        private final m5.j f28874a;

        @Override // m5.i.e
        public java.lang.Object a(java.lang.String str) {
            return this.f28874a.a(str, null);
        }

        private c(m5.j jVar) {
            this.f28874a = jVar;
        }
    }

    private static class d implements m5.i.e {

        /* renamed from: a, reason: collision with root package name */
        private final m5.j f28875a;

        @Override // m5.i.e
        public java.lang.Object a(java.lang.String str) {
            java.util.Iterator it = m5.i.b("GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt").iterator();
            java.lang.Exception exc = null;
            while (it.hasNext()) {
                try {
                    return this.f28875a.a(str, (java.security.Provider) it.next());
                } catch (java.lang.Exception e9) {
                    if (exc == null) {
                        exc = e9;
                    }
                }
            }
            throw new java.security.GeneralSecurityException("No good Provider found.", exc);
        }

        private d(m5.j jVar) {
            this.f28875a = jVar;
        }
    }

    private interface e {
        java.lang.Object a(java.lang.String str);
    }

    public i(m5.j jVar) {
        if (e5.AbstractC1933b.c()) {
            this.f28872a = new m5.i.d(jVar);
        } else if (m5.q.b()) {
            this.f28872a = new m5.i.b(jVar);
        } else {
            this.f28872a = new m5.i.c(jVar);
        }
    }

    public static java.util.List b(java.lang.String... strArr) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.String str : strArr) {
            java.security.Provider provider = java.security.Security.getProvider(str);
            if (provider != null) {
                arrayList.add(provider);
            }
        }
        return arrayList;
    }

    public java.lang.Object a(java.lang.String str) {
        return this.f28872a.a(str);
    }
}
