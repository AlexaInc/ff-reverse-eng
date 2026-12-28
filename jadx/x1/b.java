package x1;

import com.beetalk.sdk.helper.A;
import com.beetalk.sdk.helper.t;
import com.beetalk.sdk.networking.model.LocaleRegion;
import com.beetalk.sdk.networking.p;
import com.beetalk.sdk.registration.model.f;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import y1.C2509b;
import y1.C2510c;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f23869a = new b();

    private b() {
    }

    public static /* synthetic */ C2509b b(b bVar, String str, String str2, String str3, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            str2 = t.x();
            Intrinsics.checkNotNullExpressionValue(str2, "obtainAccessToken(...)");
        }
        if ((i5 & 4) != 0) {
            str3 = "";
        }
        return bVar.a(str, str2, str3);
    }

    public static /* synthetic */ C2510c e(b bVar, String str, String str2, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            str2 = t.x();
            Intrinsics.checkNotNullExpressionValue(str2, "obtainAccessToken(...)");
        }
        return bVar.d(str, str2);
    }

    private final f g(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        int hashCode = lowerCase.hashCode();
        if (hashCode != 3152) {
            return hashCode != 3431 ? f.b.f10723a : f.b.f10723a;
        }
        if (lowerCase.equals(LocaleRegion.BR)) {
            return f.c.f10726a;
        }
        return f.d.f10728a;
    }

    public final C2509b a(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "region");
        Intrinsics.checkNotNullParameter(str2, "accessToken");
        Intrinsics.checkNotNullParameter(str3, "ipCountry");
        return (C2509b) c(str, str2, str3).b();
    }

    public final p c(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "region");
        Intrinsics.checkNotNullParameter(str2, "accessToken");
        Intrinsics.checkNotNullParameter(str3, "ipCountry");
        p b5 = g(str).b(str, str2, str3);
        if (!StringsKt.b0(((C2509b) b5.b()).d())) {
            C2509b c2509b = (C2509b) b5.b();
            String upperCase = StringsKt.M0(((C2509b) b5.b()).d()).toString().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            c2509b.h(upperCase);
            return b5;
        }
        C2509b c2509b2 = (C2509b) b5.b();
        if (StringsKt.b0(str)) {
            str = A.a();
            Intrinsics.checkNotNullExpressionValue(str, "getDefaultDeviceCountry(...)");
        }
        c2509b2.h(str);
        return b5;
    }

    public final C2510c d(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "region");
        Intrinsics.checkNotNullParameter(str2, "accessToken");
        return (C2510c) f(str, str2).b();
    }

    public final p f(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "region");
        Intrinsics.checkNotNullParameter(str2, "accessToken");
        return g(str).c(str, str2);
    }
}
