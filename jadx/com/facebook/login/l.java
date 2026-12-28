package com.facebook.login;

import android.content.Context;
import android.os.Bundle;
import com.facebook.login.LoginClient;
import kotlin.jvm.internal.Intrinsics;
import n2.AbstractServiceConnectionC2211L;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class l extends AbstractServiceConnectionC2211L {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Context context, LoginClient.Request request) {
        super(context, 65536, 65537, 20121101, request.O(), request.z());
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
    }

    @Override // n2.AbstractServiceConnectionC2211L
    protected void d(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "data");
    }
}
