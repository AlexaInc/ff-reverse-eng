package com.beetalk.sdk.networking;

import G7.G;
import Z7.B;
import Z7.C;
import Z7.D;
import Z7.E;
import Z7.s;
import Z7.v;
import Z7.x;
import Z7.z;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.A;
import com.beetalk.sdk.helper.C0713k;
import com.google.gson.Gson;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.SSLHandshakeException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.F;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public static final b f10446a = new b(null);

    /* renamed from: b, reason: collision with root package name */
    private static final s7.i f10447b = s7.j.a(a.f10448b);

    @Metadata
    static final class a extends G7.n implements Function0<t> {

        /* renamed from: b, reason: collision with root package name */
        public static final a f10448b = new a();

        a() {
            super(0);
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final t invoke() {
            return new t(null);
        }
    }

    @Metadata
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final t a() {
            return (t) t.f10447b.getValue();
        }

        private b() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public static final c f10449a = new c("FORM", 0);

        /* renamed from: b, reason: collision with root package name */
        public static final c f10450b = new c("JSON", 1);

        /* renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ c[] f10451c;

        /* renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ y7.a f10452d;

        static {
            c[] a5 = a();
            f10451c = a5;
            f10452d = y7.b.a(a5);
        }

        private c(String str, int i5) {
        }

        private static final /* synthetic */ c[] a() {
            return new c[]{f10449a, f10450b};
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) f10451c.clone();
        }
    }

    @Metadata
    public /* synthetic */ class d {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10453a;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.f10449a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.f10450b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f10453a = iArr;
        }
    }

    public /* synthetic */ t(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final t b() {
        return f10446a.a();
    }

    private final String d(z zVar, Z7.v vVar, Map map, List list, boolean z5) {
        Set<Map.Entry> entrySet = map.entrySet();
        v.a k5 = vVar.k();
        for (Map.Entry entry : entrySet) {
            k5.b((String) entry.getKey(), (String) entry.getValue());
        }
        String vVar2 = k5.c().toString();
        if (list == null) {
            list = CollectionsKt.k();
        }
        B.a aVar = new B.a();
        for (com.beetalk.sdk.networking.c cVar : list) {
            String str = cVar.f10348a;
            Intrinsics.checkNotNullExpressionValue(str, "key");
            String str2 = cVar.f10349b;
            Intrinsics.checkNotNullExpressionValue(str2, "value");
            aVar.a(str, str2);
        }
        return q(zVar, aVar.l(vVar2).d().b(), z5);
    }

    public static /* synthetic */ String i(t tVar, String str, Map map, boolean z5, List list, boolean z6, int i5, Object obj) {
        if ((i5 & 4) != 0) {
            z5 = false;
        }
        if ((i5 & 8) != 0) {
            list = null;
        }
        if ((i5 & 16) != 0) {
            z6 = false;
        }
        return tVar.h(str, map, z5, list, z6);
    }

    private final String j(z zVar, String str, List list, C c5, boolean z5) {
        if (list == null) {
            list = CollectionsKt.k();
        }
        B.a aVar = new B.a();
        for (com.beetalk.sdk.networking.c cVar : list) {
            String str2 = cVar.f10348a;
            Intrinsics.checkNotNullExpressionValue(str2, "key");
            String str3 = cVar.f10349b;
            Intrinsics.checkNotNullExpressionValue(str3, "value");
            aVar.a(str2, str3);
        }
        return q(zVar, aVar.l(str).h(c5).b(), z5);
    }

    public static /* synthetic */ String p(t tVar, String str, List list, Map map, boolean z5, String str2, z zVar, boolean z6, c cVar, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            list = null;
        }
        if ((i5 & 8) != 0) {
            z5 = false;
        }
        if ((i5 & 16) != 0) {
            str2 = null;
        }
        if ((i5 & 32) != 0) {
            zVar = null;
        }
        if ((i5 & 64) != 0) {
            z6 = false;
        }
        if ((i5 & 128) != 0) {
            cVar = c.f10449a;
        }
        return tVar.n(str, list, map, z5, str2, zVar, z6, cVar);
    }

    private final String q(z zVar, B b5, boolean z5) {
        D i5;
        int e5;
        try {
            i5 = zVar.a(b5).i();
            try {
                e5 = i5.e();
            } finally {
            }
        } catch (Exception e6) {
            C0713k.b(e6);
            if (e6 instanceof SSLHandshakeException) {
                return "{\n    \"error\":\"ssl_failure\"\n}";
            }
        }
        if (e5 == 429 || e5 == 503) {
            C7.b.a(i5, (Throwable) null);
            return "{\n    \"error\":\"error_too_many_requests\"\n}";
        }
        if (!i5.m() && !z5) {
            Unit unit = Unit.a;
            C7.b.a(i5, (Throwable) null);
            return null;
        }
        E a5 = i5.a();
        String i6 = a5 != null ? a5.i() : null;
        C7.b.a(i5, (Throwable) null);
        return i6;
    }

    public final String c() {
        String str;
        Object systemService = X.M().getSystemService("phone");
        TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
        String str2 = (telephonyManager == null || telephonyManager.getPhoneType() != 0) ? "" : "tablet";
        String str3 = Build.MODEL;
        if (str3 != null && str3.length() != 0) {
            str2 = str3 + " " + str2;
        }
        String str4 = Build.VERSION.RELEASE;
        if (str4 == null || str4.length() == 0) {
            str = "Android";
        } else {
            str = "Android " + str4;
        }
        String c5 = A.c();
        String a5 = A.a();
        String A5 = com.beetalk.sdk.helper.t.A();
        Intrinsics.checkNotNullExpressionValue(A5, "obtainVersionName(...)");
        String z5 = com.beetalk.sdk.helper.t.z();
        Intrinsics.checkNotNullExpressionValue(z5, "obtainVersionCode(...)");
        String str5 = "app " + A5 + " " + z5;
        String L5 = kotlin.collections.j.L(D2.a.f344a.a(), ";", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        G g5 = G.a;
        String format = String.format(Locale.getDefault(), "%s/%s(%s;%s;%s;%s;%s;%s)", Arrays.copyOf(new Object[]{"GarenaMSDK", "4.0.44", str2, str, c5, a5, str5, L5}, 8));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public final String e(String str, Map map) {
        Intrinsics.checkNotNullParameter(str, "baseUrl");
        Intrinsics.checkNotNullParameter(map, "getData");
        return i(this, str, map, false, null, false, 28, null);
    }

    public final String f(String str, Map map, String str2, boolean z5, boolean z6) {
        Intrinsics.checkNotNullParameter(str, "baseUrl");
        Intrinsics.checkNotNullParameter(map, "getData");
        Intrinsics.checkNotNullParameter(str2, "signatureKey");
        Z7.v f5 = Z7.v.k.f(str);
        if (f5 == null) {
            return null;
        }
        return d(m.f10377a.q(str2, z6), f5, map, null, z5);
    }

    public final String g(String str, Map map, boolean z5) {
        Intrinsics.checkNotNullParameter(str, "baseUrl");
        Intrinsics.checkNotNullParameter(map, "getData");
        return i(this, str, map, z5, null, false, 24, null);
    }

    public final String h(String str, Map map, boolean z5, List list, boolean z6) {
        Intrinsics.checkNotNullParameter(str, "baseUrl");
        Intrinsics.checkNotNullParameter(map, "getData");
        Z7.v f5 = Z7.v.k.f(str);
        if (f5 == null) {
            return null;
        }
        return d(m.j(m.f10377a, z6, null, null, 6, null), f5, map, list, z5);
    }

    public final String k(String str, List list, Map map) {
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(map, "postData");
        return p(this, str, list, map, false, null, null, false, null, 248, null);
    }

    public final String l(String str, List list, Map map, boolean z5, String str2, z zVar) {
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(map, "postData");
        return p(this, str, list, map, z5, str2, zVar, false, null, 192, null);
    }

    public final String m(String str, List list, Map map, boolean z5, String str2, z zVar, boolean z6) {
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(map, "postData");
        return p(this, str, list, map, z5, str2, zVar, z6, null, 128, null);
    }

    public final String n(String str, List list, Map map, boolean z5, String str2, z zVar, boolean z6, c cVar) {
        C c5;
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(map, "postData");
        Intrinsics.checkNotNullParameter(cVar, "reqBodyFormat");
        if (zVar == null) {
            zVar = (str2 == null || str2.length() == 0) ? m.j(m.f10377a, z6, null, null, 6, null) : m.f10377a.n(str2, z6);
        }
        z zVar2 = zVar;
        int i5 = d.f10453a[cVar.ordinal()];
        if (i5 == 1) {
            Set<Map.Entry> entrySet = map.entrySet();
            s.a aVar = new s.a((Charset) null, 1, (DefaultConstructorMarker) null);
            for (Map.Entry entry : entrySet) {
                aVar.a((String) entry.getKey(), entry.getValue().toString());
            }
            c5 = aVar.c();
        } else {
            if (i5 != 2) {
                throw new s7.n();
            }
            x b5 = x.e.b("application/json");
            C.a aVar2 = C.a;
            String json = new Gson().toJson(F.h(map));
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            c5 = aVar2.a(b5, json);
        }
        return j(zVar2, str, list, c5, z5);
    }

    public final String o(String str, Map map) {
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(map, "postData");
        return p(this, str, null, map, false, null, null, false, null, 250, null);
    }

    private t() {
    }
}
