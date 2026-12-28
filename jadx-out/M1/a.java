package M1;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public android.os.Bundle f2347a;

    /* renamed from: b, reason: collision with root package name */
    public java.lang.String f2348b;

    /* renamed from: c, reason: collision with root package name */
    public java.lang.String f2349c;

    /* renamed from: d, reason: collision with root package name */
    public java.lang.String f2350d;

    public boolean a() {
        return true;
    }

    public void b(android.os.Bundle bundle) {
        this.f2348b = bundle.getString("_bytedance_params_type_caller_package");
        this.f2349c = bundle.getString("__bytedance_base_caller_version");
        this.f2347a = bundle.getBundle("_bytedance_params_extra");
        this.f2350d = bundle.getString("_bytedance_params_from_entry");
    }

    public java.lang.String c() {
        return this.f2348b;
    }

    public abstract int d();

    public void e(android.os.Bundle bundle) {
        bundle.putInt("_bytedance_params_type", d());
        bundle.putBundle("_bytedance_params_extra", this.f2347a);
        bundle.putString("_bytedance_params_from_entry", this.f2350d);
        bundle.putString("_aweme_params_caller_open_sdk_common_name", "opensdk-oversea-external");
        bundle.putString("_aweme_params_caller_open_sdk_common_version", "0.2.1.0");
    }
}
