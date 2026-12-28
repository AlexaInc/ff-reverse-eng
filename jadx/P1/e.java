package P1;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private Context f1924a;

    /* renamed from: b, reason: collision with root package name */
    private List f1925b;

    /* renamed from: c, reason: collision with root package name */
    private String f1926c;

    public e(Context context, String str) {
        ArrayList arrayList = new ArrayList();
        this.f1925b = arrayList;
        this.f1924a = context;
        this.f1926c = str;
        arrayList.add(new d());
    }

    private String a(String str, String str2) {
        return "com.ss.android.ugc.aweme." + str2;
    }

    public boolean b(String str, String str2, String str3, b bVar, String str4, String str5, String str6) {
        if (TextUtils.isEmpty(str2) || bVar == null || this.f1924a == null || !bVar.a()) {
            return false;
        }
        Bundle bundle = new Bundle();
        if (Q1.a.b(this.f1924a, str2, str4) >= 3) {
            bVar.e(bundle);
        }
        bundle.putString("_aweme_open_sdk_params_client_key", this.f1926c);
        bundle.putString("_aweme_open_sdk_params_caller_package", this.f1924a.getPackageName());
        bundle.putString("_aweme_open_sdk_params_caller_sdk_version", "1");
        String str7 = bVar.f1302d;
        if (str7 != null && !TextUtils.isEmpty(str7)) {
            bundle.putString("_aweme_open_sdk_params_caller_local_entry", bVar.f1302d);
        } else if (str != null) {
            bundle.putString("_aweme_open_sdk_params_caller_local_entry", this.f1924a.getPackageName() + "." + str);
        }
        Bundle bundle2 = bVar.f1299a;
        if (bundle2 != null) {
            bundle.putBundle("_bytedance_params_extra", bundle2);
        }
        bundle.putString("_aweme_params_caller_open_sdk_name", str5);
        bundle.putString("_aweme_params_caller_open_sdk_version", str6);
        bundle.putString("extra", bVar.f1919n);
        bundle.putString("anchor_source_type", bVar.f1920o);
        bundle.putSerializable("_aweme_open_sdk_extra_share_options", bVar.f1921p);
        bundle.putInt("_aweme_open_sdk_params_share_format", bVar.f1912g.b());
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(str2, a(str2, str3)));
        intent.putExtras(bundle);
        if (!(this.f1924a instanceof Activity)) {
            intent.addFlags(268435456);
        }
        intent.addFlags(32768);
        try {
            this.f1924a.startActivity(intent);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
