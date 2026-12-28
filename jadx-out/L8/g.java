package L8;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class g extends L8.InterfaceC0501c.a {

    /* renamed from: a, reason: collision with root package name */
    static final L8.InterfaceC0501c.a f2131a = new L8.g();

    private static final class a implements L8.InterfaceC0501c {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.reflect.Type f2132a;

        /* renamed from: L8.g$a$a, reason: collision with other inner class name */
        private class C0046a implements L8.d {

            /* renamed from: a, reason: collision with root package name */
            private final java.util.concurrent.CompletableFuture f2133a;

            public C0046a(java.util.concurrent.CompletableFuture completableFuture) {
                this.f2133a = completableFuture;
            }

            @Override // L8.d
            public void a(L8.InterfaceC0500b interfaceC0500b, L8.x xVar) {
                if (xVar.f()) {
                    this.f2133a.complete(xVar.a());
                } else {
                    this.f2133a.completeExceptionally(new L8.l(xVar));
                }
            }

            @Override // L8.d
            public void b(L8.InterfaceC0500b interfaceC0500b, java.lang.Throwable th) {
                this.f2133a.completeExceptionally(th);
            }
        }

        a(java.lang.reflect.Type type) {
            this.f2132a = type;
        }

        @Override // L8.InterfaceC0501c
        public java.lang.reflect.Type a() {
            return this.f2132a;
        }

        @Override // L8.InterfaceC0501c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public java.util.concurrent.CompletableFuture b(L8.InterfaceC0500b interfaceC0500b) {
            L8.g.b bVar = new L8.g.b(interfaceC0500b);
            interfaceC0500b.E(new L8.g.a.C0046a(bVar));
            return bVar;
        }
    }

    private static final class b extends java.util.concurrent.CompletableFuture {

        /* renamed from: a, reason: collision with root package name */
        private final L8.InterfaceC0500b f2135a;

        b(L8.InterfaceC0500b interfaceC0500b) {
            this.f2135a = interfaceC0500b;
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public boolean cancel(boolean z9) {
            if (z9) {
                this.f2135a.cancel();
            }
            return super.cancel(z9);
        }
    }

    private static final class c implements L8.InterfaceC0501c {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.reflect.Type f2136a;

        private class a implements L8.d {

            /* renamed from: a, reason: collision with root package name */
            private final java.util.concurrent.CompletableFuture f2137a;

            public a(java.util.concurrent.CompletableFuture completableFuture) {
                this.f2137a = completableFuture;
            }

            @Override // L8.d
            public void a(L8.InterfaceC0500b interfaceC0500b, L8.x xVar) {
                this.f2137a.complete(xVar);
            }

            @Override // L8.d
            public void b(L8.InterfaceC0500b interfaceC0500b, java.lang.Throwable th) {
                this.f2137a.completeExceptionally(th);
            }
        }

        c(java.lang.reflect.Type type) {
            this.f2136a = type;
        }

        @Override // L8.InterfaceC0501c
        public java.lang.reflect.Type a() {
            return this.f2136a;
        }

        @Override // L8.InterfaceC0501c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public java.util.concurrent.CompletableFuture b(L8.InterfaceC0500b interfaceC0500b) {
            L8.g.b bVar = new L8.g.b(interfaceC0500b);
            interfaceC0500b.E(new L8.g.c.a(bVar));
            return bVar;
        }
    }

    g() {
    }

    @Override // L8.InterfaceC0501c.a
    public L8.InterfaceC0501c a(java.lang.reflect.Type type, java.lang.annotation.Annotation[] annotationArr, L8.y yVar) {
        if (L8.InterfaceC0501c.a.c(type) != L8.e.a()) {
            return null;
        }
        if (!(type instanceof java.lang.reflect.ParameterizedType)) {
            throw new java.lang.IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
        }
        java.lang.reflect.Type b9 = L8.InterfaceC0501c.a.b(0, (java.lang.reflect.ParameterizedType) type);
        if (L8.InterfaceC0501c.a.c(b9) != L8.x.class) {
            return new L8.g.a(b9);
        }
        if (b9 instanceof java.lang.reflect.ParameterizedType) {
            return new L8.g.c(L8.InterfaceC0501c.a.b(0, (java.lang.reflect.ParameterizedType) b9));
        }
        throw new java.lang.IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
    }
}
