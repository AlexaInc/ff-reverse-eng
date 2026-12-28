package x3;

/* renamed from: x3.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C3424g {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Object f32243a;

    public C3424g(android.app.Activity activity) {
        z3.AbstractC3519k.m(activity, "Activity must not be null");
        this.f32243a = activity;
    }

    public final boolean a() {
        return this.f32243a instanceof androidx.fragment.app.AbstractActivityC0842h;
    }

    public final boolean b() {
        return this.f32243a instanceof android.app.Activity;
    }

    public final android.app.Activity c() {
        return (android.app.Activity) this.f32243a;
    }

    public final androidx.fragment.app.AbstractActivityC0842h d() {
        return (androidx.fragment.app.AbstractActivityC0842h) this.f32243a;
    }
}
