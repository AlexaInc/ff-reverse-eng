package x3;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.api.internal.LifecycleFragment;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import z3.AbstractC2546k;

/* renamed from: x3.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC2481h {

    /* renamed from: a, reason: collision with root package name */
    protected final LifecycleFragment f23979a;

    protected AbstractC2481h(LifecycleFragment lifecycleFragment) {
        this.f23979a = lifecycleFragment;
    }

    public static LifecycleFragment c(Activity activity) {
        return d(new C2480g(activity));
    }

    protected static LifecycleFragment d(C2480g c2480g) {
        if (c2480g.a()) {
            return k0.J1(c2480g.d());
        }
        if (c2480g.b()) {
            return h0.b(c2480g.c());
        }
        throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
    }

    public Activity b() {
        Activity c5 = this.f23979a.c();
        AbstractC2546k.l(c5);
        return c5;
    }

    public void g() {
    }

    public void h() {
    }

    public void j() {
    }

    public void k() {
    }

    public void f(Bundle bundle) {
    }

    public void i(Bundle bundle) {
    }

    public void e(int i5, int i6, Intent intent) {
    }

    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
