package com.beetalk.sdk.helper;

import android.app.Activity;
import android.widget.Toast;
import androidx.core.app.AbstractC0471b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class B extends G7.n implements Function1<Boolean, Unit> {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f10257b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ Activity f10258c;

    /* renamed from: d, reason: collision with root package name */
    final /* synthetic */ String f10259d;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ int f10260e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    B(int i5, Activity activity, String str, int i6) {
        super(1);
        this.f10257b = i5;
        this.f10258c = activity;
        this.f10259d = str;
        this.f10260e = i6;
    }

    public final void a(boolean z5) {
        int i5;
        if (z5 && (i5 = this.f10257b) != 0) {
            Activity activity = this.f10258c;
            Toast.makeText(activity, activity.getString(i5), 1).show();
        }
        AbstractC0471b.v(this.f10258c, new String[]{this.f10259d}, this.f10260e);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a(((Boolean) obj).booleanValue());
        return Unit.a;
    }
}
