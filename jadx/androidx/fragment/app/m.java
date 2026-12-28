package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class m extends j {

    /* renamed from: a, reason: collision with root package name */
    private final Activity f7189a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f7190b;

    /* renamed from: c, reason: collision with root package name */
    private final Handler f7191c;

    /* renamed from: d, reason: collision with root package name */
    private final int f7192d;

    /* renamed from: e, reason: collision with root package name */
    final FragmentManager f7193e;

    m(AbstractActivityC0504h abstractActivityC0504h) {
        this(abstractActivityC0504h, abstractActivityC0504h, new Handler(), 0);
    }

    Activity g() {
        return this.f7189a;
    }

    Context j() {
        return this.f7190b;
    }

    public Handler p() {
        return this.f7191c;
    }

    public abstract void s(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract Object t();

    public abstract LayoutInflater x();

    public void y(Fragment fragment, Intent intent, int i5, Bundle bundle) {
        if (i5 != -1) {
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        androidx.core.content.b.q(this.f7190b, intent, bundle);
    }

    public abstract void z();

    m(Activity activity, Context context, Handler handler, int i5) {
        this.f7193e = new u();
        this.f7189a = activity;
        this.f7190b = (Context) V.g.h(context, "context == null");
        this.f7191c = (Handler) V.g.h(handler, "handler == null");
        this.f7192d = i5;
    }
}
