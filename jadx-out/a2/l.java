package a2;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public static final a2.l f6569a = new a2.l();

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.String f6570b = a2.l.class.getSimpleName();

    /* renamed from: c, reason: collision with root package name */
    private static final java.lang.String[] f6571c = {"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"};

    public static final class a implements java.lang.reflect.InvocationHandler {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.lang.Object f6572a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ G7.C f6573b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ java.util.concurrent.locks.ReentrantLock f6574c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ java.util.concurrent.locks.Condition f6575d;

        a(java.lang.Object obj, G7.C c9, java.util.concurrent.locks.ReentrantLock reentrantLock, java.util.concurrent.locks.Condition condition) {
            this.f6572a = obj;
            this.f6573b = c9;
            this.f6574c = reentrantLock;
            this.f6575d = condition;
        }

        @Override // java.lang.reflect.InvocationHandler
        public java.lang.Object invoke(java.lang.Object obj, java.lang.reflect.Method method, java.lang.Object[] objects) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(method, "method");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(objects, "objects");
            try {
                if (kotlin.jvm.internal.Intrinsics.a(method.getName(), "onChecksumsReady") && objects.length == 1) {
                    java.lang.Object obj2 = objects[0];
                    if (obj2 instanceof java.util.List) {
                        kotlin.jvm.internal.Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<*>");
                        for (java.lang.Object obj3 : (java.util.List) obj2) {
                            if (obj3 != null) {
                                java.lang.reflect.Method method2 = obj3.getClass().getMethod("getSplitName", null);
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(method2, "getMethod(...)");
                                java.lang.reflect.Method method3 = obj3.getClass().getMethod("getType", null);
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(method3, "getMethod(...)");
                                if (method2.invoke(obj3, null) == null && kotlin.jvm.internal.Intrinsics.a(method3.invoke(obj3, null), this.f6572a)) {
                                    java.lang.reflect.Method method4 = obj3.getClass().getMethod("getValue", null);
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(method4, "getMethod(...)");
                                    java.lang.Object invoke = method4.invoke(obj3, null);
                                    kotlin.jvm.internal.Intrinsics.d(invoke, "null cannot be cast to non-null type kotlin.ByteArray");
                                    this.f6573b.f1230a = new java.math.BigInteger(1, (byte[]) invoke).toString(16);
                                    this.f6574c.lock();
                                    try {
                                        this.f6575d.signalAll();
                                        return null;
                                    } finally {
                                        this.f6574c.unlock();
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (java.lang.Throwable th) {
                android.util.Log.d(a2.l.f6570b, "Can't fetch checksum.", th);
            }
            return null;
        }
    }

    private l() {
    }

    public static final java.lang.String b(java.lang.String str) {
        return f6569a.d(new java.io.File(str));
    }

    public static final java.lang.String c(android.content.Context context, java.lang.Long l9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.security.cert.CertificateFactory certificateFactory = java.security.cert.CertificateFactory.getInstance("X.509");
        java.lang.String[] strArr = f6571c;
        java.util.ArrayList arrayList = new java.util.ArrayList(strArr.length);
        for (java.lang.String str : strArr) {
            arrayList.add(certificateFactory.generateCertificate(new java.io.ByteArrayInputStream(android.util.Base64.decode(str, 0))));
        }
        java.util.List o02 = kotlin.collections.CollectionsKt.o0(arrayList);
        G7.C c9 = new G7.C();
        java.util.concurrent.locks.ReentrantLock reentrantLock = new java.util.concurrent.locks.ReentrantLock();
        java.util.concurrent.locks.Condition newCondition = reentrantLock.newCondition();
        reentrantLock.lock();
        try {
            java.lang.reflect.Field field = java.lang.Class.forName("android.content.pm.Checksum").getField("TYPE_WHOLE_MD5");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(field, "getField(...)");
            java.lang.Object obj = field.get(null);
            java.lang.Class<?> cls = java.lang.Class.forName("android.content.pm.PackageManager$OnChecksumsReadyListener");
            java.lang.Object newProxyInstance = java.lang.reflect.Proxy.newProxyInstance(a2.l.class.getClassLoader(), new java.lang.Class[]{cls}, new a2.l.a(obj, c9, reentrantLock, newCondition));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(newProxyInstance, "newProxyInstance(...)");
            java.lang.reflect.Method method = android.content.pm.PackageManager.class.getMethod("requestChecksums", java.lang.String.class, java.lang.Boolean.TYPE, java.lang.Integer.TYPE, java.util.List.class, cls);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(method, "getMethod(...)");
            method.invoke(context.getPackageManager(), context.getPackageName(), java.lang.Boolean.FALSE, obj, kotlin.collections.CollectionsKt.o0(o02), newProxyInstance);
            if (l9 == null) {
                newCondition.await();
            } else {
                newCondition.awaitNanos(l9.longValue());
            }
            java.lang.String str2 = (java.lang.String) c9.f1230a;
            reentrantLock.unlock();
            return str2;
        } catch (java.lang.Throwable unused) {
            reentrantLock.unlock();
            return null;
        }
    }

    private final java.lang.String d(java.io.File file) {
        int read;
        java.io.BufferedInputStream bufferedInputStream = new java.io.BufferedInputStream(new java.io.FileInputStream(file), 1024);
        try {
            java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance("MD5");
            byte[] bArr = new byte[1024];
            do {
                read = bufferedInputStream.read(bArr);
                if (read > 0) {
                    messageDigest.update(bArr, 0, read);
                }
            } while (read != -1);
            java.lang.String bigInteger = new java.math.BigInteger(1, messageDigest.digest()).toString(16);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bigInteger, "toString(...)");
            C7.b.a(bufferedInputStream, null);
            return bigInteger;
        } finally {
        }
    }
}
