package E1;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class a implements com.beetalk.sdk.widget.e {

    /* renamed from: c, reason: collision with root package name */
    public static final E1.a.C0021a f601c = new E1.a.C0021a(null);

    /* renamed from: a, reason: collision with root package name */
    private final com.beetalk.sdk.widget.a f602a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f603b;

    @kotlin.Metadata
    /* renamed from: E1.a$a, reason: collision with other inner class name */
    public static final class C0021a {
        public /* synthetic */ C0021a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0021a() {
        }
    }

    public a(@org.jetbrains.annotations.NotNull com.beetalk.sdk.widget.a webView) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(webView, "webView");
        this.f602a = webView;
        this.f603b = "msdk";
    }

    @android.webkit.JavascriptInterface
    public final void getApiVersion(@org.jetbrains.annotations.NotNull java.lang.String messageId, @org.jetbrains.annotations.NotNull java.lang.String callbackFunctionName) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(messageId, "messageId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callbackFunctionName, "callbackFunctionName");
        com.beetalk.sdk.widget.d.c(new com.beetalk.sdk.widget.d(this.f602a, callbackFunctionName, messageId), 1, null, 2, null);
    }

    @Override // com.beetalk.sdk.widget.e
    public java.lang.String getName() {
        return this.f603b;
    }
}
