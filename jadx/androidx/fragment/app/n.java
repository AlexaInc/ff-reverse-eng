package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import n0.AbstractC2197c;
import o0.C2245c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class n implements LayoutInflater.Factory2 {

    /* renamed from: a, reason: collision with root package name */
    final FragmentManager f7194a;

    class a implements View.OnAttachStateChangeListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ x f7195a;

        a(x xVar) {
            this.f7195a = xVar;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Fragment k5 = this.f7195a.k();
            this.f7195a.m();
            F.n((ViewGroup) k5.f6954l1.getParent(), n.this.f7194a).j();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    n(FragmentManager fragmentManager) {
        this.f7194a = fragmentManager;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        x u5;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.f7194a);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2197c.f22354a);
        if (attributeValue == null) {
            attributeValue = obtainStyledAttributes.getString(AbstractC2197c.f22355b);
        }
        int resourceId = obtainStyledAttributes.getResourceId(AbstractC2197c.f22356c, -1);
        String string = obtainStyledAttributes.getString(AbstractC2197c.f22357d);
        obtainStyledAttributes.recycle();
        if (attributeValue == null || !l.b(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id = view != null ? view.getId() : 0;
        if (id == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        Fragment f02 = resourceId != -1 ? this.f7194a.f0(resourceId) : null;
        if (f02 == null && string != null) {
            f02 = this.f7194a.g0(string);
        }
        if (f02 == null && id != -1) {
            f02 = this.f7194a.f0(id);
        }
        if (f02 == null) {
            f02 = this.f7194a.q0().a(context.getClassLoader(), attributeValue);
            f02.f6968x = true;
            f02.f6932a1 = resourceId != 0 ? resourceId : id;
            f02.f6934b1 = id;
            f02.f6936c1 = string;
            f02.f6970y = true;
            FragmentManager fragmentManager = this.f7194a;
            f02.f6924W0 = fragmentManager;
            f02.f6926X0 = fragmentManager.s0();
            f02.C0(this.f7194a.s0().j(), attributeSet, f02.f6933b);
            u5 = this.f7194a.h(f02);
            if (FragmentManager.F0(2)) {
                Log.v("FragmentManager", "Fragment " + f02 + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        } else {
            if (f02.f6970y) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
            }
            f02.f6970y = true;
            FragmentManager fragmentManager2 = this.f7194a;
            f02.f6924W0 = fragmentManager2;
            f02.f6926X0 = fragmentManager2.s0();
            f02.C0(this.f7194a.s0().j(), attributeSet, f02.f6933b);
            u5 = this.f7194a.u(f02);
            if (FragmentManager.F0(2)) {
                Log.v("FragmentManager", "Retained Fragment " + f02 + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        }
        ViewGroup viewGroup = (ViewGroup) view;
        C2245c.g(f02, viewGroup);
        f02.f6952k1 = viewGroup;
        u5.m();
        u5.j();
        View view2 = f02.f6954l1;
        if (view2 == null) {
            throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
        }
        if (resourceId != 0) {
            view2.setId(resourceId);
        }
        if (f02.f6954l1.getTag() == null) {
            f02.f6954l1.setTag(string);
        }
        f02.f6954l1.addOnAttachStateChangeListener(new a(u5));
        return f02.f6954l1;
    }
}
