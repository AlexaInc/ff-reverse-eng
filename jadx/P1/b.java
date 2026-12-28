package P1;

import android.os.Bundle;
import android.util.Log;
import com.bytedance.sdk.open.tiktok.base.f;
import com.bytedance.sdk.open.tiktok.base.g;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class b extends M1.a {

    /* renamed from: e, reason: collision with root package name */
    public int f1910e = 0;

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f1911f;

    /* renamed from: g, reason: collision with root package name */
    public a f1912g;

    /* renamed from: h, reason: collision with root package name */
    public f f1913h;

    /* renamed from: i, reason: collision with root package name */
    public g f1914i;

    /* renamed from: j, reason: collision with root package name */
    public com.bytedance.sdk.open.tiktok.base.a f1915j;

    /* renamed from: k, reason: collision with root package name */
    public String f1916k;

    /* renamed from: l, reason: collision with root package name */
    public String f1917l;

    /* renamed from: m, reason: collision with root package name */
    public String f1918m;

    /* renamed from: n, reason: collision with root package name */
    public String f1919n;

    /* renamed from: o, reason: collision with root package name */
    public String f1920o;

    /* renamed from: p, reason: collision with root package name */
    public HashMap f1921p;

    public b() {
    }

    @Override // M1.a
    public boolean a() {
        f fVar = this.f1913h;
        if (fVar != null) {
            return fVar.a();
        }
        Log.e("Aweme.OpenSDK.Share", "checkArgs fail ,mediaContent is null");
        return false;
    }

    @Override // M1.a
    public void b(Bundle bundle) {
        super.b(bundle);
        this.f1916k = bundle.getString("_aweme_open_sdk_params_caller_package");
        this.f1302d = bundle.getString("_aweme_open_sdk_params_caller_local_entry");
        this.f1918m = bundle.getString("_aweme_open_sdk_params_state");
        this.f1917l = bundle.getString("_aweme_open_sdk_params_client_key");
        this.f1910e = bundle.getInt("_aweme_open_sdk_params_target_landpage_scene", 0);
        this.f1911f = bundle.getStringArrayList("_aweme_open_sdk_params_hashtag_list");
        this.f1913h = f.a.a(bundle);
        this.f1914i = g.b(bundle);
        this.f1915j = com.bytedance.sdk.open.tiktok.base.a.c(bundle);
        if (bundle.getInt("_aweme_open_sdk_params_share_format") != 1) {
            this.f1912g = a.DEFAULT;
        } else {
            this.f1912g = a.GREEN_SCREEN;
        }
    }

    @Override // M1.a
    public int d() {
        return 3;
    }

    @Override // M1.a
    public void e(Bundle bundle) {
        int i5;
        super.e(bundle);
        bundle.putString("_aweme_open_sdk_params_caller_local_entry", this.f1302d);
        bundle.putString("_aweme_open_sdk_params_client_key", this.f1917l);
        bundle.putString("_aweme_open_sdk_params_caller_package", this.f1916k);
        bundle.putString("_aweme_open_sdk_params_state", this.f1918m);
        bundle.putAll(f.a.b(this.f1913h));
        bundle.putInt("_aweme_open_sdk_params_target_landpage_scene", this.f1910e);
        ArrayList arrayList = this.f1911f;
        if (arrayList != null && arrayList.size() > 0) {
            bundle.putString("_aweme_open_sdk_params_target_scene", (String) this.f1911f.get(0));
            bundle.putStringArrayList("_aweme_open_sdk_params_hashtag_list", this.f1911f);
        }
        g gVar = this.f1914i;
        if (gVar != null) {
            gVar.a(bundle);
        }
        com.bytedance.sdk.open.tiktok.base.a aVar = this.f1915j;
        if (aVar != null && aVar.a() == 10) {
            this.f1915j.b(bundle);
        }
        i5 = this.f1912g.f1909a;
        bundle.putInt("_aweme_open_sdk_params_share_format", i5);
    }

    public b(Bundle bundle) {
        b(bundle);
    }
}
