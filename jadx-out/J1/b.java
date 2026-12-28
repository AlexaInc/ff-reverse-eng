package J1;

/* loaded from: /home/user/ff_apk/classes.dex */
public class b extends M1.b {

    /* renamed from: d, reason: collision with root package name */
    public java.lang.String f1778d;

    /* renamed from: e, reason: collision with root package name */
    public java.lang.String f1779e;

    /* renamed from: f, reason: collision with root package name */
    public java.lang.String f1780f;

    public b() {
    }

    @Override // M1.b
    public void b(android.os.Bundle bundle) {
        super.b(bundle);
        this.f1778d = bundle.getString("_bytedance_params_authcode");
        this.f1779e = bundle.getString("_bytedance_params_state");
        this.f1780f = bundle.getString("_bytedance_params_granted_permission");
    }

    @Override // M1.b
    public int c() {
        return 2;
    }

    @Override // M1.b
    public void e(android.os.Bundle bundle) {
        super.e(bundle);
        bundle.putString("_bytedance_params_authcode", this.f1778d);
        bundle.putString("_bytedance_params_state", this.f1779e);
        bundle.putString("_bytedance_params_granted_permission", this.f1780f);
    }

    public b(android.os.Bundle bundle) {
        b(bundle);
    }
}
