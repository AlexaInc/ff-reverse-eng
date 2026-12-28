package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
public class SwitchCompat extends android.widget.CompoundButton {

    /* renamed from: y1, reason: collision with root package name */
    private static final android.util.Property f8008y1 = new androidx.appcompat.widget.SwitchCompat.a(java.lang.Float.class, "thumbPos");

    /* renamed from: z1, reason: collision with root package name */
    private static final int[] f8009z1 = {android.R.attr.state_checked};

    /* renamed from: W0, reason: collision with root package name */
    private java.lang.CharSequence f8010W0;

    /* renamed from: X0, reason: collision with root package name */
    private java.lang.CharSequence f8011X0;

    /* renamed from: Y0, reason: collision with root package name */
    private boolean f8012Y0;

    /* renamed from: Z0, reason: collision with root package name */
    private int f8013Z0;

    /* renamed from: a, reason: collision with root package name */
    private android.graphics.drawable.Drawable f8014a;

    /* renamed from: a1, reason: collision with root package name */
    private int f8015a1;

    /* renamed from: b, reason: collision with root package name */
    private android.content.res.ColorStateList f8016b;

    /* renamed from: b1, reason: collision with root package name */
    private float f8017b1;

    /* renamed from: c, reason: collision with root package name */
    private android.graphics.PorterDuff.Mode f8018c;

    /* renamed from: c1, reason: collision with root package name */
    private float f8019c1;

    /* renamed from: d, reason: collision with root package name */
    private boolean f8020d;

    /* renamed from: d1, reason: collision with root package name */
    private android.view.VelocityTracker f8021d1;

    /* renamed from: e, reason: collision with root package name */
    private boolean f8022e;

    /* renamed from: e1, reason: collision with root package name */
    private int f8023e1;

    /* renamed from: f, reason: collision with root package name */
    private android.graphics.drawable.Drawable f8024f;

    /* renamed from: f1, reason: collision with root package name */
    float f8025f1;

    /* renamed from: g, reason: collision with root package name */
    private android.content.res.ColorStateList f8026g;

    /* renamed from: g1, reason: collision with root package name */
    private int f8027g1;

    /* renamed from: h, reason: collision with root package name */
    private android.graphics.PorterDuff.Mode f8028h;

    /* renamed from: h1, reason: collision with root package name */
    private int f8029h1;

    /* renamed from: i, reason: collision with root package name */
    private boolean f8030i;

    /* renamed from: i1, reason: collision with root package name */
    private int f8031i1;

    /* renamed from: j, reason: collision with root package name */
    private boolean f8032j;

    /* renamed from: j1, reason: collision with root package name */
    private int f8033j1;

    /* renamed from: k, reason: collision with root package name */
    private int f8034k;

    /* renamed from: k1, reason: collision with root package name */
    private int f8035k1;

    /* renamed from: l, reason: collision with root package name */
    private int f8036l;

    /* renamed from: l1, reason: collision with root package name */
    private int f8037l1;

    /* renamed from: m1, reason: collision with root package name */
    private int f8038m1;

    /* renamed from: n1, reason: collision with root package name */
    private boolean f8039n1;

    /* renamed from: o1, reason: collision with root package name */
    private final android.text.TextPaint f8040o1;

    /* renamed from: p1, reason: collision with root package name */
    private android.content.res.ColorStateList f8041p1;

    /* renamed from: q1, reason: collision with root package name */
    private android.text.Layout f8042q1;

    /* renamed from: r1, reason: collision with root package name */
    private android.text.Layout f8043r1;

    /* renamed from: s1, reason: collision with root package name */
    private android.text.method.TransformationMethod f8044s1;

    /* renamed from: t1, reason: collision with root package name */
    android.animation.ObjectAnimator f8045t1;

    /* renamed from: u1, reason: collision with root package name */
    private final androidx.appcompat.widget.AppCompatTextHelper f8046u1;

    /* renamed from: v, reason: collision with root package name */
    private int f8047v;

    /* renamed from: v1, reason: collision with root package name */
    private androidx.appcompat.widget.AppCompatEmojiTextHelper f8048v1;

    /* renamed from: w, reason: collision with root package name */
    private boolean f8049w;

    /* renamed from: w1, reason: collision with root package name */
    private androidx.appcompat.widget.SwitchCompat.b f8050w1;

    /* renamed from: x, reason: collision with root package name */
    private java.lang.CharSequence f8051x;

    /* renamed from: x1, reason: collision with root package name */
    private final android.graphics.Rect f8052x1;

    /* renamed from: y, reason: collision with root package name */
    private java.lang.CharSequence f8053y;

    class a extends android.util.Property {
        a(java.lang.Class cls, java.lang.String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public java.lang.Float get(androidx.appcompat.widget.SwitchCompat switchCompat) {
            return java.lang.Float.valueOf(switchCompat.f8025f1);
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(androidx.appcompat.widget.SwitchCompat switchCompat, java.lang.Float f9) {
            switchCompat.setThumbPosition(f9.floatValue());
        }
    }

    static class b extends androidx.emoji2.text.f.AbstractC0167f {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.ref.Reference f8054a;

        b(androidx.appcompat.widget.SwitchCompat switchCompat) {
            this.f8054a = new java.lang.ref.WeakReference(switchCompat);
        }

        @Override // androidx.emoji2.text.f.AbstractC0167f
        public void a(java.lang.Throwable th) {
            androidx.appcompat.widget.SwitchCompat switchCompat = (androidx.appcompat.widget.SwitchCompat) this.f8054a.get();
            if (switchCompat != null) {
                switchCompat.j();
            }
        }

        @Override // androidx.emoji2.text.f.AbstractC0167f
        public void b() {
            androidx.appcompat.widget.SwitchCompat switchCompat = (androidx.appcompat.widget.SwitchCompat) this.f8054a.get();
            if (switchCompat != null) {
                switchCompat.j();
            }
        }
    }

    public SwitchCompat(@androidx.annotation.NonNull android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, n.AbstractC2960a.f28922I);
    }

    private void a(boolean z9) {
        android.animation.ObjectAnimator ofFloat = android.animation.ObjectAnimator.ofFloat(this, (android.util.Property<androidx.appcompat.widget.SwitchCompat, java.lang.Float>) f8008y1, z9 ? 1.0f : 0.0f);
        this.f8045t1 = ofFloat;
        ofFloat.setDuration(250L);
        this.f8045t1.setAutoCancel(true);
        this.f8045t1.start();
    }

    private void b() {
        android.graphics.drawable.Drawable drawable = this.f8014a;
        if (drawable != null) {
            if (this.f8020d || this.f8022e) {
                android.graphics.drawable.Drawable mutate = N.a.r(drawable).mutate();
                this.f8014a = mutate;
                if (this.f8020d) {
                    N.a.o(mutate, this.f8016b);
                }
                if (this.f8022e) {
                    N.a.p(this.f8014a, this.f8018c);
                }
                if (this.f8014a.isStateful()) {
                    this.f8014a.setState(getDrawableState());
                }
            }
        }
    }

    private void c() {
        android.graphics.drawable.Drawable drawable = this.f8024f;
        if (drawable != null) {
            if (this.f8030i || this.f8032j) {
                android.graphics.drawable.Drawable mutate = N.a.r(drawable).mutate();
                this.f8024f = mutate;
                if (this.f8030i) {
                    N.a.o(mutate, this.f8026g);
                }
                if (this.f8032j) {
                    N.a.p(this.f8024f, this.f8028h);
                }
                if (this.f8024f.isStateful()) {
                    this.f8024f.setState(getDrawableState());
                }
            }
        }
    }

    private void d() {
        android.animation.ObjectAnimator objectAnimator = this.f8045t1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    private void e(android.view.MotionEvent motionEvent) {
        android.view.MotionEvent obtain = android.view.MotionEvent.obtain(motionEvent);
        obtain.setAction(3);
        super.onTouchEvent(obtain);
        obtain.recycle();
    }

    private static float f(float f9, float f10, float f11) {
        return f9 < f10 ? f10 : f9 > f11 ? f11 : f9;
    }

    private java.lang.CharSequence g(java.lang.CharSequence charSequence) {
        android.text.method.TransformationMethod f9 = getEmojiTextViewHelper().f(this.f8044s1);
        return f9 != null ? f9.getTransformation(charSequence, this) : charSequence;
    }

    @androidx.annotation.NonNull
    private androidx.appcompat.widget.AppCompatEmojiTextHelper getEmojiTextViewHelper() {
        if (this.f8048v1 == null) {
            this.f8048v1 = new androidx.appcompat.widget.AppCompatEmojiTextHelper(this);
        }
        return this.f8048v1;
    }

    private boolean getTargetCheckedState() {
        return this.f8025f1 > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((androidx.appcompat.widget.h0.b(this) ? 1.0f - this.f8025f1 : this.f8025f1) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        android.graphics.drawable.Drawable drawable = this.f8024f;
        if (drawable == null) {
            return 0;
        }
        android.graphics.Rect rect = this.f8052x1;
        drawable.getPadding(rect);
        android.graphics.drawable.Drawable drawable2 = this.f8014a;
        android.graphics.Rect d9 = drawable2 != null ? androidx.appcompat.widget.E.d(drawable2) : androidx.appcompat.widget.E.f7784c;
        return ((((this.f8027g1 - this.f8031i1) - rect.left) - rect.right) - d9.left) - d9.right;
    }

    private boolean h(float f9, float f10) {
        if (this.f8014a == null) {
            return false;
        }
        int thumbOffset = getThumbOffset();
        this.f8014a.getPadding(this.f8052x1);
        int i9 = this.f8035k1;
        int i10 = this.f8015a1;
        int i11 = i9 - i10;
        int i12 = (this.f8033j1 + thumbOffset) - i10;
        int i13 = this.f8031i1 + i12;
        android.graphics.Rect rect = this.f8052x1;
        return f9 > ((float) i12) && f9 < ((float) (((i13 + rect.left) + rect.right) + i10)) && f10 > ((float) i11) && f10 < ((float) (this.f8038m1 + i10));
    }

    private android.text.Layout i(java.lang.CharSequence charSequence) {
        return new android.text.StaticLayout(charSequence, this.f8040o1, charSequence != null ? (int) java.lang.Math.ceil(android.text.Layout.getDesiredWidth(charSequence, r2)) : 0, android.text.Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    private void k() {
        if (android.os.Build.VERSION.SDK_INT >= 30) {
            java.lang.CharSequence charSequence = this.f8010W0;
            if (charSequence == null) {
                charSequence = getResources().getString(n.AbstractC2967h.f29082b);
            }
            W.X.F0(this, charSequence);
        }
    }

    private void l() {
        if (android.os.Build.VERSION.SDK_INT >= 30) {
            java.lang.CharSequence charSequence = this.f8051x;
            if (charSequence == null) {
                charSequence = getResources().getString(n.AbstractC2967h.f29083c);
            }
            W.X.F0(this, charSequence);
        }
    }

    private void o(int i9, int i10) {
        n(i9 != 1 ? i9 != 2 ? i9 != 3 ? null : android.graphics.Typeface.MONOSPACE : android.graphics.Typeface.SERIF : android.graphics.Typeface.SANS_SERIF, i10);
    }

    private void p() {
        if (this.f8050w1 == null && this.f8048v1.b() && androidx.emoji2.text.f.i()) {
            androidx.emoji2.text.f c9 = androidx.emoji2.text.f.c();
            int e9 = c9.e();
            if (e9 == 3 || e9 == 0) {
                androidx.appcompat.widget.SwitchCompat.b bVar = new androidx.appcompat.widget.SwitchCompat.b(this);
                this.f8050w1 = bVar;
                c9.t(bVar);
            }
        }
    }

    private void q(android.view.MotionEvent motionEvent) {
        this.f8013Z0 = 0;
        boolean z9 = true;
        boolean z10 = motionEvent.getAction() == 1 && isEnabled();
        boolean isChecked = isChecked();
        if (z10) {
            this.f8021d1.computeCurrentVelocity(com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF);
            float xVelocity = this.f8021d1.getXVelocity();
            if (java.lang.Math.abs(xVelocity) <= this.f8023e1) {
                z9 = getTargetCheckedState();
            } else if (!androidx.appcompat.widget.h0.b(this) ? xVelocity <= 0.0f : xVelocity >= 0.0f) {
                z9 = false;
            }
        } else {
            z9 = isChecked;
        }
        if (z9 != isChecked) {
            playSoundEffect(0);
        }
        setChecked(z9);
        e(motionEvent);
    }

    private void setTextOffInternal(java.lang.CharSequence charSequence) {
        this.f8010W0 = charSequence;
        this.f8011X0 = g(charSequence);
        this.f8043r1 = null;
        if (this.f8012Y0) {
            p();
        }
    }

    private void setTextOnInternal(java.lang.CharSequence charSequence) {
        this.f8051x = charSequence;
        this.f8053y = g(charSequence);
        this.f8042q1 = null;
        if (this.f8012Y0) {
            p();
        }
    }

    @Override // android.view.View
    public void draw(android.graphics.Canvas canvas) {
        int i9;
        int i10;
        android.graphics.Rect rect = this.f8052x1;
        int i11 = this.f8033j1;
        int i12 = this.f8035k1;
        int i13 = this.f8037l1;
        int i14 = this.f8038m1;
        int thumbOffset = getThumbOffset() + i11;
        android.graphics.drawable.Drawable drawable = this.f8014a;
        android.graphics.Rect d9 = drawable != null ? androidx.appcompat.widget.E.d(drawable) : androidx.appcompat.widget.E.f7784c;
        android.graphics.drawable.Drawable drawable2 = this.f8024f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i15 = rect.left;
            thumbOffset += i15;
            if (d9 != null) {
                int i16 = d9.left;
                if (i16 > i15) {
                    i11 += i16 - i15;
                }
                int i17 = d9.top;
                int i18 = rect.top;
                i9 = i17 > i18 ? (i17 - i18) + i12 : i12;
                int i19 = d9.right;
                int i20 = rect.right;
                if (i19 > i20) {
                    i13 -= i19 - i20;
                }
                int i21 = d9.bottom;
                int i22 = rect.bottom;
                if (i21 > i22) {
                    i10 = i14 - (i21 - i22);
                    this.f8024f.setBounds(i11, i9, i13, i10);
                }
            } else {
                i9 = i12;
            }
            i10 = i14;
            this.f8024f.setBounds(i11, i9, i13, i10);
        }
        android.graphics.drawable.Drawable drawable3 = this.f8014a;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i23 = thumbOffset - rect.left;
            int i24 = thumbOffset + this.f8031i1 + rect.right;
            this.f8014a.setBounds(i23, i12, i24, i14);
            android.graphics.drawable.Drawable background = getBackground();
            if (background != null) {
                N.a.l(background, i23, i12, i24, i14);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableHotspotChanged(float f9, float f10) {
        super.drawableHotspotChanged(f9, f10);
        android.graphics.drawable.Drawable drawable = this.f8014a;
        if (drawable != null) {
            N.a.k(drawable, f9, f10);
        }
        android.graphics.drawable.Drawable drawable2 = this.f8024f;
        if (drawable2 != null) {
            N.a.k(drawable2, f9, f10);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        android.graphics.drawable.Drawable drawable = this.f8014a;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        android.graphics.drawable.Drawable drawable2 = this.f8024f;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!androidx.appcompat.widget.h0.b(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f8027g1;
        return !android.text.TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f8047v : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (androidx.appcompat.widget.h0.b(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f8027g1;
        return !android.text.TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f8047v : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public android.view.ActionMode.Callback getCustomSelectionActionModeCallback() {
        return androidx.core.widget.i.q(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.f8012Y0;
    }

    public boolean getSplitTrack() {
        return this.f8049w;
    }

    public int getSwitchMinWidth() {
        return this.f8036l;
    }

    public int getSwitchPadding() {
        return this.f8047v;
    }

    public java.lang.CharSequence getTextOff() {
        return this.f8010W0;
    }

    public java.lang.CharSequence getTextOn() {
        return this.f8051x;
    }

    public android.graphics.drawable.Drawable getThumbDrawable() {
        return this.f8014a;
    }

    protected final float getThumbPosition() {
        return this.f8025f1;
    }

    public int getThumbTextPadding() {
        return this.f8034k;
    }

    public android.content.res.ColorStateList getThumbTintList() {
        return this.f8016b;
    }

    public android.graphics.PorterDuff.Mode getThumbTintMode() {
        return this.f8018c;
    }

    public android.graphics.drawable.Drawable getTrackDrawable() {
        return this.f8024f;
    }

    public android.content.res.ColorStateList getTrackTintList() {
        return this.f8026g;
    }

    public android.graphics.PorterDuff.Mode getTrackTintMode() {
        return this.f8028h;
    }

    void j() {
        setTextOnInternal(this.f8051x);
        setTextOffInternal(this.f8010W0);
        requestLayout();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        android.graphics.drawable.Drawable drawable = this.f8014a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        android.graphics.drawable.Drawable drawable2 = this.f8024f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        android.animation.ObjectAnimator objectAnimator = this.f8045t1;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.f8045t1.end();
        this.f8045t1 = null;
    }

    public void m(android.content.Context context, int i9) {
        androidx.appcompat.widget.W t9 = androidx.appcompat.widget.W.t(context, i9, n.j.f29192S2);
        android.content.res.ColorStateList c9 = t9.c(n.j.f29210W2);
        if (c9 != null) {
            this.f8041p1 = c9;
        } else {
            this.f8041p1 = getTextColors();
        }
        int f9 = t9.f(n.j.f29197T2, 0);
        if (f9 != 0) {
            float f10 = f9;
            if (f10 != this.f8040o1.getTextSize()) {
                this.f8040o1.setTextSize(f10);
                requestLayout();
            }
        }
        o(t9.k(n.j.f29202U2, -1), t9.k(n.j.f29206V2, -1));
        if (t9.a(n.j.f29242d3, false)) {
            this.f8044s1 = new r.C3150a(getContext());
        } else {
            this.f8044s1 = null;
        }
        setTextOnInternal(this.f8051x);
        setTextOffInternal(this.f8010W0);
        t9.x();
    }

    public void n(android.graphics.Typeface typeface, int i9) {
        if (i9 <= 0) {
            this.f8040o1.setFakeBoldText(false);
            this.f8040o1.setTextSkewX(0.0f);
            setSwitchTypeface(typeface);
        } else {
            android.graphics.Typeface defaultFromStyle = typeface == null ? android.graphics.Typeface.defaultFromStyle(i9) : android.graphics.Typeface.create(typeface, i9);
            setSwitchTypeface(defaultFromStyle);
            int i10 = (~(defaultFromStyle != null ? defaultFromStyle.getStyle() : 0)) & i9;
            this.f8040o1.setFakeBoldText((i10 & 1) != 0);
            this.f8040o1.setTextSkewX((i10 & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i9) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i9 + 1);
        if (isChecked()) {
            android.view.View.mergeDrawableStates(onCreateDrawableState, f8009z1);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(android.graphics.Canvas canvas) {
        int width;
        super.onDraw(canvas);
        android.graphics.Rect rect = this.f8052x1;
        android.graphics.drawable.Drawable drawable = this.f8024f;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i9 = this.f8035k1;
        int i10 = this.f8038m1;
        int i11 = i9 + rect.top;
        int i12 = i10 - rect.bottom;
        android.graphics.drawable.Drawable drawable2 = this.f8014a;
        if (drawable != null) {
            if (!this.f8049w || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                android.graphics.Rect d9 = androidx.appcompat.widget.E.d(drawable2);
                drawable2.copyBounds(rect);
                rect.left += d9.left;
                rect.right -= d9.right;
                int save = canvas.save();
                canvas.clipRect(rect, android.graphics.Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(save);
            }
        }
        int save2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        android.text.Layout layout = getTargetCheckedState() ? this.f8042q1 : this.f8043r1;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            android.content.res.ColorStateList colorStateList = this.f8041p1;
            if (colorStateList != null) {
                this.f8040o1.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.f8040o1.drawableState = drawableState;
            if (drawable2 != null) {
                android.graphics.Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (layout.getWidth() / 2), ((i11 + i12) / 2) - (layout.getHeight() / 2));
            layout.draw(canvas);
        }
        canvas.restoreToCount(save2);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(android.view.accessibility.AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (android.os.Build.VERSION.SDK_INT < 30) {
            java.lang.CharSequence charSequence = isChecked() ? this.f8051x : this.f8010W0;
            if (android.text.TextUtils.isEmpty(charSequence)) {
                return;
            }
            java.lang.CharSequence text = accessibilityNodeInfo.getText();
            if (android.text.TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append(text);
            sb.append(' ');
            sb.append(charSequence);
            accessibilityNodeInfo.setText(sb);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z9, int i9, int i10, int i11, int i12) {
        int i13;
        int width;
        int i14;
        int i15;
        int i16;
        int i17;
        super.onLayout(z9, i9, i10, i11, i12);
        int i18 = 0;
        if (this.f8014a != null) {
            android.graphics.Rect rect = this.f8052x1;
            android.graphics.drawable.Drawable drawable = this.f8024f;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            android.graphics.Rect d9 = androidx.appcompat.widget.E.d(this.f8014a);
            i13 = java.lang.Math.max(0, d9.left - rect.left);
            i18 = java.lang.Math.max(0, d9.right - rect.right);
        } else {
            i13 = 0;
        }
        if (androidx.appcompat.widget.h0.b(this)) {
            i14 = getPaddingLeft() + i13;
            width = ((this.f8027g1 + i14) - i13) - i18;
        } else {
            width = (getWidth() - getPaddingRight()) - i18;
            i14 = (width - this.f8027g1) + i13 + i18;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int paddingTop = ((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2;
            i15 = this.f8029h1;
            i16 = paddingTop - (i15 / 2);
        } else {
            if (gravity == 80) {
                i17 = getHeight() - getPaddingBottom();
                i16 = i17 - this.f8029h1;
                this.f8033j1 = i14;
                this.f8035k1 = i16;
                this.f8038m1 = i17;
                this.f8037l1 = width;
            }
            i16 = getPaddingTop();
            i15 = this.f8029h1;
        }
        i17 = i15 + i16;
        this.f8033j1 = i14;
        this.f8035k1 = i16;
        this.f8038m1 = i17;
        this.f8037l1 = width;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i9, int i10) {
        int i11;
        int i12;
        if (this.f8012Y0) {
            if (this.f8042q1 == null) {
                this.f8042q1 = i(this.f8053y);
            }
            if (this.f8043r1 == null) {
                this.f8043r1 = i(this.f8011X0);
            }
        }
        android.graphics.Rect rect = this.f8052x1;
        android.graphics.drawable.Drawable drawable = this.f8014a;
        int i13 = 0;
        if (drawable != null) {
            drawable.getPadding(rect);
            i11 = (this.f8014a.getIntrinsicWidth() - rect.left) - rect.right;
            i12 = this.f8014a.getIntrinsicHeight();
        } else {
            i11 = 0;
            i12 = 0;
        }
        this.f8031i1 = java.lang.Math.max(this.f8012Y0 ? java.lang.Math.max(this.f8042q1.getWidth(), this.f8043r1.getWidth()) + (this.f8034k * 2) : 0, i11);
        android.graphics.drawable.Drawable drawable2 = this.f8024f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            i13 = this.f8024f.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int i14 = rect.left;
        int i15 = rect.right;
        android.graphics.drawable.Drawable drawable3 = this.f8014a;
        if (drawable3 != null) {
            android.graphics.Rect d9 = androidx.appcompat.widget.E.d(drawable3);
            i14 = java.lang.Math.max(i14, d9.left);
            i15 = java.lang.Math.max(i15, d9.right);
        }
        int max = this.f8039n1 ? java.lang.Math.max(this.f8036l, (this.f8031i1 * 2) + i14 + i15) : this.f8036l;
        int max2 = java.lang.Math.max(i13, i12);
        this.f8027g1 = max;
        this.f8029h1 = max2;
        super.onMeasure(i9, i10);
        if (getMeasuredHeight() < max2) {
            setMeasuredDimension(getMeasuredWidthAndState(), max2);
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(android.view.accessibility.AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        java.lang.CharSequence charSequence = isChecked() ? this.f8051x : this.f8010W0;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0012, code lost:
    
        if (r0 != 3) goto L44;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            android.view.VelocityTracker r0 = r6.f8021d1
            r0.addMovement(r7)
            int r0 = r7.getActionMasked()
            r1 = 1
            if (r0 == 0) goto L9f
            r2 = 2
            if (r0 == r1) goto L8b
            if (r0 == r2) goto L16
            r3 = 3
            if (r0 == r3) goto L8b
            goto Lb9
        L16:
            int r0 = r6.f8013Z0
            if (r0 == r1) goto L57
            if (r0 == r2) goto L1e
            goto Lb9
        L1e:
            float r7 = r7.getX()
            int r0 = r6.getThumbScrollRange()
            float r2 = r6.f8017b1
            float r2 = r7 - r2
            r3 = 1065353216(0x3f800000, float:1.0)
            r4 = 0
            if (r0 == 0) goto L32
            float r0 = (float) r0
            float r2 = r2 / r0
            goto L3d
        L32:
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L39
            r2 = 1065353216(0x3f800000, float:1.0)
            goto L3d
        L39:
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
        L3d:
            boolean r0 = androidx.appcompat.widget.h0.b(r6)
            if (r0 == 0) goto L44
            float r2 = -r2
        L44:
            float r0 = r6.f8025f1
            float r0 = r0 + r2
            float r0 = f(r0, r4, r3)
            float r2 = r6.f8025f1
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L56
            r6.f8017b1 = r7
            r6.setThumbPosition(r0)
        L56:
            return r1
        L57:
            float r0 = r7.getX()
            float r3 = r7.getY()
            float r4 = r6.f8017b1
            float r4 = r0 - r4
            float r4 = java.lang.Math.abs(r4)
            int r5 = r6.f8015a1
            float r5 = (float) r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 > 0) goto L7d
            float r4 = r6.f8019c1
            float r4 = r3 - r4
            float r4 = java.lang.Math.abs(r4)
            int r5 = r6.f8015a1
            float r5 = (float) r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto Lb9
        L7d:
            r6.f8013Z0 = r2
            android.view.ViewParent r7 = r6.getParent()
            r7.requestDisallowInterceptTouchEvent(r1)
            r6.f8017b1 = r0
            r6.f8019c1 = r3
            return r1
        L8b:
            int r0 = r6.f8013Z0
            if (r0 != r2) goto L96
            r6.q(r7)
            super.onTouchEvent(r7)
            return r1
        L96:
            r0 = 0
            r6.f8013Z0 = r0
            android.view.VelocityTracker r0 = r6.f8021d1
            r0.clear()
            goto Lb9
        L9f:
            float r0 = r7.getX()
            float r2 = r7.getY()
            boolean r3 = r6.isEnabled()
            if (r3 == 0) goto Lb9
            boolean r3 = r6.h(r0, r2)
            if (r3 == 0) goto Lb9
            r6.f8013Z0 = r1
            r6.f8017b1 = r0
            r6.f8019c1 = r2
        Lb9:
            boolean r7 = super.onTouchEvent(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SwitchCompat.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z9) {
        super.setAllCaps(z9);
        getEmojiTextViewHelper().d(z9);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z9) {
        super.setChecked(z9);
        boolean isChecked = isChecked();
        if (isChecked) {
            l();
        } else {
            k();
        }
        if (getWindowToken() != null && isLaidOut()) {
            a(isChecked);
        } else {
            d();
            setThumbPosition(isChecked ? 1.0f : 0.0f);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(android.view.ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.i.r(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z9) {
        getEmojiTextViewHelper().e(z9);
        setTextOnInternal(this.f8051x);
        setTextOffInternal(this.f8010W0);
        requestLayout();
    }

    protected final void setEnforceSwitchWidth(boolean z9) {
        this.f8039n1 = z9;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(@androidx.annotation.NonNull android.text.InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setShowText(boolean z9) {
        if (this.f8012Y0 != z9) {
            this.f8012Y0 = z9;
            requestLayout();
            if (z9) {
                p();
            }
        }
    }

    public void setSplitTrack(boolean z9) {
        this.f8049w = z9;
        invalidate();
    }

    public void setSwitchMinWidth(int i9) {
        this.f8036l = i9;
        requestLayout();
    }

    public void setSwitchPadding(int i9) {
        this.f8047v = i9;
        requestLayout();
    }

    public void setSwitchTypeface(android.graphics.Typeface typeface) {
        if ((this.f8040o1.getTypeface() == null || this.f8040o1.getTypeface().equals(typeface)) && (this.f8040o1.getTypeface() != null || typeface == null)) {
            return;
        }
        this.f8040o1.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(java.lang.CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            return;
        }
        k();
    }

    public void setTextOn(java.lang.CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            l();
        }
    }

    public void setThumbDrawable(android.graphics.drawable.Drawable drawable) {
        android.graphics.drawable.Drawable drawable2 = this.f8014a;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f8014a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    void setThumbPosition(float f9) {
        this.f8025f1 = f9;
        invalidate();
    }

    public void setThumbResource(int i9) {
        setThumbDrawable(o.AbstractC3024a.b(getContext(), i9));
    }

    public void setThumbTextPadding(int i9) {
        this.f8034k = i9;
        requestLayout();
    }

    public void setThumbTintList(android.content.res.ColorStateList colorStateList) {
        this.f8016b = colorStateList;
        this.f8020d = true;
        b();
    }

    public void setThumbTintMode(android.graphics.PorterDuff.Mode mode) {
        this.f8018c = mode;
        this.f8022e = true;
        b();
    }

    public void setTrackDrawable(android.graphics.drawable.Drawable drawable) {
        android.graphics.drawable.Drawable drawable2 = this.f8024f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f8024f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i9) {
        setTrackDrawable(o.AbstractC3024a.b(getContext(), i9));
    }

    public void setTrackTintList(android.content.res.ColorStateList colorStateList) {
        this.f8026g = colorStateList;
        this.f8030i = true;
        c();
    }

    public void setTrackTintMode(android.graphics.PorterDuff.Mode mode) {
        this.f8028h = mode;
        this.f8032j = true;
        c();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected boolean verifyDrawable(android.graphics.drawable.Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f8014a || drawable == this.f8024f;
    }

    public SwitchCompat(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f8016b = null;
        this.f8018c = null;
        this.f8020d = false;
        this.f8022e = false;
        this.f8026g = null;
        this.f8028h = null;
        this.f8030i = false;
        this.f8032j = false;
        this.f8021d1 = android.view.VelocityTracker.obtain();
        this.f8039n1 = true;
        this.f8052x1 = new android.graphics.Rect();
        androidx.appcompat.widget.S.a(this, getContext());
        android.text.TextPaint textPaint = new android.text.TextPaint(1);
        this.f8040o1 = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        androidx.appcompat.widget.W v9 = androidx.appcompat.widget.W.v(context, attributeSet, n.j.f29117D2, i9, 0);
        W.X.m0(this, context, n.j.f29117D2, attributeSet, v9.r(), i9, 0);
        android.graphics.drawable.Drawable g9 = v9.g(n.j.f29132G2);
        this.f8014a = g9;
        if (g9 != null) {
            g9.setCallback(this);
        }
        android.graphics.drawable.Drawable g10 = v9.g(n.j.f29177P2);
        this.f8024f = g10;
        if (g10 != null) {
            g10.setCallback(this);
        }
        setTextOnInternal(v9.p(n.j.f29122E2));
        setTextOffInternal(v9.p(n.j.f29127F2));
        this.f8012Y0 = v9.a(n.j.f29137H2, true);
        this.f8034k = v9.f(n.j.f29162M2, 0);
        this.f8036l = v9.f(n.j.f29147J2, 0);
        this.f8047v = v9.f(n.j.f29152K2, 0);
        this.f8049w = v9.a(n.j.f29142I2, false);
        android.content.res.ColorStateList c9 = v9.c(n.j.f29167N2);
        if (c9 != null) {
            this.f8016b = c9;
            this.f8020d = true;
        }
        android.graphics.PorterDuff.Mode e9 = androidx.appcompat.widget.E.e(v9.k(n.j.f29172O2, -1), null);
        if (this.f8018c != e9) {
            this.f8018c = e9;
            this.f8022e = true;
        }
        if (this.f8020d || this.f8022e) {
            b();
        }
        android.content.res.ColorStateList c10 = v9.c(n.j.f29182Q2);
        if (c10 != null) {
            this.f8026g = c10;
            this.f8030i = true;
        }
        android.graphics.PorterDuff.Mode e10 = androidx.appcompat.widget.E.e(v9.k(n.j.f29187R2, -1), null);
        if (this.f8028h != e10) {
            this.f8028h = e10;
            this.f8032j = true;
        }
        if (this.f8030i || this.f8032j) {
            c();
        }
        int n9 = v9.n(n.j.f29157L2, 0);
        if (n9 != 0) {
            m(context, n9);
        }
        androidx.appcompat.widget.AppCompatTextHelper appCompatTextHelper = new androidx.appcompat.widget.AppCompatTextHelper(this);
        this.f8046u1 = appCompatTextHelper;
        appCompatTextHelper.m(attributeSet, i9);
        v9.x();
        android.view.ViewConfiguration viewConfiguration = android.view.ViewConfiguration.get(context);
        this.f8015a1 = viewConfiguration.getScaledTouchSlop();
        this.f8023e1 = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().c(attributeSet, i9);
        refreshDrawableState();
        setChecked(isChecked());
    }
}
