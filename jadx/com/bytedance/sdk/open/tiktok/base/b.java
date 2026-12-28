package com.bytedance.sdk.open.tiktok.base;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class b implements c {

    /* renamed from: a, reason: collision with root package name */
    private Context f10936a;

    public b(Context context) {
        this.f10936a = context;
    }

    private boolean i() {
        return h(d(), b(), e());
    }

    private boolean j(String str, String str2, int i5) {
        return h(str, str2, i5);
    }

    @Override // com.bytedance.sdk.open.tiktok.base.c
    public boolean a() {
        return j(d(), b(), 3);
    }

    @Override // com.bytedance.sdk.open.tiktok.base.c
    public String b() {
        return "openauthorize.AwemeAuthorizedActivity";
    }

    @Override // com.bytedance.sdk.open.tiktok.base.c
    public boolean c() {
        return i() && Q1.d.c(this.f10936a, d(), g());
    }

    protected abstract int e();

    public int f(String str, String str2) {
        Bundle bundle;
        if (this.f10936a != null && !TextUtils.isEmpty(str)) {
            try {
                ActivityInfo activityInfo = this.f10936a.getPackageManager().getActivityInfo(new ComponentName(str, Q1.a.a(str, str2)), 128);
                if (activityInfo != null && (bundle = activityInfo.metaData) != null) {
                    return bundle.getInt("BD_PLATFORM_SDK_VERSION", -1);
                }
            } catch (PackageManager.NameNotFoundException e5) {
                e5.printStackTrace();
            }
        }
        return -1;
    }

    public abstract String g();

    public boolean h(String str, String str2, int i5) {
        if (this.f10936a != null && !TextUtils.isEmpty(str)) {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(str, Q1.a.a(str, str2)));
            ActivityInfo resolveActivityInfo = intent.resolveActivityInfo(this.f10936a.getPackageManager(), 65536);
            int f5 = f(str, str2);
            if (resolveActivityInfo != null && resolveActivityInfo.exported && f5 >= i5) {
                return true;
            }
        }
        return false;
    }
}
