package com.vk.id.network.http;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class FormBody {

    @org.jetbrains.annotations.NotNull
    public static final com.vk.id.network.http.FormBody.Companion Companion = new com.vk.id.network.http.FormBody.Companion(null);

    @org.jetbrains.annotations.NotNull
    private final java.lang.String content;

    @kotlin.Metadata
    public static final class Builder {

        @org.jetbrains.annotations.NotNull
        private final java.util.List<java.lang.String> encodedNames = new java.util.ArrayList();

        @org.jetbrains.annotations.NotNull
        private final java.util.List<java.lang.String> encodedValues = new java.util.ArrayList();

        private final java.lang.String urlEncode(java.lang.String str) {
            try {
                return java.net.URLEncoder.encode(str, java.nio.charset.StandardCharsets.UTF_8.name());
            } catch (java.lang.IllegalArgumentException unused) {
                return java.net.URLEncoder.encode(str, "UTF-8");
            }
        }

        @org.jetbrains.annotations.NotNull
        public final com.vk.id.network.http.FormBody.Builder add(@org.jetbrains.annotations.NotNull java.lang.String name, @org.jetbrains.annotations.NotNull java.lang.String value) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
            this.encodedNames.add(name);
            this.encodedValues.add(value);
            return this;
        }

        @org.jetbrains.annotations.NotNull
        public final com.vk.id.network.http.FormBody build() {
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            int size = this.encodedNames.size();
            for (int i9 = 0; i9 < size; i9++) {
                if (i9 > 0) {
                    sb.append('&');
                }
                sb.append(urlEncode(this.encodedNames.get(i9)));
                sb.append('=');
                sb.append(urlEncode(this.encodedValues.get(i9)));
            }
            java.lang.String sb2 = sb.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
            return new com.vk.id.network.http.FormBody(sb2, null);
        }
    }

    @kotlin.Metadata
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ FormBody(java.lang.String str, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String content$network_release() {
        return this.content;
    }

    private FormBody(java.lang.String str) {
        this.content = str;
    }
}
