package com.vk.id.network.http;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class LoggingInterceptor implements com.vk.id.network.http.Interceptor {

    @org.jetbrains.annotations.NotNull
    private static final com.vk.id.network.http.LoggingInterceptor.Companion Companion = new com.vk.id.network.http.LoggingInterceptor.Companion(null);

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.logger.InternalVKIDLogger httpLogger;

    @kotlin.Metadata
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public LoggingInterceptor(@org.jetbrains.annotations.NotNull java.lang.String tag) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tag, "tag");
        this.httpLogger = com.vk.id.logger.InternalVKIDLog.INSTANCE.createLoggerForTag(tag);
    }

    @Override // com.vk.id.network.http.Interceptor
    public java.lang.Object intercept(@org.jetbrains.annotations.NotNull com.vk.id.network.http.Interceptor.Chain chain, @org.jetbrains.annotations.NotNull v7.InterfaceC3351c<? super com.vk.id.network.http.HttpResponse> interfaceC3351c) {
        return chain.proceed(chain.request(), interfaceC3351c);
    }
}
