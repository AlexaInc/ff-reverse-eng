package n2;

import android.util.Log;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: n2.H, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2207H {

    /* renamed from: e, reason: collision with root package name */
    public static final a f22397e = new a(null);

    /* renamed from: f, reason: collision with root package name */
    private static final HashMap f22398f = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    private final R1.B f22399a;

    /* renamed from: b, reason: collision with root package name */
    private final String f22400b;

    /* renamed from: c, reason: collision with root package name */
    private StringBuilder f22401c;

    /* renamed from: d, reason: collision with root package name */
    private int f22402d;

    /* renamed from: n2.H$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final synchronized String f(String str) {
            String str2;
            str2 = str;
            for (Map.Entry entry : C2207H.f22398f.entrySet()) {
                str2 = StringsKt.F(str2, (String) entry.getKey(), (String) entry.getValue(), false, 4, (Object) null);
            }
            return str2;
        }

        public final void a(R1.B b5, int i5, String str, String str2) {
            Intrinsics.checkNotNullParameter(b5, "behavior");
            Intrinsics.checkNotNullParameter(str, "tag");
            Intrinsics.checkNotNullParameter(str2, "string");
            if (com.facebook.e.H(b5)) {
                String f5 = f(str2);
                if (!StringsKt.J(str, "FacebookSDK.", false, 2, (Object) null)) {
                    str = "FacebookSDK." + str;
                }
                Log.println(i5, str, f5);
                if (b5 == R1.B.f2211f) {
                    new Exception().printStackTrace();
                }
            }
        }

        public final void b(R1.B b5, String str, String str2) {
            Intrinsics.checkNotNullParameter(b5, "behavior");
            Intrinsics.checkNotNullParameter(str, "tag");
            Intrinsics.checkNotNullParameter(str2, "string");
            a(b5, 3, str, str2);
        }

        public final void c(R1.B b5, String str, String str2, Object... objArr) {
            Intrinsics.checkNotNullParameter(b5, "behavior");
            Intrinsics.checkNotNullParameter(str, "tag");
            Intrinsics.checkNotNullParameter(str2, "format");
            Intrinsics.checkNotNullParameter(objArr, "args");
            if (com.facebook.e.H(b5)) {
                G7.G g5 = G7.G.a;
                Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
                String format = String.format(str2, Arrays.copyOf(copyOf, copyOf.length));
                Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
                a(b5, 3, str, format);
            }
        }

        public final synchronized void d(String str) {
            Intrinsics.checkNotNullParameter(str, "accessToken");
            if (!com.facebook.e.H(R1.B.f2207b)) {
                e(str, "ACCESS_TOKEN_REMOVED");
            }
        }

        public final synchronized void e(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "original");
            Intrinsics.checkNotNullParameter(str2, "replace");
            C2207H.f22398f.put(str, str2);
        }

        private a() {
        }
    }

    public C2207H(R1.B b5, String str) {
        Intrinsics.checkNotNullParameter(b5, "behavior");
        Intrinsics.checkNotNullParameter(str, "tag");
        this.f22402d = 3;
        this.f22399a = b5;
        this.f22400b = "FacebookSDK." + X.n(str, "tag");
        this.f22401c = new StringBuilder();
    }

    private final boolean g() {
        return com.facebook.e.H(this.f22399a);
    }

    public final void b(String str) {
        Intrinsics.checkNotNullParameter(str, "string");
        if (g()) {
            this.f22401c.append(str);
        }
    }

    public final void c(String str, Object... objArr) {
        Intrinsics.checkNotNullParameter(str, "format");
        Intrinsics.checkNotNullParameter(objArr, "args");
        if (g()) {
            StringBuilder sb = this.f22401c;
            G7.G g5 = G7.G.a;
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
            String format = String.format(str, Arrays.copyOf(copyOf, copyOf.length));
            Intrinsics.checkNotNullExpressionValue(format, "format(format, *args)");
            sb.append(format);
        }
    }

    public final void d(String str, Object obj) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(obj, "value");
        c("  %s:\t%s\n", str, obj);
    }

    public final void e() {
        String sb = this.f22401c.toString();
        Intrinsics.checkNotNullExpressionValue(sb, "toString(...)");
        f(sb);
        this.f22401c = new StringBuilder();
    }

    public final void f(String str) {
        Intrinsics.checkNotNullParameter(str, "string");
        f22397e.a(this.f22399a, this.f22402d, this.f22400b, str);
    }
}
