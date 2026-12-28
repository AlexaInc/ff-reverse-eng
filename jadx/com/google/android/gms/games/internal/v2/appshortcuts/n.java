package com.google.android.gms.games.internal.v2.appshortcuts;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class n extends GoogleApi {

    /* renamed from: l, reason: collision with root package name */
    private static final a.g f13600l;

    /* renamed from: m, reason: collision with root package name */
    private static final a.AbstractC0184a f13601m;

    /* renamed from: n, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a f13602n;

    static {
        a.g gVar = new a.g();
        f13600l = gVar;
        j jVar = new j();
        f13601m = jVar;
        f13602n = new com.google.android.gms.common.api.a("GamesAppShortcuts.API", jVar, gVar);
    }

    n(Activity activity) {
        super(activity, f13602n, (a.d) a.d.f12733q, GoogleApi.a.f12710c);
    }

    n(Context context) {
        super(context, f13602n, a.d.f12733q, GoogleApi.a.f12710c);
    }
}
