package com.beetalk.sdk.networking.interceptor;

import Z7.B;
import Z7.D;
import Z7.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class f implements w {

    /* renamed from: b, reason: collision with root package name */
    public static final a f10373b = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final String f10374a;

    @Metadata
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public f(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "userAgent");
        this.f10374a = str;
    }

    public D intercept(w.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "chain");
        B request = aVar.request();
        String d5 = request.d("User-Agent");
        if (d5 == null) {
            d5 = "";
        }
        return aVar.b(request.i().e("User-Agent", StringsKt.M0(d5 + " " + this.f10374a).toString()).b());
    }
}
