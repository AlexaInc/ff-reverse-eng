package f8;

/* renamed from: f8.i, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class C1966i {

    /* renamed from: a, reason: collision with root package name */
    public static final f8.C1966i f23930a = new f8.C1966i();

    private C1966i() {
    }

    private final boolean b(Z7.B b9, java.net.Proxy.Type type) {
        return !b9.g() && type == java.net.Proxy.Type.HTTP;
    }

    public final java.lang.String a(Z7.B request, java.net.Proxy.Type proxyType) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(request, "request");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(proxyType, "proxyType");
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(request.h());
        sb.append(' ');
        f8.C1966i c1966i = f23930a;
        if (c1966i.b(request, proxyType)) {
            sb.append(request.k());
        } else {
            sb.append(c1966i.c(request.k()));
        }
        sb.append(" HTTP/1.1");
        java.lang.String sb2 = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    public final java.lang.String c(Z7.v url) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(url, "url");
        java.lang.String d9 = url.d();
        java.lang.String f9 = url.f();
        if (f9 == null) {
            return d9;
        }
        return d9 + '?' + f9;
    }
}
