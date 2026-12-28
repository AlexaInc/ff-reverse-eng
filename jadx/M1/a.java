package M1;

import android.os.Bundle;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public Bundle f1299a;

    /* renamed from: b, reason: collision with root package name */
    public String f1300b;

    /* renamed from: c, reason: collision with root package name */
    public String f1301c;

    /* renamed from: d, reason: collision with root package name */
    public String f1302d;

    public boolean a() {
        return true;
    }

    public void b(Bundle bundle) {
        this.f1300b = bundle.getString("_bytedance_params_type_caller_package");
        this.f1301c = bundle.getString("__bytedance_base_caller_version");
        this.f1299a = bundle.getBundle("_bytedance_params_extra");
        this.f1302d = bundle.getString("_bytedance_params_from_entry");
    }

    public String c() {
        return this.f1300b;
    }

    public abstract int d();

    public void e(Bundle bundle) {
        bundle.putInt("_bytedance_params_type", d());
        bundle.putBundle("_bytedance_params_extra", this.f1299a);
        bundle.putString("_bytedance_params_from_entry", this.f1302d);
        bundle.putString("_aweme_params_caller_open_sdk_common_name", "opensdk-oversea-external");
        bundle.putString("_aweme_params_caller_open_sdk_common_version", "0.2.1.0");
    }
}
