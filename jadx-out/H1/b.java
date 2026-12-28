package H1;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class b {
    public static java.lang.String a(android.content.Context context, J1.a aVar, java.lang.String str, java.lang.String str2) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        if (!android.text.TextUtils.isEmpty(aVar.f1776j)) {
            for (java.lang.String str3 : aVar.f1776j.split(",")) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(str3 + ",1");
            }
        }
        if (!android.text.TextUtils.isEmpty(aVar.f1775i)) {
            for (java.lang.String str4 : aVar.f1775i.split(",")) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(str4 + ",0");
            }
        }
        return new android.net.Uri.Builder().scheme("https").authority(str).path(str2).appendQueryParameter("response_type", "code").appendQueryParameter("redirect_uri", aVar.f1772f).appendQueryParameter("client_key", aVar.f()).appendQueryParameter("state", aVar.f1771e).appendQueryParameter("from", "opensdk").appendQueryParameter("scope", aVar.f1774h).appendQueryParameter("optionalScope", sb.toString()).appendQueryParameter("signature", Q1.d.b(Q1.d.a(context, aVar.c()))).appendQueryParameter("app_identity", Q1.b.a(aVar.c())).appendQueryParameter("device_platform", "android").appendQueryParameter("accept_language", aVar.f1777k).build().toString();
    }
}
