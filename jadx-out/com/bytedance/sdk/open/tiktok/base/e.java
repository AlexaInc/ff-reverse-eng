package com.bytedance.sdk.open.tiktok.base;

/* loaded from: /home/user/ff_apk/classes.dex */
public class e implements com.bytedance.sdk.open.tiktok.base.d {

    /* renamed from: a, reason: collision with root package name */
    public java.util.ArrayList f14020a;

    public e(java.util.ArrayList arrayList) {
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        this.f14020a = arrayList2;
        arrayList2.addAll(arrayList);
    }

    @Override // com.bytedance.sdk.open.tiktok.base.d
    public void a(android.os.Bundle bundle) {
        this.f14020a = bundle.getStringArrayList("AWEME_EXTRA_IMAGE_MESSAGE_PATH");
    }

    @Override // com.bytedance.sdk.open.tiktok.base.d
    public boolean b() {
        return true;
    }

    @Override // com.bytedance.sdk.open.tiktok.base.d
    public void c(android.os.Bundle bundle) {
        bundle.putStringArrayList("AWEME_EXTRA_IMAGE_MESSAGE_PATH", this.f14020a);
    }
}
