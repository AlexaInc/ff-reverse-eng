package com.vk.id.network.http;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class HttpRequest {

    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.network.http.HttpRequest.Companion Companion = new com.vk.id.network.http.HttpRequest.Companion(null);
    private final java.lang.String body;
    private final java.lang.String contentType;

    @org.jetbrains.annotations.NotNull
    private final java.util.Map<java.lang.String, java.lang.String> headers;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String method;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String url;

    @kotlin.Metadata
    public static final class Builder {
        private java.lang.String body;
        private java.lang.String contentType;

        @org.jetbrains.annotations.NotNull
        private java.util.Map<java.lang.String, java.lang.String> headers;

        @org.jetbrains.annotations.NotNull
        private java.lang.String method;

        @org.jetbrains.annotations.NotNull
        private java.lang.String url;

        public Builder(@org.jetbrains.annotations.NotNull com.vk.id.network.http.HttpRequest request) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(request, "request");
            this.method = request.getMethod();
            this.url = request.getUrl();
            this.body = request.getBody();
            this.headers = kotlin.collections.F.v(request.getHeaders());
            this.contentType = request.getContentType();
        }

        @org.jetbrains.annotations.NotNull
        public final com.vk.id.network.http.HttpRequest build() {
            return new com.vk.id.network.http.HttpRequest(this.method, this.url, this.body, kotlin.collections.F.t(this.headers), this.contentType);
        }

        @org.jetbrains.annotations.NotNull
        public final com.vk.id.network.http.HttpRequest.Builder header(@org.jetbrains.annotations.NotNull java.lang.String name, @org.jetbrains.annotations.NotNull java.lang.String value) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
            this.headers.put(name, value);
            return this;
        }

        @org.jetbrains.annotations.NotNull
        public final com.vk.id.network.http.HttpRequest.Builder url(@org.jetbrains.annotations.NotNull java.lang.String url) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            return this;
        }
    }

    @kotlin.Metadata
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @org.jetbrains.annotations.NotNull
        public final com.vk.id.network.http.HttpRequest post(@org.jetbrains.annotations.NotNull java.lang.String url, @org.jetbrains.annotations.NotNull com.vk.id.network.http.FormBody body) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(url, "url");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(body, "body");
            return new com.vk.id.network.http.HttpRequest("POST", url, body.content$network_release(), null, "application/x-www-form-urlencoded; charset=UTF-8", 8, null);
        }

        private Companion() {
        }
    }

    public HttpRequest(@org.jetbrains.annotations.NotNull java.lang.String method, @org.jetbrains.annotations.NotNull java.lang.String url, java.lang.String str, @org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, java.lang.String> headers, java.lang.String str2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(method, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(url, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(headers, "headers");
        this.method = method;
        this.url = url;
        this.body = str;
        this.headers = headers;
        this.contentType = str2;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.vk.id.network.http.HttpRequest)) {
            return false;
        }
        com.vk.id.network.http.HttpRequest httpRequest = (com.vk.id.network.http.HttpRequest) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.method, httpRequest.method) && kotlin.jvm.internal.Intrinsics.a(this.url, httpRequest.url) && kotlin.jvm.internal.Intrinsics.a(this.body, httpRequest.body) && kotlin.jvm.internal.Intrinsics.a(this.headers, httpRequest.headers) && kotlin.jvm.internal.Intrinsics.a(this.contentType, httpRequest.contentType);
    }

    public final java.lang.String getBody() {
        return this.body;
    }

    public final java.lang.String getContentType() {
        return this.contentType;
    }

    @org.jetbrains.annotations.NotNull
    public final java.util.Map<java.lang.String, java.lang.String> getHeaders() {
        return this.headers;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getMethod() {
        return this.method;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int hashCode = ((this.method.hashCode() * 31) + this.url.hashCode()) * 31;
        java.lang.String str = this.body;
        int hashCode2 = (((hashCode + (str != null ? str.hashCode() : 0)) * 31) + this.headers.hashCode()) * 31;
        java.lang.String str2 = this.contentType;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final java.lang.String header(@org.jetbrains.annotations.NotNull java.lang.String name) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        return this.headers.get(name);
    }

    @org.jetbrains.annotations.NotNull
    public final com.vk.id.network.http.HttpRequest.Builder newBuilder() {
        return new com.vk.id.network.http.HttpRequest.Builder(this);
    }

    @org.jetbrains.annotations.NotNull
    public java.lang.String toString() {
        return "HttpRequest(method='" + this.method + "', url='" + this.url + "', body=" + this.body + ", headers=" + this.headers + ", contentType=" + this.contentType + ")";
    }

    @org.jetbrains.annotations.NotNull
    public final com.vk.id.network.http.UrlBuilder urlBuilder() {
        return new com.vk.id.network.http.UrlBuilder(this.url);
    }

    public /* synthetic */ HttpRequest(java.lang.String str, java.lang.String str2, java.lang.String str3, java.util.Map map, java.lang.String str4, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i9 & 8) != 0 ? kotlin.collections.F.i() : map, (i9 & 16) != 0 ? null : str4);
    }
}
