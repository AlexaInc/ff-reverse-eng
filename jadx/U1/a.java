package U1;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final C0058a f2692a;

    /* renamed from: b, reason: collision with root package name */
    public static final a f2693b = new a("MOBILE_APP_INSTALL", 0);

    /* renamed from: c, reason: collision with root package name */
    public static final a f2694c = new a("CUSTOM", 1);

    /* renamed from: d, reason: collision with root package name */
    public static final a f2695d = new a("OTHER", 2);

    /* renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ a[] f2696e;

    /* renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ y7.a f2697f;

    /* renamed from: U1.a$a, reason: collision with other inner class name */
    public static final class C0058a {
        public /* synthetic */ C0058a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a(String str) {
            Intrinsics.checkNotNullParameter(str, "rawValue");
            return Intrinsics.a(str, "MOBILE_APP_INSTALL") ? a.f2693b : Intrinsics.a(str, "CUSTOM_APP_EVENTS") ? a.f2694c : a.f2695d;
        }

        private C0058a() {
        }
    }

    static {
        a[] a5 = a();
        f2696e = a5;
        f2697f = y7.b.a(a5);
        f2692a = new C0058a(null);
    }

    private a(String str, int i5) {
    }

    private static final /* synthetic */ a[] a() {
        return new a[]{f2693b, f2694c, f2695d};
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f2696e.clone();
    }
}
