package com.garena.pay.android;

import com.android.billingclient.api.C0656p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* renamed from: com.garena.pay.android.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0799a {

    /* renamed from: a, reason: collision with root package name */
    private final String f11953a;

    /* renamed from: b, reason: collision with root package name */
    private final C0656p f11954b;

    /* renamed from: c, reason: collision with root package name */
    private final List f11955c;

    @Metadata
    /* renamed from: com.garena.pay.android.a$a, reason: collision with other inner class name */
    public static final class C0179a {

        /* renamed from: a, reason: collision with root package name */
        private final String f11956a;

        /* renamed from: b, reason: collision with root package name */
        private final String f11957b;

        /* renamed from: c, reason: collision with root package name */
        private final List f11958c;

        /* renamed from: d, reason: collision with root package name */
        private final C0656p.c f11959d;

        /* renamed from: e, reason: collision with root package name */
        private final String f11960e;

        /* renamed from: f, reason: collision with root package name */
        private final long f11961f;

        /* renamed from: g, reason: collision with root package name */
        private final String f11962g;

        /* renamed from: h, reason: collision with root package name */
        private final int f11963h;

        /* renamed from: i, reason: collision with root package name */
        private final String f11964i;

        /* renamed from: j, reason: collision with root package name */
        private final int f11965j;

        public C0179a(@NotNull C0656p.e eVar) {
            C0656p.c b5;
            Intrinsics.checkNotNullParameter(eVar, "subscriptionOfferDetails");
            this.f11956a = eVar.b();
            String d5 = eVar.d();
            Intrinsics.checkNotNullExpressionValue(d5, "getOfferToken(...)");
            this.f11957b = d5;
            List c5 = eVar.c();
            Intrinsics.checkNotNullExpressionValue(c5, "getOfferTags(...)");
            this.f11958c = c5;
            b5 = F.b(eVar);
            this.f11959d = b5;
            String c6 = b5.c();
            Intrinsics.checkNotNullExpressionValue(c6, "getFormattedPrice(...)");
            this.f11960e = c6;
            this.f11961f = b5.d();
            String e5 = b5.e();
            Intrinsics.checkNotNullExpressionValue(e5, "getPriceCurrencyCode(...)");
            this.f11962g = e5;
            this.f11963h = b5.a();
            String b6 = b5.b();
            Intrinsics.checkNotNullExpressionValue(b6, "getBillingPeriod(...)");
            this.f11964i = b6;
            this.f11965j = b5.f();
        }

        public final String a() {
            return this.f11962g;
        }

        public final String b() {
            return this.f11956a;
        }

        public final String c() {
            return this.f11960e;
        }

        public final long d() {
            return this.f11961f;
        }

        public final String e() {
            return this.f11957b;
        }
    }

    public C0799a(@NotNull String str, @NotNull List<C0656p.e> list, @NotNull C0656p c0656p) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(list, "subscriptionOfferDetailsList");
        Intrinsics.checkNotNullParameter(c0656p, "productDetails");
        this.f11953a = str;
        this.f11954b = c0656p;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            C0179a a5 = a((C0656p.e) it.next());
            if (a5 != null) {
                arrayList.add(a5);
            }
        }
        this.f11955c = arrayList;
    }

    private final C0179a a(C0656p.e eVar) {
        if (eVar.e().a().isEmpty()) {
            return null;
        }
        String d5 = eVar.d();
        Intrinsics.checkNotNullExpressionValue(d5, "getOfferToken(...)");
        if (d5.length() == 0) {
            return null;
        }
        return new C0179a(eVar);
    }

    public final List b() {
        return this.f11955c;
    }
}
