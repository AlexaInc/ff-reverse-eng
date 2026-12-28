package R1;

import com.facebook.FacebookRequestError;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class w extends j {

    /* renamed from: c, reason: collision with root package name */
    public static final a f2259c = new a(null);
    private static final long serialVersionUID = 1;

    /* renamed from: b, reason: collision with root package name */
    private final FacebookRequestError f2260b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(FacebookRequestError facebookRequestError, String str) {
        super(str);
        Intrinsics.checkNotNullParameter(facebookRequestError, "requestError");
        this.f2260b = facebookRequestError;
    }

    public final FacebookRequestError c() {
        return this.f2260b;
    }

    @Override // R1.j, java.lang.Throwable
    public String toString() {
        String str = "{FacebookServiceException: httpResponseCode: " + this.f2260b.p() + ", facebookErrorCode: " + this.f2260b.l() + ", facebookErrorType: " + this.f2260b.n() + ", message: " + this.f2260b.m() + "}";
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        return str;
    }
}
