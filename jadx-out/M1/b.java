package M1;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public int f2351a;

    /* renamed from: b, reason: collision with root package name */
    public java.lang.String f2352b;

    /* renamed from: c, reason: collision with root package name */
    public android.os.Bundle f2353c;

    public boolean a() {
        return true;
    }

    public void b(android.os.Bundle bundle) {
        this.f2351a = bundle.getInt("_bytedance_params_error_code");
        this.f2352b = bundle.getString("_bytedance_params_error_msg");
        this.f2353c = bundle.getBundle("_bytedance_params_extra");
    }

    public abstract int c();

    public boolean d() {
        return this.f2351a == 0;
    }

    public void e(android.os.Bundle bundle) {
        bundle.putInt("_bytedance_params_error_code", this.f2351a);
        bundle.putString("_bytedance_params_error_msg", this.f2352b);
        bundle.putInt("_bytedance_params_type", c());
        bundle.putBundle("_bytedance_params_extra", this.f2353c);
    }
}
