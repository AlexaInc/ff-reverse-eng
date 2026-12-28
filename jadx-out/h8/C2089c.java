package h8;

/* renamed from: h8.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C2089c {

    /* renamed from: d, reason: collision with root package name */
    public static final h8.C2089c.a f24582d = new h8.C2089c.a(null);

    /* renamed from: e, reason: collision with root package name */
    public static final o8.C3068h f24583e;

    /* renamed from: f, reason: collision with root package name */
    public static final o8.C3068h f24584f;

    /* renamed from: g, reason: collision with root package name */
    public static final o8.C3068h f24585g;

    /* renamed from: h, reason: collision with root package name */
    public static final o8.C3068h f24586h;

    /* renamed from: i, reason: collision with root package name */
    public static final o8.C3068h f24587i;

    /* renamed from: j, reason: collision with root package name */
    public static final o8.C3068h f24588j;

    /* renamed from: a, reason: collision with root package name */
    public final o8.C3068h f24589a;

    /* renamed from: b, reason: collision with root package name */
    public final o8.C3068h f24590b;

    /* renamed from: c, reason: collision with root package name */
    public final int f24591c;

    /* renamed from: h8.c$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        o8.C3068h.a aVar = o8.C3068h.f29968d;
        f24583e = aVar.d(":");
        f24584f = aVar.d(":status");
        f24585g = aVar.d(":method");
        f24586h = aVar.d(":path");
        f24587i = aVar.d(":scheme");
        f24588j = aVar.d(":authority");
    }

    public C2089c(o8.C3068h name, o8.C3068h value) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
        this.f24589a = name;
        this.f24590b = value;
        this.f24591c = name.D() + 32 + value.D();
    }

    public final o8.C3068h a() {
        return this.f24589a;
    }

    public final o8.C3068h b() {
        return this.f24590b;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h8.C2089c)) {
            return false;
        }
        h8.C2089c c2089c = (h8.C2089c) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.f24589a, c2089c.f24589a) && kotlin.jvm.internal.Intrinsics.a(this.f24590b, c2089c.f24590b);
    }

    public int hashCode() {
        return (this.f24589a.hashCode() * 31) + this.f24590b.hashCode();
    }

    public java.lang.String toString() {
        return this.f24589a.I() + ": " + this.f24590b.I();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C2089c(java.lang.String r2, java.lang.String r3) {
        /*
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            o8.h$a r0 = o8.C3068h.f29968d
            o8.h r2 = r0.d(r2)
            o8.h r3 = r0.d(r3)
            r1.<init>(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: h8.C2089c.<init>(java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2089c(o8.C3068h name, java.lang.String value) {
        this(name, o8.C3068h.f29968d.d(value));
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
    }
}
