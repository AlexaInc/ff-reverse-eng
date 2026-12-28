package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class j6 {

    /* renamed from: a, reason: collision with root package name */
    private final X2 f16373a;

    public j6(X2 x22) {
        this.f16373a = x22;
    }

    final void a(String str, Bundle bundle) {
        String uri;
        X2 x22 = this.f16373a;
        x22.f().h();
        if (x22.o()) {
            return;
        }
        if (bundle.isEmpty()) {
            uri = null;
        } else {
            if (true == str.isEmpty()) {
                str = "auto";
            }
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            uri = builder.build().toString();
        }
        if (TextUtils.isEmpty(uri)) {
            return;
        }
        x22.H().f15816y.b(uri);
        x22.H().f15817z.b(x22.d().a());
    }

    final void b() {
        X2 x22 = this.f16373a;
        x22.f().h();
        if (d()) {
            if (e()) {
                x22.H().f15816y.b(null);
                Bundle bundle = new Bundle();
                bundle.putString("source", "(not set)");
                bundle.putString("medium", "(not set)");
                bundle.putString("_cis", "intent");
                bundle.putLong("_cc", 1L);
                x22.K().F("auto", "_cmpx", bundle);
            } else {
                String a5 = x22.H().f15816y.a();
                if (TextUtils.isEmpty(a5)) {
                    x22.b().t().a("Cache still valid but referrer not found");
                } else {
                    long a6 = x22.H().f15817z.a() / 3600000;
                    Uri parse = Uri.parse(a5);
                    Bundle bundle2 = new Bundle();
                    Pair pair = new Pair(parse.getPath(), bundle2);
                    for (String str : parse.getQueryParameterNames()) {
                        bundle2.putString(str, parse.getQueryParameter(str));
                    }
                    ((Bundle) pair.second).putLong("_cc", (a6 - 1) * 3600000);
                    Object obj = pair.first;
                    x22.K().F(obj == null ? "app" : (String) obj, "_cmp", (Bundle) pair.second);
                }
                x22.H().f15816y.b(null);
            }
            x22.H().f15817z.b(0L);
        }
    }

    final void c() {
        if (d() && e()) {
            this.f16373a.H().f15816y.b(null);
        }
    }

    final boolean d() {
        return this.f16373a.H().f15817z.a() > 0;
    }

    final boolean e() {
        if (!d()) {
            return false;
        }
        X2 x22 = this.f16373a;
        return x22.d().a() - x22.H().f15817z.a() > x22.B().C(null, AbstractC1298h2.f16281j0);
    }
}
