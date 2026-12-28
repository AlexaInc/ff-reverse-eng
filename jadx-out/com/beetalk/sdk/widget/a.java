package com.beetalk.sdk.widget;

@kotlin.Metadata
@android.annotation.SuppressLint({"SetJavaScriptEnabled"})
/* loaded from: /home/user/ff_apk/classes.dex */
public final class a extends android.webkit.WebView {

    /* renamed from: b, reason: collision with root package name */
    public static final com.beetalk.sdk.widget.a.b f14000b = new com.beetalk.sdk.widget.a.b(null);

    /* renamed from: a, reason: collision with root package name */
    private com.beetalk.sdk.widget.a.c f14001a;

    @kotlin.Metadata
    /* renamed from: com.beetalk.sdk.widget.a$a, reason: collision with other inner class name */
    public static final class C0238a extends android.webkit.WebViewClient {
        C0238a() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(android.webkit.WebView view, java.lang.String url) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(view, "view");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(url, "url");
            return com.beetalk.sdk.helper.t.B(com.beetalk.sdk.widget.a.this.getContext(), url) == -1;
        }
    }

    @kotlin.Metadata
    public static final class b {
        public /* synthetic */ b(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a() {
            android.content.pm.PackageInfo currentWebViewPackage;
            try {
                if (com.beetalk.sdk.helper.C1074l.a.f13371a.b()) {
                    currentWebViewPackage = android.webkit.WebView.getCurrentWebViewPackage();
                    if (currentWebViewPackage == null) {
                        return false;
                    }
                }
                return com.beetalk.sdk.helper.p.f13381a.i();
            } catch (java.lang.Throwable unused) {
                return false;
            }
        }

        private b() {
        }
    }

    @kotlin.Metadata
    public interface c {
        void a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@org.jetbrains.annotations.NotNull android.content.Context context) {
        super(context);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.webkit.WebSettings settings = getSettings();
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDisplayZoomControls(false);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        setWebViewClient(new com.beetalk.sdk.widget.a.C0238a());
    }

    public final void a() {
        com.beetalk.sdk.widget.a.c cVar = this.f14001a;
        if (cVar != null) {
            cVar.a();
        }
    }

    public final com.beetalk.sdk.widget.a b(com.beetalk.sdk.widget.a.c listener) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(listener, "listener");
        this.f14001a = listener;
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@org.jetbrains.annotations.NotNull android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.webkit.WebSettings settings = getSettings();
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDisplayZoomControls(false);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        setWebViewClient(new com.beetalk.sdk.widget.a.C0238a());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@org.jetbrains.annotations.NotNull android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.webkit.WebSettings settings = getSettings();
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDisplayZoomControls(false);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        setWebViewClient(new com.beetalk.sdk.widget.a.C0238a());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@org.jetbrains.annotations.NotNull android.content.Context context, android.util.AttributeSet attributeSet, int i9, int i10) {
        super(context, attributeSet, i9, i10);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.webkit.WebSettings settings = getSettings();
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDisplayZoomControls(false);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        setWebViewClient(new com.beetalk.sdk.widget.a.C0238a());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@org.jetbrains.annotations.NotNull android.content.Context context, android.util.AttributeSet attributeSet, int i9, boolean z9) {
        super(context, attributeSet, i9, z9);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.webkit.WebSettings settings = getSettings();
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDisplayZoomControls(false);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        setWebViewClient(new com.beetalk.sdk.widget.a.C0238a());
    }
}
