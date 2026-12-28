package androidx.appcompat.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.emoji2.text.f;
import com.FF.voiceengine.FFVoiceConst;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import n.AbstractC2186a;
import n.AbstractC2193h;
import o.AbstractC2242a;
import r.C2302a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class SwitchCompat extends CompoundButton {

    /* renamed from: y1, reason: collision with root package name */
    private static final Property f5065y1 = new a(Float.class, "thumbPos");

    /* renamed from: z1, reason: collision with root package name */
    private static final int[] f5066z1 = {R.attr.state_checked};

    /* renamed from: W0, reason: collision with root package name */
    private CharSequence f5067W0;

    /* renamed from: X0, reason: collision with root package name */
    private CharSequence f5068X0;

    /* renamed from: Y0, reason: collision with root package name */
    private boolean f5069Y0;

    /* renamed from: Z0, reason: collision with root package name */
    private int f5070Z0;

    /* renamed from: a, reason: collision with root package name */
    private Drawable f5071a;

    /* renamed from: a1, reason: collision with root package name */
    private int f5072a1;

    /* renamed from: b, reason: collision with root package name */
    private ColorStateList f5073b;

    /* renamed from: b1, reason: collision with root package name */
    private float f5074b1;

    /* renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f5075c;

    /* renamed from: c1, reason: collision with root package name */
    private float f5076c1;

    /* renamed from: d, reason: collision with root package name */
    private boolean f5077d;

    /* renamed from: d1, reason: collision with root package name */
    private VelocityTracker f5078d1;

    /* renamed from: e, reason: collision with root package name */
    private boolean f5079e;

    /* renamed from: e1, reason: collision with root package name */
    private int f5080e1;

    /* renamed from: f, reason: collision with root package name */
    private Drawable f5081f;

    /* renamed from: f1, reason: collision with root package name */
    float f5082f1;

    /* renamed from: g, reason: collision with root package name */
    private ColorStateList f5083g;

    /* renamed from: g1, reason: collision with root package name */
    private int f5084g1;

    /* renamed from: h, reason: collision with root package name */
    private PorterDuff.Mode f5085h;

    /* renamed from: h1, reason: collision with root package name */
    private int f5086h1;

    /* renamed from: i, reason: collision with root package name */
    private boolean f5087i;

    /* renamed from: i1, reason: collision with root package name */
    private int f5088i1;

    /* renamed from: j, reason: collision with root package name */
    private boolean f5089j;

    /* renamed from: j1, reason: collision with root package name */
    private int f5090j1;

    /* renamed from: k, reason: collision with root package name */
    private int f5091k;

    /* renamed from: k1, reason: collision with root package name */
    private int f5092k1;

    /* renamed from: l, reason: collision with root package name */
    private int f5093l;

    /* renamed from: l1, reason: collision with root package name */
    private int f5094l1;

    /* renamed from: m1, reason: collision with root package name */
    private int f5095m1;

    /* renamed from: n1, reason: collision with root package name */
    private boolean f5096n1;

    /* renamed from: o1, reason: collision with root package name */
    private final TextPaint f5097o1;

    /* renamed from: p1, reason: collision with root package name */
    private ColorStateList f5098p1;

    /* renamed from: q1, reason: collision with root package name */
    private Layout f5099q1;

    /* renamed from: r1, reason: collision with root package name */
    private Layout f5100r1;

    /* renamed from: s1, reason: collision with root package name */
    private TransformationMethod f5101s1;

    /* renamed from: t1, reason: collision with root package name */
    ObjectAnimator f5102t1;

    /* renamed from: u1, reason: collision with root package name */
    private final AppCompatTextHelper f5103u1;

    /* renamed from: v, reason: collision with root package name */
    private int f5104v;

    /* renamed from: v1, reason: collision with root package name */
    private AppCompatEmojiTextHelper f5105v1;

    /* renamed from: w, reason: collision with root package name */
    private boolean f5106w;

    /* renamed from: w1, reason: collision with root package name */
    private b f5107w1;

    /* renamed from: x, reason: collision with root package name */
    private CharSequence f5108x;

    /* renamed from: x1, reason: collision with root package name */
    private final Rect f5109x1;

    /* renamed from: y, reason: collision with root package name */
    private CharSequence f5110y;

    class a extends Property {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(SwitchCompat switchCompat) {
            return Float.valueOf(switchCompat.f5082f1);
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(SwitchCompat switchCompat, Float f5) {
            switchCompat.setThumbPosition(f5.floatValue());
        }
    }

    static class b extends f.AbstractC0103f {

        /* renamed from: a, reason: collision with root package name */
        private final Reference f5111a;

        b(SwitchCompat switchCompat) {
            this.f5111a = new WeakReference(switchCompat);
        }

        @Override // androidx.emoji2.text.f.AbstractC0103f
        public void a(Throwable th) {
            SwitchCompat switchCompat = (SwitchCompat) this.f5111a.get();
            if (switchCompat != null) {
                switchCompat.j();
            }
        }

        @Override // androidx.emoji2.text.f.AbstractC0103f
        public void b() {
            SwitchCompat switchCompat = (SwitchCompat) this.f5111a.get();
            if (switchCompat != null) {
                switchCompat.j();
            }
        }
    }

    public SwitchCompat(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC2186a.f21914I);
    }

    private void a(boolean z5) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, (Property<SwitchCompat, Float>) f5065y1, z5 ? 1.0f : 0.0f);
        this.f5102t1 = ofFloat;
        ofFloat.setDuration(250L);
        this.f5102t1.setAutoCancel(true);
        this.f5102t1.start();
    }

    private void b() {
        Drawable drawable = this.f5071a;
        if (drawable != null) {
            if (this.f5077d || this.f5079e) {
                Drawable mutate = N.a.r(drawable).mutate();
                this.f5071a = mutate;
                if (this.f5077d) {
                    N.a.o(mutate, this.f5073b);
                }
                if (this.f5079e) {
                    N.a.p(this.f5071a, this.f5075c);
                }
                if (this.f5071a.isStateful()) {
                    this.f5071a.setState(getDrawableState());
                }
            }
        }
    }

    private void c() {
        Drawable drawable = this.f5081f;
        if (drawable != null) {
            if (this.f5087i || this.f5089j) {
                Drawable mutate = N.a.r(drawable).mutate();
                this.f5081f = mutate;
                if (this.f5087i) {
                    N.a.o(mutate, this.f5083g);
                }
                if (this.f5089j) {
                    N.a.p(this.f5081f, this.f5085h);
                }
                if (this.f5081f.isStateful()) {
                    this.f5081f.setState(getDrawableState());
                }
            }
        }
    }

    private void d() {
        ObjectAnimator objectAnimator = this.f5102t1;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    private void e(MotionEvent motionEvent) {
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setAction(3);
        super.onTouchEvent(obtain);
        obtain.recycle();
    }

    private static float f(float f5, float f6, float f7) {
        return f5 < f6 ? f6 : f5 > f7 ? f7 : f5;
    }

    private CharSequence g(CharSequence charSequence) {
        TransformationMethod f5 = getEmojiTextViewHelper().f(this.f5101s1);
        return f5 != null ? f5.getTransformation(charSequence, this) : charSequence;
    }

    @NonNull
    private AppCompatEmojiTextHelper getEmojiTextViewHelper() {
        if (this.f5105v1 == null) {
            this.f5105v1 = new AppCompatEmojiTextHelper(this);
        }
        return this.f5105v1;
    }

    private boolean getTargetCheckedState() {
        return this.f5082f1 > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((h0.b(this) ? 1.0f - this.f5082f1 : this.f5082f1) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f5081f;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.f5109x1;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f5071a;
        Rect d5 = drawable2 != null ? E.d(drawable2) : E.f4841c;
        return ((((this.f5084g1 - this.f5088i1) - rect.left) - rect.right) - d5.left) - d5.right;
    }

    private boolean h(float f5, float f6) {
        if (this.f5071a == null) {
            return false;
        }
        int thumbOffset = getThumbOffset();
        this.f5071a.getPadding(this.f5109x1);
        int i5 = this.f5092k1;
        int i6 = this.f5072a1;
        int i7 = i5 - i6;
        int i8 = (this.f5090j1 + thumbOffset) - i6;
        int i9 = this.f5088i1 + i8;
        Rect rect = this.f5109x1;
        return f5 > ((float) i8) && f5 < ((float) (((i9 + rect.left) + rect.right) + i6)) && f6 > ((float) i7) && f6 < ((float) (this.f5095m1 + i6));
    }

    private Layout i(CharSequence charSequence) {
        return new StaticLayout(charSequence, this.f5097o1, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, r2)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    private void k() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence charSequence = this.f5067W0;
            if (charSequence == null) {
                charSequence = getResources().getString(AbstractC2193h.f22074b);
            }
            W.X.F0(this, charSequence);
        }
    }

    private void l() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence charSequence = this.f5108x;
            if (charSequence == null) {
                charSequence = getResources().getString(AbstractC2193h.f22075c);
            }
            W.X.F0(this, charSequence);
        }
    }

    private void o(int i5, int i6) {
        n(i5 != 1 ? i5 != 2 ? i5 != 3 ? null : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF, i6);
    }

    private void p() {
        if (this.f5107w1 == null && this.f5105v1.b() && androidx.emoji2.text.f.i()) {
            androidx.emoji2.text.f c5 = androidx.emoji2.text.f.c();
            int e5 = c5.e();
            if (e5 == 3 || e5 == 0) {
                b bVar = new b(this);
                this.f5107w1 = bVar;
                c5.t(bVar);
            }
        }
    }

    private void q(MotionEvent motionEvent) {
        this.f5070Z0 = 0;
        boolean z5 = true;
        boolean z6 = motionEvent.getAction() == 1 && isEnabled();
        boolean isChecked = isChecked();
        if (z6) {
            this.f5078d1.computeCurrentVelocity(FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF);
            float xVelocity = this.f5078d1.getXVelocity();
            if (Math.abs(xVelocity) <= this.f5080e1) {
                z5 = getTargetCheckedState();
            } else if (!h0.b(this) ? xVelocity <= 0.0f : xVelocity >= 0.0f) {
                z5 = false;
            }
        } else {
            z5 = isChecked;
        }
        if (z5 != isChecked) {
            playSoundEffect(0);
        }
        setChecked(z5);
        e(motionEvent);
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f5067W0 = charSequence;
        this.f5068X0 = g(charSequence);
        this.f5100r1 = null;
        if (this.f5069Y0) {
            p();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f5108x = charSequence;
        this.f5110y = g(charSequence);
        this.f5099q1 = null;
        if (this.f5069Y0) {
            p();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i5;
        int i6;
        Rect rect = this.f5109x1;
        int i7 = this.f5090j1;
        int i8 = this.f5092k1;
        int i9 = this.f5094l1;
        int i10 = this.f5095m1;
        int thumbOffset = getThumbOffset() + i7;
        Drawable drawable = this.f5071a;
        Rect d5 = drawable != null ? E.d(drawable) : E.f4841c;
        Drawable drawable2 = this.f5081f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i11 = rect.left;
            thumbOffset += i11;
            if (d5 != null) {
                int i12 = d5.left;
                if (i12 > i11) {
                    i7 += i12 - i11;
                }
                int i13 = d5.top;
                int i14 = rect.top;
                i5 = i13 > i14 ? (i13 - i14) + i8 : i8;
                int i15 = d5.right;
                int i16 = rect.right;
                if (i15 > i16) {
                    i9 -= i15 - i16;
                }
                int i17 = d5.bottom;
                int i18 = rect.bottom;
                if (i17 > i18) {
                    i6 = i10 - (i17 - i18);
                    this.f5081f.setBounds(i7, i5, i9, i6);
                }
            } else {
                i5 = i8;
            }
            i6 = i10;
            this.f5081f.setBounds(i7, i5, i9, i6);
        }
        Drawable drawable3 = this.f5071a;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i19 = thumbOffset - rect.left;
            int i20 = thumbOffset + this.f5088i1 + rect.right;
            this.f5071a.setBounds(i19, i8, i20, i10);
            Drawable background = getBackground();
            if (background != null) {
                N.a.l(background, i19, i8, i20, i10);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableHotspotChanged(float f5, float f6) {
        super.drawableHotspotChanged(f5, f6);
        Drawable drawable = this.f5071a;
        if (drawable != null) {
            N.a.k(drawable, f5, f6);
        }
        Drawable drawable2 = this.f5081f;
        if (drawable2 != null) {
            N.a.k(drawable2, f5, f6);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f5071a;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f5081f;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!h0.b(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f5084g1;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f5104v : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (h0.b(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f5084g1;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f5104v : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return androidx.core.widget.i.q(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.f5069Y0;
    }

    public boolean getSplitTrack() {
        return this.f5106w;
    }

    public int getSwitchMinWidth() {
        return this.f5093l;
    }

    public int getSwitchPadding() {
        return this.f5104v;
    }

    public CharSequence getTextOff() {
        return this.f5067W0;
    }

    public CharSequence getTextOn() {
        return this.f5108x;
    }

    public Drawable getThumbDrawable() {
        return this.f5071a;
    }

    protected final float getThumbPosition() {
        return this.f5082f1;
    }

    public int getThumbTextPadding() {
        return this.f5091k;
    }

    public ColorStateList getThumbTintList() {
        return this.f5073b;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f5075c;
    }

    public Drawable getTrackDrawable() {
        return this.f5081f;
    }

    public ColorStateList getTrackTintList() {
        return this.f5083g;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f5085h;
    }

    void j() {
        setTextOnInternal(this.f5108x);
        setTextOffInternal(this.f5067W0);
        requestLayout();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f5071a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f5081f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f5102t1;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.f5102t1.end();
        this.f5102t1 = null;
    }

    public void m(Context context, int i5) {
        W t5 = W.t(context, i5, n.j.f22184S2);
        ColorStateList c5 = t5.c(n.j.f22202W2);
        if (c5 != null) {
            this.f5098p1 = c5;
        } else {
            this.f5098p1 = getTextColors();
        }
        int f5 = t5.f(n.j.f22189T2, 0);
        if (f5 != 0) {
            float f6 = f5;
            if (f6 != this.f5097o1.getTextSize()) {
                this.f5097o1.setTextSize(f6);
                requestLayout();
            }
        }
        o(t5.k(n.j.f22194U2, -1), t5.k(n.j.f22198V2, -1));
        if (t5.a(n.j.f22234d3, false)) {
            this.f5101s1 = new C2302a(getContext());
        } else {
            this.f5101s1 = null;
        }
        setTextOnInternal(this.f5108x);
        setTextOffInternal(this.f5067W0);
        t5.x();
    }

    public void n(Typeface typeface, int i5) {
        if (i5 <= 0) {
            this.f5097o1.setFakeBoldText(false);
            this.f5097o1.setTextSkewX(0.0f);
            setSwitchTypeface(typeface);
        } else {
            Typeface defaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i5) : Typeface.create(typeface, i5);
            setSwitchTypeface(defaultFromStyle);
            int i6 = (~(defaultFromStyle != null ? defaultFromStyle.getStyle() : 0)) & i5;
            this.f5097o1.setFakeBoldText((i6 & 1) != 0);
            this.f5097o1.setTextSkewX((i6 & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i5) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i5 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f5066z1);
        }
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Rect rect = this.f5109x1;
        Drawable drawable = this.f5081f;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i5 = this.f5092k1;
        int i6 = this.f5095m1;
        int i7 = i5 + rect.top;
        int i8 = i6 - rect.bottom;
        Drawable drawable2 = this.f5071a;
        if (drawable != null) {
            if (!this.f5106w || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect d5 = E.d(drawable2);
                drawable2.copyBounds(rect);
                rect.left += d5.left;
                rect.right -= d5.right;
                int save = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(save);
            }
        }
        int save2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Layout layout = getTargetCheckedState() ? this.f5099q1 : this.f5100r1;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.f5098p1;
            if (colorStateList != null) {
                this.f5097o1.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.f5097o1.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (layout.getWidth() / 2), ((i7 + i8) / 2) - (layout.getHeight() / 2));
            layout.draw(canvas);
        }
        canvas.restoreToCount(save2);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.f5108x : this.f5067W0;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(text);
            sb.append(' ');
            sb.append(charSequence);
            accessibilityNodeInfo.setText(sb);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        int i9;
        int width;
        int i10;
        int i11;
        int i12;
        int i13;
        super.onLayout(z5, i5, i6, i7, i8);
        int i14 = 0;
        if (this.f5071a != null) {
            Rect rect = this.f5109x1;
            Drawable drawable = this.f5081f;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect d5 = E.d(this.f5071a);
            i9 = Math.max(0, d5.left - rect.left);
            i14 = Math.max(0, d5.right - rect.right);
        } else {
            i9 = 0;
        }
        if (h0.b(this)) {
            i10 = getPaddingLeft() + i9;
            width = ((this.f5084g1 + i10) - i9) - i14;
        } else {
            width = (getWidth() - getPaddingRight()) - i14;
            i10 = (width - this.f5084g1) + i9 + i14;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int paddingTop = ((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2;
            i11 = this.f5086h1;
            i12 = paddingTop - (i11 / 2);
        } else {
            if (gravity == 80) {
                i13 = getHeight() - getPaddingBottom();
                i12 = i13 - this.f5086h1;
                this.f5090j1 = i10;
                this.f5092k1 = i12;
                this.f5095m1 = i13;
                this.f5094l1 = width;
            }
            i12 = getPaddingTop();
            i11 = this.f5086h1;
        }
        i13 = i11 + i12;
        this.f5090j1 = i10;
        this.f5092k1 = i12;
        this.f5095m1 = i13;
        this.f5094l1 = width;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i5, int i6) {
        int i7;
        int i8;
        if (this.f5069Y0) {
            if (this.f5099q1 == null) {
                this.f5099q1 = i(this.f5110y);
            }
            if (this.f5100r1 == null) {
                this.f5100r1 = i(this.f5068X0);
            }
        }
        Rect rect = this.f5109x1;
        Drawable drawable = this.f5071a;
        int i9 = 0;
        if (drawable != null) {
            drawable.getPadding(rect);
            i7 = (this.f5071a.getIntrinsicWidth() - rect.left) - rect.right;
            i8 = this.f5071a.getIntrinsicHeight();
        } else {
            i7 = 0;
            i8 = 0;
        }
        this.f5088i1 = Math.max(this.f5069Y0 ? Math.max(this.f5099q1.getWidth(), this.f5100r1.getWidth()) + (this.f5091k * 2) : 0, i7);
        Drawable drawable2 = this.f5081f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            i9 = this.f5081f.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int i10 = rect.left;
        int i11 = rect.right;
        Drawable drawable3 = this.f5071a;
        if (drawable3 != null) {
            Rect d5 = E.d(drawable3);
            i10 = Math.max(i10, d5.left);
            i11 = Math.max(i11, d5.right);
        }
        int max = this.f5096n1 ? Math.max(this.f5093l, (this.f5088i1 * 2) + i10 + i11) : this.f5093l;
        int max2 = Math.max(i9, i8);
        this.f5084g1 = max;
        this.f5086h1 = max2;
        super.onMeasure(i5, i6);
        if (getMeasuredHeight() < max2) {
            setMeasuredDimension(getMeasuredWidthAndState(), max2);
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f5108x : this.f5067W0;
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
            android.view.VelocityTracker r0 = r6.f5078d1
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
            int r0 = r6.f5070Z0
            if (r0 == r1) goto L57
            if (r0 == r2) goto L1e
            goto Lb9
        L1e:
            float r7 = r7.getX()
            int r0 = r6.getThumbScrollRange()
            float r2 = r6.f5074b1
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
            float r0 = r6.f5082f1
            float r0 = r0 + r2
            float r0 = f(r0, r4, r3)
            float r2 = r6.f5082f1
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L56
            r6.f5074b1 = r7
            r6.setThumbPosition(r0)
        L56:
            return r1
        L57:
            float r0 = r7.getX()
            float r3 = r7.getY()
            float r4 = r6.f5074b1
            float r4 = r0 - r4
            float r4 = java.lang.Math.abs(r4)
            int r5 = r6.f5072a1
            float r5 = (float) r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 > 0) goto L7d
            float r4 = r6.f5076c1
            float r4 = r3 - r4
            float r4 = java.lang.Math.abs(r4)
            int r5 = r6.f5072a1
            float r5 = (float) r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto Lb9
        L7d:
            r6.f5070Z0 = r2
            android.view.ViewParent r7 = r6.getParent()
            r7.requestDisallowInterceptTouchEvent(r1)
            r6.f5074b1 = r0
            r6.f5076c1 = r3
            return r1
        L8b:
            int r0 = r6.f5070Z0
            if (r0 != r2) goto L96
            r6.q(r7)
            super.onTouchEvent(r7)
            return r1
        L96:
            r0 = 0
            r6.f5070Z0 = r0
            android.view.VelocityTracker r0 = r6.f5078d1
            r0.clear()
            goto Lb9
        L9f:
            float r0 = r7.getX()
            float r2 = r7.getY()
            boolean r3 = r6.isEnabled()
            if (r3 == 0) goto Lb9
            boolean r3 = r6.h(r0, r2)
            if (r3 == 0) goto Lb9
            r6.f5070Z0 = r1
            r6.f5074b1 = r0
            r6.f5076c1 = r2
        Lb9:
            boolean r7 = super.onTouchEvent(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SwitchCompat.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z5) {
        super.setAllCaps(z5);
        getEmojiTextViewHelper().d(z5);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z5) {
        super.setChecked(z5);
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
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.i.r(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z5) {
        getEmojiTextViewHelper().e(z5);
        setTextOnInternal(this.f5108x);
        setTextOffInternal(this.f5067W0);
        requestLayout();
    }

    protected final void setEnforceSwitchWidth(boolean z5) {
        this.f5096n1 = z5;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(@NonNull InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setShowText(boolean z5) {
        if (this.f5069Y0 != z5) {
            this.f5069Y0 = z5;
            requestLayout();
            if (z5) {
                p();
            }
        }
    }

    public void setSplitTrack(boolean z5) {
        this.f5106w = z5;
        invalidate();
    }

    public void setSwitchMinWidth(int i5) {
        this.f5093l = i5;
        requestLayout();
    }

    public void setSwitchPadding(int i5) {
        this.f5104v = i5;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        if ((this.f5097o1.getTypeface() == null || this.f5097o1.getTypeface().equals(typeface)) && (this.f5097o1.getTypeface() != null || typeface == null)) {
            return;
        }
        this.f5097o1.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            return;
        }
        k();
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            l();
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f5071a;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f5071a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    void setThumbPosition(float f5) {
        this.f5082f1 = f5;
        invalidate();
    }

    public void setThumbResource(int i5) {
        setThumbDrawable(AbstractC2242a.b(getContext(), i5));
    }

    public void setThumbTextPadding(int i5) {
        this.f5091k = i5;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f5073b = colorStateList;
        this.f5077d = true;
        b();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f5075c = mode;
        this.f5079e = true;
        b();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f5081f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f5081f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i5) {
        setTrackDrawable(AbstractC2242a.b(getContext(), i5));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f5083g = colorStateList;
        this.f5087i = true;
        c();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f5085h = mode;
        this.f5089j = true;
        c();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f5071a || drawable == this.f5081f;
    }

    public SwitchCompat(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        this.f5073b = null;
        this.f5075c = null;
        this.f5077d = false;
        this.f5079e = false;
        this.f5083g = null;
        this.f5085h = null;
        this.f5087i = false;
        this.f5089j = false;
        this.f5078d1 = VelocityTracker.obtain();
        this.f5096n1 = true;
        this.f5109x1 = new Rect();
        S.a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.f5097o1 = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        W v5 = W.v(context, attributeSet, n.j.f22109D2, i5, 0);
        W.X.m0(this, context, n.j.f22109D2, attributeSet, v5.r(), i5, 0);
        Drawable g5 = v5.g(n.j.f22124G2);
        this.f5071a = g5;
        if (g5 != null) {
            g5.setCallback(this);
        }
        Drawable g6 = v5.g(n.j.f22169P2);
        this.f5081f = g6;
        if (g6 != null) {
            g6.setCallback(this);
        }
        setTextOnInternal(v5.p(n.j.f22114E2));
        setTextOffInternal(v5.p(n.j.f22119F2));
        this.f5069Y0 = v5.a(n.j.f22129H2, true);
        this.f5091k = v5.f(n.j.f22154M2, 0);
        this.f5093l = v5.f(n.j.f22139J2, 0);
        this.f5104v = v5.f(n.j.f22144K2, 0);
        this.f5106w = v5.a(n.j.f22134I2, false);
        ColorStateList c5 = v5.c(n.j.f22159N2);
        if (c5 != null) {
            this.f5073b = c5;
            this.f5077d = true;
        }
        PorterDuff.Mode e5 = E.e(v5.k(n.j.f22164O2, -1), null);
        if (this.f5075c != e5) {
            this.f5075c = e5;
            this.f5079e = true;
        }
        if (this.f5077d || this.f5079e) {
            b();
        }
        ColorStateList c6 = v5.c(n.j.f22174Q2);
        if (c6 != null) {
            this.f5083g = c6;
            this.f5087i = true;
        }
        PorterDuff.Mode e6 = E.e(v5.k(n.j.f22179R2, -1), null);
        if (this.f5085h != e6) {
            this.f5085h = e6;
            this.f5089j = true;
        }
        if (this.f5087i || this.f5089j) {
            c();
        }
        int n5 = v5.n(n.j.f22149L2, 0);
        if (n5 != 0) {
            m(context, n5);
        }
        AppCompatTextHelper appCompatTextHelper = new AppCompatTextHelper(this);
        this.f5103u1 = appCompatTextHelper;
        appCompatTextHelper.m(attributeSet, i5);
        v5.x();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f5072a1 = viewConfiguration.getScaledTouchSlop();
        this.f5080e1 = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().c(attributeSet, i5);
        refreshDrawableState();
        setChecked(isChecked());
    }
}
