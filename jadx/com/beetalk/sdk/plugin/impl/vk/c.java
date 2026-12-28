package com.beetalk.sdk.plugin.impl.vk;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.appcompat.app.AbstractActivityC0442c;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.C0713k;
import com.beetalk.sdk.helper.t;
import com.garena.android.share.model.ShareImageContent;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class c<S, T> extends com.beetalk.sdk.plugin.a<S, T> {
    private String k(com.beetalk.sdk.vk.e eVar) {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(eVar.f10900a)) {
            sb.append(eVar.f10900a);
        }
        if (!TextUtils.isEmpty(eVar.f10901b)) {
            if (sb.length() > 0) {
                sb.append('\n');
            }
            sb.append(eVar.f10901b);
        }
        return sb.toString();
    }

    private void l(Activity activity, Object obj) {
        Uri uri;
        if (!(obj instanceof com.beetalk.sdk.vk.e)) {
            i(activity, com.garena.pay.android.l.ERROR_IN_PARAMS);
            return;
        }
        com.beetalk.sdk.vk.e eVar = (com.beetalk.sdk.vk.e) obj;
        ShareImageContent shareImageContent = eVar.f10902c;
        if (shareImageContent == null || !shareImageContent.t()) {
            uri = null;
        } else {
            try {
                uri = H2.b.c(shareImageContent, "vk_share_image.png");
            } catch (Exception e5) {
                C0713k.b(e5);
                h(activity, com.garena.pay.android.l.ERROR_IN_PARAMS.b().intValue(), "generate image uri failed");
                return;
            }
        }
        String k5 = k(eVar);
        if (uri == null && TextUtils.isEmpty(k5)) {
            i(activity, com.garena.pay.android.l.ERROR_IN_PARAMS);
            return;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setPackage("com.vkontakte.android");
        if (uri != null) {
            intent.setType("image/*");
            intent.putExtra("android.intent.extra.STREAM", uri);
            intent.setClipData(ClipData.newRawUri("vk_share_image", uri));
            intent.addFlags(1);
        } else {
            intent.setType("text/plain");
        }
        if (!TextUtils.isEmpty(k5)) {
            intent.putExtra("android.intent.extra.TEXT", k5);
        }
        if (intent.resolveActivity(activity.getPackageManager()) == null) {
            h(activity, com.garena.pay.android.l.CANNOT_START_ACTIVITY.b().intValue(), "activity not found");
            return;
        }
        if (uri != null) {
            try {
                activity.grantUriPermission("com.vkontakte.android", uri, 1);
            } catch (ActivityNotFoundException e6) {
                C0713k.b(e6);
                h(activity, com.garena.pay.android.l.CANNOT_START_ACTIVITY.b().intValue(), "activity not found");
                return;
            }
        }
        activity.startActivity(intent);
        i(activity, com.garena.pay.android.l.SUCCESS);
    }

    @Override // com.beetalk.sdk.plugin.a
    protected void b(Activity activity, Object obj) {
        if (obj == null) {
            g(activity, com.garena.pay.android.l.ERROR_IN_PARAMS.b().intValue());
        } else if (t.u("com.vkontakte.android", X.M())) {
            l(activity, obj);
        } else {
            i(activity, com.garena.pay.android.l.APP_NOT_INSTALLED);
        }
    }

    @Override // com.beetalk.sdk.plugin.a
    public String d() {
        return "vk.share";
    }

    @Override // com.beetalk.sdk.plugin.a
    public Integer e() {
        return 0;
    }

    @Override // com.beetalk.sdk.plugin.a
    public boolean f(Activity activity, int i5, Intent intent) {
        return false;
    }

    @Override // com.beetalk.sdk.plugin.a
    public void j(AbstractActivityC0442c abstractActivityC0442c) {
    }
}
