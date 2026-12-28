package W;

/* loaded from: /home/user/ff_apk/classes.dex */
public class F {

    /* renamed from: a, reason: collision with root package name */
    private int f5177a;

    /* renamed from: b, reason: collision with root package name */
    private int f5178b;

    public F(android.view.ViewGroup viewGroup) {
    }

    public int a() {
        return this.f5177a | this.f5178b;
    }

    public void b(android.view.View view, android.view.View view2, int i9) {
        c(view, view2, i9, 0);
    }

    public void c(android.view.View view, android.view.View view2, int i9, int i10) {
        if (i10 == 1) {
            this.f5178b = i9;
        } else {
            this.f5177a = i9;
        }
    }

    public void d(android.view.View view, int i9) {
        if (i9 == 1) {
            this.f5178b = 0;
        } else {
            this.f5177a = 0;
        }
    }
}
