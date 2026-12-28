package g;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class v implements androidx.lifecycle.InterfaceC0857o {

    /* renamed from: b, reason: collision with root package name */
    public static final g.v.c f24008b = new g.v.c(null);

    /* renamed from: c, reason: collision with root package name */
    private static final s7.InterfaceC3236i f24009c = s7.AbstractC3237j.a(g.v.b.f24011b);

    /* renamed from: a, reason: collision with root package name */
    private final android.app.Activity f24010a;

    public static abstract class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract boolean a(android.view.inputmethod.InputMethodManager inputMethodManager);

        public abstract java.lang.Object b(android.view.inputmethod.InputMethodManager inputMethodManager);

        public abstract android.view.View c(android.view.inputmethod.InputMethodManager inputMethodManager);

        private a() {
        }
    }

    static final class b extends G7.n implements kotlin.jvm.functions.Function0 {

        /* renamed from: b, reason: collision with root package name */
        public static final g.v.b f24011b = new g.v.b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final g.v.a invoke() {
            try {
                java.lang.reflect.Field servedViewField = android.view.inputmethod.InputMethodManager.class.getDeclaredField("mServedView");
                servedViewField.setAccessible(true);
                java.lang.reflect.Field nextServedViewField = android.view.inputmethod.InputMethodManager.class.getDeclaredField("mNextServedView");
                nextServedViewField.setAccessible(true);
                java.lang.reflect.Field hField = android.view.inputmethod.InputMethodManager.class.getDeclaredField("mH");
                hField.setAccessible(true);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(hField, "hField");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(servedViewField, "servedViewField");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(nextServedViewField, "nextServedViewField");
                return new g.v.e(hField, servedViewField, nextServedViewField);
            } catch (java.lang.NoSuchFieldException unused) {
                return g.v.d.f24012a;
            }
        }
    }

    public static final class c {
        public /* synthetic */ c(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final g.v.a a() {
            return (g.v.a) g.v.f24009c.getValue();
        }

        private c() {
        }
    }

    public static final class d extends g.v.a {

        /* renamed from: a, reason: collision with root package name */
        public static final g.v.d f24012a = new g.v.d();

        private d() {
            super(null);
        }

        @Override // g.v.a
        public boolean a(android.view.inputmethod.InputMethodManager inputMethodManager) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inputMethodManager, "<this>");
            return false;
        }

        @Override // g.v.a
        public java.lang.Object b(android.view.inputmethod.InputMethodManager inputMethodManager) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inputMethodManager, "<this>");
            return null;
        }

        @Override // g.v.a
        public android.view.View c(android.view.inputmethod.InputMethodManager inputMethodManager) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inputMethodManager, "<this>");
            return null;
        }
    }

    public static final class e extends g.v.a {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.reflect.Field f24013a;

        /* renamed from: b, reason: collision with root package name */
        private final java.lang.reflect.Field f24014b;

        /* renamed from: c, reason: collision with root package name */
        private final java.lang.reflect.Field f24015c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(java.lang.reflect.Field hField, java.lang.reflect.Field servedViewField, java.lang.reflect.Field nextServedViewField) {
            super(null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hField, "hField");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(servedViewField, "servedViewField");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(nextServedViewField, "nextServedViewField");
            this.f24013a = hField;
            this.f24014b = servedViewField;
            this.f24015c = nextServedViewField;
        }

        @Override // g.v.a
        public boolean a(android.view.inputmethod.InputMethodManager inputMethodManager) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inputMethodManager, "<this>");
            try {
                this.f24015c.set(inputMethodManager, null);
                return true;
            } catch (java.lang.IllegalAccessException unused) {
                return false;
            }
        }

        @Override // g.v.a
        public java.lang.Object b(android.view.inputmethod.InputMethodManager inputMethodManager) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inputMethodManager, "<this>");
            try {
                return this.f24013a.get(inputMethodManager);
            } catch (java.lang.IllegalAccessException unused) {
                return null;
            }
        }

        @Override // g.v.a
        public android.view.View c(android.view.inputmethod.InputMethodManager inputMethodManager) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inputMethodManager, "<this>");
            try {
                return (android.view.View) this.f24014b.get(inputMethodManager);
            } catch (java.lang.ClassCastException | java.lang.IllegalAccessException unused) {
                return null;
            }
        }
    }

    public v(android.app.Activity activity) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
        this.f24010a = activity;
    }

    @Override // androidx.lifecycle.InterfaceC0857o
    public void d(androidx.lifecycle.r source, androidx.lifecycle.AbstractC0853k.a event) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(event, "event");
        if (event != androidx.lifecycle.AbstractC0853k.a.ON_DESTROY) {
            return;
        }
        java.lang.Object systemService = this.f24010a.getSystemService("input_method");
        kotlin.jvm.internal.Intrinsics.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        android.view.inputmethod.InputMethodManager inputMethodManager = (android.view.inputmethod.InputMethodManager) systemService;
        g.v.a a9 = f24008b.a();
        java.lang.Object b9 = a9.b(inputMethodManager);
        if (b9 == null) {
            return;
        }
        synchronized (b9) {
            android.view.View c9 = a9.c(inputMethodManager);
            if (c9 == null) {
                return;
            }
            if (c9.isAttachedToWindow()) {
                return;
            }
            boolean a10 = a9.a(inputMethodManager);
            if (a10) {
                inputMethodManager.isActive();
            }
        }
    }
}
