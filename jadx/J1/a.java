package J1;

import android.os.Bundle;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class a extends M1.a {

    /* renamed from: e, reason: collision with root package name */
    public String f1064e;

    /* renamed from: f, reason: collision with root package name */
    public String f1065f;

    /* renamed from: g, reason: collision with root package name */
    public String f1066g;

    /* renamed from: h, reason: collision with root package name */
    public String f1067h;

    /* renamed from: i, reason: collision with root package name */
    public String f1068i;

    /* renamed from: j, reason: collision with root package name */
    public String f1069j;

    /* renamed from: k, reason: collision with root package name */
    public String f1070k;

    public a(Bundle bundle) {
        b(bundle);
    }

    @Override // M1.a
    public void b(Bundle bundle) {
        super.b(bundle);
        this.f1064e = bundle.getString("_bytedance_params_state");
        this.f1066g = bundle.getString("_bytedance_params_client_key");
        this.f1065f = bundle.getString("_bytedance_params_redirect_uri");
        this.f1067h = bundle.getString("_bytedance_params_scope");
        this.f1068i = bundle.getString("_bytedance_params_optional_scope0");
        this.f1069j = bundle.getString("_bytedance_params_optional_scope1");
        this.f1070k = bundle.getString("language");
    }

    @Override // M1.a
    public int d() {
        return 1;
    }

    public String f() {
        return this.f1066g;
    }
}
