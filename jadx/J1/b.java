package J1;

import android.os.Bundle;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class b extends M1.b {

    /* renamed from: d, reason: collision with root package name */
    public String f1071d;

    /* renamed from: e, reason: collision with root package name */
    public String f1072e;

    /* renamed from: f, reason: collision with root package name */
    public String f1073f;

    public b() {
    }

    @Override // M1.b
    public void b(Bundle bundle) {
        super.b(bundle);
        this.f1071d = bundle.getString("_bytedance_params_authcode");
        this.f1072e = bundle.getString("_bytedance_params_state");
        this.f1073f = bundle.getString("_bytedance_params_granted_permission");
    }

    @Override // M1.b
    public int c() {
        return 2;
    }

    @Override // M1.b
    public void e(Bundle bundle) {
        super.e(bundle);
        bundle.putString("_bytedance_params_authcode", this.f1071d);
        bundle.putString("_bytedance_params_state", this.f1072e);
        bundle.putString("_bytedance_params_granted_permission", this.f1073f);
    }

    public b(Bundle bundle) {
        b(bundle);
    }
}
