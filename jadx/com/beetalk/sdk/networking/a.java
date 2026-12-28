package com.beetalk.sdk.networking;

import android.app.Application;
import android.content.Context;
import co.datadome.sdk.DataDomeInterceptor;
import co.datadome.sdk.DataDomeSDK;
import co.datadome.sdk.DataDomeSDKListener;
import com.beetalk.sdk.A0;
import com.beetalk.sdk.X;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final DataDomeSDK.Builder f10346a;

    public a() {
        this(false, null, null, 7, null);
    }

    public final DataDomeInterceptor a() {
        Context M5 = X.M();
        Intrinsics.d(M5, "null cannot be cast to non-null type android.app.Application");
        return new DataDomeInterceptor((Application) M5, this.f10346a);
    }

    public a(boolean z5, DataDomeSDKListener dataDomeSDKListener, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "cookie");
        Context M5 = X.M();
        Intrinsics.d(M5, "null cannot be cast to non-null type android.app.Application");
        DataDomeSDK.Builder backBehaviour = DataDomeSDK.with((Application) M5, A0.q(), "4.0.44").listener(dataDomeSDKListener).bypassAcceptHeader(Boolean.valueOf(z5)).activateDatadomeLogger(Boolean.valueOf(A0.p())).backBehaviour(DataDomeSDK.BackBehaviour.GO_BACK);
        if (str.length() > 0) {
            backBehaviour.setCookie(str);
        }
        Intrinsics.checkNotNullExpressionValue(backBehaviour, "apply(...)");
        this.f10346a = backBehaviour;
    }

    public /* synthetic */ a(boolean z5, DataDomeSDKListener dataDomeSDKListener, String str, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? false : z5, (i5 & 2) != 0 ? null : dataDomeSDKListener, (i5 & 4) != 0 ? "" : str);
    }
}
