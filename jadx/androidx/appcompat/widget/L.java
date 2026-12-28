package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.transition.Transition;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.lang.reflect.Method;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class L extends J implements K {

    /* renamed from: n1, reason: collision with root package name */
    private static Method f4938n1;

    /* renamed from: m1, reason: collision with root package name */
    private K f4939m1;

    static class a {
        static void a(PopupWindow popupWindow, Transition transition) {
            popupWindow.setEnterTransition(transition);
        }

        static void b(PopupWindow popupWindow, Transition transition) {
            popupWindow.setExitTransition(transition);
        }
    }

    static class b {
        static void a(PopupWindow popupWindow, boolean z5) {
            popupWindow.setTouchModal(z5);
        }
    }

    public static class c extends F {

        /* renamed from: W0, reason: collision with root package name */
        private MenuItem f4940W0;

        /* renamed from: w, reason: collision with root package name */
        final int f4941w;

        /* renamed from: x, reason: collision with root package name */
        final int f4942x;

        /* renamed from: y, reason: collision with root package name */
        private K f4943y;

        public c(Context context, boolean z5) {
            super(context, z5);
            if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
                this.f4941w = 21;
                this.f4942x = 22;
            } else {
                this.f4941w = 22;
                this.f4942x = 21;
            }
        }

        @Override // androidx.appcompat.widget.F
        public /* bridge */ /* synthetic */ int d(int i5, int i6, int i7, int i8, int i9) {
            return super.d(i5, i6, i7, i8, i9);
        }

        @Override // androidx.appcompat.widget.F
        public /* bridge */ /* synthetic */ boolean e(MotionEvent motionEvent, int i5) {
            return super.e(motionEvent, i5);
        }

        @Override // androidx.appcompat.widget.F, android.view.ViewGroup, android.view.View
        public /* bridge */ /* synthetic */ boolean hasFocus() {
            return super.hasFocus();
        }

        @Override // androidx.appcompat.widget.F, android.view.View
        public /* bridge */ /* synthetic */ boolean hasWindowFocus() {
            return super.hasWindowFocus();
        }

        @Override // androidx.appcompat.widget.F, android.view.View
        public /* bridge */ /* synthetic */ boolean isFocused() {
            return super.isFocused();
        }

        @Override // androidx.appcompat.widget.F, android.view.View
        public /* bridge */ /* synthetic */ boolean isInTouchMode() {
            return super.isInTouchMode();
        }

        @Override // androidx.appcompat.widget.F, android.view.View
        public boolean onHoverEvent(MotionEvent motionEvent) {
            androidx.appcompat.view.menu.d dVar;
            int i5;
            int pointToPosition;
            int i6;
            if (this.f4943y != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i5 = headerViewListAdapter.getHeadersCount();
                    dVar = (androidx.appcompat.view.menu.d) headerViewListAdapter.getWrappedAdapter();
                } else {
                    dVar = (androidx.appcompat.view.menu.d) adapter;
                    i5 = 0;
                }
                androidx.appcompat.view.menu.g item = (motionEvent.getAction() == 10 || (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i6 = pointToPosition - i5) < 0 || i6 >= dVar.getCount()) ? null : dVar.getItem(i6);
                MenuItem menuItem = this.f4940W0;
                if (menuItem != item) {
                    androidx.appcompat.view.menu.e b5 = dVar.b();
                    if (menuItem != null) {
                        this.f4943y.f(b5, menuItem);
                    }
                    this.f4940W0 = item;
                    if (item != null) {
                        this.f4943y.c(b5, item);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyDown(int i5, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i5 == this.f4941w) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (listMenuItemView == null || i5 != this.f4942x) {
                return super.onKeyDown(i5, keyEvent);
            }
            setSelection(-1);
            ListAdapter adapter = getAdapter();
            (adapter instanceof HeaderViewListAdapter ? (androidx.appcompat.view.menu.d) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (androidx.appcompat.view.menu.d) adapter).b().e(false);
            return true;
        }

        @Override // androidx.appcompat.widget.F, android.widget.AbsListView, android.view.View
        public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        public void setHoverListener(K k5) {
            this.f4943y = k5;
        }

        @Override // androidx.appcompat.widget.F, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }
    }

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f4938n1 = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    public L(Context context, AttributeSet attributeSet, int i5, int i6) {
        super(context, attributeSet, i5, i6);
    }

    public void S(Object obj) {
        if (Build.VERSION.SDK_INT >= 23) {
            a.a(this.f4923i1, (Transition) obj);
        }
    }

    public void T(Object obj) {
        if (Build.VERSION.SDK_INT >= 23) {
            a.b(this.f4923i1, (Transition) obj);
        }
    }

    public void U(K k5) {
        this.f4939m1 = k5;
    }

    public void V(boolean z5) {
        if (Build.VERSION.SDK_INT > 28) {
            b.a(this.f4923i1, z5);
            return;
        }
        Method method = f4938n1;
        if (method != null) {
            try {
                method.invoke(this.f4923i1, Boolean.valueOf(z5));
            } catch (Exception unused) {
                Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
            }
        }
    }

    @Override // androidx.appcompat.widget.K
    public void c(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        K k5 = this.f4939m1;
        if (k5 != null) {
            k5.c(eVar, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.K
    public void f(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        K k5 = this.f4939m1;
        if (k5 != null) {
            k5.f(eVar, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.J
    F s(Context context, boolean z5) {
        c cVar = new c(context, z5);
        cVar.setHoverListener(this);
        return cVar;
    }
}
