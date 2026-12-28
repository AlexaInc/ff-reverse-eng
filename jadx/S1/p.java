package S1;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.facebook.AccessToken;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class p {

    /* renamed from: b, reason: collision with root package name */
    public static final a f2439b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final String f2440c = p.class.getCanonicalName();

    /* renamed from: a, reason: collision with root package name */
    private final s f2441a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(Application application, String str) {
            Intrinsics.checkNotNullParameter(application, "application");
            s.f2448c.f(application, str);
        }

        public final void b() {
            K.c();
        }

        public final void c() {
            C0335d.g(null);
        }

        public final String d(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return s.f2448c.i(context);
        }

        public final b e() {
            return s.f2448c.j();
        }

        public final String f() {
            return C0335d.c();
        }

        public final void g(Context context, String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            s.f2448c.m(context, str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final p h(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new p(context, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0);
        }

        public final void i() {
            s.f2448c.s();
        }

        private a() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public static final b f2442a = new b("AUTO", 0);

        /* renamed from: b, reason: collision with root package name */
        public static final b f2443b = new b("EXPLICIT_ONLY", 1);

        /* renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ b[] f2444c;

        /* renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ y7.a f2445d;

        static {
            b[] a5 = a();
            f2444c = a5;
            f2445d = y7.b.a(a5);
        }

        private b(String str, int i5) {
        }

        private static final /* synthetic */ b[] a() {
            return new b[]{f2442a, f2443b};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f2444c.clone();
        }
    }

    public /* synthetic */ p(Context context, String str, AccessToken accessToken, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, accessToken);
    }

    public static final void a() {
        f2439b.b();
    }

    public static final void b() {
        f2439b.c();
    }

    public final void c() {
        this.f2441a.j();
    }

    public final void d(String str, Bundle bundle) {
        this.f2441a.l(str, bundle);
    }

    private p(Context context, String str, AccessToken accessToken) {
        this.f2441a = new s(context, str, accessToken);
    }
}
