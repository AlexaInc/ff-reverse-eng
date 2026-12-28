package com.beetalk.sdk.plugin.impl.fb;

import R1.InterfaceC0330e;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.beetalk.sdk.helper.s;
import com.beetalk.sdk.helper.t;
import com.beetalk.sdk.plugin.GGPluginActivity;
import com.garena.pay.android.l;
import java.io.File;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class f extends a<Pair<String, String>, com.beetalk.sdk.plugin.f> {

    /* renamed from: c, reason: collision with root package name */
    private String f10517c;

    /* renamed from: d, reason: collision with root package name */
    private Uri f10518d;

    /* renamed from: e, reason: collision with root package name */
    private Uri f10519e;

    @Override // com.beetalk.sdk.plugin.a
    public String d() {
        return "facebook.reels";
    }

    @Override // com.beetalk.sdk.plugin.a
    public Integer e() {
        return 2903;
    }

    @Override // com.beetalk.sdk.plugin.impl.fb.a
    public void k(Exception exc, Activity activity) {
        h(activity, l.UNKNOWN_ERROR.b().intValue(), exc != null ? exc.getMessage() : l.UNKNOWN_ERROR.d());
    }

    @Override // com.beetalk.sdk.plugin.impl.fb.a
    public boolean l(int i5, int i6, Intent intent, GGPluginActivity gGPluginActivity) {
        if (super.l(i5, i6, intent, gGPluginActivity) || i5 != e().intValue()) {
            return false;
        }
        if (i6 == -1) {
            h(gGPluginActivity, l.SUCCESS.b().intValue(), "Successfully shared");
            return true;
        }
        if (i6 == 0) {
            h(gGPluginActivity, l.USER_CANCELLED.b().intValue(), "Share cancelled");
            return true;
        }
        h(gGPluginActivity, l.UNKNOWN_ERROR.b().intValue(), "Share Failed");
        return true;
    }

    @Override // com.beetalk.sdk.plugin.impl.fb.a
    public void m(Activity activity) {
        Intent intent = new Intent("com.facebook.reels.SHARE_TO_REEL");
        intent.putExtra("com.facebook.platform.extra.APPLICATION_ID", t.l(activity));
        intent.setDataAndType(this.f10518d, this.f10517c);
        Uri uri = this.f10519e;
        if (uri != null) {
            intent.putExtra("interactive_asset_uri", uri);
            activity.grantUriPermission("com.facebook.katana", this.f10519e, 1);
        }
        intent.setFlags(1);
        if (activity.getPackageManager().resolveActivity(intent, 0) != null) {
            activity.startActivityForResult(intent, e().intValue());
        } else {
            h(activity, l.CANNOT_START_ACTIVITY.b().intValue(), "Share Failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.beetalk.sdk.plugin.impl.fb.a, com.beetalk.sdk.plugin.a
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public void b(Activity activity, Pair pair) {
        if (pair == null) {
            g(activity, l.ERROR_IN_PARAMS.b().intValue());
            return;
        }
        File file = new File((String) pair.second);
        if (file.exists()) {
            Uri b5 = s.b(activity, file);
            this.f10518d = b5;
            if (b5 != null) {
                String type = activity.getContentResolver().getType(this.f10518d);
                this.f10517c = type;
                if (type != null) {
                    if (TextUtils.isEmpty((CharSequence) pair.first)) {
                        this.f10519e = null;
                    } else {
                        this.f10519e = s.b(activity, new File((String) pair.first));
                    }
                    if (!t.u("com.facebook.katana", activity)) {
                        com.beetalk.sdk.plugin.c.k().o(c(l.APP_NOT_INSTALLED.b().intValue(), "Facebook App is not installed."), activity, d());
                        return;
                    } else {
                        this.f10498b = InterfaceC0330e.a.a();
                        m(activity);
                        return;
                    }
                }
            }
        }
        g(activity, l.ERROR_IN_PARAMS.b().intValue());
    }
}
