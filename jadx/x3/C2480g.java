package x3;

import android.app.Activity;
import androidx.fragment.app.AbstractActivityC0504h;
import z3.AbstractC2546k;

/* renamed from: x3.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C2480g {

    /* renamed from: a, reason: collision with root package name */
    private final Object f23978a;

    public C2480g(Activity activity) {
        AbstractC2546k.m(activity, "Activity must not be null");
        this.f23978a = activity;
    }

    public final boolean a() {
        return this.f23978a instanceof AbstractActivityC0504h;
    }

    public final boolean b() {
        return this.f23978a instanceof Activity;
    }

    public final Activity c() {
        return (Activity) this.f23978a;
    }

    public final AbstractActivityC0504h d() {
        return (AbstractActivityC0504h) this.f23978a;
    }
}
