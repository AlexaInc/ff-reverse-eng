package U3;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.view.Display;
import android.view.View;
import android.view.ViewTreeObserver;
import h4.AbstractC1579v0;
import h4.C1549g;
import java.lang.ref.WeakReference;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class i implements m, View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a, reason: collision with root package name */
    private final c f2872a;

    /* renamed from: b, reason: collision with root package name */
    private final C1549g f2873b;

    /* renamed from: c, reason: collision with root package name */
    private WeakReference f2874c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f2875d = false;

    private i(c cVar, int i5) {
        this.f2872a = cVar;
        this.f2873b = new C1549g(i5, null);
    }

    public static i d(c cVar, int i5) {
        return new i(cVar, i5);
    }

    private final void h(View view) {
        Display display;
        int i5 = -1;
        if (com.google.android.gms.common.util.o.c() && (display = view.getDisplay()) != null) {
            i5 = display.getDisplayId();
        }
        IBinder windowToken = view.getWindowToken();
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int width = view.getWidth();
        int height = view.getHeight();
        C1549g c1549g = this.f2873b;
        c1549g.f19187c = i5;
        c1549g.f19185a = windowToken;
        int i6 = iArr[0];
        c1549g.f19188d = i6;
        int i7 = iArr[1];
        c1549g.f19189e = i7;
        c1549g.f19190f = i6 + width;
        c1549g.f19191g = i7 + height;
        if (this.f2875d) {
            g();
        }
    }

    @Override // U3.m
    public final void a(Activity activity) {
        View view;
        try {
            view = activity.findViewById(R.id.content);
        } catch (IllegalStateException unused) {
            view = null;
        }
        if (view == null && (view = activity.getWindow().getDecorView()) == null) {
            AbstractC1579v0.f("PopupManager", "Failed to bind to: ".concat(String.valueOf(activity)));
        } else {
            AbstractC1579v0.e("PopupManager", "Binding to: ".concat(String.valueOf(activity)));
            f(view);
        }
    }

    public final Bundle b() {
        return this.f2873b.a();
    }

    public final IBinder c() {
        return this.f2873b.f19185a;
    }

    public final C1549g e() {
        return this.f2873b;
    }

    public final void f(View view) {
        this.f2872a.v0();
        WeakReference weakReference = this.f2874c;
        if (weakReference != null) {
            View view2 = (View) weakReference.get();
            Context y5 = this.f2872a.y();
            if (view2 == null && (y5 instanceof Activity)) {
                view2 = ((Activity) y5).getWindow().getDecorView();
            }
            if (view2 != null) {
                view2.removeOnAttachStateChangeListener(this);
                ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
                if (com.google.android.gms.common.util.o.b()) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                } else {
                    viewTreeObserver.removeGlobalOnLayoutListener(this);
                }
            }
        }
        this.f2874c = null;
        Context y6 = this.f2872a.y();
        if (view == null && (y6 instanceof Activity)) {
            Activity activity = (Activity) y6;
            try {
                view = activity.findViewById(R.id.content);
            } catch (IllegalStateException unused) {
            }
            if (view == null) {
                view = activity.getWindow().getDecorView();
            }
            AbstractC1579v0.f("PopupManager", "You have not specified a View to use as content view for popups. Falling back to the Activity content view. Note that this may not work as expected in multi-screen environments");
        }
        if (view == null) {
            AbstractC1579v0.c("PopupManager", "No content view usable to display popups. Popups will not be displayed in response to this client's calls. Use setViewForPopups() to set your content view.");
            return;
        }
        h(view);
        this.f2874c = new WeakReference(view);
        view.addOnAttachStateChangeListener(this);
        view.getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    public final void g() {
        boolean z5;
        C1549g c1549g = this.f2873b;
        IBinder iBinder = c1549g.f19185a;
        if (iBinder != null) {
            this.f2872a.r0(iBinder, c1549g.a());
            z5 = false;
        } else {
            z5 = true;
        }
        this.f2875d = z5;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        View view;
        WeakReference weakReference = this.f2874c;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        h(view);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        h(view);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f2872a.v0();
        view.removeOnAttachStateChangeListener(this);
    }
}
