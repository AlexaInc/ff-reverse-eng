package androidx.appcompat.widget;

import W.AbstractC0354b;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.widget.ActionMenuView;
import java.util.ArrayList;
import n.AbstractC2186a;
import n.AbstractC2192g;
import s.InterfaceC2355e;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class ActionMenuPresenter extends androidx.appcompat.view.menu.a implements AbstractC0354b.a {

    /* renamed from: W0, reason: collision with root package name */
    private boolean f4706W0;

    /* renamed from: X, reason: collision with root package name */
    private int f4707X;

    /* renamed from: X0, reason: collision with root package name */
    private boolean f4708X0;

    /* renamed from: Y, reason: collision with root package name */
    private int f4709Y;

    /* renamed from: Y0, reason: collision with root package name */
    private boolean f4710Y0;

    /* renamed from: Z, reason: collision with root package name */
    private boolean f4711Z;

    /* renamed from: Z0, reason: collision with root package name */
    private int f4712Z0;

    /* renamed from: a1, reason: collision with root package name */
    private final SparseBooleanArray f4713a1;

    /* renamed from: b1, reason: collision with root package name */
    e f4714b1;

    /* renamed from: c1, reason: collision with root package name */
    a f4715c1;

    /* renamed from: d1, reason: collision with root package name */
    c f4716d1;

    /* renamed from: e1, reason: collision with root package name */
    private b f4717e1;

    /* renamed from: f1, reason: collision with root package name */
    final f f4718f1;

    /* renamed from: g1, reason: collision with root package name */
    int f4719g1;

    /* renamed from: k, reason: collision with root package name */
    d f4720k;

    /* renamed from: l, reason: collision with root package name */
    private Drawable f4721l;

    /* renamed from: v, reason: collision with root package name */
    private boolean f4722v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f4723w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f4724x;

    /* renamed from: y, reason: collision with root package name */
    private int f4725y;

    @SuppressLint({"BanParcelableUsage"})
    private static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        public int f4726a;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i5) {
                return new SavedState[i5];
            }
        }

        SavedState(Parcel parcel) {
            this.f4726a = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            parcel.writeInt(this.f4726a);
        }
    }

    private class a extends androidx.appcompat.view.menu.i {
        public a(Context context, androidx.appcompat.view.menu.m mVar, View view) {
            super(context, mVar, view, false, AbstractC2186a.f21926i);
            if (!((androidx.appcompat.view.menu.g) mVar.getItem()).l()) {
                View view2 = ActionMenuPresenter.this.f4720k;
                f(view2 == null ? (View) ((androidx.appcompat.view.menu.a) ActionMenuPresenter.this).f4486i : view2);
            }
            j(ActionMenuPresenter.this.f4718f1);
        }

        @Override // androidx.appcompat.view.menu.i
        protected void e() {
            ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
            actionMenuPresenter.f4715c1 = null;
            actionMenuPresenter.f4719g1 = 0;
            super.e();
        }
    }

    private class b extends ActionMenuItemView.b {
        b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.b
        public InterfaceC2355e a() {
            a aVar = ActionMenuPresenter.this.f4715c1;
            if (aVar != null) {
                return aVar.c();
            }
            return null;
        }
    }

    private class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private e f4729a;

        public c(e eVar) {
            this.f4729a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((androidx.appcompat.view.menu.a) ActionMenuPresenter.this).f4480c != null) {
                ((androidx.appcompat.view.menu.a) ActionMenuPresenter.this).f4480c.d();
            }
            View view = (View) ((androidx.appcompat.view.menu.a) ActionMenuPresenter.this).f4486i;
            if (view != null && view.getWindowToken() != null && this.f4729a.m()) {
                ActionMenuPresenter.this.f4714b1 = this.f4729a;
            }
            ActionMenuPresenter.this.f4716d1 = null;
        }
    }

    private class d extends AppCompatImageView implements ActionMenuView.a {

        class a extends H {

            /* renamed from: j, reason: collision with root package name */
            final /* synthetic */ ActionMenuPresenter f4732j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(View view, ActionMenuPresenter actionMenuPresenter) {
                super(view);
                this.f4732j = actionMenuPresenter;
            }

            @Override // androidx.appcompat.widget.H
            public InterfaceC2355e b() {
                e eVar = ActionMenuPresenter.this.f4714b1;
                if (eVar == null) {
                    return null;
                }
                return eVar.c();
            }

            @Override // androidx.appcompat.widget.H
            public boolean c() {
                ActionMenuPresenter.this.K();
                return true;
            }

            @Override // androidx.appcompat.widget.H
            public boolean d() {
                ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
                if (actionMenuPresenter.f4716d1 != null) {
                    return false;
                }
                actionMenuPresenter.B();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, AbstractC2186a.f21925h);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            b0.a(this, getContentDescription());
            setOnTouchListener(new a(this, ActionMenuPresenter.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean b() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            ActionMenuPresenter.this.K();
            return true;
        }

        @Override // android.widget.ImageView
        protected boolean setFrame(int i5, int i6, int i7, int i8) {
            boolean frame = super.setFrame(i5, i6, i7, i8);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int max = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                N.a.l(background, paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
            }
            return frame;
        }
    }

    private class e extends androidx.appcompat.view.menu.i {
        public e(Context context, androidx.appcompat.view.menu.e eVar, View view, boolean z5) {
            super(context, eVar, view, z5, AbstractC2186a.f21926i);
            h(8388613);
            j(ActionMenuPresenter.this.f4718f1);
        }

        @Override // androidx.appcompat.view.menu.i
        protected void e() {
            if (((androidx.appcompat.view.menu.a) ActionMenuPresenter.this).f4480c != null) {
                ((androidx.appcompat.view.menu.a) ActionMenuPresenter.this).f4480c.close();
            }
            ActionMenuPresenter.this.f4714b1 = null;
            super.e();
        }
    }

    private class f implements j.a {
        f() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void b(androidx.appcompat.view.menu.e eVar, boolean z5) {
            if (eVar instanceof androidx.appcompat.view.menu.m) {
                eVar.D().e(false);
            }
            j.a m5 = ActionMenuPresenter.this.m();
            if (m5 != null) {
                m5.b(eVar, z5);
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean c(androidx.appcompat.view.menu.e eVar) {
            if (eVar == ((androidx.appcompat.view.menu.a) ActionMenuPresenter.this).f4480c) {
                return false;
            }
            ActionMenuPresenter.this.f4719g1 = ((androidx.appcompat.view.menu.m) eVar).getItem().getItemId();
            j.a m5 = ActionMenuPresenter.this.m();
            if (m5 != null) {
                return m5.c(eVar);
            }
            return false;
        }
    }

    public ActionMenuPresenter(Context context) {
        super(context, AbstractC2192g.f22055c, AbstractC2192g.f22054b);
        this.f4713a1 = new SparseBooleanArray();
        this.f4718f1 = new f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View z(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f4486i;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = viewGroup.getChildAt(i5);
            if ((childAt instanceof k.a) && ((k.a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    public Drawable A() {
        d dVar = this.f4720k;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (this.f4722v) {
            return this.f4721l;
        }
        return null;
    }

    public boolean B() {
        Object obj;
        c cVar = this.f4716d1;
        if (cVar != null && (obj = this.f4486i) != null) {
            ((View) obj).removeCallbacks(cVar);
            this.f4716d1 = null;
            return true;
        }
        e eVar = this.f4714b1;
        if (eVar == null) {
            return false;
        }
        eVar.b();
        return true;
    }

    public boolean C() {
        a aVar = this.f4715c1;
        if (aVar == null) {
            return false;
        }
        aVar.b();
        return true;
    }

    public boolean D() {
        return this.f4716d1 != null || E();
    }

    public boolean E() {
        e eVar = this.f4714b1;
        return eVar != null && eVar.d();
    }

    public void F(Configuration configuration) {
        if (!this.f4711Z) {
            this.f4709Y = androidx.appcompat.view.a.b(this.f4479b).d();
        }
        androidx.appcompat.view.menu.e eVar = this.f4480c;
        if (eVar != null) {
            eVar.L(true);
        }
    }

    public void G(boolean z5) {
        this.f4710Y0 = z5;
    }

    public void H(ActionMenuView actionMenuView) {
        this.f4486i = actionMenuView;
        actionMenuView.b(this.f4480c);
    }

    public void I(Drawable drawable) {
        d dVar = this.f4720k;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
        } else {
            this.f4722v = true;
            this.f4721l = drawable;
        }
    }

    public void J(boolean z5) {
        this.f4723w = z5;
        this.f4724x = true;
    }

    public boolean K() {
        androidx.appcompat.view.menu.e eVar;
        if (!this.f4723w || E() || (eVar = this.f4480c) == null || this.f4486i == null || this.f4716d1 != null || eVar.z().isEmpty()) {
            return false;
        }
        c cVar = new c(new e(this.f4479b, this.f4480c, this.f4720k, true));
        this.f4716d1 = cVar;
        ((View) this.f4486i).post(cVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void b(androidx.appcompat.view.menu.e eVar, boolean z5) {
        y();
        super.b(eVar, z5);
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void c(boolean z5) {
        super.c(z5);
        ((View) this.f4486i).requestLayout();
        androidx.appcompat.view.menu.e eVar = this.f4480c;
        boolean z6 = false;
        if (eVar != null) {
            ArrayList s5 = eVar.s();
            int size = s5.size();
            for (int i5 = 0; i5 < size; i5++) {
                AbstractC0354b a5 = ((androidx.appcompat.view.menu.g) s5.get(i5)).a();
                if (a5 != null) {
                    a5.h(this);
                }
            }
        }
        androidx.appcompat.view.menu.e eVar2 = this.f4480c;
        ArrayList z7 = eVar2 != null ? eVar2.z() : null;
        if (this.f4723w && z7 != null) {
            int size2 = z7.size();
            if (size2 == 1) {
                z6 = !((androidx.appcompat.view.menu.g) z7.get(0)).isActionViewExpanded();
            } else if (size2 > 0) {
                z6 = true;
            }
        }
        if (z6) {
            if (this.f4720k == null) {
                this.f4720k = new d(this.f4478a);
            }
            ViewGroup viewGroup = (ViewGroup) this.f4720k.getParent();
            if (viewGroup != this.f4486i) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f4720k);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f4486i;
                actionMenuView.addView(this.f4720k, actionMenuView.F());
            }
        } else {
            d dVar = this.f4720k;
            if (dVar != null) {
                Object parent = dVar.getParent();
                Object obj = this.f4486i;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f4720k);
                }
            }
        }
        ((ActionMenuView) this.f4486i).setOverflowReserved(this.f4723w);
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean d() {
        ArrayList arrayList;
        int i5;
        int i6;
        int i7;
        int i8;
        ActionMenuPresenter actionMenuPresenter = this;
        androidx.appcompat.view.menu.e eVar = actionMenuPresenter.f4480c;
        View view = null;
        int i9 = 0;
        if (eVar != null) {
            arrayList = eVar.E();
            i5 = arrayList.size();
        } else {
            arrayList = null;
            i5 = 0;
        }
        int i10 = actionMenuPresenter.f4709Y;
        int i11 = actionMenuPresenter.f4707X;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) actionMenuPresenter.f4486i;
        boolean z5 = false;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < i5; i14++) {
            androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) arrayList.get(i14);
            if (gVar.o()) {
                i12++;
            } else if (gVar.n()) {
                i13++;
            } else {
                z5 = true;
            }
            if (actionMenuPresenter.f4710Y0 && gVar.isActionViewExpanded()) {
                i10 = 0;
            }
        }
        if (actionMenuPresenter.f4723w && (z5 || i13 + i12 > i10)) {
            i10--;
        }
        int i15 = i10 - i12;
        SparseBooleanArray sparseBooleanArray = actionMenuPresenter.f4713a1;
        sparseBooleanArray.clear();
        if (actionMenuPresenter.f4706W0) {
            int i16 = actionMenuPresenter.f4712Z0;
            i7 = i11 / i16;
            i6 = i16 + ((i11 % i16) / i7);
        } else {
            i6 = 0;
            i7 = 0;
        }
        int i17 = 0;
        int i18 = 0;
        while (i17 < i5) {
            androidx.appcompat.view.menu.g gVar2 = (androidx.appcompat.view.menu.g) arrayList.get(i17);
            if (gVar2.o()) {
                View n5 = actionMenuPresenter.n(gVar2, view, viewGroup);
                if (actionMenuPresenter.f4706W0) {
                    i7 -= ActionMenuView.L(n5, i6, i7, makeMeasureSpec, i9);
                } else {
                    n5.measure(makeMeasureSpec, makeMeasureSpec);
                }
                int measuredWidth = n5.getMeasuredWidth();
                i11 -= measuredWidth;
                if (i18 == 0) {
                    i18 = measuredWidth;
                }
                int groupId = gVar2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                gVar2.u(true);
                i8 = i5;
            } else if (gVar2.n()) {
                int groupId2 = gVar2.getGroupId();
                boolean z6 = sparseBooleanArray.get(groupId2);
                boolean z7 = (i15 > 0 || z6) && i11 > 0 && (!actionMenuPresenter.f4706W0 || i7 > 0);
                boolean z8 = z7;
                i8 = i5;
                if (z7) {
                    View n6 = actionMenuPresenter.n(gVar2, null, viewGroup);
                    if (actionMenuPresenter.f4706W0) {
                        int L5 = ActionMenuView.L(n6, i6, i7, makeMeasureSpec, 0);
                        i7 -= L5;
                        if (L5 == 0) {
                            z8 = false;
                        }
                    } else {
                        n6.measure(makeMeasureSpec, makeMeasureSpec);
                    }
                    boolean z9 = z8;
                    int measuredWidth2 = n6.getMeasuredWidth();
                    i11 -= measuredWidth2;
                    if (i18 == 0) {
                        i18 = measuredWidth2;
                    }
                    z7 = z9 & (!actionMenuPresenter.f4706W0 ? i11 + i18 <= 0 : i11 < 0);
                }
                if (z7 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z6) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i19 = 0; i19 < i17; i19++) {
                        androidx.appcompat.view.menu.g gVar3 = (androidx.appcompat.view.menu.g) arrayList.get(i19);
                        if (gVar3.getGroupId() == groupId2) {
                            if (gVar3.l()) {
                                i15++;
                            }
                            gVar3.u(false);
                        }
                    }
                }
                if (z7) {
                    i15--;
                }
                gVar2.u(z7);
            } else {
                i8 = i5;
                gVar2.u(false);
                i17++;
                view = null;
                actionMenuPresenter = this;
                i5 = i8;
                i9 = 0;
            }
            i17++;
            view = null;
            actionMenuPresenter = this;
            i5 = i8;
            i9 = 0;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.a
    public void h(androidx.appcompat.view.menu.g gVar, k.a aVar) {
        aVar.e(gVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f4486i);
        if (this.f4717e1 == null) {
            this.f4717e1 = new b();
        }
        actionMenuItemView.setPopupCallback(this.f4717e1);
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public void i(Context context, androidx.appcompat.view.menu.e eVar) {
        super.i(context, eVar);
        Resources resources = context.getResources();
        androidx.appcompat.view.a b5 = androidx.appcompat.view.a.b(context);
        if (!this.f4724x) {
            this.f4723w = b5.f();
        }
        if (!this.f4708X0) {
            this.f4725y = b5.c();
        }
        if (!this.f4711Z) {
            this.f4709Y = b5.d();
        }
        int i5 = this.f4725y;
        if (this.f4723w) {
            if (this.f4720k == null) {
                d dVar = new d(this.f4478a);
                this.f4720k = dVar;
                if (this.f4722v) {
                    dVar.setImageDrawable(this.f4721l);
                    this.f4721l = null;
                    this.f4722v = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f4720k.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i5 -= this.f4720k.getMeasuredWidth();
        } else {
            this.f4720k = null;
        }
        this.f4707X = i5;
        this.f4712Z0 = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public boolean k(androidx.appcompat.view.menu.m mVar) {
        boolean z5 = false;
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        androidx.appcompat.view.menu.m mVar2 = mVar;
        while (mVar2.f0() != this.f4480c) {
            mVar2 = (androidx.appcompat.view.menu.m) mVar2.f0();
        }
        View z6 = z(mVar2.getItem());
        if (z6 == null) {
            return false;
        }
        this.f4719g1 = mVar.getItem().getItemId();
        int size = mVar.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                break;
            }
            MenuItem item = mVar.getItem(i5);
            if (item.isVisible() && item.getIcon() != null) {
                z5 = true;
                break;
            }
            i5++;
        }
        a aVar = new a(this.f4479b, mVar, z6);
        this.f4715c1 = aVar;
        aVar.g(z5);
        this.f4715c1.k();
        super.k(mVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.a
    public boolean l(ViewGroup viewGroup, int i5) {
        if (viewGroup.getChildAt(i5) == this.f4720k) {
            return false;
        }
        return super.l(viewGroup, i5);
    }

    @Override // androidx.appcompat.view.menu.a
    public View n(androidx.appcompat.view.menu.g gVar, View view, ViewGroup viewGroup) {
        View actionView = gVar.getActionView();
        if (actionView == null || gVar.j()) {
            actionView = super.n(gVar, view, viewGroup);
        }
        actionView.setVisibility(gVar.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.a
    public androidx.appcompat.view.menu.k o(ViewGroup viewGroup) {
        androidx.appcompat.view.menu.k kVar = this.f4486i;
        androidx.appcompat.view.menu.k o5 = super.o(viewGroup);
        if (kVar != o5) {
            ((ActionMenuView) o5).setPresenter(this);
        }
        return o5;
    }

    @Override // androidx.appcompat.view.menu.a
    public boolean q(int i5, androidx.appcompat.view.menu.g gVar) {
        return gVar.l();
    }

    public boolean y() {
        return B() | C();
    }
}
