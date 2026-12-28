package androidx.appcompat.widget;

import W.C0363f0;
import W.InterfaceC0365g0;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import n.AbstractC2186a;

/* renamed from: androidx.appcompat.widget.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class AbstractC0445a extends ViewGroup {

    /* renamed from: a, reason: collision with root package name */
    protected final C0081a f5186a;

    /* renamed from: b, reason: collision with root package name */
    protected final Context f5187b;

    /* renamed from: c, reason: collision with root package name */
    protected ActionMenuView f5188c;

    /* renamed from: d, reason: collision with root package name */
    protected ActionMenuPresenter f5189d;

    /* renamed from: e, reason: collision with root package name */
    protected int f5190e;

    /* renamed from: f, reason: collision with root package name */
    protected C0363f0 f5191f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f5192g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f5193h;

    /* renamed from: androidx.appcompat.widget.a$a, reason: collision with other inner class name */
    protected class C0081a implements InterfaceC0365g0 {

        /* renamed from: a, reason: collision with root package name */
        private boolean f5194a = false;

        /* renamed from: b, reason: collision with root package name */
        int f5195b;

        protected C0081a() {
        }

        @Override // W.InterfaceC0365g0
        public void a(View view) {
            this.f5194a = true;
        }

        @Override // W.InterfaceC0365g0
        public void b(View view) {
            if (this.f5194a) {
                return;
            }
            AbstractC0445a abstractC0445a = AbstractC0445a.this;
            abstractC0445a.f5191f = null;
            AbstractC0445a.super.setVisibility(this.f5195b);
        }

        @Override // W.InterfaceC0365g0
        public void c(View view) {
            AbstractC0445a.super.setVisibility(0);
            this.f5194a = false;
        }

        public C0081a d(C0363f0 c0363f0, int i5) {
            AbstractC0445a.this.f5191f = c0363f0;
            this.f5195b = i5;
            return this;
        }
    }

    AbstractC0445a(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        this.f5186a = new C0081a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(AbstractC2186a.f21918a, typedValue, true) || typedValue.resourceId == 0) {
            this.f5187b = context;
        } else {
            this.f5187b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    protected static int d(int i5, int i6, boolean z5) {
        return z5 ? i5 - i6 : i5 + i6;
    }

    protected int c(View view, int i5, int i6, int i7) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE), i6);
        return Math.max(0, (i5 - view.getMeasuredWidth()) - i7);
    }

    protected int e(View view, int i5, int i6, int i7, boolean z5) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i8 = i6 + ((i7 - measuredHeight) / 2);
        if (z5) {
            view.layout(i5 - measuredWidth, i8, i5, measuredHeight + i8);
        } else {
            view.layout(i5, i8, i5 + measuredWidth, measuredHeight + i8);
        }
        return z5 ? -measuredWidth : measuredWidth;
    }

    public C0363f0 f(int i5, long j5) {
        C0363f0 c0363f0 = this.f5191f;
        if (c0363f0 != null) {
            c0363f0.c();
        }
        if (i5 != 0) {
            C0363f0 b5 = W.X.e(this).b(0.0f);
            b5.e(j5);
            b5.g(this.f5186a.d(b5, i5));
            return b5;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        C0363f0 b6 = W.X.e(this).b(1.0f);
        b6.e(j5);
        b6.g(this.f5186a.d(b6, i5));
        return b6;
    }

    public int getAnimatedVisibility() {
        return this.f5191f != null ? this.f5186a.f5195b : getVisibility();
    }

    public int getContentHeight() {
        return this.f5190e;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, n.j.f22215a, AbstractC2186a.f21920c, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(n.j.f22260j, 0));
        obtainStyledAttributes.recycle();
        ActionMenuPresenter actionMenuPresenter = this.f5189d;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.F(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f5193h = false;
        }
        if (!this.f5193h) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f5193h = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f5193h = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f5192g = false;
        }
        if (!this.f5192g) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f5192g = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f5192g = false;
        }
        return true;
    }

    public abstract void setContentHeight(int i5);

    @Override // android.view.View
    public void setVisibility(int i5) {
        if (i5 != getVisibility()) {
            C0363f0 c0363f0 = this.f5191f;
            if (c0363f0 != null) {
                c0363f0.c();
            }
            super.setVisibility(i5);
        }
    }
}
