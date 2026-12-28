package com.bytedance.sdk.open.tiktok.base;

/* loaded from: /home/user/ff_apk/classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public com.bytedance.sdk.open.tiktok.base.d f14021a;

    public static class a {
        public static com.bytedance.sdk.open.tiktok.base.f a(android.os.Bundle bundle) {
            com.bytedance.sdk.open.tiktok.base.f fVar = new com.bytedance.sdk.open.tiktok.base.f();
            java.lang.String string = bundle.getString("_dyobject_identifier_");
            if (string != null && string.length() > 0) {
                try {
                    if (string.contains("sdk")) {
                        string = string.replace("sdk", "sdk.account");
                    }
                    com.bytedance.sdk.open.tiktok.base.d dVar = (com.bytedance.sdk.open.tiktok.base.d) java.lang.Class.forName(string).newInstance();
                    fVar.f14021a = dVar;
                    dVar.a(bundle);
                    return fVar;
                } catch (java.lang.Exception e9) {
                    android.util.Log.e("AWEME.SDK.MediaContent", "get media object from bundle failed: unknown ident " + string + ", ex = " + e9.getMessage());
                }
            }
            return fVar;
        }

        public static android.os.Bundle b(com.bytedance.sdk.open.tiktok.base.f fVar) {
            android.os.Bundle bundle = new android.os.Bundle();
            com.bytedance.sdk.open.tiktok.base.d dVar = fVar.f14021a;
            if (dVar != null) {
                dVar.c(bundle);
                java.util.ArrayList<java.lang.String> stringArrayList = bundle.getStringArrayList("AWEME_EXTRA_IMAGE_MESSAGE_PATH");
                java.util.ArrayList<java.lang.String> stringArrayList2 = bundle.getStringArrayList("AWEME_EXTRA_VIDEO_MESSAGE_PATH");
                java.lang.String str = (stringArrayList2 == null || stringArrayList2.size() == 0) ? "" : "com.ss.android.ugc.aweme.opensdk.share.base.TikTokVideoObject";
                if (stringArrayList != null && stringArrayList.size() != 0) {
                    str = "com.ss.android.ugc.aweme.opensdk.share.base.TikTokImageObject";
                }
                bundle.putString("_dyobject_identifier_", str);
            }
            return bundle;
        }
    }

    public final boolean a() {
        return this.f14021a.b();
    }
}
