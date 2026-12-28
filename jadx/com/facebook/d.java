package com.facebook;

import R1.A;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.facebook.AccessToken;
import com.facebook.GraphRequest;
import com.facebook.d;
import com.facebook.g;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n2.W;
import org.json.JSONArray;
import org.json.JSONObject;
import w0.C2433a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d {

    /* renamed from: f, reason: collision with root package name */
    public static final a f11096f = new a(null);

    /* renamed from: g, reason: collision with root package name */
    private static d f11097g;

    /* renamed from: a, reason: collision with root package name */
    private final C2433a f11098a;

    /* renamed from: b, reason: collision with root package name */
    private final com.facebook.a f11099b;

    /* renamed from: c, reason: collision with root package name */
    private AccessToken f11100c;

    /* renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f11101d;

    /* renamed from: e, reason: collision with root package name */
    private Date f11102e;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final GraphRequest c(AccessToken accessToken, GraphRequest.b bVar) {
            e f5 = f(accessToken);
            Bundle bundle = new Bundle();
            bundle.putString("grant_type", f5.a());
            bundle.putString("client_id", accessToken.O());
            bundle.putString("fields", "access_token,expires_at,expires_in,data_access_expiration_time,graph_domain");
            GraphRequest x5 = GraphRequest.f11045n.x(accessToken, f5.b(), bVar);
            x5.H(bundle);
            x5.G(A.f2201a);
            return x5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final GraphRequest d(AccessToken accessToken, GraphRequest.b bVar) {
            Bundle bundle = new Bundle();
            bundle.putString("fields", "permission,status");
            GraphRequest x5 = GraphRequest.f11045n.x(accessToken, "me/permissions", bVar);
            x5.H(bundle);
            x5.G(A.f2201a);
            return x5;
        }

        private final e f(AccessToken accessToken) {
            String r5 = accessToken.r();
            if (r5 == null) {
                r5 = "facebook";
            }
            return Intrinsics.a(r5, "instagram") ? new c() : new b();
        }

        public final d e() {
            d dVar;
            d dVar2 = d.f11097g;
            if (dVar2 != null) {
                return dVar2;
            }
            synchronized (this) {
                dVar = d.f11097g;
                if (dVar == null) {
                    C2433a b5 = C2433a.b(com.facebook.e.l());
                    Intrinsics.checkNotNullExpressionValue(b5, "getInstance(...)");
                    d dVar3 = new d(b5, new com.facebook.a());
                    d.f11097g = dVar3;
                    dVar = dVar3;
                }
            }
            return dVar;
        }

        private a() {
        }
    }

    public static final class b implements e {

        /* renamed from: a, reason: collision with root package name */
        private final String f11103a = "oauth/access_token";

        /* renamed from: b, reason: collision with root package name */
        private final String f11104b = "fb_extend_sso_token";

        @Override // com.facebook.d.e
        public String a() {
            return this.f11104b;
        }

        @Override // com.facebook.d.e
        public String b() {
            return this.f11103a;
        }
    }

    public static final class c implements e {

        /* renamed from: a, reason: collision with root package name */
        private final String f11105a = "refresh_access_token";

        /* renamed from: b, reason: collision with root package name */
        private final String f11106b = "ig_refresh_token";

        @Override // com.facebook.d.e
        public String a() {
            return this.f11106b;
        }

        @Override // com.facebook.d.e
        public String b() {
            return this.f11105a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.facebook.d$d, reason: collision with other inner class name */
    static final class C0172d {

        /* renamed from: a, reason: collision with root package name */
        private String f11107a;

        /* renamed from: b, reason: collision with root package name */
        private int f11108b;

        /* renamed from: c, reason: collision with root package name */
        private int f11109c;

        /* renamed from: d, reason: collision with root package name */
        private Long f11110d;

        /* renamed from: e, reason: collision with root package name */
        private String f11111e;

        public final String a() {
            return this.f11107a;
        }

        public final Long b() {
            return this.f11110d;
        }

        public final int c() {
            return this.f11108b;
        }

        public final int d() {
            return this.f11109c;
        }

        public final String e() {
            return this.f11111e;
        }

        public final void f(String str) {
            this.f11107a = str;
        }

        public final void g(Long l5) {
            this.f11110d = l5;
        }

        public final void h(int i5) {
            this.f11108b = i5;
        }

        public final void i(int i5) {
            this.f11109c = i5;
        }

        public final void j(String str) {
            this.f11111e = str;
        }
    }

    public interface e {
        String a();

        String b();
    }

    public d(C2433a c2433a, com.facebook.a aVar) {
        Intrinsics.checkNotNullParameter(c2433a, "localBroadcastManager");
        Intrinsics.checkNotNullParameter(aVar, "accessTokenCache");
        this.f11098a = c2433a;
        this.f11099b = aVar;
        this.f11101d = new AtomicBoolean(false);
        this.f11102e = new Date(0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(d dVar, AccessToken.a aVar) {
        Intrinsics.checkNotNullParameter(dVar, "this$0");
        dVar.m(aVar);
    }

    private final void m(final AccessToken.a aVar) {
        final AccessToken i5 = i();
        if (i5 == null) {
            if (aVar != null) {
                aVar.a(new R1.j("No current access token to refresh"));
                return;
            }
            return;
        }
        if (!this.f11101d.compareAndSet(false, true)) {
            if (aVar != null) {
                aVar.a(new R1.j("Refresh already in progress"));
                return;
            }
            return;
        }
        this.f11102e = new Date();
        final HashSet hashSet = new HashSet();
        final HashSet hashSet2 = new HashSet();
        final HashSet hashSet3 = new HashSet();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final C0172d c0172d = new C0172d();
        a aVar2 = f11096f;
        g gVar = new g(aVar2.d(i5, new GraphRequest.b() { // from class: R1.b
            @Override // com.facebook.GraphRequest.b
            public final void a(com.facebook.h hVar) {
                com.facebook.d.n(atomicBoolean, hashSet, hashSet2, hashSet3, hVar);
            }
        }), aVar2.c(i5, new GraphRequest.b() { // from class: com.facebook.b
            @Override // com.facebook.GraphRequest.b
            public final void a(h hVar) {
                d.o(d.C0172d.this, hVar);
            }
        }));
        gVar.d(new g.a() { // from class: com.facebook.c
            @Override // com.facebook.g.a
            public final void a(g gVar2) {
                d.p(d.C0172d.this, i5, aVar, atomicBoolean, hashSet, hashSet2, hashSet3, this, gVar2);
            }
        });
        gVar.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(AtomicBoolean atomicBoolean, Set set, Set set2, Set set3, h hVar) {
        JSONArray optJSONArray;
        Intrinsics.checkNotNullParameter(atomicBoolean, "$permissionsCallSucceeded");
        Intrinsics.checkNotNullParameter(set, "$permissions");
        Intrinsics.checkNotNullParameter(set2, "$declinedPermissions");
        Intrinsics.checkNotNullParameter(set3, "$expiredPermissions");
        Intrinsics.checkNotNullParameter(hVar, "response");
        JSONObject d5 = hVar.d();
        if (d5 == null || (optJSONArray = d5.optJSONArray("data")) == null) {
            return;
        }
        atomicBoolean.set(true);
        int length = optJSONArray.length();
        for (int i5 = 0; i5 < length; i5++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i5);
            if (optJSONObject != null) {
                String optString = optJSONObject.optString("permission");
                String optString2 = optJSONObject.optString("status");
                if (!W.d0(optString) && !W.d0(optString2)) {
                    Intrinsics.c(optString2);
                    Locale locale = Locale.US;
                    Intrinsics.checkNotNullExpressionValue(locale, "US");
                    String lowerCase = optString2.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    Intrinsics.c(lowerCase);
                    int hashCode = lowerCase.hashCode();
                    if (hashCode == -1309235419) {
                        if (lowerCase.equals("expired")) {
                            set3.add(optString);
                        }
                        Log.w("AccessTokenManager", "Unexpected status: " + lowerCase);
                    } else if (hashCode != 280295099) {
                        if (hashCode == 568196142 && lowerCase.equals("declined")) {
                            set2.add(optString);
                        }
                        Log.w("AccessTokenManager", "Unexpected status: " + lowerCase);
                    } else {
                        if (lowerCase.equals("granted")) {
                            set.add(optString);
                        }
                        Log.w("AccessTokenManager", "Unexpected status: " + lowerCase);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(C0172d c0172d, h hVar) {
        Intrinsics.checkNotNullParameter(c0172d, "$refreshResult");
        Intrinsics.checkNotNullParameter(hVar, "response");
        JSONObject d5 = hVar.d();
        if (d5 == null) {
            return;
        }
        c0172d.f(d5.optString("access_token"));
        c0172d.h(d5.optInt("expires_at"));
        c0172d.i(d5.optInt("expires_in"));
        c0172d.g(Long.valueOf(d5.optLong("data_access_expiration_time")));
        c0172d.j(d5.optString("graph_domain", null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ce A[Catch: all -> 0x005f, TryCatch #1 {all -> 0x005f, blocks: (B:3:0x0044, B:5:0x0050, B:7:0x005a, B:8:0x0064, B:11:0x006c, B:16:0x0078, B:20:0x0088, B:22:0x0094, B:24:0x00ca, B:26:0x00ce, B:27:0x00d2, B:30:0x00eb, B:33:0x00fa, B:36:0x0109, B:38:0x0114, B:41:0x0129, B:42:0x012d, B:58:0x0122, B:59:0x0103, B:60:0x00f4, B:61:0x00e5, B:62:0x00a6, B:64:0x00ae, B:67:0x014a), top: B:2:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0114 A[Catch: all -> 0x005f, TryCatch #1 {all -> 0x005f, blocks: (B:3:0x0044, B:5:0x0050, B:7:0x005a, B:8:0x0064, B:11:0x006c, B:16:0x0078, B:20:0x0088, B:22:0x0094, B:24:0x00ca, B:26:0x00ce, B:27:0x00d2, B:30:0x00eb, B:33:0x00fa, B:36:0x0109, B:38:0x0114, B:41:0x0129, B:42:0x012d, B:58:0x0122, B:59:0x0103, B:60:0x00f4, B:61:0x00e5, B:62:0x00a6, B:64:0x00ae, B:67:0x014a), top: B:2:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0129 A[Catch: all -> 0x005f, TryCatch #1 {all -> 0x005f, blocks: (B:3:0x0044, B:5:0x0050, B:7:0x005a, B:8:0x0064, B:11:0x006c, B:16:0x0078, B:20:0x0088, B:22:0x0094, B:24:0x00ca, B:26:0x00ce, B:27:0x00d2, B:30:0x00eb, B:33:0x00fa, B:36:0x0109, B:38:0x0114, B:41:0x0129, B:42:0x012d, B:58:0x0122, B:59:0x0103, B:60:0x00f4, B:61:0x00e5, B:62:0x00a6, B:64:0x00ae, B:67:0x014a), top: B:2:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0122 A[Catch: all -> 0x005f, TryCatch #1 {all -> 0x005f, blocks: (B:3:0x0044, B:5:0x0050, B:7:0x005a, B:8:0x0064, B:11:0x006c, B:16:0x0078, B:20:0x0088, B:22:0x0094, B:24:0x00ca, B:26:0x00ce, B:27:0x00d2, B:30:0x00eb, B:33:0x00fa, B:36:0x0109, B:38:0x0114, B:41:0x0129, B:42:0x012d, B:58:0x0122, B:59:0x0103, B:60:0x00f4, B:61:0x00e5, B:62:0x00a6, B:64:0x00ae, B:67:0x014a), top: B:2:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0103 A[Catch: all -> 0x005f, TryCatch #1 {all -> 0x005f, blocks: (B:3:0x0044, B:5:0x0050, B:7:0x005a, B:8:0x0064, B:11:0x006c, B:16:0x0078, B:20:0x0088, B:22:0x0094, B:24:0x00ca, B:26:0x00ce, B:27:0x00d2, B:30:0x00eb, B:33:0x00fa, B:36:0x0109, B:38:0x0114, B:41:0x0129, B:42:0x012d, B:58:0x0122, B:59:0x0103, B:60:0x00f4, B:61:0x00e5, B:62:0x00a6, B:64:0x00ae, B:67:0x014a), top: B:2:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f4 A[Catch: all -> 0x005f, TryCatch #1 {all -> 0x005f, blocks: (B:3:0x0044, B:5:0x0050, B:7:0x005a, B:8:0x0064, B:11:0x006c, B:16:0x0078, B:20:0x0088, B:22:0x0094, B:24:0x00ca, B:26:0x00ce, B:27:0x00d2, B:30:0x00eb, B:33:0x00fa, B:36:0x0109, B:38:0x0114, B:41:0x0129, B:42:0x012d, B:58:0x0122, B:59:0x0103, B:60:0x00f4, B:61:0x00e5, B:62:0x00a6, B:64:0x00ae, B:67:0x014a), top: B:2:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e5 A[Catch: all -> 0x005f, TryCatch #1 {all -> 0x005f, blocks: (B:3:0x0044, B:5:0x0050, B:7:0x005a, B:8:0x0064, B:11:0x006c, B:16:0x0078, B:20:0x0088, B:22:0x0094, B:24:0x00ca, B:26:0x00ce, B:27:0x00d2, B:30:0x00eb, B:33:0x00fa, B:36:0x0109, B:38:0x0114, B:41:0x0129, B:42:0x012d, B:58:0x0122, B:59:0x0103, B:60:0x00f4, B:61:0x00e5, B:62:0x00a6, B:64:0x00ae, B:67:0x014a), top: B:2:0x0044 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void p(com.facebook.d.C0172d r29, com.facebook.AccessToken r30, com.facebook.AccessToken.a r31, java.util.concurrent.atomic.AtomicBoolean r32, java.util.Set r33, java.util.Set r34, java.util.Set r35, com.facebook.d r36, com.facebook.g r37) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.d.p(com.facebook.d$d, com.facebook.AccessToken, com.facebook.AccessToken$a, java.util.concurrent.atomic.AtomicBoolean, java.util.Set, java.util.Set, java.util.Set, com.facebook.d, com.facebook.g):void");
    }

    private final void q(AccessToken accessToken, AccessToken accessToken2) {
        Intent intent = new Intent(com.facebook.e.l(), (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
        intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_ACCESS_TOKEN", accessToken);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_ACCESS_TOKEN", accessToken2);
        this.f11098a.d(intent);
    }

    private final void s(AccessToken accessToken, boolean z5) {
        AccessToken accessToken2 = this.f11100c;
        this.f11100c = accessToken;
        this.f11101d.set(false);
        this.f11102e = new Date(0L);
        if (z5) {
            if (accessToken != null) {
                this.f11099b.g(accessToken);
            } else {
                this.f11099b.a();
                W.i(com.facebook.e.l());
            }
        }
        if (W.e(accessToken2, accessToken)) {
            return;
        }
        q(accessToken2, accessToken);
        t();
    }

    private final void t() {
        Context l5 = com.facebook.e.l();
        AccessToken.c cVar = AccessToken.f10947l;
        AccessToken e5 = cVar.e();
        AlarmManager alarmManager = (AlarmManager) l5.getSystemService("alarm");
        if (cVar.g()) {
            if ((e5 != null ? e5.q() : null) == null || alarmManager == null) {
                return;
            }
            Intent intent = new Intent(l5, (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
            intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
            try {
                alarmManager.set(1, e5.q().getTime(), Build.VERSION.SDK_INT >= 23 ? PendingIntent.getBroadcast(l5, 0, intent, 67108864) : PendingIntent.getBroadcast(l5, 0, intent, 0));
            } catch (Exception unused) {
            }
        }
    }

    private final boolean u() {
        AccessToken i5 = i();
        if (i5 == null) {
            return false;
        }
        long time = new Date().getTime();
        return i5.y().b() && time - this.f11102e.getTime() > 3600000 && time - i5.v().getTime() > 86400000;
    }

    public final void g() {
        q(i(), i());
    }

    public final void h() {
        if (u()) {
            k(null);
        }
    }

    public final AccessToken i() {
        return this.f11100c;
    }

    public final boolean j() {
        AccessToken f5 = this.f11099b.f();
        if (f5 == null) {
            return false;
        }
        s(f5, false);
        return true;
    }

    public final void k(final AccessToken.a aVar) {
        if (Intrinsics.a(Looper.getMainLooper(), Looper.myLooper())) {
            m(aVar);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: R1.a
                @Override // java.lang.Runnable
                public final void run() {
                    com.facebook.d.l(com.facebook.d.this, aVar);
                }
            });
        }
    }

    public final void r(AccessToken accessToken) {
        s(accessToken, true);
    }
}
