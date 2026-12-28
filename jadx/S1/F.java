package S1;

import S1.p;
import android.content.Context;
import android.os.Bundle;
import com.facebook.AccessToken;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class F {

    /* renamed from: b, reason: collision with root package name */
    public static final a f2371b = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final s f2372a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final F a(Context context, String str) {
            return new F(context, str);
        }

        public final F b(String str, String str2, AccessToken accessToken) {
            Intrinsics.checkNotNullParameter(str, "activityName");
            return new F(str, str2, accessToken);
        }

        public final Executor c() {
            return s.f2448c.h();
        }

        public final p.b d() {
            return s.f2448c.j();
        }

        public final String e() {
            return s.f2448c.l();
        }

        public final void f(Map map) {
            Intrinsics.checkNotNullParameter(map, "ud");
            K.j(map);
        }

        private a() {
        }
    }

    public F(s sVar) {
        Intrinsics.checkNotNullParameter(sVar, "loggerImpl");
        this.f2372a = sVar;
    }

    public final void a() {
        this.f2372a.j();
    }

    public final void b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "parameters");
        if (((bundle.getInt("previous") & 2) != 0) || com.facebook.e.p()) {
            this.f2372a.o("fb_sdk_settings_changed", null, bundle);
        }
    }

    public final void c(String str, double d5, Bundle bundle) {
        if (com.facebook.e.p()) {
            this.f2372a.k(str, d5, bundle);
        }
    }

    public final void d(String str, Bundle bundle) {
        if (com.facebook.e.p()) {
            this.f2372a.l(str, bundle);
        }
    }

    public final void e(String str, String str2) {
        this.f2372a.n(str, str2);
    }

    public final void f(String str) {
        if (com.facebook.e.p()) {
            this.f2372a.o(str, null, null);
        }
    }

    public final void g(String str, Bundle bundle) {
        if (com.facebook.e.p()) {
            this.f2372a.o(str, null, bundle);
        }
    }

    public final void h(String str, Double d5, Bundle bundle) {
        if (com.facebook.e.p()) {
            this.f2372a.o(str, d5, bundle);
        }
    }

    public final void i(String str, BigDecimal bigDecimal, Currency currency, Bundle bundle) {
        if (com.facebook.e.p()) {
            this.f2372a.p(str, bigDecimal, currency, bundle);
        }
    }

    public final void j(BigDecimal bigDecimal, Currency currency, Bundle bundle) {
        if (com.facebook.e.p()) {
            this.f2372a.r(bigDecimal, currency, bundle);
        }
    }

    public F(Context context) {
        this(new s(context, (String) null, (AccessToken) null));
    }

    public F(Context context, String str) {
        this(new s(context, str, (AccessToken) null));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public F(String str, String str2, AccessToken accessToken) {
        this(new s(str, str2, accessToken));
        Intrinsics.checkNotNullParameter(str, "activityName");
    }
}
