package com.beetalk.sdk.networking.interceptor;

import Z7.D;
import Z7.w;
import co.datadome.sdk.o;
import com.beetalk.sdk.cache.i;
import com.beetalk.sdk.helper.C0713k;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class d implements w {
    private final void a(D d5, int i5) {
        String d6;
        List l5 = d5.l(o.HTTP_HEADER_SET_COOKIE);
        if (l5.isEmpty()) {
            return;
        }
        String V5 = CollectionsKt.V(l5, ";", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        if (V5.length() > 0) {
            i iVar = new i();
            if (i5 != 4 || (d6 = iVar.d()) == null || d6.length() == 0) {
                return;
            }
            iVar.i(V5);
        }
    }

    public D intercept(w.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "chain");
        D b5 = aVar.b(aVar.request());
        try {
            a(b5, new JSONObject(com.beetalk.sdk.networking.o.b(b5)).optInt("platform", 0));
            return b5;
        } catch (Exception e5) {
            C0713k.b(e5);
            return b5;
        }
    }
}
