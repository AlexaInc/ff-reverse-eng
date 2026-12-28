package P1;

/* loaded from: /home/user/ff_apk/classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private android.content.Context f3312a;

    /* renamed from: b, reason: collision with root package name */
    private java.util.List f3313b;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.String f3314c;

    public e(android.content.Context context, java.lang.String str) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.f3313b = arrayList;
        this.f3312a = context;
        this.f3314c = str;
        arrayList.add(new P1.d());
    }

    private java.lang.String a(java.lang.String str, java.lang.String str2) {
        return "com.ss.android.ugc.aweme." + str2;
    }

    public boolean b(java.lang.String str, java.lang.String str2, java.lang.String str3, P1.b bVar, java.lang.String str4, java.lang.String str5, java.lang.String str6) {
        if (android.text.TextUtils.isEmpty(str2) || bVar == null || this.f3312a == null || !bVar.a()) {
            return false;
        }
        android.os.Bundle bundle = new android.os.Bundle();
        if (Q1.a.b(this.f3312a, str2, str4) >= 3) {
            bVar.e(bundle);
        }
        bundle.putString("_aweme_open_sdk_params_client_key", this.f3314c);
        bundle.putString("_aweme_open_sdk_params_caller_package", this.f3312a.getPackageName());
        bundle.putString("_aweme_open_sdk_params_caller_sdk_version", "1");
        java.lang.String str7 = bVar.f2350d;
        if (str7 != null && !android.text.TextUtils.isEmpty(str7)) {
            bundle.putString("_aweme_open_sdk_params_caller_local_entry", bVar.f2350d);
        } else if (str != null) {
            bundle.putString("_aweme_open_sdk_params_caller_local_entry", this.f3312a.getPackageName() + "." + str);
        }
        android.os.Bundle bundle2 = bVar.f2347a;
        if (bundle2 != null) {
            bundle.putBundle("_bytedance_params_extra", bundle2);
        }
        bundle.putString("_aweme_params_caller_open_sdk_name", str5);
        bundle.putString("_aweme_params_caller_open_sdk_version", str6);
        bundle.putString("extra", bVar.f3307n);
        bundle.putString("anchor_source_type", bVar.f3308o);
        bundle.putSerializable("_aweme_open_sdk_extra_share_options", bVar.f3309p);
        bundle.putInt("_aweme_open_sdk_params_share_format", bVar.f3300g.b());
        android.content.Intent intent = new android.content.Intent();
        intent.setComponent(new android.content.ComponentName(str2, a(str2, str3)));
        intent.putExtras(bundle);
        if (!(this.f3312a instanceof android.app.Activity)) {
            intent.addFlags(268435456);
        }
        intent.addFlags(org.webrtc.PeerConnection.PORTALLOCATOR_ENABLE_ANY_ADDRESS_PORTS);
        try {
            this.f3312a.startActivity(intent);
            return true;
        } catch (java.lang.Exception unused) {
            return false;
        }
    }
}
