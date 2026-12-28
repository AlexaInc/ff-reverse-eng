package com.beetalk.sdk.sns;

import F2.a;
import android.app.Activity;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.M;
import com.beetalk.sdk.helper.r;
import com.beetalk.sdk.sns.d;
import com.beetalk.sdk.sns.networking.model.SocialMediaProfileResponse;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.F;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p1.C2265b;
import s7.u;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private final a f10834a;

    /* renamed from: b, reason: collision with root package name */
    private final String f10835b;

    /* renamed from: c, reason: collision with root package name */
    private final p1.f f10836c;

    /* renamed from: d, reason: collision with root package name */
    private final com.beetalk.sdk.helper.r f10837d;

    @Metadata
    public interface a {
        void onResult(F2.a aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata
    static final class b implements r.c {

        /* renamed from: a, reason: collision with root package name */
        private final a f10838a;

        /* renamed from: b, reason: collision with root package name */
        private final c f10839b;

        @Metadata
        static final class a<TTaskResult, TContinuationResult> implements g2.f {
            a() {
            }

            @Override // g2.f
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Void a(g2.o oVar) {
                Intrinsics.checkNotNullParameter(oVar, "it");
                if (oVar.u()) {
                    F2.a f5 = M.f(oVar.q());
                    a aVar = b.this.f10838a;
                    Intrinsics.c(f5);
                    aVar.onResult(f5);
                    return null;
                }
                SocialMediaProfileResponse socialMediaProfileResponse = (SocialMediaProfileResponse) oVar.r();
                if (socialMediaProfileResponse == null) {
                    a aVar2 = b.this.f10838a;
                    a.C0017a b5 = F2.a.b(com.garena.pay.android.l.GOP_ERROR_SERVER, "result is null");
                    Intrinsics.checkNotNullExpressionValue(b5, "failure(...)");
                    aVar2.onResult(b5);
                    return null;
                }
                a aVar3 = b.this.f10838a;
                a.b i5 = F2.a.i(socialMediaProfileResponse);
                Intrinsics.checkNotNullExpressionValue(i5, "success(...)");
                aVar3.onResult(i5);
                return null;
            }
        }

        public b(@NotNull String str, @NotNull p1.f fVar, @NotNull a aVar) {
            Intrinsics.checkNotNullParameter(str, "loginScenario");
            Intrinsics.checkNotNullParameter(fVar, "webAuthType");
            Intrinsics.checkNotNullParameter(aVar, "callback");
            this.f10838a = aVar;
            this.f10839b = new c(str, fVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void g(b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "this$0");
            a aVar = bVar.f10838a;
            a.C0017a b5 = F2.a.b(com.garena.pay.android.l.USER_CANCELLED, "");
            Intrinsics.checkNotNullExpressionValue(b5, "failure(...)");
            aVar.onResult(b5);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void h(b bVar, com.garena.pay.android.l lVar) {
            Intrinsics.checkNotNullParameter(bVar, "this$0");
            Intrinsics.checkNotNullParameter(lVar, "$error");
            a aVar = bVar.f10838a;
            a.C0017a b5 = F2.a.b(lVar, "");
            Intrinsics.checkNotNullExpressionValue(b5, "failure(...)");
            aVar.onResult(b5);
        }

        @Override // com.beetalk.sdk.helper.r.c
        public void a() {
            r.c.a.a(this);
        }

        @Override // com.beetalk.sdk.helper.r.c
        public void b(final com.garena.pay.android.l lVar) {
            Intrinsics.checkNotNullParameter(lVar, "error");
            g2.o.f18894m.execute(new Runnable() { // from class: com.beetalk.sdk.sns.e
                @Override // java.lang.Runnable
                public final void run() {
                    d.b.h(d.b.this, lVar);
                }
            });
        }

        @Override // com.beetalk.sdk.helper.r.c
        public void c(String str) {
            Intrinsics.checkNotNullParameter(str, "url");
            this.f10839b.d(str).k(new a(), g2.o.f18894m);
        }

        @Override // com.beetalk.sdk.helper.r.c
        public void onCanceled() {
            g2.o.f18894m.execute(new Runnable() { // from class: com.beetalk.sdk.sns.f
                @Override // java.lang.Runnable
                public final void run() {
                    d.b.g(d.b.this);
                }
            });
        }
    }

    public d(@NotNull Activity activity, @NotNull a aVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aVar, "callback");
        this.f10834a = aVar;
        this.f10835b = "social_link";
        this.f10836c = p1.f.f22792c;
        this.f10837d = new com.beetalk.sdk.helper.r(activity);
    }

    private final String a(int i5) {
        C2265b c2265b = C2265b.f22788a;
        return c2265b.b() + com.beetalk.sdk.exts.o.b(F.m(new Pair[]{u.a("client_id", X.J()), u.a("platform", String.valueOf(i5)), u.a("prompt", "login"), u.a("create_grant", "false"), u.a("grant", "true"), u.a("login_scenario", this.f10835b), u.a("redirect_uri", c2265b.a()), u.a("response_type", this.f10836c.c()), u.a("client_type", "2"), u.a("source", String.valueOf(X.N()))}));
    }

    public final void b(int i5) {
        this.f10837d.m(new b(this.f10835b, this.f10836c, this.f10834a));
        com.beetalk.sdk.helper.r.j(this.f10837d, a(i5), null, 2, null);
    }
}
