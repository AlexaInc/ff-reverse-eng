package com.garena.pay.android;

import com.android.billingclient.api.C0656p;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class D extends E {

    /* renamed from: g, reason: collision with root package name */
    private final long f11936g;

    /* renamed from: h, reason: collision with root package name */
    private final String f11937h;

    /* renamed from: i, reason: collision with root package name */
    private final String f11938i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D(@NotNull C0656p c0656p, @NotNull C0656p.b bVar) {
        super(c0656p, null);
        Intrinsics.checkNotNullParameter(c0656p, "productDetails");
        Intrinsics.checkNotNullParameter(bVar, "oneTimePurchaseOfferDetails");
        this.f11936g = bVar.c();
        String a5 = bVar.a();
        Intrinsics.checkNotNullExpressionValue(a5, "getFormattedPrice(...)");
        this.f11937h = a5;
        String d5 = bVar.d();
        Intrinsics.checkNotNullExpressionValue(d5, "getPriceCurrencyCode(...)");
        this.f11938i = d5;
    }

    public final String g() {
        return this.f11938i;
    }

    public final String h() {
        return this.f11937h;
    }

    public final long i() {
        return this.f11936g;
    }
}
