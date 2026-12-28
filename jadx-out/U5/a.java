package U5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final U5.a f4964a = new U5.a();

    /* renamed from: b, reason: collision with root package name */
    private static final java.util.Map f4965b = j$.util.DesugarCollections.synchronizedMap(new java.util.LinkedHashMap());

    /* renamed from: U5.a$a, reason: collision with other inner class name */
    private static final class C0106a {

        /* renamed from: a, reason: collision with root package name */
        private final X7.a f4966a;

        /* renamed from: b, reason: collision with root package name */
        private U5.b f4967b;

        public C0106a(X7.a mutex, U5.b bVar) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mutex, "mutex");
            this.f4966a = mutex;
            this.f4967b = bVar;
        }

        public final X7.a a() {
            return this.f4966a;
        }

        public final U5.b b() {
            return this.f4967b;
        }

        public final void c(U5.b bVar) {
            this.f4967b = bVar;
        }

        public boolean equals(java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof U5.a.C0106a)) {
                return false;
            }
            U5.a.C0106a c0106a = (U5.a.C0106a) obj;
            return kotlin.jvm.internal.Intrinsics.a(this.f4966a, c0106a.f4966a) && kotlin.jvm.internal.Intrinsics.a(this.f4967b, c0106a.f4967b);
        }

        public int hashCode() {
            int hashCode = this.f4966a.hashCode() * 31;
            U5.b bVar = this.f4967b;
            return hashCode + (bVar == null ? 0 : bVar.hashCode());
        }

        public java.lang.String toString() {
            return "Dependency(mutex=" + this.f4966a + ", subscriber=" + this.f4967b + ')';
        }

        public /* synthetic */ C0106a(X7.a aVar, U5.b bVar, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(aVar, (i9 & 2) != 0 ? null : bVar);
        }
    }

    static final class b extends x7.AbstractC3462d {

        /* renamed from: a, reason: collision with root package name */
        java.lang.Object f4968a;

        /* renamed from: b, reason: collision with root package name */
        java.lang.Object f4969b;

        /* renamed from: c, reason: collision with root package name */
        java.lang.Object f4970c;

        /* renamed from: d, reason: collision with root package name */
        java.lang.Object f4971d;

        /* renamed from: e, reason: collision with root package name */
        java.lang.Object f4972e;

        /* renamed from: f, reason: collision with root package name */
        java.lang.Object f4973f;

        /* renamed from: g, reason: collision with root package name */
        /* synthetic */ java.lang.Object f4974g;

        /* renamed from: i, reason: collision with root package name */
        int f4976i;

        b(v7.InterfaceC3351c interfaceC3351c) {
            super(interfaceC3351c);
        }

        @Override // x7.AbstractC3459a
        public final java.lang.Object invokeSuspend(java.lang.Object obj) {
            this.f4974g = obj;
            this.f4976i |= Integer.MIN_VALUE;
            return U5.a.this.c(this);
        }
    }

    private a() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(U5.b.a subscriberName) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(subscriberName, "subscriberName");
        if (subscriberName == U5.b.a.PERFORMANCE) {
            throw new java.lang.IllegalArgumentException("Incompatible versions of Firebase Perf and Firebase Sessions.\nA safe combination would be:\n  firebase-sessions:1.1.0\n  firebase-crashlytics:18.5.0\n  firebase-perf:20.5.0\nFor more information contact Firebase Support.");
        }
        java.util.Map dependencies = f4965b;
        if (dependencies.containsKey(subscriberName)) {
            android.util.Log.d("SessionsDependencies", "Dependency " + subscriberName + " already added.");
            return;
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(dependencies, "dependencies");
        dependencies.put(subscriberName, new U5.a.C0106a(X7.c.a(true), null, 2, 0 == true ? 1 : 0));
        android.util.Log.d("SessionsDependencies", "Dependency to " + subscriberName + " added.");
    }

    private final U5.a.C0106a b(U5.b.a aVar) {
        java.util.Map dependencies = f4965b;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(dependencies, "dependencies");
        java.lang.Object obj = dependencies.get(aVar);
        if (obj != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(obj, "dependencies.getOrElse(s…load time.\"\n      )\n    }");
            return (U5.a.C0106a) obj;
        }
        throw new java.lang.IllegalStateException("Cannot get dependency " + aVar + ". Dependencies should be added at class load time.");
    }

    public static final void e(U5.b subscriber) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        U5.b.a b9 = subscriber.b();
        U5.a.C0106a b10 = f4964a.b(b9);
        if (b10.b() != null) {
            android.util.Log.d("SessionsDependencies", "Subscriber " + b9 + " already registered.");
            return;
        }
        b10.c(subscriber);
        android.util.Log.d("SessionsDependencies", "Subscriber " + b9 + " registered.");
        X7.a.C0121a.c(b10.a(), null, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x009f -> B:10:0x00a0). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(v7.InterfaceC3351c r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof U5.a.b
            if (r0 == 0) goto L13
            r0 = r11
            U5.a$b r0 = (U5.a.b) r0
            int r1 = r0.f4976i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4976i = r1
            goto L18
        L13:
            U5.a$b r0 = new U5.a$b
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f4974g
            java.lang.Object r1 = w7.b.e()
            int r2 = r0.f4976i
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L48
            if (r2 != r3) goto L40
            java.lang.Object r2 = r0.f4973f
            java.lang.Object r5 = r0.f4972e
            java.util.Map r5 = (java.util.Map) r5
            java.lang.Object r6 = r0.f4971d
            X7.a r6 = (X7.a) r6
            java.lang.Object r7 = r0.f4970c
            U5.b$a r7 = (U5.b.a) r7
            java.lang.Object r8 = r0.f4969b
            java.util.Iterator r8 = (java.util.Iterator) r8
            java.lang.Object r9 = r0.f4968a
            java.util.Map r9 = (java.util.Map) r9
            s7.AbstractC3244q.b(r11)
            goto La0
        L40:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L48:
            s7.AbstractC3244q.b(r11)
            java.util.Map r11 = U5.a.f4965b
            java.lang.String r2 = "dependencies"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r2)
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            int r5 = r11.size()
            int r5 = kotlin.collections.F.e(r5)
            r2.<init>(r5)
            java.util.Set r11 = r11.entrySet()
            java.util.Iterator r11 = r11.iterator()
            r8 = r11
            r5 = r2
        L69:
            boolean r11 = r8.hasNext()
            if (r11 == 0) goto Lb3
            java.lang.Object r11 = r8.next()
            java.util.Map$Entry r11 = (java.util.Map.Entry) r11
            java.lang.Object r2 = r11.getKey()
            java.lang.Object r6 = r11.getKey()
            r7 = r6
            U5.b$a r7 = (U5.b.a) r7
            java.lang.Object r11 = r11.getValue()
            U5.a$a r11 = (U5.a.C0106a) r11
            X7.a r6 = r11.a()
            r0.f4968a = r5
            r0.f4969b = r8
            r0.f4970c = r7
            r0.f4971d = r6
            r0.f4972e = r5
            r0.f4973f = r2
            r0.f4976i = r3
            java.lang.Object r11 = r6.d(r4, r0)
            if (r11 != r1) goto L9f
            return r1
        L9f:
            r9 = r5
        La0:
            U5.a r11 = U5.a.f4964a     // Catch: java.lang.Throwable -> Lae
            U5.b r11 = r11.d(r7)     // Catch: java.lang.Throwable -> Lae
            r6.c(r4)
            r5.put(r2, r11)
            r5 = r9
            goto L69
        Lae:
            r11 = move-exception
            r6.c(r4)
            throw r11
        Lb3:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: U5.a.c(v7.c):java.lang.Object");
    }

    public final U5.b d(U5.b.a subscriberName) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(subscriberName, "subscriberName");
        U5.b b9 = b(subscriberName).b();
        if (b9 != null) {
            return b9;
        }
        throw new java.lang.IllegalStateException("Subscriber " + subscriberName + " has not been registered.");
    }
}
