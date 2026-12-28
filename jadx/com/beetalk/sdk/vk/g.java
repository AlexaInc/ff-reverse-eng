package com.beetalk.sdk.vk;

import com.vk.id.logout.VKIDLogoutCallback;
import com.vk.id.logout.VKIDLogoutFail;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class g implements VKIDLogoutCallback {
    public void onFail(VKIDLogoutFail vKIDLogoutFail) {
        Intrinsics.checkNotNullParameter(vKIDLogoutFail, "fail");
    }

    public void onSuccess() {
    }
}
