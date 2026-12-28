package L8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Map f2297a = new j$.util.concurrent.ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    final Z7.InterfaceC0742e.a f2298b;

    /* renamed from: c, reason: collision with root package name */
    final Z7.v f2299c;

    /* renamed from: d, reason: collision with root package name */
    final java.util.List f2300d;

    /* renamed from: e, reason: collision with root package name */
    final java.util.List f2301e;

    /* renamed from: f, reason: collision with root package name */
    final java.util.concurrent.Executor f2302f;

    /* renamed from: g, reason: collision with root package name */
    final boolean f2303g;

    class a implements java.lang.reflect.InvocationHandler {

        /* renamed from: a, reason: collision with root package name */
        private final L8.u f2304a = L8.u.f();

        /* renamed from: b, reason: collision with root package name */
        private final java.lang.Object[] f2305b = new java.lang.Object[0];

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ java.lang.Class f2306c;

        a(java.lang.Class cls) {
            this.f2306c = cls;
        }

        @Override // java.lang.reflect.InvocationHandler
        public java.lang.Object invoke(java.lang.Object obj, java.lang.reflect.Method method, java.lang.Object[] objArr) {
            if (method.getDeclaringClass() == java.lang.Object.class) {
                return method.invoke(this, objArr);
            }
            if (objArr == null) {
                objArr = this.f2305b;
            }
            return this.f2304a.h(method) ? this.f2304a.g(method, this.f2306c, obj, objArr) : L8.y.this.c(method).a(objArr);
        }
    }

    y(Z7.InterfaceC0742e.a aVar, Z7.v vVar, java.util.List list, java.util.List list2, java.util.concurrent.Executor executor, boolean z9) {
        this.f2298b = aVar;
        this.f2299c = vVar;
        this.f2300d = list;
        this.f2301e = list2;
        this.f2302f = executor;
        this.f2303g = z9;
    }

    private void j(java.lang.Class cls) {
        if (!cls.isInterface()) {
            throw new java.lang.IllegalArgumentException("API declarations must be interfaces.");
        }
        java.util.ArrayDeque arrayDeque = new java.util.ArrayDeque(1);
        arrayDeque.add(cls);
        while (!arrayDeque.isEmpty()) {
            java.lang.Class cls2 = (java.lang.Class) arrayDeque.removeFirst();
            if (cls2.getTypeParameters().length != 0) {
                java.lang.StringBuilder sb = new java.lang.StringBuilder("Type parameters are unsupported on ");
                sb.append(cls2.getName());
                if (cls2 != cls) {
                    sb.append(" which is an interface of ");
                    sb.append(cls.getName());
                }
                throw new java.lang.IllegalArgumentException(sb.toString());
            }
            java.util.Collections.addAll(arrayDeque, cls2.getInterfaces());
        }
        if (this.f2303g) {
            L8.u f9 = L8.u.f();
            for (java.lang.reflect.Method method : cls.getDeclaredMethods()) {
                if (!f9.h(method) && !java.lang.reflect.Modifier.isStatic(method.getModifiers())) {
                    c(method);
                }
            }
        }
    }

    public L8.InterfaceC0501c a(java.lang.reflect.Type type, java.lang.annotation.Annotation[] annotationArr) {
        return d(null, type, annotationArr);
    }

    public java.lang.Object b(java.lang.Class cls) {
        j(cls);
        return java.lang.reflect.Proxy.newProxyInstance(cls.getClassLoader(), new java.lang.Class[]{cls}, new L8.y.a(cls));
    }

    L8.z c(java.lang.reflect.Method method) {
        L8.z zVar;
        L8.z zVar2 = (L8.z) this.f2297a.get(method);
        if (zVar2 != null) {
            return zVar2;
        }
        synchronized (this.f2297a) {
            try {
                zVar = (L8.z) this.f2297a.get(method);
                if (zVar == null) {
                    zVar = L8.z.b(this, method);
                    this.f2297a.put(method, zVar);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return zVar;
    }

    public L8.InterfaceC0501c d(L8.InterfaceC0501c.a aVar, java.lang.reflect.Type type, java.lang.annotation.Annotation[] annotationArr) {
        j$.util.Objects.requireNonNull(type, "returnType == null");
        j$.util.Objects.requireNonNull(annotationArr, "annotations == null");
        int indexOf = this.f2301e.indexOf(aVar) + 1;
        int size = this.f2301e.size();
        for (int i9 = indexOf; i9 < size; i9++) {
            L8.InterfaceC0501c a9 = ((L8.InterfaceC0501c.a) this.f2301e.get(i9)).a(type, annotationArr, this);
            if (a9 != null) {
                return a9;
            }
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder("Could not locate call adapter for ");
        sb.append(type);
        sb.append(".\n");
        if (aVar != null) {
            sb.append("  Skipped:");
            for (int i10 = 0; i10 < indexOf; i10++) {
                sb.append("\n   * ");
                sb.append(((L8.InterfaceC0501c.a) this.f2301e.get(i10)).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.f2301e.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(((L8.InterfaceC0501c.a) this.f2301e.get(indexOf)).getClass().getName());
            indexOf++;
        }
        throw new java.lang.IllegalArgumentException(sb.toString());
    }

    public L8.h e(L8.h.a aVar, java.lang.reflect.Type type, java.lang.annotation.Annotation[] annotationArr, java.lang.annotation.Annotation[] annotationArr2) {
        j$.util.Objects.requireNonNull(type, "type == null");
        j$.util.Objects.requireNonNull(annotationArr, "parameterAnnotations == null");
        j$.util.Objects.requireNonNull(annotationArr2, "methodAnnotations == null");
        int indexOf = this.f2300d.indexOf(aVar) + 1;
        int size = this.f2300d.size();
        for (int i9 = indexOf; i9 < size; i9++) {
            L8.h c9 = ((L8.h.a) this.f2300d.get(i9)).c(type, annotationArr, annotationArr2, this);
            if (c9 != null) {
                return c9;
            }
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder("Could not locate RequestBody converter for ");
        sb.append(type);
        sb.append(".\n");
        if (aVar != null) {
            sb.append("  Skipped:");
            for (int i10 = 0; i10 < indexOf; i10++) {
                sb.append("\n   * ");
                sb.append(((L8.h.a) this.f2300d.get(i10)).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.f2300d.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(((L8.h.a) this.f2300d.get(indexOf)).getClass().getName());
            indexOf++;
        }
        throw new java.lang.IllegalArgumentException(sb.toString());
    }

    public L8.h f(L8.h.a aVar, java.lang.reflect.Type type, java.lang.annotation.Annotation[] annotationArr) {
        j$.util.Objects.requireNonNull(type, "type == null");
        j$.util.Objects.requireNonNull(annotationArr, "annotations == null");
        int indexOf = this.f2300d.indexOf(aVar) + 1;
        int size = this.f2300d.size();
        for (int i9 = indexOf; i9 < size; i9++) {
            L8.h d9 = ((L8.h.a) this.f2300d.get(i9)).d(type, annotationArr, this);
            if (d9 != null) {
                return d9;
            }
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder("Could not locate ResponseBody converter for ");
        sb.append(type);
        sb.append(".\n");
        if (aVar != null) {
            sb.append("  Skipped:");
            for (int i10 = 0; i10 < indexOf; i10++) {
                sb.append("\n   * ");
                sb.append(((L8.h.a) this.f2300d.get(i10)).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.f2300d.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(((L8.h.a) this.f2300d.get(indexOf)).getClass().getName());
            indexOf++;
        }
        throw new java.lang.IllegalArgumentException(sb.toString());
    }

    public L8.h g(java.lang.reflect.Type type, java.lang.annotation.Annotation[] annotationArr, java.lang.annotation.Annotation[] annotationArr2) {
        return e(null, type, annotationArr, annotationArr2);
    }

    public L8.h h(java.lang.reflect.Type type, java.lang.annotation.Annotation[] annotationArr) {
        return f(null, type, annotationArr);
    }

    public L8.h i(java.lang.reflect.Type type, java.lang.annotation.Annotation[] annotationArr) {
        j$.util.Objects.requireNonNull(type, "type == null");
        j$.util.Objects.requireNonNull(annotationArr, "annotations == null");
        int size = this.f2300d.size();
        for (int i9 = 0; i9 < size; i9++) {
            L8.h e9 = ((L8.h.a) this.f2300d.get(i9)).e(type, annotationArr, this);
            if (e9 != null) {
                return e9;
            }
        }
        return L8.C0499a.d.f2128a;
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final L8.u f2308a;

        /* renamed from: b, reason: collision with root package name */
        private Z7.InterfaceC0742e.a f2309b;

        /* renamed from: c, reason: collision with root package name */
        private Z7.v f2310c;

        /* renamed from: d, reason: collision with root package name */
        private final java.util.List f2311d;

        /* renamed from: e, reason: collision with root package name */
        private final java.util.List f2312e;

        /* renamed from: f, reason: collision with root package name */
        private java.util.concurrent.Executor f2313f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f2314g;

        b(L8.u uVar) {
            this.f2311d = new java.util.ArrayList();
            this.f2312e = new java.util.ArrayList();
            this.f2308a = uVar;
        }

        public L8.y.b a(L8.h.a aVar) {
            java.util.List list = this.f2311d;
            j$.util.Objects.requireNonNull(aVar, "factory == null");
            list.add(aVar);
            return this;
        }

        public L8.y.b b(Z7.v vVar) {
            j$.util.Objects.requireNonNull(vVar, "baseUrl == null");
            if ("".equals(vVar.m().get(r0.size() - 1))) {
                this.f2310c = vVar;
                return this;
            }
            throw new java.lang.IllegalArgumentException("baseUrl must end in /: " + vVar);
        }

        public L8.y.b c(java.lang.String str) {
            j$.util.Objects.requireNonNull(str, "baseUrl == null");
            return b(Z7.v.h(str));
        }

        public L8.y d() {
            if (this.f2310c == null) {
                throw new java.lang.IllegalStateException("Base URL required.");
            }
            Z7.InterfaceC0742e.a aVar = this.f2309b;
            if (aVar == null) {
                aVar = new Z7.z();
            }
            Z7.InterfaceC0742e.a aVar2 = aVar;
            java.util.concurrent.Executor executor = this.f2313f;
            if (executor == null) {
                executor = this.f2308a.b();
            }
            java.util.concurrent.Executor executor2 = executor;
            java.util.ArrayList arrayList = new java.util.ArrayList(this.f2312e);
            arrayList.addAll(this.f2308a.a(executor2));
            java.util.ArrayList arrayList2 = new java.util.ArrayList(this.f2311d.size() + 1 + this.f2308a.d());
            arrayList2.add(new L8.C0499a());
            arrayList2.addAll(this.f2311d);
            arrayList2.addAll(this.f2308a.c());
            return new L8.y(aVar2, this.f2310c, j$.util.DesugarCollections.unmodifiableList(arrayList2), j$.util.DesugarCollections.unmodifiableList(arrayList), executor2, this.f2314g);
        }

        public L8.y.b e(Z7.InterfaceC0742e.a aVar) {
            j$.util.Objects.requireNonNull(aVar, "factory == null");
            this.f2309b = aVar;
            return this;
        }

        public L8.y.b f(Z7.z zVar) {
            j$.util.Objects.requireNonNull(zVar, "client == null");
            return e(zVar);
        }

        public b() {
            this(L8.u.f());
        }
    }
}
