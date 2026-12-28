package com.garena.pay.android;

import com.android.billingclient.api.C0656p;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class E {

    /* renamed from: f, reason: collision with root package name */
    public static final a f11939f = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final C0656p f11940a;

    /* renamed from: b, reason: collision with root package name */
    private final String f11941b;

    /* renamed from: c, reason: collision with root package name */
    private final String f11942c;

    /* renamed from: d, reason: collision with root package name */
    private final String f11943d;

    /* renamed from: e, reason: collision with root package name */
    private final String f11944e;

    @Metadata
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final E a(C0656p c0656p) {
            List g5;
            C0656p.b c5;
            Intrinsics.checkNotNullParameter(c0656p, "productDetails");
            String f5 = c0656p.f();
            int hashCode = f5.hashCode();
            if (hashCode != 3541555) {
                if (hashCode == 100343516 && f5.equals("inapp") && (c5 = c0656p.c()) != null) {
                    return new D(c0656p, c5);
                }
                return null;
            }
            if (f5.equals("subs") && (g5 = c0656p.g()) != null) {
                G g6 = new G(c0656p, g5);
                if (!g6.g().isEmpty()) {
                    return g6;
                }
            }
            return null;
            return null;
        }

        private a() {
        }
    }

    public /* synthetic */ E(C0656p c0656p, DefaultConstructorMarker defaultConstructorMarker) {
        this(c0656p);
    }

    public static final E a(C0656p c0656p) {
        return f11939f.a(c0656p);
    }

    public final String b() {
        if (this instanceof D) {
            return ((D) this).h();
        }
        if (this instanceof G) {
            return ((G) this).h().c();
        }
        throw new s7.n();
    }

    public final long c() {
        if (this instanceof D) {
            return ((D) this).i();
        }
        if (this instanceof G) {
            return ((G) this).h().d();
        }
        throw new s7.n();
    }

    public final String d() {
        if (this instanceof D) {
            return ((D) this).g();
        }
        if (this instanceof G) {
            return ((G) this).h().a();
        }
        throw new s7.n();
    }

    public final C0656p e() {
        return this.f11940a;
    }

    public final String f() {
        return this.f11944e;
    }

    private E(C0656p c0656p) {
        this.f11940a = c0656p;
        String h5 = c0656p.h();
        Intrinsics.checkNotNullExpressionValue(h5, "getTitle(...)");
        this.f11941b = h5;
        String b5 = c0656p.b();
        Intrinsics.checkNotNullExpressionValue(b5, "getName(...)");
        this.f11942c = b5;
        String a5 = c0656p.a();
        Intrinsics.checkNotNullExpressionValue(a5, "getDescription(...)");
        this.f11943d = a5;
        String e5 = c0656p.e();
        Intrinsics.checkNotNullExpressionValue(e5, "getProductId(...)");
        this.f11944e = e5;
    }
}
