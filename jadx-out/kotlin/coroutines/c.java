package kotlin.coroutines;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class c implements kotlin.coroutines.CoroutineContext, java.io.Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final kotlin.coroutines.CoroutineContext f27361a;

    /* renamed from: b, reason: collision with root package name */
    private final kotlin.coroutines.CoroutineContext.Element f27362b;

    private static final class a implements java.io.Serializable {

        /* renamed from: b, reason: collision with root package name */
        @org.jetbrains.annotations.NotNull
        public static final kotlin.coroutines.c.a.C0343a f27363b = new kotlin.coroutines.c.a.C0343a(null);
        private static final long serialVersionUID = 0;

        /* renamed from: a, reason: collision with root package name */
        private final kotlin.coroutines.CoroutineContext[] f27364a;

        /* renamed from: kotlin.coroutines.c$a$a, reason: collision with other inner class name */
        public static final class C0343a {
            public /* synthetic */ C0343a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private C0343a() {
            }
        }

        public a(kotlin.coroutines.CoroutineContext[] elements) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(elements, "elements");
            this.f27364a = elements;
        }

        private final java.lang.Object readResolve() {
            kotlin.coroutines.CoroutineContext[] coroutineContextArr = this.f27364a;
            kotlin.coroutines.CoroutineContext coroutineContext = kotlin.coroutines.e.f27367a;
            for (kotlin.coroutines.CoroutineContext coroutineContext2 : coroutineContextArr) {
                coroutineContext = coroutineContext.h(coroutineContext2);
            }
            return coroutineContext;
        }
    }

    public c(kotlin.coroutines.CoroutineContext left, kotlin.coroutines.CoroutineContext.Element element) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(left, "left");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(element, "element");
        this.f27361a = left;
        this.f27362b = element;
    }

    private final boolean l(kotlin.coroutines.CoroutineContext.Element element) {
        return kotlin.jvm.internal.Intrinsics.a(b(element.getKey()), element);
    }

    private final boolean m(kotlin.coroutines.c cVar) {
        while (l(cVar.f27362b)) {
            kotlin.coroutines.CoroutineContext coroutineContext = cVar.f27361a;
            if (!(coroutineContext instanceof kotlin.coroutines.c)) {
                kotlin.jvm.internal.Intrinsics.d(coroutineContext, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                return l((kotlin.coroutines.CoroutineContext.Element) coroutineContext);
            }
            cVar = (kotlin.coroutines.c) coroutineContext;
        }
        return false;
    }

    private final int o() {
        int i9 = 2;
        kotlin.coroutines.c cVar = this;
        while (true) {
            kotlin.coroutines.CoroutineContext coroutineContext = cVar.f27361a;
            cVar = coroutineContext instanceof kotlin.coroutines.c ? (kotlin.coroutines.c) coroutineContext : null;
            if (cVar == null) {
                return i9;
            }
            i9++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.String p(java.lang.String acc, kotlin.coroutines.CoroutineContext.Element element) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(acc, "acc");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(element, "element");
        if (acc.length() == 0) {
            return element.toString();
        }
        return acc + ", " + element;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit q(kotlin.coroutines.CoroutineContext[] coroutineContextArr, G7.A a9, kotlin.Unit unit, kotlin.coroutines.CoroutineContext.Element element) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(unit, "<unused var>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(element, "element");
        int i9 = a9.f1228a;
        a9.f1228a = i9 + 1;
        coroutineContextArr[i9] = element;
        return kotlin.Unit.f27331a;
    }

    private final java.lang.Object writeReplace() {
        int o9 = o();
        final kotlin.coroutines.CoroutineContext[] coroutineContextArr = new kotlin.coroutines.CoroutineContext[o9];
        final G7.A a9 = new G7.A();
        G(kotlin.Unit.f27331a, new kotlin.jvm.functions.Function2() { // from class: v7.a
            @Override // kotlin.jvm.functions.Function2
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                kotlin.Unit q9;
                q9 = kotlin.coroutines.c.q(coroutineContextArr, a9, (kotlin.Unit) obj, (kotlin.coroutines.CoroutineContext.Element) obj2);
                return q9;
            }
        });
        if (a9.f1228a == o9) {
            return new kotlin.coroutines.c.a(coroutineContextArr);
        }
        throw new java.lang.IllegalStateException("Check failed.");
    }

    @Override // kotlin.coroutines.CoroutineContext
    public java.lang.Object G(java.lang.Object obj, kotlin.jvm.functions.Function2 operation) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(operation, "operation");
        return operation.invoke(this.f27361a.G(obj, operation), this.f27362b);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public kotlin.coroutines.CoroutineContext.Element b(kotlin.coroutines.CoroutineContext.b key) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        kotlin.coroutines.c cVar = this;
        while (true) {
            kotlin.coroutines.CoroutineContext.Element b9 = cVar.f27362b.b(key);
            if (b9 != null) {
                return b9;
            }
            kotlin.coroutines.CoroutineContext coroutineContext = cVar.f27361a;
            if (!(coroutineContext instanceof kotlin.coroutines.c)) {
                return coroutineContext.b(key);
            }
            cVar = (kotlin.coroutines.c) coroutineContext;
        }
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kotlin.coroutines.c)) {
            return false;
        }
        kotlin.coroutines.c cVar = (kotlin.coroutines.c) obj;
        return cVar.o() == o() && cVar.m(this);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public kotlin.coroutines.CoroutineContext h(kotlin.coroutines.CoroutineContext coroutineContext) {
        return kotlin.coroutines.CoroutineContext.a.b(this, coroutineContext);
    }

    public int hashCode() {
        return this.f27361a.hashCode() + this.f27362b.hashCode();
    }

    @Override // kotlin.coroutines.CoroutineContext
    public kotlin.coroutines.CoroutineContext r(kotlin.coroutines.CoroutineContext.b key) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        if (this.f27362b.b(key) != null) {
            return this.f27361a;
        }
        kotlin.coroutines.CoroutineContext r9 = this.f27361a.r(key);
        return r9 == this.f27361a ? this : r9 == kotlin.coroutines.e.f27367a ? this.f27362b : new kotlin.coroutines.c(r9, this.f27362b);
    }

    public java.lang.String toString() {
        return '[' + ((java.lang.String) G("", new kotlin.jvm.functions.Function2() { // from class: v7.b
            @Override // kotlin.jvm.functions.Function2
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                java.lang.String p9;
                p9 = kotlin.coroutines.c.p((java.lang.String) obj, (kotlin.coroutines.CoroutineContext.Element) obj2);
                return p9;
            }
        })) + ']';
    }
}
