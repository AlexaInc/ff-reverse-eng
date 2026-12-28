package R1;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class w extends R1.j {

    /* renamed from: c, reason: collision with root package name */
    public static final R1.w.a f3783c = new R1.w.a(null);
    private static final long serialVersionUID = 1;

    /* renamed from: b, reason: collision with root package name */
    private final com.facebook.FacebookRequestError f3784b;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(com.facebook.FacebookRequestError requestError, java.lang.String str) {
        super(str);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(requestError, "requestError");
        this.f3784b = requestError;
    }

    public final com.facebook.FacebookRequestError c() {
        return this.f3784b;
    }

    @Override // R1.j, java.lang.Throwable
    public java.lang.String toString() {
        java.lang.String str = "{FacebookServiceException: httpResponseCode: " + this.f3784b.p() + ", facebookErrorCode: " + this.f3784b.l() + ", facebookErrorType: " + this.f3784b.n() + ", message: " + this.f3784b.m() + "}";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        return str;
    }
}
