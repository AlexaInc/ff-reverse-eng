package com.beetalk.sdk.helper;

import android.app.Activity;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C extends G7.n implements Function1<Boolean, Unit> {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f10261b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ Activity f10262c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ ActivityResultLauncher f10263d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ String f10264e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C(int i5, Activity activity, ActivityResultLauncher activityResultLauncher, String str) {
        super(1);
        this.f10261b = i5;
        this.f10262c = activity;
        this.f10263d = activityResultLauncher;
        this.f10264e = str;
    }

    public final void a(boolean z5) {
        int i5;
        if (z5 && (i5 = this.f10261b) != 0) {
            Activity activity = this.f10262c;
            Toast.makeText(activity, activity.getString(i5), 1).show();
        }
        this.f10263d.a(this.f10264e);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a(((Boolean) obj).booleanValue());
        return Unit.a;
    }
}
