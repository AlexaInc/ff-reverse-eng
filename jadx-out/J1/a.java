package J1;

/* loaded from: /home/user/ff_apk/classes.dex */
public class a extends M1.a {

    /* renamed from: e, reason: collision with root package name */
    public java.lang.String f1771e;

    /* renamed from: f, reason: collision with root package name */
    public java.lang.String f1772f;

    /* renamed from: g, reason: collision with root package name */
    public java.lang.String f1773g;

    /* renamed from: h, reason: collision with root package name */
    public java.lang.String f1774h;

    /* renamed from: i, reason: collision with root package name */
    public java.lang.String f1775i;

    /* renamed from: j, reason: collision with root package name */
    public java.lang.String f1776j;

    /* renamed from: k, reason: collision with root package name */
    public java.lang.String f1777k;

    public a(android.os.Bundle bundle) {
        b(bundle);
    }

    @Override // M1.a
    public void b(android.os.Bundle bundle) {
        super.b(bundle);
        this.f1771e = bundle.getString("_bytedance_params_state");
        this.f1773g = bundle.getString("_bytedance_params_client_key");
        this.f1772f = bundle.getString("_bytedance_params_redirect_uri");
        this.f1774h = bundle.getString("_bytedance_params_scope");
        this.f1775i = bundle.getString("_bytedance_params_optional_scope0");
        this.f1776j = bundle.getString("_bytedance_params_optional_scope1");
        this.f1777k = bundle.getString("language");
    }

    @Override // M1.a
    public int d() {
        return 1;
    }

    public java.lang.String f() {
        return this.f1773g;
    }
}
