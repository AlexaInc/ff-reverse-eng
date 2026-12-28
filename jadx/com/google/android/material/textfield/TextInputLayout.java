package com.google.android.material.textfield;

import W.AbstractC0393v;
import W.C0352a;
import W.X;
import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.view.autofill.AutofillId;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.C0452h;
import androidx.customview.view.AbsSavedState;
import androidx.transition.C0534c;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import o.AbstractC2242a;
import w4.AbstractC2443a;
import w4.AbstractC2444b;
import w4.AbstractC2445c;
import x4.AbstractC2500a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: f2, reason: collision with root package name */
    private static final int f17842f2 = w4.i.f23515h;

    /* renamed from: g2, reason: collision with root package name */
    private static final int[][] f17843g2 = {new int[]{R.attr.state_pressed}, new int[0]};

    /* renamed from: A1, reason: collision with root package name */
    private int f17844A1;

    /* renamed from: B1, reason: collision with root package name */
    private final Rect f17845B1;

    /* renamed from: C1, reason: collision with root package name */
    private final Rect f17846C1;

    /* renamed from: D1, reason: collision with root package name */
    private final RectF f17847D1;

    /* renamed from: E1, reason: collision with root package name */
    private Typeface f17848E1;

    /* renamed from: F1, reason: collision with root package name */
    private Drawable f17849F1;

    /* renamed from: G1, reason: collision with root package name */
    private int f17850G1;

    /* renamed from: H1, reason: collision with root package name */
    private final LinkedHashSet f17851H1;

    /* renamed from: I1, reason: collision with root package name */
    private Drawable f17852I1;

    /* renamed from: J1, reason: collision with root package name */
    private int f17853J1;

    /* renamed from: K1, reason: collision with root package name */
    private Drawable f17854K1;

    /* renamed from: L1, reason: collision with root package name */
    private ColorStateList f17855L1;

    /* renamed from: M1, reason: collision with root package name */
    private ColorStateList f17856M1;

    /* renamed from: N1, reason: collision with root package name */
    private int f17857N1;

    /* renamed from: O1, reason: collision with root package name */
    private int f17858O1;

    /* renamed from: P1, reason: collision with root package name */
    private int f17859P1;

    /* renamed from: Q1, reason: collision with root package name */
    private ColorStateList f17860Q1;

    /* renamed from: R1, reason: collision with root package name */
    private int f17861R1;

    /* renamed from: S1, reason: collision with root package name */
    private int f17862S1;

    /* renamed from: T1, reason: collision with root package name */
    private int f17863T1;

    /* renamed from: U1, reason: collision with root package name */
    private int f17864U1;

    /* renamed from: V1, reason: collision with root package name */
    private int f17865V1;

    /* renamed from: W0, reason: collision with root package name */
    private int f17866W0;

    /* renamed from: W1, reason: collision with root package name */
    int f17867W1;

    /* renamed from: X0, reason: collision with root package name */
    private CharSequence f17868X0;

    /* renamed from: X1, reason: collision with root package name */
    private boolean f17869X1;

    /* renamed from: Y0, reason: collision with root package name */
    private boolean f17870Y0;

    /* renamed from: Y1, reason: collision with root package name */
    final com.google.android.material.internal.a f17871Y1;

    /* renamed from: Z0, reason: collision with root package name */
    private TextView f17872Z0;

    /* renamed from: Z1, reason: collision with root package name */
    private boolean f17873Z1;

    /* renamed from: a, reason: collision with root package name */
    private final FrameLayout f17874a;

    /* renamed from: a1, reason: collision with root package name */
    private ColorStateList f17875a1;

    /* renamed from: a2, reason: collision with root package name */
    private boolean f17876a2;

    /* renamed from: b, reason: collision with root package name */
    private final A f17877b;

    /* renamed from: b1, reason: collision with root package name */
    private int f17878b1;

    /* renamed from: b2, reason: collision with root package name */
    private ValueAnimator f17879b2;

    /* renamed from: c, reason: collision with root package name */
    private final s f17880c;

    /* renamed from: c1, reason: collision with root package name */
    private C0534c f17881c1;

    /* renamed from: c2, reason: collision with root package name */
    private boolean f17882c2;

    /* renamed from: d, reason: collision with root package name */
    EditText f17883d;

    /* renamed from: d1, reason: collision with root package name */
    private C0534c f17884d1;

    /* renamed from: d2, reason: collision with root package name */
    private boolean f17885d2;

    /* renamed from: e, reason: collision with root package name */
    private CharSequence f17886e;

    /* renamed from: e1, reason: collision with root package name */
    private ColorStateList f17887e1;

    /* renamed from: e2, reason: collision with root package name */
    private boolean f17888e2;

    /* renamed from: f, reason: collision with root package name */
    private int f17889f;

    /* renamed from: f1, reason: collision with root package name */
    private ColorStateList f17890f1;

    /* renamed from: g, reason: collision with root package name */
    private int f17891g;

    /* renamed from: g1, reason: collision with root package name */
    private ColorStateList f17892g1;

    /* renamed from: h, reason: collision with root package name */
    private int f17893h;

    /* renamed from: h1, reason: collision with root package name */
    private ColorStateList f17894h1;

    /* renamed from: i, reason: collision with root package name */
    private int f17895i;

    /* renamed from: i1, reason: collision with root package name */
    private boolean f17896i1;

    /* renamed from: j, reason: collision with root package name */
    private final v f17897j;

    /* renamed from: j1, reason: collision with root package name */
    private CharSequence f17898j1;

    /* renamed from: k, reason: collision with root package name */
    boolean f17899k;

    /* renamed from: k1, reason: collision with root package name */
    private boolean f17900k1;

    /* renamed from: l, reason: collision with root package name */
    private int f17901l;

    /* renamed from: l1, reason: collision with root package name */
    private M4.g f17902l1;

    /* renamed from: m1, reason: collision with root package name */
    private M4.g f17903m1;

    /* renamed from: n1, reason: collision with root package name */
    private StateListDrawable f17904n1;

    /* renamed from: o1, reason: collision with root package name */
    private boolean f17905o1;

    /* renamed from: p1, reason: collision with root package name */
    private M4.g f17906p1;

    /* renamed from: q1, reason: collision with root package name */
    private M4.g f17907q1;

    /* renamed from: r1, reason: collision with root package name */
    private M4.k f17908r1;

    /* renamed from: s1, reason: collision with root package name */
    private boolean f17909s1;

    /* renamed from: t1, reason: collision with root package name */
    private final int f17910t1;

    /* renamed from: u1, reason: collision with root package name */
    private int f17911u1;

    /* renamed from: v, reason: collision with root package name */
    private boolean f17912v;

    /* renamed from: v1, reason: collision with root package name */
    private int f17913v1;

    /* renamed from: w, reason: collision with root package name */
    private e f17914w;

    /* renamed from: w1, reason: collision with root package name */
    private int f17915w1;

    /* renamed from: x, reason: collision with root package name */
    private TextView f17916x;

    /* renamed from: x1, reason: collision with root package name */
    private int f17917x1;

    /* renamed from: y, reason: collision with root package name */
    private int f17918y;

    /* renamed from: y1, reason: collision with root package name */
    private int f17919y1;

    /* renamed from: z1, reason: collision with root package name */
    private int f17920z1;

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: c, reason: collision with root package name */
        CharSequence f17921c;

        /* renamed from: d, reason: collision with root package name */
        boolean f17922d;

        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i5) {
                return new SavedState[i5];
            }
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f17921c) + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            super.writeToParcel(parcel, i5);
            TextUtils.writeToParcel(this.f17921c, parcel, i5);
            parcel.writeInt(this.f17922d ? 1 : 0);
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f17921c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f17922d = parcel.readInt() == 1;
        }
    }

    class a implements TextWatcher {

        /* renamed from: a, reason: collision with root package name */
        int f17923a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ EditText f17924b;

        a(EditText editText) {
            this.f17924b = editText;
            this.f17923a = editText.getLineCount();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout.this.s0(!r0.f17885d2);
            TextInputLayout textInputLayout = TextInputLayout.this;
            if (textInputLayout.f17899k) {
                textInputLayout.i0(editable);
            }
            if (TextInputLayout.this.f17870Y0) {
                TextInputLayout.this.w0(editable);
            }
            int lineCount = this.f17924b.getLineCount();
            int i5 = this.f17923a;
            if (lineCount != i5) {
                if (lineCount < i5) {
                    int D5 = X.D(this.f17924b);
                    int i6 = TextInputLayout.this.f17867W1;
                    if (D5 != i6) {
                        this.f17924b.setMinimumHeight(i6);
                    }
                }
                this.f17923a = lineCount;
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f17880c.h();
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.f17871Y1.c0(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public static class d extends C0352a {

        /* renamed from: d, reason: collision with root package name */
        private final TextInputLayout f17928d;

        public d(TextInputLayout textInputLayout) {
            this.f17928d = textInputLayout;
        }

        @Override // W.C0352a
        public void g(View view, X.I i5) {
            super.g(view, i5);
            EditText editText = this.f17928d.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f17928d.getHint();
            CharSequence error = this.f17928d.getError();
            CharSequence placeholderText = this.f17928d.getPlaceholderText();
            int counterMaxLength = this.f17928d.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.f17928d.getCounterOverflowDescription();
            boolean isEmpty = TextUtils.isEmpty(text);
            boolean isEmpty2 = TextUtils.isEmpty(hint);
            boolean P5 = this.f17928d.P();
            boolean isEmpty3 = TextUtils.isEmpty(error);
            boolean z5 = (isEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
            String charSequence = !isEmpty2 ? hint.toString() : "";
            this.f17928d.f17877b.A(i5);
            if (!isEmpty) {
                i5.G0(text);
            } else if (!TextUtils.isEmpty(charSequence)) {
                i5.G0(charSequence);
                if (!P5 && placeholderText != null) {
                    i5.G0(charSequence + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                i5.G0(placeholderText);
            }
            if (!TextUtils.isEmpty(charSequence)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    i5.u0(charSequence);
                } else {
                    if (!isEmpty) {
                        charSequence = ((Object) text) + ", " + charSequence;
                    }
                    i5.G0(charSequence);
                }
                i5.D0(isEmpty);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            i5.w0(counterMaxLength);
            if (z5) {
                if (isEmpty3) {
                    error = counterOverflowDescription;
                }
                i5.q0(error);
            }
            View t5 = this.f17928d.f17897j.t();
            if (t5 != null) {
                i5.v0(t5);
            }
            this.f17928d.f17880c.m().o(view, i5);
        }

        @Override // W.C0352a
        public void h(View view, AccessibilityEvent accessibilityEvent) {
            super.h(view, accessibilityEvent);
            this.f17928d.f17880c.m().p(view, accessibilityEvent);
        }
    }

    public interface e {
        int a(Editable editable);
    }

    public interface f {
        void a(TextInputLayout textInputLayout);
    }

    public TextInputLayout(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC2443a.f23301X);
    }

    private C0534c A() {
        C0534c c0534c = new C0534c();
        c0534c.g0(H4.d.f(getContext(), AbstractC2443a.f23280C, 87));
        c0534c.i0(H4.d.g(getContext(), AbstractC2443a.f23285H, AbstractC2500a.f24009a));
        return c0534c;
    }

    private boolean B() {
        return this.f17896i1 && !TextUtils.isEmpty(this.f17898j1) && (this.f17902l1 instanceof AbstractC1440h);
    }

    private void C() {
        Iterator it = this.f17851H1.iterator();
        while (it.hasNext()) {
            ((f) it.next()).a(this);
        }
    }

    private void D(Canvas canvas) {
        M4.g gVar;
        if (this.f17907q1 == null || (gVar = this.f17906p1) == null) {
            return;
        }
        gVar.draw(canvas);
        if (this.f17883d.isFocused()) {
            Rect bounds = this.f17907q1.getBounds();
            Rect bounds2 = this.f17906p1.getBounds();
            float x5 = this.f17871Y1.x();
            int centerX = bounds2.centerX();
            bounds.left = AbstractC2500a.c(centerX, bounds2.left, x5);
            bounds.right = AbstractC2500a.c(centerX, bounds2.right, x5);
            this.f17907q1.draw(canvas);
        }
    }

    private void E(Canvas canvas) {
        if (this.f17896i1) {
            this.f17871Y1.l(canvas);
        }
    }

    private void F(boolean z5) {
        ValueAnimator valueAnimator = this.f17879b2;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f17879b2.cancel();
        }
        if (z5 && this.f17876a2) {
            l(0.0f);
        } else {
            this.f17871Y1.c0(0.0f);
        }
        if (B() && ((AbstractC1440h) this.f17902l1).i0()) {
            y();
        }
        this.f17869X1 = true;
        L();
        this.f17877b.l(true);
        this.f17880c.H(true);
    }

    private M4.g G(boolean z5) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(AbstractC2445c.f23359X);
        float f5 = z5 ? dimensionPixelOffset : 0.0f;
        EditText editText = this.f17883d;
        float popupElevation = editText instanceof w ? ((w) editText).getPopupElevation() : getResources().getDimensionPixelOffset(AbstractC2445c.f23382r);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(AbstractC2445c.f23357V);
        M4.k m5 = M4.k.a().A(f5).E(f5).s(dimensionPixelOffset).w(dimensionPixelOffset).m();
        EditText editText2 = this.f17883d;
        M4.g m6 = M4.g.m(getContext(), popupElevation, editText2 instanceof w ? ((w) editText2).getDropDownBackgroundTintList() : null);
        m6.setShapeAppearanceModel(m5);
        m6.W(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        return m6;
    }

    private static Drawable H(M4.g gVar, int i5, int i6, int[][] iArr) {
        return new RippleDrawable(new ColorStateList(iArr, new int[]{C4.a.k(i6, i5, 0.1f), i5}), gVar, gVar);
    }

    private int I(int i5, boolean z5) {
        return i5 + ((z5 || getPrefixText() == null) ? (!z5 || getSuffixText() == null) ? this.f17883d.getCompoundPaddingLeft() : this.f17880c.y() : this.f17877b.c());
    }

    private int J(int i5, boolean z5) {
        return i5 - ((z5 || getSuffixText() == null) ? (!z5 || getPrefixText() == null) ? this.f17883d.getCompoundPaddingRight() : this.f17877b.c() : this.f17880c.y());
    }

    private static Drawable K(Context context, M4.g gVar, int i5, int[][] iArr) {
        int c5 = C4.a.c(context, AbstractC2443a.f23315l, "TextInputLayout");
        M4.g gVar2 = new M4.g(gVar.B());
        int k5 = C4.a.k(i5, c5, 0.1f);
        gVar2.U(new ColorStateList(iArr, new int[]{k5, 0}));
        gVar2.setTint(c5);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{k5, c5});
        M4.g gVar3 = new M4.g(gVar.B());
        gVar3.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, gVar2, gVar3), gVar});
    }

    private void L() {
        TextView textView = this.f17872Z0;
        if (textView == null || !this.f17870Y0) {
            return;
        }
        textView.setText((CharSequence) null);
        androidx.transition.t.a(this.f17874a, this.f17884d1);
        this.f17872Z0.setVisibility(4);
    }

    private boolean Q() {
        if (b0()) {
            return true;
        }
        return this.f17916x != null && this.f17912v;
    }

    private boolean S() {
        return this.f17911u1 == 1 && this.f17883d.getMinLines() <= 1;
    }

    private void T() {
        p();
        p0();
        y0();
        f0();
        k();
        if (this.f17911u1 != 0) {
            r0();
        }
        Z();
    }

    private void U() {
        if (B()) {
            RectF rectF = this.f17847D1;
            this.f17871Y1.o(rectF, this.f17883d.getWidth(), this.f17883d.getGravity());
            if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                return;
            }
            o(rectF);
            rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.f17915w1);
            ((AbstractC1440h) this.f17902l1).l0(rectF);
        }
    }

    private void V() {
        if (!B() || this.f17869X1) {
            return;
        }
        y();
        U();
    }

    private static void W(ViewGroup viewGroup, boolean z5) {
        int childCount = viewGroup.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = viewGroup.getChildAt(i5);
            childAt.setEnabled(z5);
            if (childAt instanceof ViewGroup) {
                W((ViewGroup) childAt, z5);
            }
        }
    }

    private void Y() {
        TextView textView = this.f17872Z0;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    private void Z() {
        EditText editText = this.f17883d;
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i5 = this.f17911u1;
                if (i5 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i5 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    public static /* synthetic */ int b(Editable editable) {
        if (editable != null) {
            return editable.length();
        }
        return 0;
    }

    private boolean c0() {
        return (this.f17880c.G() || ((this.f17880c.A() && M()) || this.f17880c.w() != null)) && this.f17880c.getMeasuredWidth() > 0;
    }

    private boolean d0() {
        return (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) && this.f17877b.getMeasuredWidth() > 0;
    }

    private void e0() {
        if (this.f17872Z0 == null || !this.f17870Y0 || TextUtils.isEmpty(this.f17868X0)) {
            return;
        }
        this.f17872Z0.setText(this.f17868X0);
        androidx.transition.t.a(this.f17874a, this.f17881c1);
        this.f17872Z0.setVisibility(0);
        this.f17872Z0.bringToFront();
        announceForAccessibility(this.f17868X0);
    }

    private void f0() {
        if (this.f17911u1 == 1) {
            if (J4.c.h(getContext())) {
                this.f17913v1 = getResources().getDimensionPixelSize(AbstractC2445c.f23337B);
            } else if (J4.c.g(getContext())) {
                this.f17913v1 = getResources().getDimensionPixelSize(AbstractC2445c.f23336A);
            }
        }
    }

    private void g0(Rect rect) {
        M4.g gVar = this.f17906p1;
        if (gVar != null) {
            int i5 = rect.bottom;
            gVar.setBounds(rect.left, i5 - this.f17917x1, rect.right, i5);
        }
        M4.g gVar2 = this.f17907q1;
        if (gVar2 != null) {
            int i6 = rect.bottom;
            gVar2.setBounds(rect.left, i6 - this.f17919y1, rect.right, i6);
        }
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.f17883d;
        if (!(editText instanceof AutoCompleteTextView) || r.a(editText)) {
            return this.f17902l1;
        }
        int d5 = C4.a.d(this.f17883d, AbstractC2443a.f23310g);
        int i5 = this.f17911u1;
        if (i5 == 2) {
            return K(getContext(), this.f17902l1, d5, f17843g2);
        }
        if (i5 == 1) {
            return H(this.f17902l1, this.f17844A1, d5, f17843g2);
        }
        return null;
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.f17904n1 == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.f17904n1 = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.f17904n1.addState(new int[0], G(false));
        }
        return this.f17904n1;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.f17903m1 == null) {
            this.f17903m1 = G(true);
        }
        return this.f17903m1;
    }

    private void h0() {
        if (this.f17916x != null) {
            EditText editText = this.f17883d;
            i0(editText == null ? null : editText.getText());
        }
    }

    private void j() {
        TextView textView = this.f17872Z0;
        if (textView != null) {
            this.f17874a.addView(textView);
            this.f17872Z0.setVisibility(0);
        }
    }

    private static void j0(Context context, TextView textView, int i5, int i6, boolean z5) {
        textView.setContentDescription(context.getString(z5 ? w4.h.f23484c : w4.h.f23483b, Integer.valueOf(i5), Integer.valueOf(i6)));
    }

    private void k() {
        if (this.f17883d == null || this.f17911u1 != 1) {
            return;
        }
        if (J4.c.h(getContext())) {
            EditText editText = this.f17883d;
            X.C0(editText, X.H(editText), getResources().getDimensionPixelSize(AbstractC2445c.f23390z), X.G(this.f17883d), getResources().getDimensionPixelSize(AbstractC2445c.f23389y));
        } else if (J4.c.g(getContext())) {
            EditText editText2 = this.f17883d;
            X.C0(editText2, X.H(editText2), getResources().getDimensionPixelSize(AbstractC2445c.f23388x), X.G(this.f17883d), getResources().getDimensionPixelSize(AbstractC2445c.f23387w));
        }
    }

    private void k0() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.f17916x;
        if (textView != null) {
            a0(textView, this.f17912v ? this.f17918y : this.f17866W0);
            if (!this.f17912v && (colorStateList2 = this.f17887e1) != null) {
                this.f17916x.setTextColor(colorStateList2);
            }
            if (!this.f17912v || (colorStateList = this.f17890f1) == null) {
                return;
            }
            this.f17916x.setTextColor(colorStateList);
        }
    }

    private void l0() {
        Drawable textCursorDrawable;
        Drawable textCursorDrawable2;
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f17892g1;
        if (colorStateList2 == null) {
            colorStateList2 = C4.a.h(getContext(), AbstractC2443a.f23309f);
        }
        EditText editText = this.f17883d;
        if (editText != null) {
            textCursorDrawable = editText.getTextCursorDrawable();
            if (textCursorDrawable == null) {
                return;
            }
            textCursorDrawable2 = this.f17883d.getTextCursorDrawable();
            Drawable mutate = N.a.r(textCursorDrawable2).mutate();
            if (Q() && (colorStateList = this.f17894h1) != null) {
                colorStateList2 = colorStateList;
            }
            N.a.o(mutate, colorStateList2);
        }
    }

    private void m() {
        M4.g gVar = this.f17902l1;
        if (gVar == null) {
            return;
        }
        M4.k B5 = gVar.B();
        M4.k kVar = this.f17908r1;
        if (B5 != kVar) {
            this.f17902l1.setShapeAppearanceModel(kVar);
        }
        if (w()) {
            this.f17902l1.Y(this.f17915w1, this.f17920z1);
        }
        int q5 = q();
        this.f17844A1 = q5;
        this.f17902l1.U(ColorStateList.valueOf(q5));
        n();
        p0();
    }

    private void n() {
        if (this.f17906p1 == null || this.f17907q1 == null) {
            return;
        }
        if (x()) {
            this.f17906p1.U(this.f17883d.isFocused() ? ColorStateList.valueOf(this.f17857N1) : ColorStateList.valueOf(this.f17920z1));
            this.f17907q1.U(ColorStateList.valueOf(this.f17920z1));
        }
        invalidate();
    }

    private void o(RectF rectF) {
        float f5 = rectF.left;
        int i5 = this.f17910t1;
        rectF.left = f5 - i5;
        rectF.right += i5;
    }

    private void o0() {
        X.s0(this.f17883d, getEditTextBoxBackground());
    }

    private void p() {
        int i5 = this.f17911u1;
        if (i5 == 0) {
            this.f17902l1 = null;
            this.f17906p1 = null;
            this.f17907q1 = null;
            return;
        }
        if (i5 == 1) {
            this.f17902l1 = new M4.g(this.f17908r1);
            this.f17906p1 = new M4.g();
            this.f17907q1 = new M4.g();
        } else {
            if (i5 != 2) {
                throw new IllegalArgumentException(this.f17911u1 + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            if (!this.f17896i1 || (this.f17902l1 instanceof AbstractC1440h)) {
                this.f17902l1 = new M4.g(this.f17908r1);
            } else {
                this.f17902l1 = AbstractC1440h.g0(this.f17908r1);
            }
            this.f17906p1 = null;
            this.f17907q1 = null;
        }
    }

    private int q() {
        return this.f17911u1 == 1 ? C4.a.j(C4.a.e(this, AbstractC2443a.f23315l, 0), this.f17844A1) : this.f17844A1;
    }

    private boolean q0() {
        int max;
        if (this.f17883d == null || this.f17883d.getMeasuredHeight() >= (max = Math.max(this.f17880c.getMeasuredHeight(), this.f17877b.getMeasuredHeight()))) {
            return false;
        }
        this.f17883d.setMinimumHeight(max);
        return true;
    }

    private Rect r(Rect rect) {
        if (this.f17883d == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.f17846C1;
        boolean h5 = com.google.android.material.internal.v.h(this);
        rect2.bottom = rect.bottom;
        int i5 = this.f17911u1;
        if (i5 == 1) {
            rect2.left = I(rect.left, h5);
            rect2.top = rect.top + this.f17913v1;
            rect2.right = J(rect.right, h5);
            return rect2;
        }
        if (i5 != 2) {
            rect2.left = I(rect.left, h5);
            rect2.top = getPaddingTop();
            rect2.right = J(rect.right, h5);
            return rect2;
        }
        rect2.left = rect.left + this.f17883d.getPaddingLeft();
        rect2.top = rect.top - v();
        rect2.right = rect.right - this.f17883d.getPaddingRight();
        return rect2;
    }

    private void r0() {
        if (this.f17911u1 != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f17874a.getLayoutParams();
            int v5 = v();
            if (v5 != layoutParams.topMargin) {
                layoutParams.topMargin = v5;
                this.f17874a.requestLayout();
            }
        }
    }

    private int s(Rect rect, Rect rect2, float f5) {
        return S() ? (int) (rect2.top + f5) : rect.bottom - this.f17883d.getCompoundPaddingBottom();
    }

    private void setEditText(EditText editText) {
        if (this.f17883d != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f17883d = editText;
        int i5 = this.f17889f;
        if (i5 != -1) {
            setMinEms(i5);
        } else {
            setMinWidth(this.f17893h);
        }
        int i6 = this.f17891g;
        if (i6 != -1) {
            setMaxEms(i6);
        } else {
            setMaxWidth(this.f17895i);
        }
        this.f17905o1 = false;
        T();
        setTextInputAccessibilityDelegate(new d(this));
        this.f17871Y1.i0(this.f17883d.getTypeface());
        this.f17871Y1.a0(this.f17883d.getTextSize());
        int i7 = Build.VERSION.SDK_INT;
        this.f17871Y1.X(this.f17883d.getLetterSpacing());
        int gravity = this.f17883d.getGravity();
        this.f17871Y1.S((gravity & (-113)) | 48);
        this.f17871Y1.Z(gravity);
        this.f17867W1 = X.D(editText);
        this.f17883d.addTextChangedListener(new a(editText));
        if (this.f17855L1 == null) {
            this.f17855L1 = this.f17883d.getHintTextColors();
        }
        if (this.f17896i1) {
            if (TextUtils.isEmpty(this.f17898j1)) {
                CharSequence hint = this.f17883d.getHint();
                this.f17886e = hint;
                setHint(hint);
                this.f17883d.setHint((CharSequence) null);
            }
            this.f17900k1 = true;
        }
        if (i7 >= 29) {
            l0();
        }
        if (this.f17916x != null) {
            i0(this.f17883d.getText());
        }
        n0();
        this.f17897j.f();
        this.f17877b.bringToFront();
        this.f17880c.bringToFront();
        C();
        this.f17880c.x0();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        t0(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f17898j1)) {
            return;
        }
        this.f17898j1 = charSequence;
        this.f17871Y1.g0(charSequence);
        if (this.f17869X1) {
            return;
        }
        U();
    }

    private void setPlaceholderTextEnabled(boolean z5) {
        if (this.f17870Y0 == z5) {
            return;
        }
        if (z5) {
            j();
        } else {
            Y();
            this.f17872Z0 = null;
        }
        this.f17870Y0 = z5;
    }

    private int t(Rect rect, float f5) {
        return S() ? (int) (rect.centerY() - (f5 / 2.0f)) : rect.top + this.f17883d.getCompoundPaddingTop();
    }

    private void t0(boolean z5, boolean z6) {
        ColorStateList colorStateList;
        TextView textView;
        boolean isEnabled = isEnabled();
        EditText editText = this.f17883d;
        boolean z7 = false;
        boolean z8 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f17883d;
        if (editText2 != null && editText2.hasFocus()) {
            z7 = true;
        }
        ColorStateList colorStateList2 = this.f17855L1;
        if (colorStateList2 != null) {
            this.f17871Y1.M(colorStateList2);
        }
        if (!isEnabled) {
            ColorStateList colorStateList3 = this.f17855L1;
            this.f17871Y1.M(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f17865V1) : this.f17865V1));
        } else if (b0()) {
            this.f17871Y1.M(this.f17897j.r());
        } else if (this.f17912v && (textView = this.f17916x) != null) {
            this.f17871Y1.M(textView.getTextColors());
        } else if (z7 && (colorStateList = this.f17856M1) != null) {
            this.f17871Y1.R(colorStateList);
        }
        if (z8 || !this.f17873Z1 || (isEnabled() && z7)) {
            if (z6 || this.f17869X1) {
                z(z5);
                return;
            }
            return;
        }
        if (z6 || !this.f17869X1) {
            F(z5);
        }
    }

    private Rect u(Rect rect) {
        if (this.f17883d == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.f17846C1;
        float w5 = this.f17871Y1.w();
        rect2.left = rect.left + this.f17883d.getCompoundPaddingLeft();
        rect2.top = t(rect, w5);
        rect2.right = rect.right - this.f17883d.getCompoundPaddingRight();
        rect2.bottom = s(rect, rect2, w5);
        return rect2;
    }

    private void u0() {
        EditText editText;
        if (this.f17872Z0 == null || (editText = this.f17883d) == null) {
            return;
        }
        this.f17872Z0.setGravity(editText.getGravity());
        this.f17872Z0.setPadding(this.f17883d.getCompoundPaddingLeft(), this.f17883d.getCompoundPaddingTop(), this.f17883d.getCompoundPaddingRight(), this.f17883d.getCompoundPaddingBottom());
    }

    private int v() {
        float q5;
        if (!this.f17896i1) {
            return 0;
        }
        int i5 = this.f17911u1;
        if (i5 == 0) {
            q5 = this.f17871Y1.q();
        } else {
            if (i5 != 2) {
                return 0;
            }
            q5 = this.f17871Y1.q() / 2.0f;
        }
        return (int) q5;
    }

    private void v0() {
        EditText editText = this.f17883d;
        w0(editText == null ? null : editText.getText());
    }

    private boolean w() {
        return this.f17911u1 == 2 && x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w0(Editable editable) {
        if (this.f17914w.a(editable) != 0 || this.f17869X1) {
            L();
        } else {
            e0();
        }
    }

    private boolean x() {
        return this.f17915w1 > -1 && this.f17920z1 != 0;
    }

    private void x0(boolean z5, boolean z6) {
        int defaultColor = this.f17860Q1.getDefaultColor();
        int colorForState = this.f17860Q1.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f17860Q1.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z5) {
            this.f17920z1 = colorForState2;
        } else if (z6) {
            this.f17920z1 = colorForState;
        } else {
            this.f17920z1 = defaultColor;
        }
    }

    private void y() {
        if (B()) {
            ((AbstractC1440h) this.f17902l1).j0();
        }
    }

    private void z(boolean z5) {
        ValueAnimator valueAnimator = this.f17879b2;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f17879b2.cancel();
        }
        if (z5 && this.f17876a2) {
            l(1.0f);
        } else {
            this.f17871Y1.c0(1.0f);
        }
        this.f17869X1 = false;
        if (B()) {
            U();
        }
        v0();
        this.f17877b.l(false);
        this.f17880c.H(false);
    }

    public boolean M() {
        return this.f17880c.F();
    }

    public boolean N() {
        return this.f17897j.A();
    }

    public boolean O() {
        return this.f17897j.B();
    }

    final boolean P() {
        return this.f17869X1;
    }

    public boolean R() {
        return this.f17900k1;
    }

    public void X() {
        this.f17877b.m();
    }

    void a0(TextView textView, int i5) {
        try {
            androidx.core.widget.i.o(textView, i5);
        } catch (Exception unused) {
        }
        if (Build.VERSION.SDK_INT >= 23) {
            if (textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
            androidx.core.widget.i.o(textView, w4.i.f23508a);
            textView.setTextColor(androidx.core.content.b.d(getContext(), AbstractC2444b.f23330a));
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i5, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i5, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.f17874a.addView(view, layoutParams2);
        this.f17874a.setLayoutParams(layoutParams);
        r0();
        setEditText((EditText) view);
    }

    boolean b0() {
        return this.f17897j.l();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i5) {
        AutofillId autofillId;
        ViewStructure newChild;
        EditText editText = this.f17883d;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i5);
            return;
        }
        if (this.f17886e != null) {
            boolean z5 = this.f17900k1;
            this.f17900k1 = false;
            CharSequence hint = editText.getHint();
            this.f17883d.setHint(this.f17886e);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i5);
                return;
            } finally {
                this.f17883d.setHint(hint);
                this.f17900k1 = z5;
            }
        }
        autofillId = getAutofillId();
        viewStructure.setAutofillId(autofillId);
        onProvideAutofillStructure(viewStructure, i5);
        onProvideAutofillVirtualStructure(viewStructure, i5);
        viewStructure.setChildCount(this.f17874a.getChildCount());
        for (int i6 = 0; i6 < this.f17874a.getChildCount(); i6++) {
            View childAt = this.f17874a.getChildAt(i6);
            newChild = viewStructure.newChild(i6);
            childAt.dispatchProvideAutofillStructure(newChild, i5);
            if (childAt == this.f17883d) {
                newChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.f17885d2 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f17885d2 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        E(canvas);
        D(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f17882c2) {
            return;
        }
        this.f17882c2 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        com.google.android.material.internal.a aVar = this.f17871Y1;
        boolean f02 = aVar != null ? aVar.f0(drawableState) : false;
        if (this.f17883d != null) {
            s0(X.T(this) && isEnabled());
        }
        n0();
        y0();
        if (f02) {
            invalidate();
        }
        this.f17882c2 = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f17883d;
        return editText != null ? editText.getBaseline() + getPaddingTop() + v() : super.getBaseline();
    }

    @NonNull
    M4.g getBoxBackground() {
        int i5 = this.f17911u1;
        if (i5 == 1 || i5 == 2) {
            return this.f17902l1;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f17844A1;
    }

    public int getBoxBackgroundMode() {
        return this.f17911u1;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f17913v1;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return com.google.android.material.internal.v.h(this) ? this.f17908r1.j().a(this.f17847D1) : this.f17908r1.l().a(this.f17847D1);
    }

    public float getBoxCornerRadiusBottomStart() {
        return com.google.android.material.internal.v.h(this) ? this.f17908r1.l().a(this.f17847D1) : this.f17908r1.j().a(this.f17847D1);
    }

    public float getBoxCornerRadiusTopEnd() {
        return com.google.android.material.internal.v.h(this) ? this.f17908r1.r().a(this.f17847D1) : this.f17908r1.t().a(this.f17847D1);
    }

    public float getBoxCornerRadiusTopStart() {
        return com.google.android.material.internal.v.h(this) ? this.f17908r1.t().a(this.f17847D1) : this.f17908r1.r().a(this.f17847D1);
    }

    public int getBoxStrokeColor() {
        return this.f17859P1;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f17860Q1;
    }

    public int getBoxStrokeWidth() {
        return this.f17917x1;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f17919y1;
    }

    public int getCounterMaxLength() {
        return this.f17901l;
    }

    CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.f17899k && this.f17912v && (textView = this.f17916x) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f17890f1;
    }

    public ColorStateList getCounterTextColor() {
        return this.f17887e1;
    }

    public ColorStateList getCursorColor() {
        return this.f17892g1;
    }

    public ColorStateList getCursorErrorColor() {
        return this.f17894h1;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f17855L1;
    }

    public EditText getEditText() {
        return this.f17883d;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f17880c.l();
    }

    public Drawable getEndIconDrawable() {
        return this.f17880c.n();
    }

    public int getEndIconMinSize() {
        return this.f17880c.o();
    }

    public int getEndIconMode() {
        return this.f17880c.p();
    }

    @NonNull
    public ImageView.ScaleType getEndIconScaleType() {
        return this.f17880c.q();
    }

    @NonNull
    CheckableImageButton getEndIconView() {
        return this.f17880c.r();
    }

    public CharSequence getError() {
        if (this.f17897j.A()) {
            return this.f17897j.p();
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f17897j.n();
    }

    public CharSequence getErrorContentDescription() {
        return this.f17897j.o();
    }

    public int getErrorCurrentTextColors() {
        return this.f17897j.q();
    }

    public Drawable getErrorIconDrawable() {
        return this.f17880c.s();
    }

    public CharSequence getHelperText() {
        if (this.f17897j.B()) {
            return this.f17897j.s();
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        return this.f17897j.u();
    }

    public CharSequence getHint() {
        if (this.f17896i1) {
            return this.f17898j1;
        }
        return null;
    }

    final float getHintCollapsedTextHeight() {
        return this.f17871Y1.q();
    }

    final int getHintCurrentCollapsedTextColor() {
        return this.f17871Y1.t();
    }

    public ColorStateList getHintTextColor() {
        return this.f17856M1;
    }

    @NonNull
    public e getLengthCounter() {
        return this.f17914w;
    }

    public int getMaxEms() {
        return this.f17891g;
    }

    public int getMaxWidth() {
        return this.f17895i;
    }

    public int getMinEms() {
        return this.f17889f;
    }

    public int getMinWidth() {
        return this.f17893h;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f17880c.u();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f17880c.v();
    }

    public CharSequence getPlaceholderText() {
        if (this.f17870Y0) {
            return this.f17868X0;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f17878b1;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f17875a1;
    }

    public CharSequence getPrefixText() {
        return this.f17877b.a();
    }

    public ColorStateList getPrefixTextColor() {
        return this.f17877b.b();
    }

    @NonNull
    public TextView getPrefixTextView() {
        return this.f17877b.d();
    }

    @NonNull
    public M4.k getShapeAppearanceModel() {
        return this.f17908r1;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f17877b.e();
    }

    public Drawable getStartIconDrawable() {
        return this.f17877b.f();
    }

    public int getStartIconMinSize() {
        return this.f17877b.g();
    }

    @NonNull
    public ImageView.ScaleType getStartIconScaleType() {
        return this.f17877b.h();
    }

    public CharSequence getSuffixText() {
        return this.f17880c.w();
    }

    public ColorStateList getSuffixTextColor() {
        return this.f17880c.x();
    }

    @NonNull
    public TextView getSuffixTextView() {
        return this.f17880c.z();
    }

    public Typeface getTypeface() {
        return this.f17848E1;
    }

    public void i(f fVar) {
        this.f17851H1.add(fVar);
        if (this.f17883d != null) {
            fVar.a(this);
        }
    }

    void i0(Editable editable) {
        int a5 = this.f17914w.a(editable);
        boolean z5 = this.f17912v;
        int i5 = this.f17901l;
        if (i5 == -1) {
            this.f17916x.setText(String.valueOf(a5));
            this.f17916x.setContentDescription(null);
            this.f17912v = false;
        } else {
            this.f17912v = a5 > i5;
            j0(getContext(), this.f17916x, a5, this.f17901l, this.f17912v);
            if (z5 != this.f17912v) {
                k0();
            }
            this.f17916x.setText(U.a.c().j(getContext().getString(w4.h.f23485d, Integer.valueOf(a5), Integer.valueOf(this.f17901l))));
        }
        if (this.f17883d == null || z5 == this.f17912v) {
            return;
        }
        s0(false);
        y0();
        n0();
    }

    void l(float f5) {
        if (this.f17871Y1.x() == f5) {
            return;
        }
        if (this.f17879b2 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f17879b2 = valueAnimator;
            valueAnimator.setInterpolator(H4.d.g(getContext(), AbstractC2443a.f23284G, AbstractC2500a.f24010b));
            this.f17879b2.setDuration(H4.d.f(getContext(), AbstractC2443a.f23279B, 167));
            this.f17879b2.addUpdateListener(new c());
        }
        this.f17879b2.setFloatValues(this.f17871Y1.x(), f5);
        this.f17879b2.start();
    }

    boolean m0() {
        boolean z5;
        if (this.f17883d == null) {
            return false;
        }
        boolean z6 = true;
        if (d0()) {
            int measuredWidth = this.f17877b.getMeasuredWidth() - this.f17883d.getPaddingLeft();
            if (this.f17849F1 == null || this.f17850G1 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.f17849F1 = colorDrawable;
                this.f17850G1 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] a5 = androidx.core.widget.i.a(this.f17883d);
            Drawable drawable = a5[0];
            Drawable drawable2 = this.f17849F1;
            if (drawable != drawable2) {
                androidx.core.widget.i.i(this.f17883d, drawable2, a5[1], a5[2], a5[3]);
                z5 = true;
            }
            z5 = false;
        } else {
            if (this.f17849F1 != null) {
                Drawable[] a6 = androidx.core.widget.i.a(this.f17883d);
                androidx.core.widget.i.i(this.f17883d, null, a6[1], a6[2], a6[3]);
                this.f17849F1 = null;
                z5 = true;
            }
            z5 = false;
        }
        if (c0()) {
            int measuredWidth2 = this.f17880c.z().getMeasuredWidth() - this.f17883d.getPaddingRight();
            CheckableImageButton k5 = this.f17880c.k();
            if (k5 != null) {
                measuredWidth2 = measuredWidth2 + k5.getMeasuredWidth() + AbstractC0393v.b((ViewGroup.MarginLayoutParams) k5.getLayoutParams());
            }
            Drawable[] a7 = androidx.core.widget.i.a(this.f17883d);
            Drawable drawable3 = this.f17852I1;
            if (drawable3 != null && this.f17853J1 != measuredWidth2) {
                this.f17853J1 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                androidx.core.widget.i.i(this.f17883d, a7[0], a7[1], this.f17852I1, a7[3]);
                return true;
            }
            if (drawable3 == null) {
                ColorDrawable colorDrawable2 = new ColorDrawable();
                this.f17852I1 = colorDrawable2;
                this.f17853J1 = measuredWidth2;
                colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
            }
            Drawable drawable4 = a7[2];
            Drawable drawable5 = this.f17852I1;
            if (drawable4 != drawable5) {
                this.f17854K1 = drawable4;
                androidx.core.widget.i.i(this.f17883d, a7[0], a7[1], drawable5, a7[3]);
                return true;
            }
        } else if (this.f17852I1 != null) {
            Drawable[] a8 = androidx.core.widget.i.a(this.f17883d);
            if (a8[2] == this.f17852I1) {
                androidx.core.widget.i.i(this.f17883d, a8[0], a8[1], this.f17854K1, a8[3]);
            } else {
                z6 = z5;
            }
            this.f17852I1 = null;
            return z6;
        }
        return z5;
    }

    void n0() {
        Drawable background;
        TextView textView;
        EditText editText = this.f17883d;
        if (editText == null || this.f17911u1 != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (androidx.appcompat.widget.E.a(background)) {
            background = background.mutate();
        }
        if (b0()) {
            background.setColorFilter(C0452h.e(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.f17912v && (textView = this.f17916x) != null) {
            background.setColorFilter(C0452h.e(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            N.a.c(background);
            this.f17883d.refreshDrawableState();
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f17871Y1.H(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f17880c.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.f17888e2 = false;
        boolean q02 = q0();
        boolean m02 = m0();
        if (q02 || m02) {
            this.f17883d.post(new Runnable() { // from class: com.google.android.material.textfield.L
                @Override // java.lang.Runnable
                public final void run() {
                    TextInputLayout.this.f17883d.requestLayout();
                }
            });
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        super.onLayout(z5, i5, i6, i7, i8);
        EditText editText = this.f17883d;
        if (editText != null) {
            Rect rect = this.f17845B1;
            com.google.android.material.internal.b.a(this, editText, rect);
            g0(rect);
            if (this.f17896i1) {
                this.f17871Y1.a0(this.f17883d.getTextSize());
                int gravity = this.f17883d.getGravity();
                this.f17871Y1.S((gravity & (-113)) | 48);
                this.f17871Y1.Z(gravity);
                this.f17871Y1.O(r(rect));
                this.f17871Y1.W(u(rect));
                this.f17871Y1.J();
                if (!B() || this.f17869X1) {
                    return;
                }
                U();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i5, int i6) {
        super.onMeasure(i5, i6);
        if (!this.f17888e2) {
            this.f17880c.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.f17888e2 = true;
        }
        u0();
        this.f17880c.x0();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.i());
        setError(savedState.f17921c);
        if (savedState.f17922d) {
            post(new b());
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onRtlPropertiesChanged(int i5) {
        super.onRtlPropertiesChanged(i5);
        boolean z5 = i5 == 1;
        if (z5 != this.f17909s1) {
            float a5 = this.f17908r1.r().a(this.f17847D1);
            float a6 = this.f17908r1.t().a(this.f17847D1);
            M4.k m5 = M4.k.a().z(this.f17908r1.s()).D(this.f17908r1.q()).r(this.f17908r1.k()).v(this.f17908r1.i()).A(a6).E(a5).s(this.f17908r1.l().a(this.f17847D1)).w(this.f17908r1.j().a(this.f17847D1)).m();
            this.f17909s1 = z5;
            setShapeAppearanceModel(m5);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (b0()) {
            savedState.f17921c = getError();
        }
        savedState.f17922d = this.f17880c.E();
        return savedState;
    }

    void p0() {
        EditText editText = this.f17883d;
        if (editText == null || this.f17902l1 == null) {
            return;
        }
        if ((this.f17905o1 || editText.getBackground() == null) && this.f17911u1 != 0) {
            o0();
            this.f17905o1 = true;
        }
    }

    void s0(boolean z5) {
        t0(z5, false);
    }

    public void setBoxBackgroundColor(int i5) {
        if (this.f17844A1 != i5) {
            this.f17844A1 = i5;
            this.f17861R1 = i5;
            this.f17863T1 = i5;
            this.f17864U1 = i5;
            m();
        }
    }

    public void setBoxBackgroundColorResource(int i5) {
        setBoxBackgroundColor(androidx.core.content.b.d(getContext(), i5));
    }

    public void setBoxBackgroundColorStateList(@NonNull ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f17861R1 = defaultColor;
        this.f17844A1 = defaultColor;
        this.f17862S1 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f17863T1 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.f17864U1 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        m();
    }

    public void setBoxBackgroundMode(int i5) {
        if (i5 == this.f17911u1) {
            return;
        }
        this.f17911u1 = i5;
        if (this.f17883d != null) {
            T();
        }
    }

    public void setBoxCollapsedPaddingTop(int i5) {
        this.f17913v1 = i5;
    }

    public void setBoxCornerFamily(int i5) {
        this.f17908r1 = this.f17908r1.v().y(i5, this.f17908r1.r()).C(i5, this.f17908r1.t()).q(i5, this.f17908r1.j()).u(i5, this.f17908r1.l()).m();
        m();
    }

    public void setBoxStrokeColor(int i5) {
        if (this.f17859P1 != i5) {
            this.f17859P1 = i5;
            y0();
        }
    }

    public void setBoxStrokeColorStateList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f17857N1 = colorStateList.getDefaultColor();
            this.f17865V1 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f17858O1 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f17859P1 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f17859P1 != colorStateList.getDefaultColor()) {
            this.f17859P1 = colorStateList.getDefaultColor();
        }
        y0();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f17860Q1 != colorStateList) {
            this.f17860Q1 = colorStateList;
            y0();
        }
    }

    public void setBoxStrokeWidth(int i5) {
        this.f17917x1 = i5;
        y0();
    }

    public void setBoxStrokeWidthFocused(int i5) {
        this.f17919y1 = i5;
        y0();
    }

    public void setBoxStrokeWidthFocusedResource(int i5) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i5));
    }

    public void setBoxStrokeWidthResource(int i5) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i5));
    }

    public void setCounterEnabled(boolean z5) {
        if (this.f17899k != z5) {
            if (z5) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.f17916x = appCompatTextView;
                appCompatTextView.setId(w4.e.f23413M);
                Typeface typeface = this.f17848E1;
                if (typeface != null) {
                    this.f17916x.setTypeface(typeface);
                }
                this.f17916x.setMaxLines(1);
                this.f17897j.e(this.f17916x, 2);
                AbstractC0393v.d((ViewGroup.MarginLayoutParams) this.f17916x.getLayoutParams(), getResources().getDimensionPixelOffset(AbstractC2445c.f23367c0));
                k0();
                h0();
            } else {
                this.f17897j.C(this.f17916x, 2);
                this.f17916x = null;
            }
            this.f17899k = z5;
        }
    }

    public void setCounterMaxLength(int i5) {
        if (this.f17901l != i5) {
            if (i5 > 0) {
                this.f17901l = i5;
            } else {
                this.f17901l = -1;
            }
            if (this.f17899k) {
                h0();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i5) {
        if (this.f17918y != i5) {
            this.f17918y = i5;
            k0();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f17890f1 != colorStateList) {
            this.f17890f1 = colorStateList;
            k0();
        }
    }

    public void setCounterTextAppearance(int i5) {
        if (this.f17866W0 != i5) {
            this.f17866W0 = i5;
            k0();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f17887e1 != colorStateList) {
            this.f17887e1 = colorStateList;
            k0();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.f17892g1 != colorStateList) {
            this.f17892g1 = colorStateList;
            l0();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.f17894h1 != colorStateList) {
            this.f17894h1 = colorStateList;
            if (Q()) {
                l0();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f17855L1 = colorStateList;
        this.f17856M1 = colorStateList;
        if (this.f17883d != null) {
            s0(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z5) {
        W(this, z5);
        super.setEnabled(z5);
    }

    public void setEndIconActivated(boolean z5) {
        this.f17880c.N(z5);
    }

    public void setEndIconCheckable(boolean z5) {
        this.f17880c.O(z5);
    }

    public void setEndIconContentDescription(int i5) {
        this.f17880c.P(i5);
    }

    public void setEndIconDrawable(int i5) {
        this.f17880c.R(i5);
    }

    public void setEndIconMinSize(int i5) {
        this.f17880c.T(i5);
    }

    public void setEndIconMode(int i5) {
        this.f17880c.U(i5);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        this.f17880c.V(onClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f17880c.W(onLongClickListener);
    }

    public void setEndIconScaleType(@NonNull ImageView.ScaleType scaleType) {
        this.f17880c.X(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        this.f17880c.Y(colorStateList);
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        this.f17880c.Z(mode);
    }

    public void setEndIconVisible(boolean z5) {
        this.f17880c.a0(z5);
    }

    public void setError(CharSequence charSequence) {
        if (!this.f17897j.A()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.f17897j.w();
        } else {
            this.f17897j.Q(charSequence);
        }
    }

    public void setErrorAccessibilityLiveRegion(int i5) {
        this.f17897j.E(i5);
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        this.f17897j.F(charSequence);
    }

    public void setErrorEnabled(boolean z5) {
        this.f17897j.G(z5);
    }

    public void setErrorIconDrawable(int i5) {
        this.f17880c.b0(i5);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        this.f17880c.d0(onClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f17880c.e0(onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.f17880c.f0(colorStateList);
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        this.f17880c.g0(mode);
    }

    public void setErrorTextAppearance(int i5) {
        this.f17897j.H(i5);
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        this.f17897j.I(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z5) {
        if (this.f17873Z1 != z5) {
            this.f17873Z1 = z5;
            s0(false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (O()) {
                setHelperTextEnabled(false);
            }
        } else {
            if (!O()) {
                setHelperTextEnabled(true);
            }
            this.f17897j.R(charSequence);
        }
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        this.f17897j.L(colorStateList);
    }

    public void setHelperTextEnabled(boolean z5) {
        this.f17897j.K(z5);
    }

    public void setHelperTextTextAppearance(int i5) {
        this.f17897j.J(i5);
    }

    public void setHint(CharSequence charSequence) {
        if (this.f17896i1) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z5) {
        this.f17876a2 = z5;
    }

    public void setHintEnabled(boolean z5) {
        if (z5 != this.f17896i1) {
            this.f17896i1 = z5;
            if (z5) {
                CharSequence hint = this.f17883d.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f17898j1)) {
                        setHint(hint);
                    }
                    this.f17883d.setHint((CharSequence) null);
                }
                this.f17900k1 = true;
            } else {
                this.f17900k1 = false;
                if (!TextUtils.isEmpty(this.f17898j1) && TextUtils.isEmpty(this.f17883d.getHint())) {
                    this.f17883d.setHint(this.f17898j1);
                }
                setHintInternal(null);
            }
            if (this.f17883d != null) {
                r0();
            }
        }
    }

    public void setHintTextAppearance(int i5) {
        this.f17871Y1.P(i5);
        this.f17856M1 = this.f17871Y1.p();
        if (this.f17883d != null) {
            s0(false);
            r0();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f17856M1 != colorStateList) {
            if (this.f17855L1 == null) {
                this.f17871Y1.R(colorStateList);
            }
            this.f17856M1 = colorStateList;
            if (this.f17883d != null) {
                s0(false);
            }
        }
    }

    public void setLengthCounter(@NonNull e eVar) {
        this.f17914w = eVar;
    }

    public void setMaxEms(int i5) {
        this.f17891g = i5;
        EditText editText = this.f17883d;
        if (editText == null || i5 == -1) {
            return;
        }
        editText.setMaxEms(i5);
    }

    public void setMaxWidth(int i5) {
        this.f17895i = i5;
        EditText editText = this.f17883d;
        if (editText == null || i5 == -1) {
            return;
        }
        editText.setMaxWidth(i5);
    }

    public void setMaxWidthResource(int i5) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i5));
    }

    public void setMinEms(int i5) {
        this.f17889f = i5;
        EditText editText = this.f17883d;
        if (editText == null || i5 == -1) {
            return;
        }
        editText.setMinEms(i5);
    }

    public void setMinWidth(int i5) {
        this.f17893h = i5;
        EditText editText = this.f17883d;
        if (editText == null || i5 == -1) {
            return;
        }
        editText.setMinWidth(i5);
    }

    public void setMinWidthResource(int i5) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i5));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i5) {
        this.f17880c.i0(i5);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i5) {
        this.f17880c.k0(i5);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z5) {
        this.f17880c.m0(z5);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.f17880c.n0(colorStateList);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.f17880c.o0(mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f17872Z0 == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.f17872Z0 = appCompatTextView;
            appCompatTextView.setId(w4.e.f23416P);
            X.x0(this.f17872Z0, 2);
            C0534c A5 = A();
            this.f17881c1 = A5;
            A5.l0(67L);
            this.f17884d1 = A();
            setPlaceholderTextAppearance(this.f17878b1);
            setPlaceholderTextColor(this.f17875a1);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f17870Y0) {
                setPlaceholderTextEnabled(true);
            }
            this.f17868X0 = charSequence;
        }
        v0();
    }

    public void setPlaceholderTextAppearance(int i5) {
        this.f17878b1 = i5;
        TextView textView = this.f17872Z0;
        if (textView != null) {
            androidx.core.widget.i.o(textView, i5);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f17875a1 != colorStateList) {
            this.f17875a1 = colorStateList;
            TextView textView = this.f17872Z0;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.f17877b.n(charSequence);
    }

    public void setPrefixTextAppearance(int i5) {
        this.f17877b.o(i5);
    }

    public void setPrefixTextColor(@NonNull ColorStateList colorStateList) {
        this.f17877b.p(colorStateList);
    }

    public void setShapeAppearanceModel(@NonNull M4.k kVar) {
        M4.g gVar = this.f17902l1;
        if (gVar == null || gVar.B() == kVar) {
            return;
        }
        this.f17908r1 = kVar;
        m();
    }

    public void setStartIconCheckable(boolean z5) {
        this.f17877b.q(z5);
    }

    public void setStartIconContentDescription(int i5) {
        setStartIconContentDescription(i5 != 0 ? getResources().getText(i5) : null);
    }

    public void setStartIconDrawable(int i5) {
        setStartIconDrawable(i5 != 0 ? AbstractC2242a.b(getContext(), i5) : null);
    }

    public void setStartIconMinSize(int i5) {
        this.f17877b.t(i5);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        this.f17877b.u(onClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f17877b.v(onLongClickListener);
    }

    public void setStartIconScaleType(@NonNull ImageView.ScaleType scaleType) {
        this.f17877b.w(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        this.f17877b.x(colorStateList);
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        this.f17877b.y(mode);
    }

    public void setStartIconVisible(boolean z5) {
        this.f17877b.z(z5);
    }

    public void setSuffixText(CharSequence charSequence) {
        this.f17880c.p0(charSequence);
    }

    public void setSuffixTextAppearance(int i5) {
        this.f17880c.q0(i5);
    }

    public void setSuffixTextColor(@NonNull ColorStateList colorStateList) {
        this.f17880c.r0(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(d dVar) {
        EditText editText = this.f17883d;
        if (editText != null) {
            X.o0(editText, dVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f17848E1) {
            this.f17848E1 = typeface;
            this.f17871Y1.i0(typeface);
            this.f17897j.N(typeface);
            TextView textView = this.f17916x;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    void y0() {
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.f17902l1 == null || this.f17911u1 == 0) {
            return;
        }
        boolean z5 = false;
        boolean z6 = isFocused() || ((editText2 = this.f17883d) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.f17883d) != null && editText.isHovered())) {
            z5 = true;
        }
        if (!isEnabled()) {
            this.f17920z1 = this.f17865V1;
        } else if (b0()) {
            if (this.f17860Q1 != null) {
                x0(z6, z5);
            } else {
                this.f17920z1 = getErrorCurrentTextColors();
            }
        } else if (!this.f17912v || (textView = this.f17916x) == null) {
            if (z6) {
                this.f17920z1 = this.f17859P1;
            } else if (z5) {
                this.f17920z1 = this.f17858O1;
            } else {
                this.f17920z1 = this.f17857N1;
            }
        } else if (this.f17860Q1 != null) {
            x0(z6, z5);
        } else {
            this.f17920z1 = textView.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            l0();
        }
        this.f17880c.I();
        X();
        if (this.f17911u1 == 2) {
            int i5 = this.f17915w1;
            if (z6 && isEnabled()) {
                this.f17915w1 = this.f17919y1;
            } else {
                this.f17915w1 = this.f17917x1;
            }
            if (this.f17915w1 != i5) {
                V();
            }
        }
        if (this.f17911u1 == 1) {
            if (!isEnabled()) {
                this.f17844A1 = this.f17862S1;
            } else if (z5 && !z6) {
                this.f17844A1 = this.f17864U1;
            } else if (z6) {
                this.f17844A1 = this.f17863T1;
            } else {
                this.f17844A1 = this.f17861R1;
            }
        }
        m();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public TextInputLayout(android.content.Context r17, android.util.AttributeSet r18, int r19) {
        /*
            Method dump skipped, instructions count: 881
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        this.f17880c.Q(charSequence);
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.f17880c.S(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f17880c.c0(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f17880c.j0(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f17880c.l0(drawable);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        this.f17877b.r(charSequence);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f17877b.s(drawable);
    }

    public void setHint(int i5) {
        setHint(i5 != 0 ? getResources().getText(i5) : null);
    }
}
