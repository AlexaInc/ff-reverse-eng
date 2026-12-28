package com.google.android.material.bottomappbar;

import W.X;
import android.content.Context;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.b;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import java.lang.ref.WeakReference;
import w4.AbstractC2443a;
import w4.i;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class BottomAppBar extends Toolbar implements CoordinatorLayout.b {

    /* renamed from: z1, reason: collision with root package name */
    private static final int f17001z1 = i.f23517j;

    /* renamed from: A1, reason: collision with root package name */
    private static final int f16999A1 = AbstractC2443a.f23329z;

    /* renamed from: B1, reason: collision with root package name */
    private static final int f17000B1 = AbstractC2443a.f23284G;

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: c, reason: collision with root package name */
        int f17007c;

        /* renamed from: d, reason: collision with root package name */
        boolean f17008d;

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

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f17007c = parcel.readInt();
            this.f17008d = parcel.readInt() != 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            super.writeToParcel(parcel, i5);
            parcel.writeInt(this.f17007c);
            parcel.writeInt(this.f17008d ? 1 : 0);
        }
    }

    static /* synthetic */ void T(BottomAppBar bottomAppBar) {
        throw null;
    }

    static /* synthetic */ View U(BottomAppBar bottomAppBar) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void W(BottomAppBar bottomAppBar, View view) {
        ((CoordinatorLayout.f) view.getLayoutParams()).f6064d = 17;
        throw null;
    }

    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* renamed from: m, reason: collision with root package name */
        private final Rect f17002m;

        /* renamed from: n, reason: collision with root package name */
        private WeakReference f17003n;

        /* renamed from: o, reason: collision with root package name */
        private int f17004o;

        /* renamed from: p, reason: collision with root package name */
        private final View.OnLayoutChangeListener f17005p;

        class a implements View.OnLayoutChangeListener {
            a() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
                b.a(Behavior.this.f17003n.get());
                view.removeOnLayoutChangeListener(this);
            }
        }

        public Behavior() {
            this.f17005p = new a();
            this.f17002m = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i5, int i6) {
            b.a(view);
            return P(coordinatorLayout, null, view2, view3, i5, i6);
        }

        public boolean O(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, int i5) {
            this.f17003n = new WeakReference(bottomAppBar);
            View U5 = BottomAppBar.U(bottomAppBar);
            if (U5 != null && !X.T(U5)) {
                BottomAppBar.W(bottomAppBar, U5);
                this.f17004o = ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) U5.getLayoutParams())).bottomMargin;
                U5.addOnLayoutChangeListener(this.f17005p);
                BottomAppBar.T(bottomAppBar);
            }
            coordinatorLayout.I(bottomAppBar, i5);
            return super.l(coordinatorLayout, bottomAppBar, i5);
        }

        public boolean P(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, View view, View view2, int i5, int i6) {
            throw null;
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean l(CoordinatorLayout coordinatorLayout, View view, int i5) {
            b.a(view);
            return O(coordinatorLayout, null, i5);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f17005p = new a();
            this.f17002m = new Rect();
        }
    }
}
