package com.beetalk.sdk.plugin;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.beetalk.sdk.C0755s;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.C0713k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class GGPluginActivity extends Activity {

    /* renamed from: a, reason: collision with root package name */
    private String f10460a;

    /* renamed from: b, reason: collision with root package name */
    private com.beetalk.sdk.plugin.a f10461b;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.k().p(GGPluginActivity.this.f10461b, GGPluginActivity.this);
        }
    }

    public static void b(Activity activity, String str, int i5) {
        Intent intent = new Intent();
        intent.setClass(activity, GGPluginActivity.class);
        intent.putExtra("plugin_id", str);
        activity.startActivityForResult(intent, i5);
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i5, int i6, Intent intent) {
        if (!TextUtils.isEmpty(this.f10460a) && this.f10460a.startsWith("facebook")) {
            try {
                if (((com.beetalk.sdk.plugin.impl.fb.a) this.f10461b).l(i5, i6, intent, this)) {
                    return;
                }
            } catch (Exception e5) {
                C0713k.b(e5);
            }
        }
        if (this.f10461b.e() != null && i5 == this.f10461b.e().intValue() && this.f10461b.f(this, i6, intent)) {
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (C0755s.w() == null) {
            X.U(this);
        }
        this.f10460a = getIntent().getStringExtra("plugin_id");
        this.f10461b = c.k().l(this.f10460a);
        if (bundle == null) {
            new Handler(Looper.getMainLooper()).postDelayed(new a(), 140L);
        }
    }
}
