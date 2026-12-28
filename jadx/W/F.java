package W;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class F {

    /* renamed from: a, reason: collision with root package name */
    private int f3033a;

    /* renamed from: b, reason: collision with root package name */
    private int f3034b;

    public F(ViewGroup viewGroup) {
    }

    public int a() {
        return this.f3033a | this.f3034b;
    }

    public void b(View view, View view2, int i5) {
        c(view, view2, i5, 0);
    }

    public void c(View view, View view2, int i5, int i6) {
        if (i6 == 1) {
            this.f3034b = i5;
        } else {
            this.f3033a = i5;
        }
    }

    public void d(View view, int i5) {
        if (i5 == 1) {
            this.f3034b = 0;
        } else {
            this.f3033a = 0;
        }
    }
}
