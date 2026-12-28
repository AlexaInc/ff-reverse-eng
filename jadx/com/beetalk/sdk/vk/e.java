package com.beetalk.sdk.vk;

import com.garena.android.share.model.ShareImageContent;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f10900a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10901b;

    /* renamed from: c, reason: collision with root package name */
    public final ShareImageContent f10902c;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private String f10903a;

        /* renamed from: b, reason: collision with root package name */
        private String f10904b;

        /* renamed from: c, reason: collision with root package name */
        private ShareImageContent f10905c;

        public e d() {
            return new e(this);
        }

        public a e(ShareImageContent shareImageContent) {
            this.f10905c = shareImageContent;
            return this;
        }

        public a f(String str) {
            this.f10904b = str;
            return this;
        }

        public a g(String str) {
            this.f10903a = str;
            return this;
        }
    }

    private e(a aVar) {
        this.f10900a = aVar.f10903a;
        this.f10901b = aVar.f10904b;
        this.f10902c = aVar.f10905c;
    }
}
