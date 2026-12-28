package com.beetalk.sdk.plugin;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AbstractActivityC0442c;
import com.beetalk.sdk.C0755s;
import com.beetalk.sdk.X;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class GGPluginActivityCompat extends AbstractActivityC0442c {

    /* renamed from: g1, reason: collision with root package name */
    private String f10463g1;

    /* renamed from: h1, reason: collision with root package name */
    private com.beetalk.sdk.plugin.a f10464h1;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.k().p(GGPluginActivityCompat.this.f10464h1, GGPluginActivityCompat.this);
        }
    }

    public static void A0(Activity activity, String str, int i5) {
        Intent intent = new Intent();
        intent.setClass(activity, GGPluginActivityCompat.class);
        intent.putExtra("plugin_id", str);
        activity.startActivityForResult(intent, i5);
    }

    @Override // androidx.fragment.app.AbstractActivityC0504h, g.AbstractActivityC1498j, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (C0755s.w() == null) {
            X.U(this);
        }
        this.f10463g1 = getIntent().getStringExtra("plugin_id");
        com.beetalk.sdk.plugin.a l5 = c.k().l(this.f10463g1);
        this.f10464h1 = l5;
        l5.j(this);
        if (bundle == null) {
            new Handler(Looper.getMainLooper()).postDelayed(new a(), 140L);
        }
    }
}
