package W;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    private final android.view.DisplayCutout f5302a;

    static class a {
        static int a(android.view.DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetBottom();
        }

        static int b(android.view.DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetLeft();
        }

        static int c(android.view.DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetRight();
        }

        static int d(android.view.DisplayCutout displayCutout) {
            return displayCutout.getSafeInsetTop();
        }
    }

    private r(android.view.DisplayCutout displayCutout) {
        this.f5302a = displayCutout;
    }

    static W.r e(android.view.DisplayCutout displayCutout) {
        if (displayCutout == null) {
            return null;
        }
        return new W.r(displayCutout);
    }

    public int a() {
        if (android.os.Build.VERSION.SDK_INT >= 28) {
            return W.r.a.a(this.f5302a);
        }
        return 0;
    }

    public int b() {
        if (android.os.Build.VERSION.SDK_INT >= 28) {
            return W.r.a.b(this.f5302a);
        }
        return 0;
    }

    public int c() {
        if (android.os.Build.VERSION.SDK_INT >= 28) {
            return W.r.a.c(this.f5302a);
        }
        return 0;
    }

    public int d() {
        if (android.os.Build.VERSION.SDK_INT >= 28) {
            return W.r.a.d(this.f5302a);
        }
        return 0;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || W.r.class != obj.getClass()) {
            return false;
        }
        return V.b.a(this.f5302a, ((W.r) obj).f5302a);
    }

    public int hashCode() {
        int hashCode;
        android.view.DisplayCutout displayCutout = this.f5302a;
        if (displayCutout == null) {
            return 0;
        }
        hashCode = displayCutout.hashCode();
        return hashCode;
    }

    public java.lang.String toString() {
        return "DisplayCutoutCompat{" + this.f5302a + "}";
    }
}
