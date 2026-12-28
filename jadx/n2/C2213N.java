package n2;

import java.util.Arrays;
import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: n2.N, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2213N {

    /* renamed from: a, reason: collision with root package name */
    public static final C2213N f22437a = new C2213N();

    /* renamed from: b, reason: collision with root package name */
    private static final String f22438b = C2213N.class.getName();

    private C2213N() {
    }

    public static final String a() {
        return "v16.0";
    }

    public static final String b() {
        G7.G g5 = G7.G.a;
        String format = String.format("m.%s", Arrays.copyOf(new Object[]{com.facebook.e.u()}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
        return format;
    }

    public static final String c() {
        return "CONNECTION_FAILURE";
    }

    public static final Collection d() {
        return CollectionsKt.n(new String[]{"service_disabled", "AndroidAuthKillSwitchException"});
    }

    public static final Collection e() {
        return CollectionsKt.n(new String[]{"access_denied", "OAuthAccessDeniedException"});
    }

    public static final String f() {
        G7.G g5 = G7.G.a;
        String format = String.format("https://graph.%s", Arrays.copyOf(new Object[]{com.facebook.e.u()}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
        return format;
    }

    public static final String g() {
        G7.G g5 = G7.G.a;
        String format = String.format("%s", Arrays.copyOf(new Object[]{com.facebook.e.v()}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
        return format;
    }

    public static final String h() {
        G7.G g5 = G7.G.a;
        String format = String.format("https://graph.%s", Arrays.copyOf(new Object[]{com.facebook.e.x()}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
        return format;
    }

    public static final String i(String str) {
        Intrinsics.checkNotNullParameter(str, "subdomain");
        G7.G g5 = G7.G.a;
        String format = String.format("https://graph.%s", Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
        return format;
    }

    public static final String j() {
        G7.G g5 = G7.G.a;
        String format = String.format("https://graph-video.%s", Arrays.copyOf(new Object[]{com.facebook.e.x()}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
        return format;
    }

    public static final String k() {
        G7.G g5 = G7.G.a;
        String format = String.format("m.%s", Arrays.copyOf(new Object[]{com.facebook.e.y()}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
        return format;
    }
}
