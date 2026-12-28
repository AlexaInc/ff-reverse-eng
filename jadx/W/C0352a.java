package W;

import X.I;
import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;

/* renamed from: W.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0352a {

    /* renamed from: c, reason: collision with root package name */
    private static final View.AccessibilityDelegate f3081c = new View.AccessibilityDelegate();

    /* renamed from: a, reason: collision with root package name */
    private final View.AccessibilityDelegate f3082a;

    /* renamed from: b, reason: collision with root package name */
    private final View.AccessibilityDelegate f3083b;

    /* renamed from: W.a$a, reason: collision with other inner class name */
    static final class C0064a extends View.AccessibilityDelegate {

        /* renamed from: a, reason: collision with root package name */
        final C0352a f3084a;

        C0064a(C0352a c0352a) {
            this.f3084a = c0352a;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f3084a.a(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            X.J b5 = this.f3084a.b(view);
            if (b5 != null) {
                return (AccessibilityNodeProvider) b5.e();
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f3084a.f(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            X.I K02 = X.I.K0(accessibilityNodeInfo);
            K02.B0(X.W(view));
            K02.t0(X.R(view));
            K02.y0(X.q(view));
            K02.F0(X.J(view));
            this.f3084a.g(view, K02);
            K02.e(accessibilityNodeInfo.getText(), view);
            List c5 = C0352a.c(view);
            for (int i5 = 0; i5 < c5.size(); i5++) {
                K02.b((I.a) c5.get(i5));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f3084a.h(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f3084a.i(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i5, Bundle bundle) {
            return this.f3084a.j(view, i5, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i5) {
            this.f3084a.l(view, i5);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f3084a.m(view, accessibilityEvent);
        }
    }

    public C0352a() {
        this(f3081c);
    }

    static List c(View view) {
        List list = (List) view.getTag(J.c.f981H);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    private boolean e(ClickableSpan clickableSpan, View view) {
        if (clickableSpan != null) {
            ClickableSpan[] q5 = X.I.q(view.createAccessibilityNodeInfo().getText());
            for (int i5 = 0; q5 != null && i5 < q5.length; i5++) {
                if (clickableSpan.equals(q5[i5])) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean k(int i5, View view) {
        WeakReference weakReference;
        SparseArray sparseArray = (SparseArray) view.getTag(J.c.f982I);
        if (sparseArray == null || (weakReference = (WeakReference) sparseArray.get(i5)) == null) {
            return false;
        }
        ClickableSpan clickableSpan = (ClickableSpan) weakReference.get();
        if (!e(clickableSpan, view)) {
            return false;
        }
        clickableSpan.onClick(view);
        return true;
    }

    public boolean a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f3082a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public X.J b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f3082a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new X.J(accessibilityNodeProvider);
        }
        return null;
    }

    View.AccessibilityDelegate d() {
        return this.f3083b;
    }

    public void f(View view, AccessibilityEvent accessibilityEvent) {
        this.f3082a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void g(View view, X.I i5) {
        this.f3082a.onInitializeAccessibilityNodeInfo(view, i5.J0());
    }

    public void h(View view, AccessibilityEvent accessibilityEvent) {
        this.f3082a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f3082a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public boolean j(View view, int i5, Bundle bundle) {
        List c5 = c(view);
        boolean z5 = false;
        int i6 = 0;
        while (true) {
            if (i6 >= c5.size()) {
                break;
            }
            I.a aVar = (I.a) c5.get(i6);
            if (aVar.b() == i5) {
                z5 = aVar.d(view, bundle);
                break;
            }
            i6++;
        }
        if (!z5) {
            z5 = this.f3082a.performAccessibilityAction(view, i5, bundle);
        }
        return (z5 || i5 != J.c.f994a || bundle == null) ? z5 : k(bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1), view);
    }

    public void l(View view, int i5) {
        this.f3082a.sendAccessibilityEvent(view, i5);
    }

    public void m(View view, AccessibilityEvent accessibilityEvent) {
        this.f3082a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public C0352a(View.AccessibilityDelegate accessibilityDelegate) {
        this.f3082a = accessibilityDelegate;
        this.f3083b = new C0064a(this);
    }
}
