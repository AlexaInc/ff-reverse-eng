package com.beetalk.sdk.vk;

import androidx.appcompat.app.AbstractActivityC0442c;
import androidx.lifecycle.r;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.C0713k;
import com.garena.pay.android.l;
import com.vk.id.AccessToken;
import com.vk.id.VKID;
import com.vk.id.VKIDAuthFail;
import com.vk.id.auth.AuthCodeData;
import com.vk.id.auth.VKIDAuthCallback;
import com.vk.id.auth.VKIDAuthParams;
import com.vk.id.refresh.VKIDRefreshTokenCallback;
import com.vk.id.refresh.VKIDRefreshTokenFail;
import com.vk.id.refresh.VKIDRefreshTokenParams;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.L;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s7.n;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b {

    /* renamed from: c, reason: collision with root package name */
    public static final a f10885c = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final AbstractActivityC0442c f10886a;

    /* renamed from: b, reason: collision with root package name */
    private X.e f10887b;

    @Metadata
    public static final class a {

        @Metadata
        /* renamed from: com.beetalk.sdk.vk.b$a$a, reason: collision with other inner class name */
        public static final class C0167a implements VKIDRefreshTokenCallback {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ c1.j f10888a;

            C0167a(c1.j jVar) {
                this.f10888a = jVar;
            }

            public void onFail(VKIDRefreshTokenFail vKIDRefreshTokenFail) {
                Intrinsics.checkNotNullParameter(vKIDRefreshTokenFail, "fail");
                this.f10888a.f(new AbstractC0168b.c(vKIDRefreshTokenFail));
            }

            public void onSuccess(AccessToken accessToken) {
                Intrinsics.checkNotNullParameter(accessToken, "token");
                this.f10888a.g(accessToken);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Set b() {
            return L.i(new String[]{"wall", "photos", "video", "friends"});
        }

        public final c1.i c(r rVar) {
            Intrinsics.checkNotNullParameter(rVar, "lifecycleOwner");
            c1.j jVar = new c1.j();
            try {
            } catch (Exception e5) {
                C0713k.b(e5);
                String message = e5.getMessage();
                jVar.f(new AbstractC0168b.C0169b(message != null ? message : "VKID is not initialized"));
            }
            if (h.c(X.M(), true)) {
                VKID.Companion.getInstance().refreshToken(rVar, new C0167a(jVar), new VKIDRefreshTokenParams.Builder().build());
                c1.i a5 = jVar.a();
                Intrinsics.checkNotNullExpressionValue(a5, "getTask(...)");
                return a5;
            }
            jVar.f(new AbstractC0168b.C0169b("VKID is not initialized"));
            c1.i a6 = jVar.a();
            Intrinsics.checkNotNullExpressionValue(a6, "getTask(...)");
            return a6;
        }

        private a() {
        }
    }

    @Metadata
    /* renamed from: com.beetalk.sdk.vk.b$b, reason: collision with other inner class name */
    public static abstract class AbstractC0168b extends Exception {

        @Metadata
        /* renamed from: com.beetalk.sdk.vk.b$b$a */
        public static final class a extends AbstractC0168b {

            /* renamed from: a, reason: collision with root package name */
            private final VKIDAuthFail f10889a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull VKIDAuthFail vKIDAuthFail) {
                super(vKIDAuthFail.getDescription(), null);
                Intrinsics.checkNotNullParameter(vKIDAuthFail, "rawError");
                this.f10889a = vKIDAuthFail;
            }

            public final VKIDAuthFail b() {
                return this.f10889a;
            }
        }

        @Metadata
        /* renamed from: com.beetalk.sdk.vk.b$b$b, reason: collision with other inner class name */
        public static final class C0169b extends AbstractC0168b {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0169b(@NotNull String str) {
                super(str, null);
                Intrinsics.checkNotNullParameter(str, "message");
            }
        }

        @Metadata
        /* renamed from: com.beetalk.sdk.vk.b$b$c */
        public static final class c extends AbstractC0168b {

            /* renamed from: a, reason: collision with root package name */
            private final VKIDRefreshTokenFail f10890a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(@NotNull VKIDRefreshTokenFail vKIDRefreshTokenFail) {
                super(vKIDRefreshTokenFail.getDescription(), null);
                Intrinsics.checkNotNullParameter(vKIDRefreshTokenFail, "rawError");
                this.f10890a = vKIDRefreshTokenFail;
            }

            public final VKIDRefreshTokenFail b() {
                return this.f10890a;
            }
        }

        public /* synthetic */ AbstractC0168b(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        public final l a() {
            if (!(this instanceof a)) {
                if (!(this instanceof c)) {
                    if (this instanceof C0169b) {
                        return l.UNSUPPORTED_API;
                    }
                    throw new n();
                }
                VKIDRefreshTokenFail b5 = ((c) this).b();
                if (b5 instanceof VKIDRefreshTokenFail.FailedOAuthState) {
                    return l.REFRESH_TOKEN_FAILED;
                }
                if (b5 instanceof VKIDRefreshTokenFail.FailedApiCall) {
                    return l.NETWORK_EXCEPTION;
                }
                if (b5 instanceof VKIDRefreshTokenFail.NotAuthenticated) {
                    return l.INVALID_LOGIN_STATUS;
                }
                throw new n();
            }
            VKIDAuthFail b6 = ((a) this).b();
            if (b6 instanceof VKIDAuthFail.FailedOAuth) {
                return l.LOGIN_FAILED;
            }
            if (b6 instanceof VKIDAuthFail.FailedOAuthState) {
                return l.INVALID_LOGIN_STATUS;
            }
            if (b6 instanceof VKIDAuthFail.FailedRedirectActivity) {
                return l.CANNOT_START_ACTIVITY;
            }
            if (b6 instanceof VKIDAuthFail.FailedApiCall) {
                return l.NETWORK_EXCEPTION;
            }
            if (b6 instanceof VKIDAuthFail.Canceled) {
                return l.USER_CANCELLED;
            }
            if (b6 instanceof VKIDAuthFail.NoBrowserAvailable) {
                return l.UNSUPPORTED_API;
            }
            throw new n();
        }

        private AbstractC0168b(String str) {
            super(str);
        }
    }

    @Metadata
    static final class c extends G7.n implements Function0<c1.i> {
        c() {
            super(0);
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final c1.i invoke() {
            return b.f10885c.c(b.this.f10886a);
        }
    }

    @Metadata
    static final class d extends G7.n implements Function1<c1.i, Boolean> {

        /* renamed from: b, reason: collision with root package name */
        public static final d f10892b = new d();

        d() {
            super(1);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(c1.i iVar) {
            Intrinsics.checkNotNullParameter(iVar, "it");
            return Boolean.valueOf(com.beetalk.sdk.vk.c.a(iVar));
        }
    }

    @Metadata
    static final class e<TTaskResult, TContinuationResult> implements c1.g {
        e() {
        }

        @Override // c1.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Void a(c1.i iVar) {
            if (!iVar.z()) {
                if (iVar.x()) {
                    X.e eVar = b.this.f10887b;
                    if (eVar == null) {
                        return null;
                    }
                    eVar.onPluginResult(F2.a.b(l.USER_CANCELLED, ""));
                    return null;
                }
                X.e eVar2 = b.this.f10887b;
                if (eVar2 == null) {
                    return null;
                }
                eVar2.onPluginResult(F2.a.i(iVar.v()));
                return null;
            }
            Exception u5 = iVar.u();
            if (!(u5 instanceof AbstractC0168b)) {
                X.e eVar3 = b.this.f10887b;
                if (eVar3 == null) {
                    return null;
                }
                eVar3.onPluginResult(com.beetalk.sdk.exts.g.a(l.UNKNOWN_ERROR, ""));
                return null;
            }
            X.e eVar4 = b.this.f10887b;
            if (eVar4 == null) {
                return null;
            }
            l a5 = ((AbstractC0168b) u5).a();
            String message = u5.getMessage();
            eVar4.onPluginResult(com.beetalk.sdk.exts.g.a(a5, message != null ? message : ""));
            return null;
        }
    }

    @Metadata
    public static final class f implements VKIDAuthCallback {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ c1.j f10894a;

        f(c1.j jVar) {
            this.f10894a = jVar;
        }

        public void onAuth(AccessToken accessToken) {
            Intrinsics.checkNotNullParameter(accessToken, "accessToken");
            this.f10894a.g(accessToken);
        }

        public void onAuthCode(AuthCodeData authCodeData, boolean z5) {
            VKIDAuthCallback.DefaultImpls.onAuthCode(this, authCodeData, z5);
        }

        public void onFail(VKIDAuthFail vKIDAuthFail) {
            Intrinsics.checkNotNullParameter(vKIDAuthFail, "fail");
            this.f10894a.f(new AbstractC0168b.a(vKIDAuthFail));
        }
    }

    public b(@NotNull AbstractActivityC0442c abstractActivityC0442c) {
        Intrinsics.checkNotNullParameter(abstractActivityC0442c, "activity");
        this.f10886a = abstractActivityC0442c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c1.i e(b bVar, c1.i iVar) {
        Intrinsics.checkNotNullParameter(bVar, "this$0");
        return iVar.z() ? bVar.f() : iVar;
    }

    private final c1.i f() {
        c1.j jVar = new c1.j();
        try {
        } catch (Exception e5) {
            C0713k.b(e5);
            String message = e5.getMessage();
            jVar.f(new AbstractC0168b.C0169b(message != null ? message : "VKID is not initialized"));
        }
        if (!h.c(X.M(), true)) {
            jVar.f(new AbstractC0168b.C0169b("VKID is not initialized"));
            c1.i a5 = jVar.a();
            Intrinsics.checkNotNullExpressionValue(a5, "getTask(...)");
            return a5;
        }
        VKIDAuthParams.Builder builder = new VKIDAuthParams.Builder();
        builder.setScopes(f10885c.b());
        VKID.Companion.getInstance().authorize(this.f10886a, new f(jVar), builder.build());
        c1.i a6 = jVar.a();
        Intrinsics.checkNotNullExpressionValue(a6, "getTask(...)");
        return a6;
    }

    public final void d() {
        C0713k.a("Start VK login", new Object[0]);
        try {
            if (h.c(X.M(), true)) {
                com.beetalk.sdk.exts.l.a(com.beetalk.sdk.exts.l.b(3, new c()), d.f10892b).b(new c1.g() { // from class: com.beetalk.sdk.vk.a
                    @Override // c1.g
                    public final Object a(c1.i iVar) {
                        c1.i e5;
                        e5 = b.e(b.this, iVar);
                        return e5;
                    }
                }).l(new e(), c1.i.f9285k);
                return;
            }
            X.e eVar = this.f10887b;
            if (eVar != null) {
                eVar.onPluginResult(com.beetalk.sdk.exts.g.a(l.UNSUPPORTED_API, "VKID is not initialized"));
            }
        } catch (Exception e5) {
            C0713k.b(e5);
            X.e eVar2 = this.f10887b;
            if (eVar2 != null) {
                l lVar = l.UNSUPPORTED_API;
                String message = e5.getMessage();
                eVar2.onPluginResult(com.beetalk.sdk.exts.g.a(lVar, message != null ? message : "VKID is not initialized"));
            }
        }
    }

    public final void g(X.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "callback");
        this.f10887b = eVar;
    }
}
