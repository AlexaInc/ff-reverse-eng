package com.vk.id.network.http;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class UrlBuilder {

    @org.jetbrains.annotations.NotNull
    private final java.lang.String originalUrl;

    @org.jetbrains.annotations.NotNull
    private final java.util.Map<java.lang.String, java.lang.String> queryParams;

    @org.jetbrains.annotations.NotNull
    private final java.net.URL url;

    public UrlBuilder(@org.jetbrains.annotations.NotNull java.lang.String originalUrl) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
        this.originalUrl = originalUrl;
        this.url = new java.net.URL(originalUrl);
        this.queryParams = new java.util.LinkedHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence build$lambda$1(java.util.Map.Entry entry) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(entry, "<destruct>");
        return ((java.lang.String) entry.getKey()) + "=" + ((java.lang.String) entry.getValue());
    }

    @org.jetbrains.annotations.NotNull
    public final com.vk.id.network.http.UrlBuilder addQueryParameter(@org.jetbrains.annotations.NotNull java.lang.String name, @org.jetbrains.annotations.NotNull java.lang.String value) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
        this.queryParams.put(name, java.net.URLEncoder.encode(value, "UTF-8"));
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0070, code lost:
    
        if (r0 == null) goto L15;
     */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String build() {
        /*
            r12 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r12.queryParams
            boolean r0 = r0.isEmpty()
            java.lang.String r1 = "?"
            if (r0 != 0) goto L59
            java.net.URL r0 = r12.url
            java.lang.String r0 = r0.getQuery()
            java.util.Map<java.lang.String, java.lang.String> r2 = r12.queryParams
            java.util.Set r3 = r2.entrySet()
            e7.c r9 = new e7.c
            r9.<init>()
            r10 = 30
            r11 = 0
            java.lang.String r4 = "&"
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            java.lang.String r2 = kotlin.collections.CollectionsKt.V(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            if (r0 == 0) goto L49
            int r3 = r0.length()
            if (r3 != 0) goto L31
            goto L49
        L31:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r1)
            r3.append(r0)
            java.lang.String r0 = "&"
            r3.append(r0)
            r3.append(r2)
            java.lang.String r0 = r3.toString()
            goto L74
        L49:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            goto L74
        L59:
            java.net.URL r0 = r12.url
            java.lang.String r0 = r0.getQuery()
            if (r0 == 0) goto L72
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            if (r0 != 0) goto L74
        L72:
            java.lang.String r0 = ""
        L74:
            java.net.URL r1 = r12.url
            java.lang.String r1 = r1.getProtocol()
            java.net.URL r2 = r12.url
            java.lang.String r2 = r2.getHost()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r1)
            java.lang.String r1 = "://"
            r3.append(r1)
            r3.append(r2)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vk.id.network.http.UrlBuilder.build():java.lang.String");
    }
}
