package R1;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class k extends R1.j {

    /* renamed from: b, reason: collision with root package name */
    private final com.facebook.h f3778b;

    public k(com.facebook.h hVar, java.lang.String str) {
        super(str);
        this.f3778b = hVar;
    }

    @Override // R1.j, java.lang.Throwable
    public java.lang.String toString() {
        com.facebook.h hVar = this.f3778b;
        com.facebook.FacebookRequestError b9 = hVar != null ? hVar.b() : null;
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("{FacebookGraphResponseException: ");
        java.lang.String message = getMessage();
        if (message != null) {
            sb.append(message);
            sb.append(" ");
        }
        if (b9 != null) {
            sb.append("httpResponseCode: ");
            sb.append(b9.p());
            sb.append(", facebookErrorCode: ");
            sb.append(b9.l());
            sb.append(", facebookErrorType: ");
            sb.append(b9.n());
            sb.append(", message: ");
            sb.append(b9.m());
            sb.append("}");
        }
        java.lang.String sb2 = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }
}
