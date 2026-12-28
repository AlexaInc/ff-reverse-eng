package com.bytedance.sdk.open.tiktok.base;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class b implements com.bytedance.sdk.open.tiktok.base.c {

    /* renamed from: a, reason: collision with root package name */
    private android.content.Context f14019a;

    public b(android.content.Context context) {
        this.f14019a = context;
    }

    private boolean i() {
        return h(d(), b(), e());
    }

    private boolean j(java.lang.String str, java.lang.String str2, int i9) {
        return h(str, str2, i9);
    }

    @Override // com.bytedance.sdk.open.tiktok.base.c
    public boolean a() {
        return j(d(), b(), 3);
    }

    @Override // com.bytedance.sdk.open.tiktok.base.c
    public java.lang.String b() {
        return "openauthorize.AwemeAuthorizedActivity";
    }

    @Override // com.bytedance.sdk.open.tiktok.base.c
    public boolean c() {
        return i() && Q1.d.c(this.f14019a, d(), g());
    }

    protected abstract int e();

    public int f(java.lang.String str, java.lang.String str2) {
        android.os.Bundle bundle;
        if (this.f14019a != null && !android.text.TextUtils.isEmpty(str)) {
            try {
                android.content.pm.ActivityInfo activityInfo = this.f14019a.getPackageManager().getActivityInfo(new android.content.ComponentName(str, Q1.a.a(str, str2)), 128);
                if (activityInfo != null && (bundle = activityInfo.metaData) != null) {
                    return bundle.getInt("BD_PLATFORM_SDK_VERSION", -1);
                }
            } catch (android.content.pm.PackageManager.NameNotFoundException e9) {
                e9.printStackTrace();
            }
        }
        return -1;
    }

    public abstract java.lang.String g();

    public boolean h(java.lang.String str, java.lang.String str2, int i9) {
        if (this.f14019a != null && !android.text.TextUtils.isEmpty(str)) {
            android.content.Intent intent = new android.content.Intent();
            intent.setComponent(new android.content.ComponentName(str, Q1.a.a(str, str2)));
            android.content.pm.ActivityInfo resolveActivityInfo = intent.resolveActivityInfo(this.f14019a.getPackageManager(), 65536);
            int f9 = f(str, str2);
            if (resolveActivityInfo != null && resolveActivityInfo.exported && f9 >= i9) {
                return true;
            }
        }
        return false;
    }
}
