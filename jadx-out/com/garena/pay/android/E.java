package com.garena.pay.android;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class E {

    /* renamed from: f, reason: collision with root package name */
    public static final com.garena.pay.android.E.a f15022f = new com.garena.pay.android.E.a(null);

    /* renamed from: a, reason: collision with root package name */
    private final com.android.billingclient.api.C1016p f15023a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f15024b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f15025c;

    /* renamed from: d, reason: collision with root package name */
    private final java.lang.String f15026d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f15027e;

    @kotlin.Metadata
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final com.garena.pay.android.E a(com.android.billingclient.api.C1016p productDetails) {
            java.util.List g9;
            com.android.billingclient.api.C1016p.b c9;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(productDetails, "productDetails");
            java.lang.String f9 = productDetails.f();
            int hashCode = f9.hashCode();
            if (hashCode != 3541555) {
                if (hashCode == 100343516 && f9.equals("inapp") && (c9 = productDetails.c()) != null) {
                    return new com.garena.pay.android.D(productDetails, c9);
                }
                return null;
            }
            if (f9.equals("subs") && (g9 = productDetails.g()) != null) {
                com.garena.pay.android.G g10 = new com.garena.pay.android.G(productDetails, g9);
                if (!g10.g().isEmpty()) {
                    return g10;
                }
            }
            return null;
            return null;
        }

        private a() {
        }
    }

    public /* synthetic */ E(com.android.billingclient.api.C1016p c1016p, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(c1016p);
    }

    public static final com.garena.pay.android.E a(com.android.billingclient.api.C1016p c1016p) {
        return f15022f.a(c1016p);
    }

    public final java.lang.String b() {
        if (this instanceof com.garena.pay.android.D) {
            return ((com.garena.pay.android.D) this).h();
        }
        if (this instanceof com.garena.pay.android.G) {
            return ((com.garena.pay.android.G) this).h().c();
        }
        throw new s7.C3241n();
    }

    public final long c() {
        if (this instanceof com.garena.pay.android.D) {
            return ((com.garena.pay.android.D) this).i();
        }
        if (this instanceof com.garena.pay.android.G) {
            return ((com.garena.pay.android.G) this).h().d();
        }
        throw new s7.C3241n();
    }

    public final java.lang.String d() {
        if (this instanceof com.garena.pay.android.D) {
            return ((com.garena.pay.android.D) this).g();
        }
        if (this instanceof com.garena.pay.android.G) {
            return ((com.garena.pay.android.G) this).h().a();
        }
        throw new s7.C3241n();
    }

    public final com.android.billingclient.api.C1016p e() {
        return this.f15023a;
    }

    public final java.lang.String f() {
        return this.f15027e;
    }

    private E(com.android.billingclient.api.C1016p c1016p) {
        this.f15023a = c1016p;
        java.lang.String h9 = c1016p.h();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(h9, "getTitle(...)");
        this.f15024b = h9;
        java.lang.String b9 = c1016p.b();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(b9, "getName(...)");
        this.f15025c = b9;
        java.lang.String a9 = c1016p.a();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(a9, "getDescription(...)");
        this.f15026d = a9;
        java.lang.String e9 = c1016p.e();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(e9, "getProductId(...)");
        this.f15027e = e9;
    }
}
