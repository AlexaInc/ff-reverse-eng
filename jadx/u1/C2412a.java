package u1;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.beetalk.sdk.A0;
import com.beetalk.sdk.C0755s;
import com.beetalk.sdk.N;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.C0713k;
import com.beetalk.sdk.helper.s;
import com.beetalk.sdk.helper.t;
import com.garena.pay.android.l;
import java.io.File;
import s1.AbstractC2357a;

/* renamed from: u1.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C2412a extends AbstractC2357a {
    @Override // com.beetalk.sdk.plugin.a
    public String d() {
        return "gas.share.photo";
    }

    @Override // com.beetalk.sdk.plugin.a
    public Integer e() {
        return 2895;
    }

    @Override // s1.AbstractC2357a
    protected String m() {
        return "com.garena.gas.intent.GAME_SHARE";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.beetalk.sdk.plugin.a
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public void b(Activity activity, N n5) {
        Uri uri;
        if (n5 == null) {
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
        if (t.v(activity)) {
            String a5 = n5.a();
            if (!TextUtils.isEmpty(a5)) {
                File file = new File(a5);
                if (!file.exists()) {
                    C0713k.i("File doesn't exist:" + a5, new Object[0]);
                    h(activity, l.ERROR_IN_PARAMS.b().intValue(), "File doesn't exist");
                    return;
                }
                try {
                    uri = s.b(activity, file);
                } catch (Exception e5) {
                    C0713k.b(e5);
                    uri = null;
                }
                if (uri == null) {
                    g(activity, l.ERROR_IN_PARAMS.b().intValue());
                    return;
                }
                Intent intent = new Intent();
                String str = t.u("com.garena.gas", activity) ? "com.garena.gas" : "com.garena.gaslite";
                intent.setClassName(str, "com.garena.gameauth.GPProxyCommonActivity");
                intent.setPackage(str);
                intent.setAction("com.garena.gas.intent.GAME_SHARE");
                intent.setData(uri);
                intent.addFlags(1);
                intent.putExtra("com.garena.msdk.share.MediaTagName", n5.d());
                intent.putExtra("com.garena.msdk.share.ItemType", 1);
                intent.putExtra("com.garena.msdk.share.OpenId", C0755s.w().C());
                intent.putExtra("com.garena.msdk.share.ShareTo", n5.f());
                intent.putExtra("com.garena.msdk.share.MessageExt", n5.e());
                intent.putExtra("com.garena.msdk.share.ImgDataLength", (int) file.length());
                intent.putExtra("com.garena.msdk.share.GameId", n5.b());
                intent.putExtra("com.garena.msdk.share.AutoAuth", false);
                intent.putExtra("com.garena.msdk.share.SDKVer", X.l());
                intent.putExtra("com.garena.msdk.share.SDKEnv", A0.s().toString());
                activity.startActivityForResult(intent, e().intValue());
                return;
            }
        }
        super.k(activity, n5);
    }
}
