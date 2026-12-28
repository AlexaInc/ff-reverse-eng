package g2;

import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final a f18854d = new a(null);

    /* renamed from: e, reason: collision with root package name */
    private static final c f18855e = new c();

    /* renamed from: a, reason: collision with root package name */
    private final ExecutorService f18856a;

    /* renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f18857b;

    /* renamed from: c, reason: collision with root package name */
    private final Executor f18858c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean d() {
            String property = System.getProperty("java.runtime.name");
            if (property == null) {
                return false;
            }
            Locale locale = Locale.US;
            Intrinsics.checkNotNullExpressionValue(locale, "US");
            String lowerCase = property.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            return StringsKt.P(lowerCase, "android", false, 2, (Object) null);
        }

        public final ExecutorService b() {
            return c.f18855e.f18856a;
        }

        public final Executor c() {
            return c.f18855e.f18858c;
        }

        public final ScheduledExecutorService e() {
            return c.f18855e.f18857b;
        }

        private a() {
        }
    }

    private static final class b implements Executor {

        /* renamed from: b, reason: collision with root package name */
        public static final a f18859b = new a(null);

        /* renamed from: a, reason: collision with root package name */
        private final ThreadLocal f18860a = new ThreadLocal();

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        private final int a() {
            Integer num = (Integer) this.f18860a.get();
            if (num == null) {
                num = 0;
            }
            int intValue = num.intValue() - 1;
            if (intValue == 0) {
                this.f18860a.remove();
                return intValue;
            }
            this.f18860a.set(Integer.valueOf(intValue));
            return intValue;
        }

        private final int b() {
            Integer num = (Integer) this.f18860a.get();
            if (num == null) {
                num = 0;
            }
            int intValue = num.intValue() + 1;
            this.f18860a.set(Integer.valueOf(intValue));
            return intValue;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "command");
            try {
                if (b() <= 15) {
                    runnable.run();
                } else {
                    c.f18854d.b().execute(runnable);
                }
                a();
            } catch (Throwable th) {
                a();
                throw th;
            }
        }
    }

    private c() {
        ExecutorService a5;
        if (f18854d.d()) {
            a5 = g2.b.f18848b.a();
        } else {
            a5 = Executors.newCachedThreadPool();
            Intrinsics.checkNotNullExpressionValue(a5, "newCachedThreadPool()");
        }
        this.f18856a = a5;
        ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        Intrinsics.checkNotNullExpressionValue(newSingleThreadScheduledExecutor, "newSingleThreadScheduledExecutor()");
        this.f18857b = newSingleThreadScheduledExecutor;
        this.f18858c = new b();
    }
}
