package com.garena.pay.android;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class F {
    /* JADX INFO: Access modifiers changed from: private */
    public static final com.android.billingclient.api.C1016p.c b(com.android.billingclient.api.C1016p.e eVar) {
        java.util.List a9 = eVar.e().a();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(a9, "getPricingPhaseList(...)");
        java.util.Iterator it = a9.iterator();
        if (!it.hasNext()) {
            throw new java.util.NoSuchElementException();
        }
        java.lang.Object next = it.next();
        if (it.hasNext()) {
            long d9 = ((com.android.billingclient.api.C1016p.c) next).d();
            do {
                java.lang.Object next2 = it.next();
                long d10 = ((com.android.billingclient.api.C1016p.c) next2).d();
                if (d9 > d10) {
                    next = next2;
                    d9 = d10;
                }
            } while (it.hasNext());
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(next, "minBy(...)");
        return (com.android.billingclient.api.C1016p.c) next;
    }
}
