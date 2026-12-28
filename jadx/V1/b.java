package V1;

import S1.p;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f2929a = new b();

    public static final class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        private W1.a f2930a;

        /* renamed from: b, reason: collision with root package name */
        private WeakReference f2931b;

        /* renamed from: c, reason: collision with root package name */
        private WeakReference f2932c;

        /* renamed from: d, reason: collision with root package name */
        private View.OnClickListener f2933d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f2934e;

        public a(W1.a aVar, View view, View view2) {
            Intrinsics.checkNotNullParameter(aVar, "mapping");
            Intrinsics.checkNotNullParameter(view, "rootView");
            Intrinsics.checkNotNullParameter(view2, "hostView");
            this.f2930a = aVar;
            this.f2931b = new WeakReference(view2);
            this.f2932c = new WeakReference(view);
            this.f2933d = W1.f.g(view2);
            this.f2934e = true;
        }

        public final boolean a() {
            return this.f2934e;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            View.OnClickListener onClickListener = this.f2933d;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            View view2 = (View) this.f2932c.get();
            View view3 = (View) this.f2931b.get();
            if (view2 == null || view3 == null) {
                return;
            }
            W1.a aVar = this.f2930a;
            Intrinsics.d(aVar, "null cannot be cast to non-null type com.facebook.appevents.codeless.internal.EventBinding");
            b.d(aVar, view2, view3);
        }
    }

    /* renamed from: V1.b$b, reason: collision with other inner class name */
    public static final class C0063b implements AdapterView.OnItemClickListener {

        /* renamed from: a, reason: collision with root package name */
        private W1.a f2935a;

        /* renamed from: b, reason: collision with root package name */
        private WeakReference f2936b;

        /* renamed from: c, reason: collision with root package name */
        private WeakReference f2937c;

        /* renamed from: d, reason: collision with root package name */
        private AdapterView.OnItemClickListener f2938d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f2939e;

        public C0063b(W1.a aVar, View view, AdapterView adapterView) {
            Intrinsics.checkNotNullParameter(aVar, "mapping");
            Intrinsics.checkNotNullParameter(view, "rootView");
            Intrinsics.checkNotNullParameter(adapterView, "hostView");
            this.f2935a = aVar;
            this.f2936b = new WeakReference(adapterView);
            this.f2937c = new WeakReference(view);
            this.f2938d = adapterView.getOnItemClickListener();
            this.f2939e = true;
        }

        public final boolean a() {
            return this.f2939e;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i5, long j5) {
            Intrinsics.checkNotNullParameter(view, "view");
            AdapterView.OnItemClickListener onItemClickListener = this.f2938d;
            if (onItemClickListener != null) {
                onItemClickListener.onItemClick(adapterView, view, i5, j5);
            }
            View view2 = (View) this.f2937c.get();
            AdapterView adapterView2 = (AdapterView) this.f2936b.get();
            if (view2 == null || adapterView2 == null) {
                return;
            }
            b.d(this.f2935a, view2, adapterView2);
        }
    }

    private b() {
    }

    public static final a b(W1.a aVar, View view, View view2) {
        Intrinsics.checkNotNullParameter(aVar, "mapping");
        Intrinsics.checkNotNullParameter(view, "rootView");
        Intrinsics.checkNotNullParameter(view2, "hostView");
        return new a(aVar, view, view2);
    }

    public static final C0063b c(W1.a aVar, View view, AdapterView adapterView) {
        Intrinsics.checkNotNullParameter(aVar, "mapping");
        Intrinsics.checkNotNullParameter(view, "rootView");
        Intrinsics.checkNotNullParameter(adapterView, "hostView");
        return new C0063b(aVar, view, adapterView);
    }

    public static final void d(W1.a aVar, View view, View view2) {
        Intrinsics.checkNotNullParameter(aVar, "mapping");
        Intrinsics.checkNotNullParameter(view, "rootView");
        Intrinsics.checkNotNullParameter(view2, "hostView");
        final String b5 = aVar.b();
        final Bundle b6 = g.f2952f.b(aVar, view, view2);
        f2929a.f(b6);
        com.facebook.e.t().execute(new Runnable() { // from class: V1.a
            @Override // java.lang.Runnable
            public final void run() {
                b.e(b5, b6);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "$eventName");
        Intrinsics.checkNotNullParameter(bundle, "$parameters");
        p.f2439b.h(com.facebook.e.l()).d(str, bundle);
    }

    public final void f(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "parameters");
        String string = bundle.getString("_valueToSum");
        if (string != null) {
            bundle.putDouble("_valueToSum", a2.g.g(string));
        }
        bundle.putString("_is_fb_codeless", "1");
    }
}
