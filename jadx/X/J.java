package X;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class J {

    /* renamed from: a, reason: collision with root package name */
    private final Object f3377a;

    static class a extends AccessibilityNodeProvider {

        /* renamed from: a, reason: collision with root package name */
        final J f3378a;

        a(J j5) {
            this.f3378a = j5;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i5) {
            I b5 = this.f3378a.b(i5);
            if (b5 == null) {
                return null;
            }
            return b5.J0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List findAccessibilityNodeInfosByText(String str, int i5) {
            List c5 = this.f3378a.c(str, i5);
            if (c5 == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = c5.size();
            for (int i6 = 0; i6 < size; i6++) {
                arrayList.add(((I) c5.get(i6)).J0());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i5) {
            I d5 = this.f3378a.d(i5);
            if (d5 == null) {
                return null;
            }
            return d5.J0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i5, int i6, Bundle bundle) {
            return this.f3378a.f(i5, i6, bundle);
        }
    }

    static class b extends a {
        b(J j5) {
            super(j5);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i5, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f3378a.a(i5, I.K0(accessibilityNodeInfo), str, bundle);
        }
    }

    public J() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f3377a = new b(this);
        } else {
            this.f3377a = new a(this);
        }
    }

    public I b(int i5) {
        return null;
    }

    public List c(String str, int i5) {
        return null;
    }

    public I d(int i5) {
        return null;
    }

    public Object e() {
        return this.f3377a;
    }

    public boolean f(int i5, int i6, Bundle bundle) {
        return false;
    }

    public J(Object obj) {
        this.f3377a = obj;
    }

    public void a(int i5, I i6, String str, Bundle bundle) {
    }
}
