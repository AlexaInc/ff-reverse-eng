package Z7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class F {

    /* renamed from: a, reason: collision with root package name */
    private final Z7.C0738a f6087a;

    /* renamed from: b, reason: collision with root package name */
    private final java.net.Proxy f6088b;

    /* renamed from: c, reason: collision with root package name */
    private final java.net.InetSocketAddress f6089c;

    public F(Z7.C0738a address, java.net.Proxy proxy, java.net.InetSocketAddress socketAddress) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(address, "address");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(proxy, "proxy");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(socketAddress, "socketAddress");
        this.f6087a = address;
        this.f6088b = proxy;
        this.f6089c = socketAddress;
    }

    public final Z7.C0738a a() {
        return this.f6087a;
    }

    public final java.net.Proxy b() {
        return this.f6088b;
    }

    public final boolean c() {
        return this.f6087a.k() != null && this.f6088b.type() == java.net.Proxy.Type.HTTP;
    }

    public final java.net.InetSocketAddress d() {
        return this.f6089c;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Z7.F)) {
            return false;
        }
        Z7.F f9 = (Z7.F) obj;
        return kotlin.jvm.internal.Intrinsics.a(f9.f6087a, this.f6087a) && kotlin.jvm.internal.Intrinsics.a(f9.f6088b, this.f6088b) && kotlin.jvm.internal.Intrinsics.a(f9.f6089c, this.f6089c);
    }

    public int hashCode() {
        return ((((527 + this.f6087a.hashCode()) * 31) + this.f6088b.hashCode()) * 31) + this.f6089c.hashCode();
    }

    public java.lang.String toString() {
        return "Route{" + this.f6089c + '}';
    }
}
