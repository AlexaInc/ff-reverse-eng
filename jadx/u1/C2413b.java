package u1;

import android.app.Activity;
import android.content.Intent;
import com.beetalk.sdk.A0;
import com.beetalk.sdk.C0688a0;
import com.beetalk.sdk.C0755s;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.t;
import com.beetalk.sdk.plugin.f;
import com.garena.pay.android.l;

/* renamed from: u1.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C2413b extends com.beetalk.sdk.plugin.a<C0688a0, f> {
    @Override // com.beetalk.sdk.plugin.a
    public String d() {
        return "gas.share.text";
    }

    @Override // com.beetalk.sdk.plugin.a
    public Integer e() {
        return 2894;
    }

    @Override // com.beetalk.sdk.plugin.a
    public boolean f(Activity activity, int i5, Intent intent) {
        h(activity, (i5 == -1 ? l.SUCCESS : l.UNKNOWN_ERROR).b().intValue(), "");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.beetalk.sdk.plugin.a
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public void b(Activity activity, C0688a0 c0688a0) {
        if (c0688a0 == null) {
            g(activity, l.ERROR_IN_PARAMS.b().intValue());
            return;
        }
        if (!X.s(activity, 1)) {
            g(activity, l.APP_NOT_INSTALLED.b().intValue());
            return;
        }
        if (!t.w(activity)) {
            g(activity, l.UNSUPPORTED_API.b().intValue());
            return;
        }
        Intent intent = new Intent();
        String str = t.u("com.garena.gas", activity) ? "com.garena.gas" : "com.garena.gaslite";
        intent.setClassName(str, "com.garena.gameauth.GPProxyCommonActivity");
        intent.setPackage(str);
        intent.setAction("com.garena.gas.intent.GAME_SHARE");
        intent.putExtra("com.garena.msdk.share.MediaTagName", c0688a0.c());
        intent.putExtra("com.garena.msdk.share.Title", c0688a0.g());
        intent.putExtra("com.garena.msdk.share.Url", "");
        intent.putExtra("com.garena.msdk.share.OpenId", C0755s.w().C());
        intent.putExtra("com.garena.msdk.share.Description", c0688a0.a());
        intent.putExtra("com.garena.msdk.share.ItemType", 0);
        intent.putExtra("com.garena.msdk.share.ShareTo", c0688a0.d());
        intent.putExtra("com.garena.msdk.share.ImgData", c0688a0.f());
        intent.putExtra("com.garena.msdk.share.ImgDataLength", c0688a0.e());
        intent.putExtra("com.garena.msdk.share.GameId", c0688a0.b());
        intent.putExtra("com.garena.msdk.share.AutoAuth", false);
        intent.putExtra("com.garena.msdk.share.SDKVer", X.l());
        intent.putExtra("com.garena.msdk.share.SDKEnv", A0.s().toString());
        activity.startActivityForResult(intent, e().intValue());
    }
}
