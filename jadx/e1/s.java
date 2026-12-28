package e1;

import com.beetalk.sdk.A0;
import com.beetalk.sdk.helper.A;
import com.beetalk.sdk.networking.h;
import com.beetalk.sdk.networking.model.CommonResponse;
import g1.C1504a;
import h1.AbstractC1527a;
import h1.EnumC1528b;
import h1.c;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.F;
import kotlin.jvm.internal.Intrinsics;
import s7.u;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public static final s f18414a = new s();

    private s() {
    }

    private final String h(h1.c cVar) {
        c.b bVar = cVar instanceof c.b ? (c.b) cVar : null;
        if (bVar != null) {
            return bVar.b();
        }
        return null;
    }

    private final String i(h1.c cVar) {
        if (cVar instanceof c.d) {
            return "whatsapp";
        }
        return null;
    }

    private final String j(h1.c cVar) {
        if (cVar instanceof c.C0220c ? true : cVar instanceof c.d) {
            return cVar.b();
        }
        return null;
    }

    private final String k(AbstractC1527a abstractC1527a) {
        AbstractC1527a.b bVar = abstractC1527a instanceof AbstractC1527a.b ? (AbstractC1527a.b) abstractC1527a : null;
        if (bVar != null) {
            return bVar.a();
        }
        return null;
    }

    private final String l(AbstractC1527a abstractC1527a) {
        AbstractC1527a.c cVar = abstractC1527a instanceof AbstractC1527a.c ? (AbstractC1527a.c) abstractC1527a : null;
        if (cVar != null) {
            return cVar.a();
        }
        return null;
    }

    public final CommonResponse a(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "appId");
        Intrinsics.checkNotNullParameter(str2, "accessToken");
        Map l5 = F.l(new Pair[]{u.a("app_id", str), u.a("access_token", str2)});
        return (CommonResponse) com.beetalk.sdk.networking.i.b(h.d.POST, A0.R() + "/game/account_security/bind:cancel_request", l5, CommonResponse.class, false, true);
    }

    public final CommonResponse b(String str, String str2, h1.c cVar, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "appId");
        Intrinsics.checkNotNullParameter(str2, "accessToken");
        Intrinsics.checkNotNullParameter(cVar, "recipient");
        Intrinsics.checkNotNullParameter(str3, "verifierToken");
        Intrinsics.checkNotNullParameter(str4, "secondaryPassword");
        Map l5 = F.l(new Pair[]{u.a("app_id", str), u.a("access_token", str2), u.a("verifier_token", str3), u.a("secondary_password", str4), u.a("mobile_no", j(cVar)), u.a("email", h(cVar))});
        return (CommonResponse) com.beetalk.sdk.networking.i.b(h.d.POST, A0.R() + "/game/account_security/bind:create_bind_request", l5, CommonResponse.class, false, true);
    }

    public final CommonResponse c(String str, String str2, String str3, String str4, h1.c cVar) {
        Intrinsics.checkNotNullParameter(str, "appId");
        Intrinsics.checkNotNullParameter(str2, "accessToken");
        Intrinsics.checkNotNullParameter(str3, "identityToken");
        Intrinsics.checkNotNullParameter(str4, "verifierToken");
        Intrinsics.checkNotNullParameter(cVar, "recipient");
        Map l5 = F.l(new Pair[]{u.a("app_id", str), u.a("access_token", str2), u.a("identity_token", str3), u.a("verifier_token", str4), u.a("mobile_no", j(cVar)), u.a("email", h(cVar))});
        return (CommonResponse) com.beetalk.sdk.networking.i.b(h.d.POST, A0.R() + "/game/account_security/bind:create_rebind_request", l5, CommonResponse.class, false, true);
    }

    public final CommonResponse d(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "appId");
        Intrinsics.checkNotNullParameter(str2, "accessToken");
        Intrinsics.checkNotNullParameter(str3, "identityToken");
        Map l5 = F.l(new Pair[]{u.a("app_id", str), u.a("access_token", str2), u.a("identity_token", str3)});
        return (CommonResponse) com.beetalk.sdk.networking.i.b(h.d.POST, A0.R() + "/game/account_security/bind:create_unbind_request", l5, CommonResponse.class, false, true);
    }

    public final C1504a e(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "openId");
        Intrinsics.checkNotNullParameter(str2, "accessToken");
        Intrinsics.checkNotNullParameter(str3, "appId");
        Map l5 = F.l(new Pair[]{u.a("app_id", str3), u.a("open_id", str), u.a("access_token", str2)});
        return (C1504a) com.beetalk.sdk.networking.i.b(h.d.POST, A0.R() + "/game/account_security/swap:exchange_session", l5, C1504a.class, false, true);
    }

    public final g1.b f(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "appId");
        Intrinsics.checkNotNullParameter(str2, "accessToken");
        Map l5 = F.l(new Pair[]{u.a("app_id", str), u.a("access_token", str2)});
        return (g1.b) com.beetalk.sdk.networking.i.b(h.d.GET, A0.R() + "/game/account_security/bind:get_bind_info", l5, g1.b.class, false, true);
    }

    public final CommonResponse g(String str, String str2, String str3, Locale locale, h1.c cVar, EnumC1528b enumC1528b) {
        String str4;
        Intrinsics.checkNotNullParameter(str, "appId");
        Intrinsics.checkNotNullParameter(str3, "accessToken");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(cVar, "recipient");
        Intrinsics.checkNotNullParameter(enumC1528b, "otpFlow");
        Pair a5 = u.a("app_id", str);
        Pair a6 = u.a("access_token", str3);
        Pair a7 = u.a("mobile_no", j(cVar));
        Pair a8 = u.a("email", h(cVar));
        if (str2 != null) {
            Locale locale2 = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
            str4 = str2.toUpperCase(locale2);
            Intrinsics.checkNotNullExpressionValue(str4, "toUpperCase(...)");
        } else {
            str4 = null;
        }
        Map l5 = F.l(new Pair[]{a5, a6, a7, a8, u.a("region", str4), u.a("gateway", i(cVar)), u.a("locale", A.f(locale)), u.a("flow", enumC1528b.b())});
        return (CommonResponse) com.beetalk.sdk.networking.i.b(h.d.POST, A0.R() + "/game/account_security/bind:send_otp", l5, CommonResponse.class, true, true);
    }

    public final CommonResponse m(String str, String str2, Locale locale, h1.c cVar) {
        String str3;
        Intrinsics.checkNotNullParameter(str, "appId");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(cVar, "recipient");
        Pair a5 = u.a("app_id", str);
        if (str2 != null) {
            Locale locale2 = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
            str3 = str2.toUpperCase(locale2);
            Intrinsics.checkNotNullExpressionValue(str3, "toUpperCase(...)");
        } else {
            str3 = null;
        }
        Map l5 = F.l(new Pair[]{a5, u.a("region", str3), u.a("mobile_no", j(cVar)), u.a("email", h(cVar)), u.a("locale", A.f(locale)), u.a("gateway", i(cVar))});
        return (CommonResponse) com.beetalk.sdk.networking.i.b(h.d.POST, A0.R() + "/game/account_security/swap:send_otp", l5, CommonResponse.class, true, true);
    }

    public final g1.d n(String str, String str2, String str3, h1.c cVar) {
        Intrinsics.checkNotNullParameter(str, "appId");
        Intrinsics.checkNotNullParameter(str2, "accessToken");
        Intrinsics.checkNotNullParameter(str3, "otp");
        Intrinsics.checkNotNullParameter(cVar, "recipient");
        Map l5 = F.l(new Pair[]{u.a("app_id", str), u.a("access_token", str2), u.a("otp", str3), u.a("mobile_no", j(cVar)), u.a("email", h(cVar)), u.a("gateway", i(cVar))});
        return (g1.d) com.beetalk.sdk.networking.i.b(h.d.POST, A0.R() + "/game/account_security/bind:verify_otp", l5, g1.d.class, false, true);
    }

    public final g1.c o(String str, String str2, AbstractC1527a abstractC1527a, h1.c cVar) {
        Intrinsics.checkNotNullParameter(str, "appId");
        Intrinsics.checkNotNullParameter(str2, "accessToken");
        Intrinsics.checkNotNullParameter(abstractC1527a, "credential");
        Map l5 = F.l(new Pair[]{u.a("app_id", str), u.a("access_token", str2), u.a("otp", k(abstractC1527a)), u.a("secondary_password", l(abstractC1527a)), u.a("mobile_no", cVar != null ? j(cVar) : null), u.a("email", cVar != null ? h(cVar) : null), u.a("gateway", cVar != null ? i(cVar) : null)});
        return (g1.c) com.beetalk.sdk.networking.i.b(h.d.POST, A0.R() + "/game/account_security/bind:verify_identity", l5, g1.c.class, false, true);
    }

    public final g1.e p(String str, String str2, h1.c cVar) {
        Intrinsics.checkNotNullParameter(str, "appId");
        Intrinsics.checkNotNullParameter(str2, "otp");
        Intrinsics.checkNotNullParameter(cVar, "recipient");
        Map l5 = F.l(new Pair[]{u.a("otp", str2), u.a("mobile_no", j(cVar)), u.a("email", h(cVar)), u.a("gateway", i(cVar)), u.a("app_id", str)});
        return (g1.e) com.beetalk.sdk.networking.i.b(h.d.POST, A0.R() + "/game/account_security/swap:verify_otp", l5, g1.e.class, false, true);
    }
}
