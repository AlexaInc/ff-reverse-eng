package com.beetalk.sdk.vk;

/* loaded from: /home/user/ff_apk/classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final java.lang.String f13983a;

    /* renamed from: b, reason: collision with root package name */
    public final java.lang.String f13984b;

    /* renamed from: c, reason: collision with root package name */
    public final com.garena.android.share.model.ShareImageContent f13985c;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private java.lang.String f13986a;

        /* renamed from: b, reason: collision with root package name */
        private java.lang.String f13987b;

        /* renamed from: c, reason: collision with root package name */
        private com.garena.android.share.model.ShareImageContent f13988c;

        public com.beetalk.sdk.vk.e d() {
            return new com.beetalk.sdk.vk.e(this);
        }

        public com.beetalk.sdk.vk.e.a e(com.garena.android.share.model.ShareImageContent shareImageContent) {
            this.f13988c = shareImageContent;
            return this;
        }

        public com.beetalk.sdk.vk.e.a f(java.lang.String str) {
            this.f13987b = str;
            return this;
        }

        public com.beetalk.sdk.vk.e.a g(java.lang.String str) {
            this.f13986a = str;
            return this;
        }
    }

    private e(com.beetalk.sdk.vk.e.a aVar) {
        this.f13983a = aVar.f13986a;
        this.f13984b = aVar.f13987b;
        this.f13985c = aVar.f13988c;
    }
}
