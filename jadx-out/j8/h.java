package j8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class h extends j8.m {

    /* renamed from: i, reason: collision with root package name */
    public static final j8.h.b f26111i = new j8.h.b(null);

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.reflect.Method f26112d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.reflect.Method f26113e;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.reflect.Method f26114f;

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.Class f26115g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.Class f26116h;

    private static final class a implements java.lang.reflect.InvocationHandler {

        /* renamed from: a, reason: collision with root package name */
        private final java.util.List f26117a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f26118b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.String f26119c;

        public a(java.util.List protocols) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(protocols, "protocols");
            this.f26117a = protocols;
        }

        public final java.lang.String a() {
            return this.f26119c;
        }

        public final boolean b() {
            return this.f26118b;
        }

        @Override // java.lang.reflect.InvocationHandler
        public java.lang.Object invoke(java.lang.Object proxy, java.lang.reflect.Method method, java.lang.Object[] objArr) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(proxy, "proxy");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(method, "method");
            if (objArr == null) {
                objArr = new java.lang.Object[0];
            }
            java.lang.String name = method.getName();
            java.lang.Class<?> returnType = method.getReturnType();
            if (kotlin.jvm.internal.Intrinsics.a(name, "supports") && kotlin.jvm.internal.Intrinsics.a(java.lang.Boolean.TYPE, returnType)) {
                return java.lang.Boolean.TRUE;
            }
            if (kotlin.jvm.internal.Intrinsics.a(name, "unsupported") && kotlin.jvm.internal.Intrinsics.a(java.lang.Void.TYPE, returnType)) {
                this.f26118b = true;
                return null;
            }
            if (kotlin.jvm.internal.Intrinsics.a(name, "protocols") && objArr.length == 0) {
                return this.f26117a;
            }
            if ((kotlin.jvm.internal.Intrinsics.a(name, "selectProtocol") || kotlin.jvm.internal.Intrinsics.a(name, "select")) && kotlin.jvm.internal.Intrinsics.a(java.lang.String.class, returnType) && objArr.length == 1) {
                java.lang.Object obj = objArr[0];
                if (obj instanceof java.util.List) {
                    kotlin.jvm.internal.Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                    java.util.List list = (java.util.List) obj;
                    int size = list.size();
                    if (size >= 0) {
                        int i9 = 0;
                        while (true) {
                            java.lang.Object obj2 = list.get(i9);
                            kotlin.jvm.internal.Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
                            java.lang.String str = (java.lang.String) obj2;
                            if (!this.f26117a.contains(str)) {
                                if (i9 == size) {
                                    break;
                                }
                                i9++;
                            } else {
                                this.f26119c = str;
                                return str;
                            }
                        }
                    }
                    java.lang.String str2 = (java.lang.String) this.f26117a.get(0);
                    this.f26119c = str2;
                    return str2;
                }
            }
            if ((!kotlin.jvm.internal.Intrinsics.a(name, "protocolSelected") && !kotlin.jvm.internal.Intrinsics.a(name, "selected")) || objArr.length != 1) {
                return method.invoke(this, java.util.Arrays.copyOf(objArr, objArr.length));
            }
            java.lang.Object obj3 = objArr[0];
            kotlin.jvm.internal.Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
            this.f26119c = (java.lang.String) obj3;
            return null;
        }
    }

    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final j8.m a() {
            java.lang.String jvmVersion = java.lang.System.getProperty("java.specification.version", "unknown");
            try {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(jvmVersion, "jvmVersion");
                if (java.lang.Integer.parseInt(jvmVersion) >= 9) {
                    return null;
                }
            } catch (java.lang.NumberFormatException unused) {
            }
            try {
                java.lang.Class<?> cls = java.lang.Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                java.lang.Class<?> cls2 = java.lang.Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                java.lang.Class<?> clientProviderClass = java.lang.Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                java.lang.Class<?> serverProviderClass = java.lang.Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                java.lang.reflect.Method putMethod = cls.getMethod("put", javax.net.ssl.SSLSocket.class, cls2);
                java.lang.reflect.Method getMethod = cls.getMethod("get", javax.net.ssl.SSLSocket.class);
                java.lang.reflect.Method removeMethod = cls.getMethod("remove", javax.net.ssl.SSLSocket.class);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(putMethod, "putMethod");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(getMethod, "getMethod");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(removeMethod, "removeMethod");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(clientProviderClass, "clientProviderClass");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(serverProviderClass, "serverProviderClass");
                return new j8.h(putMethod, getMethod, removeMethod, clientProviderClass, serverProviderClass);
            } catch (java.lang.ClassNotFoundException | java.lang.NoSuchMethodException unused2) {
                return null;
            }
        }

        private b() {
        }
    }

    public h(java.lang.reflect.Method putMethod, java.lang.reflect.Method getMethod, java.lang.reflect.Method removeMethod, java.lang.Class clientProviderClass, java.lang.Class serverProviderClass) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(putMethod, "putMethod");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(getMethod, "getMethod");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(removeMethod, "removeMethod");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(clientProviderClass, "clientProviderClass");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(serverProviderClass, "serverProviderClass");
        this.f26112d = putMethod;
        this.f26113e = getMethod;
        this.f26114f = removeMethod;
        this.f26115g = clientProviderClass;
        this.f26116h = serverProviderClass;
    }

    @Override // j8.m
    public void b(javax.net.ssl.SSLSocket sslSocket) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        try {
            this.f26114f.invoke(null, sslSocket);
        } catch (java.lang.IllegalAccessException e9) {
            throw new java.lang.AssertionError("failed to remove ALPN", e9);
        } catch (java.lang.reflect.InvocationTargetException e10) {
            throw new java.lang.AssertionError("failed to remove ALPN", e10);
        }
    }

    @Override // j8.m
    public void e(javax.net.ssl.SSLSocket sslSocket, java.lang.String str, java.util.List protocols) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(protocols, "protocols");
        try {
            this.f26112d.invoke(null, sslSocket, java.lang.reflect.Proxy.newProxyInstance(j8.m.class.getClassLoader(), new java.lang.Class[]{this.f26115g, this.f26116h}, new j8.h.a(j8.m.f26125a.b(protocols))));
        } catch (java.lang.IllegalAccessException e9) {
            throw new java.lang.AssertionError("failed to set ALPN", e9);
        } catch (java.lang.reflect.InvocationTargetException e10) {
            throw new java.lang.AssertionError("failed to set ALPN", e10);
        }
    }

    @Override // j8.m
    public java.lang.String h(javax.net.ssl.SSLSocket sslSocket) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        try {
            java.lang.reflect.InvocationHandler invocationHandler = java.lang.reflect.Proxy.getInvocationHandler(this.f26113e.invoke(null, sslSocket));
            kotlin.jvm.internal.Intrinsics.d(invocationHandler, "null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider");
            j8.h.a aVar = (j8.h.a) invocationHandler;
            if (!aVar.b() && aVar.a() == null) {
                j8.m.l(this, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", 0, null, 6, null);
                return null;
            }
            if (aVar.b()) {
                return null;
            }
            return aVar.a();
        } catch (java.lang.IllegalAccessException e9) {
            throw new java.lang.AssertionError("failed to get ALPN selected protocol", e9);
        } catch (java.lang.reflect.InvocationTargetException e10) {
            throw new java.lang.AssertionError("failed to get ALPN selected protocol", e10);
        }
    }
}
