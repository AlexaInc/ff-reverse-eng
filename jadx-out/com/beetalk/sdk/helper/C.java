package com.beetalk.sdk.helper;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
final class C extends G7.n implements kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f13344b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ android.app.Activity f13345c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ androidx.activity.result.ActivityResultLauncher f13346d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ java.lang.String f13347e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C(int i9, android.app.Activity activity, androidx.activity.result.ActivityResultLauncher activityResultLauncher, java.lang.String str) {
        super(1);
        this.f13344b = i9;
        this.f13345c = activity;
        this.f13346d = activityResultLauncher;
        this.f13347e = str;
    }

    public final void a(boolean z9) {
        int i9;
        if (z9 && (i9 = this.f13344b) != 0) {
            android.app.Activity activity = this.f13345c;
            android.widget.Toast.makeText(activity, activity.getString(i9), 1).show();
        }
        this.f13346d.a(this.f13347e);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        a(((java.lang.Boolean) obj).booleanValue());
        return kotlin.Unit.f27331a;
    }
}
