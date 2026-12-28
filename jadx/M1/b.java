package M1;

import android.os.Bundle;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public int f1303a;

    /* renamed from: b, reason: collision with root package name */
    public String f1304b;

    /* renamed from: c, reason: collision with root package name */
    public Bundle f1305c;

    public boolean a() {
        return true;
    }

    public void b(Bundle bundle) {
        this.f1303a = bundle.getInt("_bytedance_params_error_code");
        this.f1304b = bundle.getString("_bytedance_params_error_msg");
        this.f1305c = bundle.getBundle("_bytedance_params_extra");
    }

    public abstract int c();

    public boolean d() {
        return this.f1303a == 0;
    }

    public void e(Bundle bundle) {
        bundle.putInt("_bytedance_params_error_code", this.f1303a);
        bundle.putString("_bytedance_params_error_msg", this.f1304b);
        bundle.putInt("_bytedance_params_type", c());
        bundle.putBundle("_bytedance_params_extra", this.f1305c);
    }
}
