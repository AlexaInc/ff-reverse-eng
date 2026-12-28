package androidx.appcompat.view;

/* loaded from: /home/user/ff_apk/classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private android.content.Context f7316a;

    private a(android.content.Context context) {
        this.f7316a = context;
    }

    public static androidx.appcompat.view.a b(android.content.Context context) {
        return new androidx.appcompat.view.a(context);
    }

    public boolean a() {
        return this.f7316a.getApplicationInfo().targetSdkVersion < 14;
    }

    public int c() {
        return this.f7316a.getResources().getDisplayMetrics().widthPixels / 2;
    }

    public int d() {
        android.content.res.Configuration configuration = this.f7316a.getResources().getConfiguration();
        int i9 = configuration.screenWidthDp;
        int i10 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i9 > 600) {
            return 5;
        }
        if (i9 > 960 && i10 > 720) {
            return 5;
        }
        if (i9 > 720 && i10 > 960) {
            return 5;
        }
        if (i9 >= 500) {
            return 4;
        }
        if (i9 > 640 && i10 > 480) {
            return 4;
        }
        if (i9 <= 480 || i10 <= 640) {
            return i9 >= 360 ? 3 : 2;
        }
        return 4;
    }

    public boolean e() {
        return this.f7316a.getResources().getBoolean(n.AbstractC2961b.f28952a);
    }

    public boolean f() {
        return true;
    }
}
