package com.facebook;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.AbstractActivityC0504h;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.facebook.login.r;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n2.C2210K;
import n2.C2227n;
import n2.W;
import v2.InterfaceC2425a;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class FacebookActivity extends AbstractActivityC0504h {

    /* renamed from: f1, reason: collision with root package name */
    public static final a f11017f1 = new a(null);

    /* renamed from: g1, reason: collision with root package name */
    private static final String f11018g1 = FacebookActivity.class.getName();

    /* renamed from: e1, reason: collision with root package name */
    private Fragment f11019e1;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final void p0() {
        Intent intent = getIntent();
        Intrinsics.c(intent);
        R1.j t5 = C2210K.t(C2210K.y(intent));
        Intent intent2 = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
        setResult(0, C2210K.n(intent2, null, t5));
        finish();
    }

    @Override // androidx.fragment.app.AbstractActivityC0504h, android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        Intrinsics.checkNotNullParameter(str, "prefix");
        Intrinsics.checkNotNullParameter(printWriter, "writer");
        InterfaceC2425a.f23204a.a();
        super.dump(str, fileDescriptor, printWriter, strArr);
    }

    public final Fragment n0() {
        return this.f11019e1;
    }

    protected Fragment o0() {
        Intent intent = getIntent();
        FragmentManager g02 = g0();
        Intrinsics.checkNotNullExpressionValue(g02, "getSupportFragmentManager(...)");
        Fragment g03 = g02.g0("SingleFragment");
        if (g03 != null) {
            return g03;
        }
        if (Intrinsics.a("FacebookDialogFragment", intent.getAction())) {
            C2227n c2227n = new C2227n();
            c2227n.F1(true);
            c2227n.X1(g02, "SingleFragment");
            return c2227n;
        }
        r rVar = new r();
        rVar.F1(true);
        g02.n().b(h2.c.f19055c, rVar, "SingleFragment").g();
        return rVar;
    }

    @Override // g.AbstractActivityC1498j, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        Fragment fragment = this.f11019e1;
        if (fragment != null) {
            fragment.onConfigurationChanged(configuration);
        }
    }

    @Override // androidx.fragment.app.AbstractActivityC0504h, g.AbstractActivityC1498j, androidx.core.app.g, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (!e.F()) {
            W.k0(f11018g1, "Facebook SDK not initialized. Make sure you call sdkInitialize inside your Application's onCreate method.");
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            e.M(applicationContext);
        }
        setContentView(h2.d.f19059a);
        if (Intrinsics.a("PassThrough", intent.getAction())) {
            p0();
        } else {
            this.f11019e1 = o0();
        }
    }
}
