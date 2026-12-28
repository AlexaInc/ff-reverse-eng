package com.google.android.material.datepicker;

import W.C0398x0;
import W.G;
import W.X;
import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0499c;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import o.AbstractC2242a;
import w4.AbstractC2443a;
import w4.AbstractC2445c;
import w4.AbstractC2446d;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class n<S> extends DialogInterfaceOnCancelListenerC0499c {

    /* renamed from: A2, reason: collision with root package name */
    static final Object f17466A2 = "CONFIRM_BUTTON_TAG";

    /* renamed from: B2, reason: collision with root package name */
    static final Object f17467B2 = "CANCEL_BUTTON_TAG";

    /* renamed from: C2, reason: collision with root package name */
    static final Object f17468C2 = "TOGGLE_BUTTON_TAG";

    /* renamed from: W1, reason: collision with root package name */
    private final LinkedHashSet f17469W1 = new LinkedHashSet();

    /* renamed from: X1, reason: collision with root package name */
    private final LinkedHashSet f17470X1 = new LinkedHashSet();

    /* renamed from: Y1, reason: collision with root package name */
    private final LinkedHashSet f17471Y1 = new LinkedHashSet();

    /* renamed from: Z1, reason: collision with root package name */
    private final LinkedHashSet f17472Z1 = new LinkedHashSet();

    /* renamed from: a2, reason: collision with root package name */
    private int f17473a2;

    /* renamed from: b2, reason: collision with root package name */
    private DateSelector f17474b2;

    /* renamed from: c2, reason: collision with root package name */
    private s f17475c2;

    /* renamed from: d2, reason: collision with root package name */
    private CalendarConstraints f17476d2;

    /* renamed from: e2, reason: collision with root package name */
    private DayViewDecorator f17477e2;

    /* renamed from: f2, reason: collision with root package name */
    private l f17478f2;

    /* renamed from: g2, reason: collision with root package name */
    private int f17479g2;

    /* renamed from: h2, reason: collision with root package name */
    private CharSequence f17480h2;

    /* renamed from: i2, reason: collision with root package name */
    private boolean f17481i2;

    /* renamed from: j2, reason: collision with root package name */
    private int f17482j2;

    /* renamed from: k2, reason: collision with root package name */
    private int f17483k2;

    /* renamed from: l2, reason: collision with root package name */
    private CharSequence f17484l2;

    /* renamed from: m2, reason: collision with root package name */
    private int f17485m2;

    /* renamed from: n2, reason: collision with root package name */
    private CharSequence f17486n2;

    /* renamed from: o2, reason: collision with root package name */
    private int f17487o2;

    /* renamed from: p2, reason: collision with root package name */
    private CharSequence f17488p2;

    /* renamed from: q2, reason: collision with root package name */
    private int f17489q2;

    /* renamed from: r2, reason: collision with root package name */
    private CharSequence f17490r2;

    /* renamed from: s2, reason: collision with root package name */
    private TextView f17491s2;

    /* renamed from: t2, reason: collision with root package name */
    private TextView f17492t2;

    /* renamed from: u2, reason: collision with root package name */
    private CheckableImageButton f17493u2;

    /* renamed from: v2, reason: collision with root package name */
    private M4.g f17494v2;

    /* renamed from: w2, reason: collision with root package name */
    private Button f17495w2;

    /* renamed from: x2, reason: collision with root package name */
    private boolean f17496x2;

    /* renamed from: y2, reason: collision with root package name */
    private CharSequence f17497y2;

    /* renamed from: z2, reason: collision with root package name */
    private CharSequence f17498z2;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = n.this.f17469W1.iterator();
            if (!it.hasNext()) {
                n.this.M1();
            } else {
                android.support.v4.media.session.b.a(it.next());
                n.this.k2();
                throw null;
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = n.this.f17470X1.iterator();
            while (it.hasNext()) {
                ((View.OnClickListener) it.next()).onClick(view);
            }
            n.this.M1();
        }
    }

    class c implements G {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f17501a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f17502b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f17503c;

        c(int i5, View view, int i6) {
            this.f17501a = i5;
            this.f17502b = view;
            this.f17503c = i6;
        }

        @Override // W.G
        public C0398x0 a(View view, C0398x0 c0398x0) {
            int i5 = c0398x0.f(C0398x0.o.d()).f1270b;
            if (this.f17501a >= 0) {
                this.f17502b.getLayoutParams().height = this.f17501a + i5;
                View view2 = this.f17502b;
                view2.setLayoutParams(view2.getLayoutParams());
            }
            View view3 = this.f17502b;
            view3.setPadding(view3.getPaddingLeft(), this.f17503c + i5, this.f17502b.getPaddingRight(), this.f17502b.getPaddingBottom());
            return c0398x0;
        }
    }

    class d extends r {
        d() {
        }

        @Override // com.google.android.material.datepicker.r
        public void a() {
            n.this.f17495w2.setEnabled(false);
        }

        @Override // com.google.android.material.datepicker.r
        public void b(Object obj) {
            n nVar = n.this;
            nVar.s2(nVar.i2());
            n.this.f17495w2.setEnabled(n.this.f2().z1());
        }
    }

    public static /* synthetic */ void Y1(n nVar, View view) {
        nVar.f17495w2.setEnabled(nVar.f2().z1());
        nVar.f17493u2.toggle();
        nVar.f17482j2 = nVar.f17482j2 == 1 ? 0 : 1;
        nVar.u2(nVar.f17493u2);
        nVar.r2();
    }

    private static Drawable d2(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, AbstractC2242a.b(context, AbstractC2446d.f23392b));
        stateListDrawable.addState(new int[0], AbstractC2242a.b(context, AbstractC2446d.f23393c));
        return stateListDrawable;
    }

    private void e2(Window window) {
        if (this.f17496x2) {
            return;
        }
        View findViewById = u1().findViewById(w4.e.f23426g);
        com.google.android.material.internal.c.a(window, true, com.google.android.material.internal.v.d(findViewById), null);
        X.B0(findViewById, new c(findViewById.getLayoutParams().height, findViewById, findViewById.getPaddingTop()));
        this.f17496x2 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DateSelector f2() {
        if (this.f17474b2 == null) {
            this.f17474b2 = (DateSelector) s().getParcelable("DATE_SELECTOR_KEY");
        }
        return this.f17474b2;
    }

    private static CharSequence g2(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String[] split = TextUtils.split(String.valueOf(charSequence), "\n");
        return split.length > 1 ? split[0] : charSequence;
    }

    private String h2() {
        return f2().k1(t1());
    }

    private static int j2(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(AbstractC2445c.f23345J);
        int i5 = Month.r().f17368d;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(AbstractC2445c.f23347L) * i5) + ((i5 - 1) * resources.getDimensionPixelOffset(AbstractC2445c.f23351P));
    }

    private int l2(Context context) {
        int i5 = this.f17473a2;
        return i5 != 0 ? i5 : f2().p1(context);
    }

    private void m2(Context context) {
        this.f17493u2.setTag(f17468C2);
        this.f17493u2.setImageDrawable(d2(context));
        this.f17493u2.setChecked(this.f17482j2 != 0);
        X.o0(this.f17493u2, null);
        u2(this.f17493u2);
        this.f17493u2.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                n.Y1(n.this, view);
            }
        });
    }

    static boolean n2(Context context) {
        return q2(context, R.attr.windowFullscreen);
    }

    private boolean o2() {
        return N().getConfiguration().orientation == 2;
    }

    static boolean p2(Context context) {
        return q2(context, AbstractC2443a.f23288K);
    }

    static boolean q2(Context context, int i5) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(J4.b.d(context, AbstractC2443a.f23325v, l.class.getCanonicalName()), new int[]{i5});
        boolean z5 = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        return z5;
    }

    private void r2() {
        int l22 = l2(t1());
        l b22 = l.b2(f2(), l22, this.f17476d2, this.f17477e2);
        this.f17478f2 = b22;
        s sVar = b22;
        if (this.f17482j2 == 1) {
            sVar = o.L1(f2(), l22, this.f17476d2);
        }
        this.f17475c2 = sVar;
        t2();
        s2(i2());
        androidx.fragment.app.z n5 = t().n();
        n5.n(w4.e.f23443x, this.f17475c2);
        n5.i();
        this.f17475c2.J1(new d());
    }

    private void t2() {
        this.f17491s2.setText((this.f17482j2 == 1 && o2()) ? this.f17498z2 : this.f17497y2);
    }

    private void u2(CheckableImageButton checkableImageButton) {
        this.f17493u2.setContentDescription(this.f17482j2 == 1 ? checkableImageButton.getContext().getString(w4.h.f23476I) : checkableImageButton.getContext().getString(w4.h.f23478K));
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0499c, androidx.fragment.app.Fragment
    public final void M0(Bundle bundle) {
        super.M0(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f17473a2);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f17474b2);
        CalendarConstraints.b bVar = new CalendarConstraints.b(this.f17476d2);
        l lVar = this.f17478f2;
        Month W12 = lVar == null ? null : lVar.W1();
        if (W12 != null) {
            bVar.b(W12.f17370f);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", bVar.a());
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f17477e2);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f17479g2);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f17480h2);
        bundle.putInt("INPUT_MODE_KEY", this.f17482j2);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f17483k2);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f17484l2);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f17485m2);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f17486n2);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f17487o2);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f17488p2);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f17489q2);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f17490r2);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0499c, androidx.fragment.app.Fragment
    public void N0() {
        super.N0();
        Window window = U1().getWindow();
        if (this.f17481i2) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f17494v2);
            e2(window);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = N().getDimensionPixelOffset(AbstractC2445c.f23349N);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f17494v2, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new D4.a(U1(), rect));
        }
        r2();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0499c, androidx.fragment.app.Fragment
    public void O0() {
        this.f17475c2.K1();
        super.O0();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0499c
    public final Dialog Q1(Bundle bundle) {
        Dialog dialog = new Dialog(t1(), l2(t1()));
        Context context = dialog.getContext();
        this.f17481i2 = n2(context);
        this.f17494v2 = new M4.g(context, null, AbstractC2443a.f23325v, w4.i.f23524q);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, w4.j.f23608N2, AbstractC2443a.f23325v, w4.i.f23524q);
        int color = obtainStyledAttributes.getColor(w4.j.f23614O2, 0);
        obtainStyledAttributes.recycle();
        this.f17494v2.K(context);
        this.f17494v2.U(ColorStateList.valueOf(color));
        this.f17494v2.T(X.w(dialog.getWindow().getDecorView()));
        return dialog;
    }

    public String i2() {
        return f2().L(u());
    }

    public final Object k2() {
        return f2().W1();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0499c, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.f17471Y1.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0499c, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.f17472Z1.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) W();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0499c, androidx.fragment.app.Fragment
    public final void q0(Bundle bundle) {
        super.q0(bundle);
        if (bundle == null) {
            bundle = s();
        }
        this.f17473a2 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f17474b2 = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f17476d2 = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f17477e2 = (DayViewDecorator) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f17479g2 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f17480h2 = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f17482j2 = bundle.getInt("INPUT_MODE_KEY");
        this.f17483k2 = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f17484l2 = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.f17485m2 = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f17486n2 = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.f17487o2 = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f17488p2 = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.f17489q2 = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f17490r2 = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence charSequence = this.f17480h2;
        if (charSequence == null) {
            charSequence = t1().getResources().getText(this.f17479g2);
        }
        this.f17497y2 = charSequence;
        this.f17498z2 = g2(charSequence);
    }

    void s2(String str) {
        this.f17492t2.setContentDescription(h2());
        this.f17492t2.setText(str);
    }

    @Override // androidx.fragment.app.Fragment
    public final View u0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(this.f17481i2 ? w4.g.f23465r : w4.g.f23464q, viewGroup);
        Context context = inflate.getContext();
        DayViewDecorator dayViewDecorator = this.f17477e2;
        if (dayViewDecorator != null) {
            dayViewDecorator.r(context);
        }
        if (this.f17481i2) {
            inflate.findViewById(w4.e.f23443x).setLayoutParams(new LinearLayout.LayoutParams(j2(context), -2));
        } else {
            inflate.findViewById(w4.e.f23444y).setLayoutParams(new LinearLayout.LayoutParams(j2(context), -1));
        }
        TextView textView = (TextView) inflate.findViewById(w4.e.f23402B);
        this.f17492t2 = textView;
        X.q0(textView, 1);
        this.f17493u2 = (CheckableImageButton) inflate.findViewById(w4.e.f23403C);
        this.f17491s2 = (TextView) inflate.findViewById(w4.e.f23407G);
        m2(context);
        this.f17495w2 = (Button) inflate.findViewById(w4.e.f23423d);
        if (f2().z1()) {
            this.f17495w2.setEnabled(true);
        } else {
            this.f17495w2.setEnabled(false);
        }
        this.f17495w2.setTag(f17466A2);
        CharSequence charSequence = this.f17484l2;
        if (charSequence != null) {
            this.f17495w2.setText(charSequence);
        } else {
            int i5 = this.f17483k2;
            if (i5 != 0) {
                this.f17495w2.setText(i5);
            }
        }
        CharSequence charSequence2 = this.f17486n2;
        if (charSequence2 != null) {
            this.f17495w2.setContentDescription(charSequence2);
        } else if (this.f17485m2 != 0) {
            this.f17495w2.setContentDescription(u().getResources().getText(this.f17485m2));
        }
        this.f17495w2.setOnClickListener(new a());
        Button button = (Button) inflate.findViewById(w4.e.f23420a);
        button.setTag(f17467B2);
        CharSequence charSequence3 = this.f17488p2;
        if (charSequence3 != null) {
            button.setText(charSequence3);
        } else {
            int i6 = this.f17487o2;
            if (i6 != 0) {
                button.setText(i6);
            }
        }
        CharSequence charSequence4 = this.f17490r2;
        if (charSequence4 != null) {
            button.setContentDescription(charSequence4);
        } else if (this.f17489q2 != 0) {
            button.setContentDescription(u().getResources().getText(this.f17489q2));
        }
        button.setOnClickListener(new b());
        return inflate;
    }
}
