package V1;

import android.view.MotionEvent;
import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final h f2968a = new h();

    public static final class a implements View.OnTouchListener {

        /* renamed from: a, reason: collision with root package name */
        private final W1.a f2969a;

        /* renamed from: b, reason: collision with root package name */
        private final WeakReference f2970b;

        /* renamed from: c, reason: collision with root package name */
        private final WeakReference f2971c;

        /* renamed from: d, reason: collision with root package name */
        private final View.OnTouchListener f2972d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f2973e;

        public a(W1.a aVar, View view, View view2) {
            Intrinsics.checkNotNullParameter(aVar, "mapping");
            Intrinsics.checkNotNullParameter(view, "rootView");
            Intrinsics.checkNotNullParameter(view2, "hostView");
            this.f2969a = aVar;
            this.f2970b = new WeakReference(view2);
            this.f2971c = new WeakReference(view);
            this.f2972d = W1.f.h(view2);
            this.f2973e = true;
        }

        public final boolean a() {
            return this.f2973e;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
            View view2 = (View) this.f2971c.get();
            View view3 = (View) this.f2970b.get();
            if (view2 != null && view3 != null && motionEvent.getAction() == 1) {
                b.d(this.f2969a, view2, view3);
            }
            View.OnTouchListener onTouchListener = this.f2972d;
            return onTouchListener != null && onTouchListener.onTouch(view, motionEvent);
        }
    }

    private h() {
    }

    public static final a a(W1.a aVar, View view, View view2) {
        Intrinsics.checkNotNullParameter(aVar, "mapping");
        Intrinsics.checkNotNullParameter(view, "rootView");
        Intrinsics.checkNotNullParameter(view2, "hostView");
        return new a(aVar, view, view2);
    }
}
