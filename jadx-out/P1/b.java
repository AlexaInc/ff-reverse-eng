package P1;

/* loaded from: /home/user/ff_apk/classes.dex */
public class b extends M1.a {

    /* renamed from: e, reason: collision with root package name */
    public int f3298e = 0;

    /* renamed from: f, reason: collision with root package name */
    public java.util.ArrayList f3299f;

    /* renamed from: g, reason: collision with root package name */
    public P1.a f3300g;

    /* renamed from: h, reason: collision with root package name */
    public com.bytedance.sdk.open.tiktok.base.f f3301h;

    /* renamed from: i, reason: collision with root package name */
    public com.bytedance.sdk.open.tiktok.base.g f3302i;

    /* renamed from: j, reason: collision with root package name */
    public com.bytedance.sdk.open.tiktok.base.a f3303j;

    /* renamed from: k, reason: collision with root package name */
    public java.lang.String f3304k;

    /* renamed from: l, reason: collision with root package name */
    public java.lang.String f3305l;

    /* renamed from: m, reason: collision with root package name */
    public java.lang.String f3306m;

    /* renamed from: n, reason: collision with root package name */
    public java.lang.String f3307n;

    /* renamed from: o, reason: collision with root package name */
    public java.lang.String f3308o;

    /* renamed from: p, reason: collision with root package name */
    public java.util.HashMap f3309p;

    public b() {
    }

    @Override // M1.a
    public boolean a() {
        com.bytedance.sdk.open.tiktok.base.f fVar = this.f3301h;
        if (fVar != null) {
            return fVar.a();
        }
        android.util.Log.e("Aweme.OpenSDK.Share", "checkArgs fail ,mediaContent is null");
        return false;
    }

    @Override // M1.a
    public void b(android.os.Bundle bundle) {
        super.b(bundle);
        this.f3304k = bundle.getString("_aweme_open_sdk_params_caller_package");
        this.f2350d = bundle.getString("_aweme_open_sdk_params_caller_local_entry");
        this.f3306m = bundle.getString("_aweme_open_sdk_params_state");
        this.f3305l = bundle.getString("_aweme_open_sdk_params_client_key");
        this.f3298e = bundle.getInt("_aweme_open_sdk_params_target_landpage_scene", 0);
        this.f3299f = bundle.getStringArrayList("_aweme_open_sdk_params_hashtag_list");
        this.f3301h = com.bytedance.sdk.open.tiktok.base.f.a.a(bundle);
        this.f3302i = com.bytedance.sdk.open.tiktok.base.g.b(bundle);
        this.f3303j = com.bytedance.sdk.open.tiktok.base.a.c(bundle);
        if (bundle.getInt("_aweme_open_sdk_params_share_format") != 1) {
            this.f3300g = P1.a.DEFAULT;
        } else {
            this.f3300g = P1.a.GREEN_SCREEN;
        }
    }

    @Override // M1.a
    public int d() {
        return 3;
    }

    @Override // M1.a
    public void e(android.os.Bundle bundle) {
        int i9;
        super.e(bundle);
        bundle.putString("_aweme_open_sdk_params_caller_local_entry", this.f2350d);
        bundle.putString("_aweme_open_sdk_params_client_key", this.f3305l);
        bundle.putString("_aweme_open_sdk_params_caller_package", this.f3304k);
        bundle.putString("_aweme_open_sdk_params_state", this.f3306m);
        bundle.putAll(com.bytedance.sdk.open.tiktok.base.f.a.b(this.f3301h));
        bundle.putInt("_aweme_open_sdk_params_target_landpage_scene", this.f3298e);
        java.util.ArrayList arrayList = this.f3299f;
        if (arrayList != null && arrayList.size() > 0) {
            bundle.putString("_aweme_open_sdk_params_target_scene", (java.lang.String) this.f3299f.get(0));
            bundle.putStringArrayList("_aweme_open_sdk_params_hashtag_list", this.f3299f);
        }
        com.bytedance.sdk.open.tiktok.base.g gVar = this.f3302i;
        if (gVar != null) {
            gVar.a(bundle);
        }
        com.bytedance.sdk.open.tiktok.base.a aVar = this.f3303j;
        if (aVar != null && aVar.a() == 10) {
            this.f3303j.b(bundle);
        }
        i9 = this.f3300g.f3297a;
        bundle.putInt("_aweme_open_sdk_params_share_format", i9);
    }

    public b(android.os.Bundle bundle) {
        b(bundle);
    }
}
