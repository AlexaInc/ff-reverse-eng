package androidx.fragment.app;

import android.view.View;
import androidx.transition.C0536e;
import java.util.ArrayList;
import y.C2504a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class A {

    /* renamed from: a, reason: collision with root package name */
    static final C f6842a = new B();

    /* renamed from: b, reason: collision with root package name */
    static final C f6843b = b();

    static void a(Fragment fragment, Fragment fragment2, boolean z5, C2504a c2504a, boolean z6) {
        if (z5) {
            fragment2.x();
        } else {
            fragment.x();
        }
    }

    private static C b() {
        try {
            return (C) C0536e.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    static void c(C2504a c2504a, C2504a c2504a2) {
        for (int size = c2504a.size() - 1; size >= 0; size--) {
            if (!c2504a2.containsKey((String) c2504a.l(size))) {
                c2504a.j(size);
            }
        }
    }

    static void d(ArrayList arrayList, int i5) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((View) arrayList.get(size)).setVisibility(i5);
        }
    }
}
