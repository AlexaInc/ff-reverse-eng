package V1;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final V1.h f5049a = new V1.h();

    public static final class a implements android.view.View.OnTouchListener {

        /* renamed from: a, reason: collision with root package name */
        private final W1.a f5050a;

        /* renamed from: b, reason: collision with root package name */
        private final java.lang.ref.WeakReference f5051b;

        /* renamed from: c, reason: collision with root package name */
        private final java.lang.ref.WeakReference f5052c;

        /* renamed from: d, reason: collision with root package name */
        private final android.view.View.OnTouchListener f5053d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f5054e;

        public a(W1.a mapping, android.view.View rootView, android.view.View hostView) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mapping, "mapping");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rootView, "rootView");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hostView, "hostView");
            this.f5050a = mapping;
            this.f5051b = new java.lang.ref.WeakReference(hostView);
            this.f5052c = new java.lang.ref.WeakReference(rootView);
            this.f5053d = W1.f.h(hostView);
            this.f5054e = true;
        }

        public final boolean a() {
            return this.f5054e;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(android.view.View view, android.view.MotionEvent motionEvent) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(view, "view");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
            android.view.View view2 = (android.view.View) this.f5052c.get();
            android.view.View view3 = (android.view.View) this.f5051b.get();
            if (view2 != null && view3 != null && motionEvent.getAction() == 1) {
                V1.b.d(this.f5050a, view2, view3);
            }
            android.view.View.OnTouchListener onTouchListener = this.f5053d;
            return onTouchListener != null && onTouchListener.onTouch(view, motionEvent);
        }
    }

    private h() {
    }

    public static final V1.h.a a(W1.a mapping, android.view.View rootView, android.view.View hostView) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mapping, "mapping");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rootView, "rootView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hostView, "hostView");
        return new V1.h.a(mapping, rootView, hostView);
    }
}
