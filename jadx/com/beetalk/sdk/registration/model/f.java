package com.beetalk.sdk.registration.model;

import G7.n;
import com.beetalk.sdk.A0;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.t;
import com.beetalk.sdk.networking.p;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.F;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import s7.u;
import y1.C2509b;
import y1.C2510c;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class f {

    @Metadata
    public static abstract class a extends f {

        @Metadata
        /* renamed from: com.beetalk.sdk.registration.model.f$a$a, reason: collision with other inner class name */
        static final class C0164a extends n implements Function2<String, Class<C2510c>, F2.a> {

            /* renamed from: b, reason: collision with root package name */
            public static final C0164a f10722b = new C0164a();

            C0164a() {
                super(2);
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final F2.a invoke(String str, Class cls) {
                Intrinsics.checkNotNullParameter(str, "json");
                Intrinsics.checkNotNullParameter(cls, "type");
                return com.beetalk.sdk.networking.b.f10347a.c(str, cls);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // com.beetalk.sdk.registration.model.f
        public p c(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "region");
            Intrinsics.checkNotNullParameter(str2, "accessToken");
            String R5 = A0.R();
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return (p) d(R5 + "/api/v1/id-verification/" + lowerCase + "/user/general-info", F.l(new Pair[]{u.a("app_id", a()), u.a("access_token", str2)}), C2510c.class, C0164a.f10722b);
        }

        private a() {
            super(null);
        }
    }

    @Metadata
    public static final class b extends f {

        /* renamed from: a, reason: collision with root package name */
        public static final b f10723a = new b();

        @Metadata
        static final class a extends n implements Function2<String, Class<C2509b>, F2.a> {

            /* renamed from: b, reason: collision with root package name */
            public static final a f10724b = new a();

            a() {
                super(2);
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final F2.a invoke(String str, Class cls) {
                Intrinsics.checkNotNullParameter(str, "json");
                Intrinsics.checkNotNullParameter(cls, "type");
                return com.beetalk.sdk.networking.b.f10347a.c(str, cls);
            }
        }

        @Metadata
        /* renamed from: com.beetalk.sdk.registration.model.f$b$b, reason: collision with other inner class name */
        static final class C0165b extends n implements Function2<String, Class<C2510c>, F2.a> {

            /* renamed from: b, reason: collision with root package name */
            public static final C0165b f10725b = new C0165b();

            C0165b() {
                super(2);
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final F2.a invoke(String str, Class cls) {
                Intrinsics.checkNotNullParameter(str, "json");
                Intrinsics.checkNotNullParameter(cls, "type");
                return com.beetalk.sdk.networking.b.f10347a.c(str, cls);
            }
        }

        private b() {
            super(null);
        }

        @Override // com.beetalk.sdk.registration.model.f
        public p b(String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(str, "region");
            Intrinsics.checkNotNullParameter(str2, "accessToken");
            Intrinsics.checkNotNullParameter(str3, "ipCountry");
            String str4 = A0.R() + "/api/v1/game/local-requirement";
            Pair a5 = u.a("app_id", a());
            String upperCase = str.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return (p) d(str4, F.l(new Pair[]{a5, u.a("region", upperCase)}), C2509b.class, a.f10724b);
        }

        @Override // com.beetalk.sdk.registration.model.f
        public p c(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "region");
            Intrinsics.checkNotNullParameter(str2, "accessToken");
            String str3 = A0.R() + "/api/v1/game/local-requirement/user-info";
            Pair a5 = u.a("app_id", a());
            String upperCase = str.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            p pVar = (p) d(str3, F.l(new Pair[]{a5, u.a("region", upperCase), u.a("access_token", str2)}), C2510c.class, C0165b.f10725b);
            ((C2510c) pVar.b()).h(((C2510c) pVar.b()).c() ? "VERIFIED_SUCCESS" : "UNVERIFIED");
            ((C2510c) pVar.b()).g("");
            return pVar;
        }
    }

    @Metadata
    public static final class c extends a {

        /* renamed from: a, reason: collision with root package name */
        public static final c f10726a = new c();

        @Metadata
        static final class a extends n implements Function2<String, Class<C2509b>, F2.a> {

            /* renamed from: b, reason: collision with root package name */
            public static final a f10727b = new a();

            a() {
                super(2);
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final F2.a invoke(String str, Class cls) {
                Intrinsics.checkNotNullParameter(str, "json");
                Intrinsics.checkNotNullParameter(cls, "type");
                return com.beetalk.sdk.networking.b.f10347a.c(str, cls);
            }
        }

        private c() {
            super(null);
        }

        @Override // com.beetalk.sdk.registration.model.f
        public p b(String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(str, "region");
            Intrinsics.checkNotNullParameter(str2, "accessToken");
            Intrinsics.checkNotNullParameter(str3, "ipCountry");
            String R5 = A0.R();
            Locale locale = Locale.ROOT;
            String lowerCase = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String str4 = R5 + "/api/v1/id-verification/" + lowerCase + "/configuration";
            Pair a5 = u.a("app_id", a());
            String upperCase = str.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return (p) d(str4, F.l(new Pair[]{a5, u.a("region", upperCase)}), C2509b.class, a.f10727b);
        }
    }

    @Metadata
    public static final class d extends a {

        /* renamed from: a, reason: collision with root package name */
        public static final d f10728a = new d();

        @Metadata
        static final class a extends n implements Function2<String, Class<C2509b>, F2.a> {

            /* renamed from: b, reason: collision with root package name */
            public static final a f10729b = new a();

            a() {
                super(2);
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final F2.a invoke(String str, Class cls) {
                Intrinsics.checkNotNullParameter(str, "json");
                Intrinsics.checkNotNullParameter(cls, "type");
                return com.beetalk.sdk.networking.b.f10347a.c(str, cls);
            }
        }

        private d() {
            super(null);
        }

        @Override // com.beetalk.sdk.registration.model.f
        public p b(String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(str, "region");
            Intrinsics.checkNotNullParameter(str2, "accessToken");
            Intrinsics.checkNotNullParameter(str3, "ipCountry");
            String str4 = A0.R() + "/api/v1/id-verification/configuration";
            Pair a5 = u.a("app_id", a());
            Pair a6 = u.a("access_token", str2);
            Locale locale = Locale.ROOT;
            String upperCase = str.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            Pair a7 = u.a("region", upperCase);
            String upperCase2 = str3.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
            return (p) d(str4, F.l(new Pair[]{a5, a6, a7, u.a("ip_region", upperCase2)}), C2509b.class, a.f10729b);
        }
    }

    public /* synthetic */ f(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    protected final String a() {
        return String.valueOf(t.f(X.M()));
    }

    public abstract p b(String str, String str2, String str3);

    public abstract p c(String str, String str2);

    protected final Object d(String str, Map map, Class cls, Function2 function2) {
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(map, "params");
        Intrinsics.checkNotNullParameter(cls, "responseClass");
        Intrinsics.checkNotNullParameter(function2, "parser");
        String i5 = com.beetalk.sdk.networking.t.i(com.beetalk.sdk.networking.t.f10446a.a(), str, map, true, null, false, 24, null);
        if (i5 == null || i5.length() == 0) {
            throw new W2.b(com.garena.pay.android.l.NETWORK_RESPONSE_PARSE_FAIL);
        }
        F2.a aVar = (F2.a) function2.invoke(i5, cls);
        if (aVar.g()) {
            throw new W2.b(aVar.d(), aVar.f());
        }
        return aVar.j();
    }

    private f() {
    }
}
