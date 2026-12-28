package g2;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final g2.c.a f24054d = new g2.c.a(null);

    /* renamed from: e, reason: collision with root package name */
    private static final g2.c f24055e = new g2.c();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.concurrent.ExecutorService f24056a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.concurrent.ScheduledExecutorService f24057b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.concurrent.Executor f24058c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean d() {
            java.lang.String property = java.lang.System.getProperty("java.runtime.name");
            if (property == null) {
                return false;
            }
            java.util.Locale US = java.util.Locale.US;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(US, "US");
            java.lang.String lowerCase = property.toLowerCase(US);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            return kotlin.text.StringsKt.P(lowerCase, "android", false, 2, null);
        }

        public final java.util.concurrent.ExecutorService b() {
            return g2.c.f24055e.f24056a;
        }

        public final java.util.concurrent.Executor c() {
            return g2.c.f24055e.f24058c;
        }

        public final java.util.concurrent.ScheduledExecutorService e() {
            return g2.c.f24055e.f24057b;
        }

        private a() {
        }
    }

    private static final class b implements java.util.concurrent.Executor {

        /* renamed from: b, reason: collision with root package name */
        public static final g2.c.b.a f24059b = new g2.c.b.a(null);

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.ThreadLocal f24060a = new java.lang.ThreadLocal();

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        private final int a() {
            java.lang.Integer num = (java.lang.Integer) this.f24060a.get();
            if (num == null) {
                num = 0;
            }
            int intValue = num.intValue() - 1;
            if (intValue == 0) {
                this.f24060a.remove();
                return intValue;
            }
            this.f24060a.set(java.lang.Integer.valueOf(intValue));
            return intValue;
        }

        private final int b() {
            java.lang.Integer num = (java.lang.Integer) this.f24060a.get();
            if (num == null) {
                num = 0;
            }
            int intValue = num.intValue() + 1;
            this.f24060a.set(java.lang.Integer.valueOf(intValue));
            return intValue;
        }

        @Override // java.util.concurrent.Executor
        public void execute(java.lang.Runnable command) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(command, "command");
            try {
                if (b() <= 15) {
                    command.run();
                } else {
                    g2.c.f24054d.b().execute(command);
                }
                a();
            } catch (java.lang.Throwable th) {
                a();
                throw th;
            }
        }
    }

    private c() {
        java.util.concurrent.ExecutorService a9;
        if (f24054d.d()) {
            a9 = g2.b.f24048b.a();
        } else {
            a9 = java.util.concurrent.Executors.newCachedThreadPool();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(a9, "newCachedThreadPool()");
        }
        this.f24056a = a9;
        java.util.concurrent.ScheduledExecutorService newSingleThreadScheduledExecutor = java.util.concurrent.Executors.newSingleThreadScheduledExecutor();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(newSingleThreadScheduledExecutor, "newSingleThreadScheduledExecutor()");
        this.f24057b = newSingleThreadScheduledExecutor;
        this.f24058c = new g2.c.b();
    }
}
