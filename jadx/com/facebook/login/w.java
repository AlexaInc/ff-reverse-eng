package com.facebook.login;

import R1.C0331f;
import R1.InterfaceC0330e;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.util.Pair;
import androidx.activity.result.ActivityResultLauncher;
import com.facebook.AccessToken;
import com.facebook.AuthenticationToken;
import com.facebook.FacebookActivity;
import com.facebook.Profile;
import com.facebook.login.LoginClient;
import com.facebook.login.w;
import i.InterfaceC1588a;
import j.AbstractC1600a;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.L;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import n2.C2218e;
import n2.C2220g;
import n2.X;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class w {

    /* renamed from: j, reason: collision with root package name */
    public static final c f11388j;

    /* renamed from: k, reason: collision with root package name */
    private static final Set f11389k;

    /* renamed from: l, reason: collision with root package name */
    private static final String f11390l;

    /* renamed from: m, reason: collision with root package name */
    private static volatile w f11391m;

    /* renamed from: c, reason: collision with root package name */
    private final SharedPreferences f11394c;

    /* renamed from: e, reason: collision with root package name */
    private String f11396e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f11397f;

    /* renamed from: h, reason: collision with root package name */
    private boolean f11399h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f11400i;

    /* renamed from: a, reason: collision with root package name */
    private n f11392a = n.f11348h;

    /* renamed from: b, reason: collision with root package name */
    private EnumC0784d f11393b = EnumC0784d.f11326d;

    /* renamed from: d, reason: collision with root package name */
    private String f11395d = "rerequest";

    /* renamed from: g, reason: collision with root package name */
    private z f11398g = z.f11414c;

    private static final class a implements D {

        /* renamed from: a, reason: collision with root package name */
        private final Activity f11401a;

        public a(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.f11401a = activity;
        }

        @Override // com.facebook.login.D
        public Activity a() {
            return this.f11401a;
        }

        @Override // com.facebook.login.D
        public void startActivityForResult(Intent intent, int i5) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            a().startActivityForResult(intent, i5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class b implements D {

        /* renamed from: a, reason: collision with root package name */
        private final i.d f11402a;

        /* renamed from: b, reason: collision with root package name */
        private final InterfaceC0330e f11403b;

        public static final class a extends AbstractC1600a {
            a() {
            }

            @Override // j.AbstractC1600a
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public Intent a(Context context, Intent intent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "input");
                return intent;
            }

            @Override // j.AbstractC1600a
            /* renamed from: e, reason: merged with bridge method [inline-methods] */
            public Pair c(int i5, Intent intent) {
                Pair create = Pair.create(Integer.valueOf(i5), intent);
                Intrinsics.checkNotNullExpressionValue(create, "create(...)");
                return create;
            }
        }

        /* renamed from: com.facebook.login.w$b$b, reason: collision with other inner class name */
        public static final class C0173b {

            /* renamed from: a, reason: collision with root package name */
            private ActivityResultLauncher f11404a;

            public final ActivityResultLauncher a() {
                return this.f11404a;
            }

            public final void b(ActivityResultLauncher activityResultLauncher) {
                this.f11404a = activityResultLauncher;
            }
        }

        public b(i.d dVar, InterfaceC0330e interfaceC0330e) {
            Intrinsics.checkNotNullParameter(dVar, "activityResultRegistryOwner");
            Intrinsics.checkNotNullParameter(interfaceC0330e, "callbackManager");
            this.f11402a = dVar;
            this.f11403b = interfaceC0330e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(b bVar, C0173b c0173b, Pair pair) {
            Intrinsics.checkNotNullParameter(bVar, "this$0");
            Intrinsics.checkNotNullParameter(c0173b, "$launcherHolder");
            InterfaceC0330e interfaceC0330e = bVar.f11403b;
            int b5 = C2218e.c.f22525b.b();
            Object obj = pair.first;
            Intrinsics.checkNotNullExpressionValue(obj, "first");
            interfaceC0330e.a(b5, ((Number) obj).intValue(), (Intent) pair.second);
            ActivityResultLauncher a5 = c0173b.a();
            if (a5 != null) {
                a5.c();
            }
            c0173b.b(null);
        }

        @Override // com.facebook.login.D
        public Activity a() {
            Object obj = this.f11402a;
            if (obj instanceof Activity) {
                return (Activity) obj;
            }
            return null;
        }

        @Override // com.facebook.login.D
        public void startActivityForResult(Intent intent, int i5) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            final C0173b c0173b = new C0173b();
            c0173b.b(this.f11402a.h().m("facebook-login", new a(), new InterfaceC1588a() { // from class: com.facebook.login.x
                @Override // i.InterfaceC1588a
                public final void a(Object obj) {
                    w.b.c(w.b.this, c0173b, (Pair) obj);
                }
            }));
            ActivityResultLauncher a5 = c0173b.a();
            if (a5 != null) {
                a5.a(intent);
            }
        }
    }

    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Set d() {
            return L.i(new String[]{"ads_management", "create_event", "rsvp_event"});
        }

        public final y b(LoginClient.Request request, AccessToken accessToken, AuthenticationToken authenticationToken) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(accessToken, "newToken");
            Set B5 = request.B();
            Set p02 = CollectionsKt.p0(CollectionsKt.L(accessToken.w()));
            if (request.H()) {
                p02.retainAll(B5);
            }
            Set p03 = CollectionsKt.p0(CollectionsKt.L(B5));
            p03.removeAll(p02);
            return new y(accessToken, authenticationToken, p02, p03);
        }

        public w c() {
            if (w.f11391m == null) {
                synchronized (this) {
                    w.f11391m = new w();
                    Unit unit = Unit.a;
                }
            }
            w wVar = w.f11391m;
            if (wVar != null) {
                return wVar;
            }
            Intrinsics.q("instance");
            return null;
        }

        public final boolean e(String str) {
            return str != null && (StringsKt.J(str, "publish", false, 2, (Object) null) || StringsKt.J(str, "manage", false, 2, (Object) null) || w.f11389k.contains(str));
        }

        private c() {
        }
    }

    private static final class d {

        /* renamed from: a, reason: collision with root package name */
        public static final d f11405a = new d();

        /* renamed from: b, reason: collision with root package name */
        private static t f11406b;

        private d() {
        }

        public final synchronized t a(Context context) {
            if (context == null) {
                context = com.facebook.e.l();
            }
            if (context == null) {
                return null;
            }
            if (f11406b == null) {
                f11406b = new t(context, com.facebook.e.m());
            }
            return f11406b;
        }
    }

    static {
        c cVar = new c(null);
        f11388j = cVar;
        f11389k = cVar.d();
        String cls = w.class.toString();
        Intrinsics.checkNotNullExpressionValue(cls, "toString(...)");
        f11390l = cls;
    }

    public w() {
        X.o();
        SharedPreferences sharedPreferences = com.facebook.e.l().getSharedPreferences("com.facebook.loginManager", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.f11394c = sharedPreferences;
        if (!com.facebook.e.f11128q || C2220g.a() == null) {
            return;
        }
        androidx.browser.customtabs.c.a(com.facebook.e.l(), "com.android.chrome", new C0783c());
        androidx.browser.customtabs.c.b(com.facebook.e.l(), com.facebook.e.l().getPackageName());
    }

    private final void g(AccessToken accessToken, AuthenticationToken authenticationToken, LoginClient.Request request, R1.j jVar, boolean z5, R1.g gVar) {
        if (accessToken != null) {
            AccessToken.f10947l.i(accessToken);
            Profile.f11074h.a();
        }
        if (authenticationToken != null) {
            AuthenticationToken.f10964f.a(authenticationToken);
        }
        if (gVar != null) {
            y b5 = (accessToken == null || request == null) ? null : f11388j.b(request, accessToken, authenticationToken);
            if (z5 || (b5 != null && b5.b().isEmpty())) {
                gVar.a();
                return;
            }
            if (jVar != null) {
                gVar.b(jVar);
            } else {
                if (accessToken == null || b5 == null) {
                    return;
                }
                v(true);
                gVar.onSuccess(b5);
            }
        }
    }

    public static w i() {
        return f11388j.c();
    }

    private final void j(Context context, LoginClient.Result.a aVar, Map map, Exception exc, boolean z5, LoginClient.Request request) {
        t a5 = d.f11405a.a(context);
        if (a5 == null) {
            return;
        }
        if (request == null) {
            t.k(a5, "fb_mobile_login_complete", "Unexpected call to logCompleteLogin with null pendingAuthorizationRequest.", null, 4, null);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("try_login_activity", z5 ? "1" : "0");
        a5.f(request.i(), hashMap, aVar, map, exc, request.E() ? "foa_mobile_login_complete" : "fb_mobile_login_complete");
    }

    private final void l(i.d dVar, InterfaceC0330e interfaceC0330e, o oVar) {
        w(new b(dVar, interfaceC0330e), f(oVar));
    }

    private final void p(Context context, LoginClient.Request request) {
        t a5 = d.f11405a.a(context);
        if (a5 == null || request == null) {
            return;
        }
        a5.i(request, request.E() ? "foa_mobile_login_start" : "fb_mobile_login_start");
    }

    public static /* synthetic */ boolean r(w wVar, int i5, Intent intent, R1.g gVar, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onActivityResult");
        }
        if ((i6 & 4) != 0) {
            gVar = null;
        }
        return wVar.q(i5, intent, gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t(w wVar, R1.g gVar, int i5, Intent intent) {
        Intrinsics.checkNotNullParameter(wVar, "this$0");
        return wVar.q(i5, intent, gVar);
    }

    private final boolean u(Intent intent) {
        return com.facebook.e.l().getPackageManager().resolveActivity(intent, 0) != null;
    }

    private final void v(boolean z5) {
        SharedPreferences.Editor edit = this.f11394c.edit();
        edit.putBoolean("express_login_allowed", z5);
        edit.apply();
    }

    private final void w(D d5, LoginClient.Request request) {
        p(d5.a(), request);
        C2218e.f22518b.c(C2218e.c.f22525b.b(), new C2218e.a() { // from class: com.facebook.login.v
            @Override // n2.C2218e.a
            public final boolean a(int i5, Intent intent) {
                boolean x5;
                x5 = w.x(w.this, i5, intent);
                return x5;
            }
        });
        if (y(d5, request)) {
            return;
        }
        R1.j jVar = new R1.j("Log in attempt failed: FacebookActivity could not be started. Please make sure you added FacebookActivity to the AndroidManifest.");
        j(d5.a(), LoginClient.Result.a.f11288d, null, jVar, false, request);
        throw jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean x(w wVar, int i5, Intent intent) {
        Intrinsics.checkNotNullParameter(wVar, "this$0");
        return r(wVar, i5, intent, null, 4, null);
    }

    private final boolean y(D d5, LoginClient.Request request) {
        Intent h5 = h(request);
        if (!u(h5)) {
            return false;
        }
        try {
            d5.startActivityForResult(h5, LoginClient.f11245v.b());
            return true;
        } catch (ActivityNotFoundException unused) {
            return false;
        }
    }

    private final void z(Collection collection) {
        if (collection == null) {
            return;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (f11388j.e(str)) {
                throw new R1.j("Cannot pass a publish or manage permission (" + str + ") to a request for read authorization");
            }
        }
    }

    protected LoginClient.Request f(o oVar) {
        String a5;
        Intrinsics.checkNotNullParameter(oVar, "loginConfig");
        EnumC0781a enumC0781a = EnumC0781a.f11313a;
        try {
            a5 = C.b(oVar.a(), enumC0781a);
        } catch (R1.j unused) {
            enumC0781a = EnumC0781a.f11314b;
            a5 = oVar.a();
        }
        EnumC0781a enumC0781a2 = enumC0781a;
        String str = a5;
        n nVar = this.f11392a;
        Set q02 = CollectionsKt.q0(oVar.c());
        EnumC0784d enumC0784d = this.f11393b;
        String str2 = this.f11395d;
        String m5 = com.facebook.e.m();
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        LoginClient.Request request = new LoginClient.Request(nVar, q02, enumC0784d, str2, m5, uuid, this.f11398g, oVar.b(), oVar.a(), str, enumC0781a2);
        request.N(AccessToken.f10947l.g());
        request.J(this.f11396e);
        request.P(this.f11397f);
        request.I(this.f11399h);
        request.R(this.f11400i);
        return request;
    }

    protected Intent h(LoginClient.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intent intent = new Intent();
        intent.setClass(com.facebook.e.l(), FacebookActivity.class);
        intent.setAction(request.v().toString());
        Bundle bundle = new Bundle();
        bundle.putParcelable("request", request);
        intent.putExtra("com.facebook.LoginFragment:Request", bundle);
        return intent;
    }

    public final void k(Activity activity, o oVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(oVar, "loginConfig");
        if (activity instanceof i.d) {
            Log.w(f11390l, "You're calling logging in Facebook with an activity supports androidx activity result APIs. Please follow our document to upgrade to new APIs to avoid overriding onActivityResult().");
        }
        w(new a(activity), f(oVar));
    }

    public final void m(Activity activity, Collection collection) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        z(collection);
        k(activity, new o(collection, null, 2, null));
    }

    public final void n(i.d dVar, InterfaceC0330e interfaceC0330e, Collection collection) {
        Intrinsics.checkNotNullParameter(dVar, "activityResultRegistryOwner");
        Intrinsics.checkNotNullParameter(interfaceC0330e, "callbackManager");
        Intrinsics.checkNotNullParameter(collection, "permissions");
        z(collection);
        l(dVar, interfaceC0330e, new o(collection, null, 2, null));
    }

    public void o() {
        AccessToken.f10947l.i(null);
        AuthenticationToken.f10964f.a(null);
        Profile.f11074h.c(null);
        v(false);
    }

    public boolean q(int i5, Intent intent, R1.g gVar) {
        LoginClient.Result.a aVar;
        AccessToken accessToken;
        AuthenticationToken authenticationToken;
        Map map;
        LoginClient.Request request;
        boolean z5;
        AuthenticationToken authenticationToken2;
        LoginClient.Result.a aVar2 = LoginClient.Result.a.f11288d;
        R1.j jVar = null;
        boolean z6 = false;
        if (intent != null) {
            intent.setExtrasClassLoader(LoginClient.Result.class.getClassLoader());
            LoginClient.Result result = (LoginClient.Result) intent.getParcelableExtra("com.facebook.LoginFragment:Result");
            if (result != null) {
                LoginClient.Request request2 = result.f11283f;
                LoginClient.Result.a aVar3 = result.f11278a;
                if (i5 != -1) {
                    if (i5 != 0) {
                        accessToken = null;
                        authenticationToken2 = null;
                    } else {
                        accessToken = null;
                        authenticationToken2 = null;
                        z6 = true;
                    }
                } else if (aVar3 == LoginClient.Result.a.f11286b) {
                    accessToken = result.f11279b;
                    authenticationToken2 = result.f11280c;
                } else {
                    authenticationToken2 = null;
                    jVar = new C0331f(result.f11281d);
                    accessToken = null;
                }
                map = result.f11284g;
                request = request2;
                z5 = z6;
                authenticationToken = authenticationToken2;
                aVar = aVar3;
            }
            aVar = aVar2;
            accessToken = null;
            authenticationToken = null;
            map = null;
            request = null;
            z5 = false;
        } else {
            if (i5 == 0) {
                aVar = LoginClient.Result.a.f11287c;
                accessToken = null;
                authenticationToken = null;
                map = null;
                request = null;
                z5 = true;
            }
            aVar = aVar2;
            accessToken = null;
            authenticationToken = null;
            map = null;
            request = null;
            z5 = false;
        }
        if (jVar == null && accessToken == null && !z5) {
            jVar = new R1.j("Unexpected call to LoginManager.onActivityResult");
        }
        R1.j jVar2 = jVar;
        j(null, aVar, map, jVar2, true, request);
        g(accessToken, authenticationToken, request, jVar2, z5, gVar);
        return true;
    }

    public final void s(InterfaceC0330e interfaceC0330e, final R1.g gVar) {
        if (!(interfaceC0330e instanceof C2218e)) {
            throw new R1.j("Unexpected CallbackManager, please use the provided Factory.");
        }
        ((C2218e) interfaceC0330e).c(C2218e.c.f22525b.b(), new C2218e.a() { // from class: com.facebook.login.u
            @Override // n2.C2218e.a
            public final boolean a(int i5, Intent intent) {
                boolean t5;
                t5 = w.t(w.this, gVar, i5, intent);
                return t5;
            }
        });
    }
}
