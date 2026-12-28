package com.beetalk.sdk.networking.interceptor;

import Z7.B;
import Z7.D;
import Z7.w;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c implements w {

    /* renamed from: a, reason: collision with root package name */
    private final b f10372a;

    public c(@NotNull b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "finder");
        this.f10372a = bVar;
    }

    public D intercept(w.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "chain");
        B request = aVar.request();
        try {
            return aVar.b(request);
        } catch (Exception e5) {
            if (!(e5 instanceof SocketTimeoutException ? true : e5 instanceof UnknownHostException)) {
                throw e5;
            }
            String a5 = this.f10372a.a(request.k().i());
            if (a5 != null) {
                return aVar.b(request.i().k(request.k().k().g(a5).c()).b());
            }
            throw e5;
        }
    }
}
