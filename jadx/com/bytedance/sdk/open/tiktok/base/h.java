package com.bytedance.sdk.open.tiktok.base;

import android.os.Bundle;
import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class h implements d {

    /* renamed from: a, reason: collision with root package name */
    public ArrayList f10939a;

    @Override // com.bytedance.sdk.open.tiktok.base.d
    public void a(Bundle bundle) {
        this.f10939a = bundle.getStringArrayList("AWEME_EXTRA_VIDEO_MESSAGE_PATH");
    }

    @Override // com.bytedance.sdk.open.tiktok.base.d
    public boolean b() {
        return true;
    }

    @Override // com.bytedance.sdk.open.tiktok.base.d
    public void c(Bundle bundle) {
        bundle.putStringArrayList("AWEME_EXTRA_VIDEO_MESSAGE_PATH", this.f10939a);
    }
}
