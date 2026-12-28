package C2;

import c1.g;
import c1.i;
import com.beetalk.sdk.helper.M;
import com.beetalk.sdk.networking.model.CommitResp;
import com.beetalk.sdk.networking.r;
import com.beetalk.sdk.networking.service.E;
import com.garena.pay.android.data.GGPayment;
import com.garena.pay.android.p;
import java.util.LinkedHashMap;
import k1.e;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f326a = new b();

    private b() {
    }

    public static final i b(final p pVar) {
        Intrinsics.checkNotNullParameter(pVar, "request");
        GGPayment c5 = pVar.c();
        i A5 = E.v(c5.f(), c5.p(), pVar.b().c()).A(new g() { // from class: C2.a
            @Override // c1.g
            public final Object a(i iVar) {
                e c6;
                c6 = b.c(p.this, iVar);
                return c6;
            }
        });
        Intrinsics.checkNotNullExpressionValue(A5, "onSuccess(...)");
        return A5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e c(p pVar, i iVar) {
        Intrinsics.checkNotNullParameter(pVar, "$request");
        b bVar = f326a;
        Intrinsics.c(iVar);
        return bVar.d(pVar, iVar);
    }

    private final e d(p pVar, i iVar) {
        if (iVar.z()) {
            e b5 = e.b(pVar, M.f(iVar.u()).d(), iVar.u().getMessage());
            Intrinsics.c(b5);
            return b5;
        }
        if (iVar.x()) {
            e a5 = e.a(pVar, "Cancelled");
            Intrinsics.c(a5);
            return a5;
        }
        Object v5 = iVar.v();
        Intrinsics.c(v5);
        CommitResp commitResp = (CommitResp) v5;
        String c5 = commitResp.c();
        if (c5 != null && c5.length() != 0) {
            e b6 = e.b(pVar, r.e(commitResp.c(), null, 2, null), commitResp.c());
            Intrinsics.checkNotNullExpressionValue(b6, "createErrorResult(...)");
            return b6;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("app_point_amount", String.valueOf(commitResp.j()));
        String k5 = commitResp.k();
        Intrinsics.checkNotNullExpressionValue(k5, "getCurrentCommitTxnId(...)");
        linkedHashMap.put("txn_id", k5);
        String m5 = commitResp.m();
        Intrinsics.checkNotNullExpressionValue(m5, "getItemName(...)");
        linkedHashMap.put("item_name", m5);
        linkedHashMap.put("rebate_card_id", String.valueOf(commitResp.o()));
        linkedHashMap.put("remaining_days", String.valueOf(commitResp.p()));
        linkedHashMap.put("quantity", "1");
        e d5 = e.d(pVar, linkedHashMap);
        Intrinsics.c(d5);
        return d5;
    }
}
