package com.vk.id.network.http;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class HttpResponse {
    private final java.lang.String body;
    private final int code;

    @org.jetbrains.annotations.NotNull
    private final java.util.Map<java.lang.String, java.lang.String> headers;
    private final boolean isRequestSuccessful;
    private final java.lang.String message;

    @org.jetbrains.annotations.NotNull
    private final com.vk.id.network.http.HttpRequest request;

    @org.jetbrains.annotations.NotNull
    private static final com.vk.id.network.http.HttpResponse.Companion Companion = new com.vk.id.network.http.HttpResponse.Companion(null);

    @org.jetbrains.annotations.NotNull
    private static final kotlin.ranges.IntRange REDIRECT_CODES = new kotlin.ranges.IntRange(300, 399);

    @org.jetbrains.annotations.NotNull
    private static final kotlin.ranges.IntRange CLIENT_ERROR_CODES = new kotlin.ranges.IntRange(com.appff.haptic.base.Utils.HE_DEFAULT_RELATIVE_TIME, 499);

    @org.jetbrains.annotations.NotNull
    private static final kotlin.ranges.IntRange SERVER_ERROR_CODES = new kotlin.ranges.IntRange(500, 599);

    @kotlin.Metadata
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public HttpResponse(@org.jetbrains.annotations.NotNull com.vk.id.network.http.HttpRequest request, int i9, java.lang.String str, java.lang.String str2, @org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, java.lang.String> headers, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(request, "request");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(headers, "headers");
        this.request = request;
        this.code = i9;
        this.message = str;
        this.body = str2;
        this.headers = headers;
        this.isRequestSuccessful = z9;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.vk.id.network.http.HttpResponse)) {
            return false;
        }
        com.vk.id.network.http.HttpResponse httpResponse = (com.vk.id.network.http.HttpResponse) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.request, httpResponse.request) && this.code == httpResponse.code && kotlin.jvm.internal.Intrinsics.a(this.message, httpResponse.message) && kotlin.jvm.internal.Intrinsics.a(this.body, httpResponse.body) && kotlin.jvm.internal.Intrinsics.a(this.headers, httpResponse.headers) && this.isRequestSuccessful == httpResponse.isRequestSuccessful;
    }

    public final java.lang.String getBody() {
        return this.body;
    }

    public final int getCode() {
        return this.code;
    }

    @org.jetbrains.annotations.NotNull
    public final java.util.Map<java.lang.String, java.lang.String> getHeaders() {
        return this.headers;
    }

    public final java.lang.String getMessage() {
        return this.message;
    }

    public int hashCode() {
        int hashCode = ((this.request.hashCode() * 31) + this.code) * 31;
        java.lang.String str = this.message;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        java.lang.String str2 = this.body;
        return ((((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.headers.hashCode()) * 31) + P0.AbstractC0566e.a(this.isRequestSuccessful);
    }

    @org.jetbrains.annotations.NotNull
    public final java.util.List<java.lang.String> headerValues(@org.jetbrains.annotations.NotNull java.lang.String name) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        java.lang.String str = this.headers.get(name);
        return str != null ? kotlin.collections.CollectionsKt.e(str) : kotlin.collections.CollectionsKt.k();
    }

    public final boolean isSuccessful() {
        int i9 = this.code;
        return 200 <= i9 && i9 < 301;
    }

    public final com.vk.id.network.http.ResponseBody peekBody(long j9) {
        java.lang.String str = this.body;
        if (str == null) {
            return null;
        }
        return new com.vk.id.network.http.ResponseBody(kotlin.text.StringsKt.R0(str, (int) java.lang.Math.min(j9, str.length())), this.headers.get("Content-Type"));
    }

    @org.jetbrains.annotations.NotNull
    public java.lang.String toString() {
        return "HttpResponse(request=" + this.request + ", code=" + this.code + ", message=" + this.message + ", body=" + this.body + ", headers=" + this.headers + ", isRequestSuccessful=" + this.isRequestSuccessful + ")";
    }
}
