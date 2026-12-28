package R1;

import com.facebook.FacebookRequestError;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class k extends j {

    /* renamed from: b, reason: collision with root package name */
    private final com.facebook.h f2254b;

    public k(com.facebook.h hVar, String str) {
        super(str);
        this.f2254b = hVar;
    }

    @Override // R1.j, java.lang.Throwable
    public String toString() {
        com.facebook.h hVar = this.f2254b;
        FacebookRequestError b5 = hVar != null ? hVar.b() : null;
        StringBuilder sb = new StringBuilder();
        sb.append("{FacebookGraphResponseException: ");
        String message = getMessage();
        if (message != null) {
            sb.append(message);
            sb.append(" ");
        }
        if (b5 != null) {
            sb.append("httpResponseCode: ");
            sb.append(b5.p());
            sb.append(", facebookErrorCode: ");
            sb.append(b5.l());
            sb.append(", facebookErrorType: ");
            sb.append(b5.n());
            sb.append(", message: ");
            sb.append(b5.m());
            sb.append("}");
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }
}
