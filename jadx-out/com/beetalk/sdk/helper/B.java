package com.beetalk.sdk.helper;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
final class B extends G7.n implements kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f13340b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ android.app.Activity f13341c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ java.lang.String f13342d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ int f13343e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    B(int i9, android.app.Activity activity, java.lang.String str, int i10) {
        super(1);
        this.f13340b = i9;
        this.f13341c = activity;
        this.f13342d = str;
        this.f13343e = i10;
    }

    public final void a(boolean z9) {
        int i9;
        if (z9 && (i9 = this.f13340b) != 0) {
            android.app.Activity activity = this.f13341c;
            android.widget.Toast.makeText(activity, activity.getString(i9), 1).show();
        }
        androidx.core.app.AbstractC0809b.v(this.f13341c, new java.lang.String[]{this.f13342d}, this.f13343e);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        a(((java.lang.Boolean) obj).booleanValue());
        return kotlin.Unit.f27331a;
    }
}
