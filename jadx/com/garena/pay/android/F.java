package com.garena.pay.android;

import com.android.billingclient.api.C0656p;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class F {
    /* JADX INFO: Access modifiers changed from: private */
    public static final C0656p.c b(C0656p.e eVar) {
        List a5 = eVar.e().a();
        Intrinsics.checkNotNullExpressionValue(a5, "getPricingPhaseList(...)");
        Iterator it = a5.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long d5 = ((C0656p.c) next).d();
            do {
                Object next2 = it.next();
                long d6 = ((C0656p.c) next2).d();
                if (d5 > d6) {
                    next = next2;
                    d5 = d6;
                }
            } while (it.hasNext());
        }
        Intrinsics.checkNotNullExpressionValue(next, "minBy(...)");
        return (C0656p.c) next;
    }
}
