package com.google.android.material.snackbar;

import M4.g;
import M4.k;
import W.X;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.internal.v;
import w4.AbstractC2443a;
import w4.AbstractC2445c;
import w4.j;
import x4.AbstractC2500a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class BaseTransientBottomBar {

    /* renamed from: a, reason: collision with root package name */
    private static final TimeInterpolator f17736a = AbstractC2500a.f24010b;

    /* renamed from: b, reason: collision with root package name */
    private static final TimeInterpolator f17737b = AbstractC2500a.f24009a;

    /* renamed from: c, reason: collision with root package name */
    private static final TimeInterpolator f17738c = AbstractC2500a.f24012d;

    /* renamed from: e, reason: collision with root package name */
    private static final boolean f17740e = false;

    /* renamed from: f, reason: collision with root package name */
    private static final int[] f17741f = {AbstractC2443a.f23290M};

    /* renamed from: g, reason: collision with root package name */
    private static final String f17742g = BaseTransientBottomBar.class.getSimpleName();

    /* renamed from: d, reason: collision with root package name */
    static final Handler f17739d = new Handler(Looper.getMainLooper(), new a());

    public static class Behavior extends SwipeDismissBehavior<View> {

        /* renamed from: k, reason: collision with root package name */
        private final b f17743k = new b(this);

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        public boolean F(View view) {
            return this.f17743k.a(view);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            this.f17743k.b(coordinatorLayout, view, motionEvent);
            return super.k(coordinatorLayout, view, motionEvent);
        }
    }

    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i5 = message.what;
            if (i5 == 0) {
                android.support.v4.media.session.b.a(message.obj);
                throw null;
            }
            if (i5 != 1) {
                return false;
            }
            android.support.v4.media.session.b.a(message.obj);
            throw null;
        }
    }

    public static class b {
        public b(SwipeDismissBehavior swipeDismissBehavior) {
            swipeDismissBehavior.L(0.1f);
            swipeDismissBehavior.K(0.6f);
            swipeDismissBehavior.M(0);
        }

        public boolean a(View view) {
            return view instanceof c;
        }

        public void b(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (coordinatorLayout.B(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                    com.google.android.material.snackbar.a.b().e(null);
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                com.google.android.material.snackbar.a.b().f(null);
            }
        }
    }

    protected static class c extends FrameLayout {

        /* renamed from: k, reason: collision with root package name */
        private static final View.OnTouchListener f17744k = new a();

        /* renamed from: a, reason: collision with root package name */
        k f17745a;

        /* renamed from: b, reason: collision with root package name */
        private int f17746b;

        /* renamed from: c, reason: collision with root package name */
        private final float f17747c;

        /* renamed from: d, reason: collision with root package name */
        private final float f17748d;

        /* renamed from: e, reason: collision with root package name */
        private final int f17749e;

        /* renamed from: f, reason: collision with root package name */
        private final int f17750f;

        /* renamed from: g, reason: collision with root package name */
        private ColorStateList f17751g;

        /* renamed from: h, reason: collision with root package name */
        private PorterDuff.Mode f17752h;

        /* renamed from: i, reason: collision with root package name */
        private Rect f17753i;

        /* renamed from: j, reason: collision with root package name */
        private boolean f17754j;

        class a implements View.OnTouchListener {
            a() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        protected c(Context context, AttributeSet attributeSet) {
            super(P4.a.c(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, j.f23622P4);
            if (obtainStyledAttributes.hasValue(j.f23664W4)) {
                X.w0(this, obtainStyledAttributes.getDimensionPixelSize(j.f23664W4, 0));
            }
            this.f17746b = obtainStyledAttributes.getInt(j.f23640S4, 0);
            if (obtainStyledAttributes.hasValue(j.f23676Y4) || obtainStyledAttributes.hasValue(j.Z4)) {
                this.f17745a = k.e(context2, attributeSet, 0, 0).m();
            }
            this.f17747c = obtainStyledAttributes.getFloat(j.f23646T4, 1.0f);
            setBackgroundTintList(J4.c.a(context2, obtainStyledAttributes, j.f23652U4));
            setBackgroundTintMode(v.i(obtainStyledAttributes.getInt(j.f23658V4, -1), PorterDuff.Mode.SRC_IN));
            this.f17748d = obtainStyledAttributes.getFloat(j.f23634R4, 1.0f);
            this.f17749e = obtainStyledAttributes.getDimensionPixelSize(j.f23628Q4, -1);
            this.f17750f = obtainStyledAttributes.getDimensionPixelSize(j.f23670X4, -1);
            obtainStyledAttributes.recycle();
            setOnTouchListener(f17744k);
            setFocusable(true);
            if (getBackground() == null) {
                X.s0(this, a());
            }
        }

        private Drawable a() {
            int l5 = C4.a.l(this, AbstractC2443a.f23315l, AbstractC2443a.f23312i, getBackgroundOverlayColorAlpha());
            k kVar = this.f17745a;
            Drawable d5 = kVar != null ? BaseTransientBottomBar.d(l5, kVar) : BaseTransientBottomBar.c(l5, getResources());
            if (this.f17751g == null) {
                return N.a.r(d5);
            }
            Drawable r5 = N.a.r(d5);
            N.a.o(r5, this.f17751g);
            return r5;
        }

        private void b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.f17753i = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }

        private void setBaseTransientBottomBar(BaseTransientBottomBar baseTransientBottomBar) {
        }

        float getActionTextColorAlpha() {
            return this.f17748d;
        }

        int getAnimationMode() {
            return this.f17746b;
        }

        float getBackgroundOverlayColorAlpha() {
            return this.f17747c;
        }

        int getMaxInlineActionWidth() {
            return this.f17750f;
        }

        int getMaxWidth() {
            return this.f17749e;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            X.l0(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
            super.onLayout(z5, i5, i6, i7, i8);
        }

        @Override // android.widget.FrameLayout, android.view.View
        protected void onMeasure(int i5, int i6) {
            super.onMeasure(i5, i6);
            if (this.f17749e > 0) {
                int measuredWidth = getMeasuredWidth();
                int i7 = this.f17749e;
                if (measuredWidth > i7) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i7, 1073741824), i6);
                }
            }
        }

        void setAnimationMode(int i5) {
            this.f17746b = i5;
        }

        @Override // android.view.View
        public void setBackground(Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(Drawable drawable) {
            if (drawable != null && this.f17751g != null) {
                drawable = N.a.r(drawable.mutate());
                N.a.o(drawable, this.f17751g);
                N.a.p(drawable, this.f17752h);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(ColorStateList colorStateList) {
            this.f17751g = colorStateList;
            if (getBackground() != null) {
                Drawable r5 = N.a.r(getBackground().mutate());
                N.a.o(r5, colorStateList);
                N.a.p(r5, this.f17752h);
                if (r5 != getBackground()) {
                    super.setBackgroundDrawable(r5);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(PorterDuff.Mode mode) {
            this.f17752h = mode;
            if (getBackground() != null) {
                Drawable r5 = N.a.r(getBackground().mutate());
                N.a.p(r5, mode);
                if (r5 != getBackground()) {
                    super.setBackgroundDrawable(r5);
                }
            }
        }

        @Override // android.view.View
        public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
            if (this.f17754j || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            b((ViewGroup.MarginLayoutParams) layoutParams);
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : f17744k);
            super.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static GradientDrawable c(int i5, Resources resources) {
        float dimension = resources.getDimension(AbstractC2445c.f23360Y);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setColor(i5);
        return gradientDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static g d(int i5, k kVar) {
        g gVar = new g(kVar);
        gVar.U(ColorStateList.valueOf(i5));
        return gVar;
    }
}
