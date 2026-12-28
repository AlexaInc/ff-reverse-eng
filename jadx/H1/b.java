package H1;

import Q1.d;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class b {
    public static String a(Context context, J1.a aVar, String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(aVar.f1069j)) {
            for (String str3 : aVar.f1069j.split(",")) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(str3 + ",1");
            }
        }
        if (!TextUtils.isEmpty(aVar.f1068i)) {
            for (String str4 : aVar.f1068i.split(",")) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(str4 + ",0");
            }
        }
        return new Uri.Builder().scheme("https").authority(str).path(str2).appendQueryParameter("response_type", "code").appendQueryParameter("redirect_uri", aVar.f1065f).appendQueryParameter("client_key", aVar.f()).appendQueryParameter("state", aVar.f1064e).appendQueryParameter("from", "opensdk").appendQueryParameter("scope", aVar.f1067h).appendQueryParameter("optionalScope", sb.toString()).appendQueryParameter("signature", d.b(d.a(context, aVar.c()))).appendQueryParameter("app_identity", Q1.b.a(aVar.c())).appendQueryParameter("device_platform", "android").appendQueryParameter("accept_language", aVar.f1070k).build().toString();
    }
}
