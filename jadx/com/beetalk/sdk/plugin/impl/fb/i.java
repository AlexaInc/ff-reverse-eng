package com.beetalk.sdk.plugin.impl.fb;

import android.app.Activity;
import android.net.Uri;
import com.beetalk.sdk.helper.s;
import com.facebook.share.model.ShareVideo;
import com.facebook.share.model.ShareVideoContent;
import com.garena.pay.android.l;
import java.io.File;
import n1.C2199b;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class i extends h {
    @Override // com.beetalk.sdk.plugin.impl.fb.h, com.beetalk.sdk.plugin.a
    public String d() {
        return "facebook.share.video";
    }

    @Override // com.beetalk.sdk.plugin.impl.fb.h, com.beetalk.sdk.plugin.a
    public Integer e() {
        return 2904;
    }

    @Override // com.beetalk.sdk.plugin.impl.fb.h, com.beetalk.sdk.plugin.impl.fb.a
    public void m(Activity activity) {
        Uri b5;
        File file = new File(((C2199b) this.f10497a).f22367g);
        if (!file.exists() || (b5 = s.b(activity, file)) == null) {
            g(activity, l.ERROR_IN_PARAMS.b().intValue());
        } else {
            t(activity).l(new ShareVideoContent.a().s(new ShareVideo.a().h(b5).d()).n());
        }
    }

    @Override // com.beetalk.sdk.plugin.impl.fb.h
    protected boolean u() {
        return true;
    }
}
