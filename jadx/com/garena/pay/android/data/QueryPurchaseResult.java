package com.garena.pay.android.data;

import androidx.annotation.NonNull;
import com.android.billingclient.api.Purchase;
import com.beetalk.sdk.C0755s;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.F;
import j$.util.DesugarCollections;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class QueryPurchaseResult {
    public static final int ACCOUNT_ID_STATE_DEFAULT = 5;
    public static final int ACCOUNT_ID_STATE_EMPTY = 3;
    public static final int ACCOUNT_ID_STATE_MATCHED = 0;
    public static final int ACCOUNT_ID_STATE_MD5_FAILED = 2;
    public static final int ACCOUNT_ID_STATE_NOT_MATCH = 4;
    public static final int ACCOUNT_ID_STATE_NO_LOGIN = 1;

    @NonNull
    public final List<Order> orders;

    @Target({ElementType.METHOD, ElementType.TYPE, ElementType.LOCAL_VARIABLE, ElementType.PARAMETER, ElementType.FIELD})
    @Retention(RetentionPolicy.SOURCE)
    public @interface AccountIdentifierState {
    }

    public static class Order {
        public final String accountID;
        public final int accountIDState;
        public final boolean autoRenewing;
        public final String id;
        public final boolean isAcknowledged;

        @NonNull
        public final List<String> productIds;
        public final int purchaseState;
        public final long purchaseTime;
        public final String purchaseToken;
        public final int quantity;
        public final Integer roleId;
        public final Integer serverId;
        public final String signature;

        /* JADX WARN: Removed duplicated region for block: B:13:0x004f  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public Order(com.android.billingclient.api.Purchase r9, java.lang.String r10) {
            /*
                r8 = this;
                r8.<init>()
                java.lang.String r0 = r9.b()
                r8.id = r0
                java.util.List r0 = r9.d()
                r8.productIds = r0
                com.android.billingclient.api.a r0 = r9.a()
                r1 = 0
                if (r0 == 0) goto L7d
                java.lang.String r2 = r0.b()
                boolean r3 = android.text.TextUtils.isEmpty(r2)
                r4 = 1
                r5 = 0
                r6 = 2
                if (r3 != 0) goto L4b
                java.lang.String r3 = "#"
                java.lang.String[] r2 = r2.split(r3, r6)
                int r3 = r2.length
                if (r3 != r6) goto L4b
                r3 = r2[r5]     // Catch: java.lang.NumberFormatException -> L41
                int r3 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.NumberFormatException -> L41
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.NumberFormatException -> L41
                r2 = r2[r4]     // Catch: java.lang.NumberFormatException -> L42
                int r2 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.NumberFormatException -> L42
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.NumberFormatException -> L42
                goto L4d
            L41:
                r3 = r1
            L42:
                java.lang.String r2 = "Parse pofile ID failed"
                java.lang.Object[] r7 = new java.lang.Object[r5]
                com.beetalk.sdk.helper.C0713k.c(r2, r7)
                r2 = r1
                goto L4d
            L4b:
                r2 = r1
                r3 = r2
            L4d:
                if (r10 != 0) goto L53
                r10 = r1
                r1 = r3
                r4 = 2
                goto L80
            L53:
                java.lang.String r6 = ""
                boolean r6 = r6.equals(r10)
                if (r6 == 0) goto L5e
            L5b:
                r10 = r1
            L5c:
                r1 = r3
                goto L80
            L5e:
                java.lang.String r4 = r0.a()
                boolean r4 = android.text.TextUtils.isEmpty(r4)
                if (r4 == 0) goto L6a
                r4 = 3
                goto L5b
            L6a:
                java.lang.String r1 = r0.a()
                boolean r1 = android.text.TextUtils.equals(r10, r1)
                if (r1 == 0) goto L77
                r1 = r3
                r4 = 0
                goto L80
            L77:
                java.lang.String r10 = r0.a()
                r4 = 4
                goto L5c
            L7d:
                r4 = 5
                r10 = r1
                r2 = r10
            L80:
                boolean r0 = r9.k()
                r8.isAcknowledged = r0
                boolean r0 = r9.l()
                r8.autoRenewing = r0
                java.lang.String r0 = r9.g()
                r8.purchaseToken = r0
                java.lang.String r0 = r9.i()
                r8.signature = r0
                r8.serverId = r1
                r8.roleId = r2
                int r0 = r9.h()
                r8.quantity = r0
                int r0 = r9.e()
                r8.purchaseState = r0
                long r0 = r9.f()
                r8.purchaseTime = r0
                r8.accountIDState = r4
                r8.accountID = r10
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.garena.pay.android.data.QueryPurchaseResult.Order.<init>(com.android.billingclient.api.Purchase, java.lang.String):void");
        }
    }

    public QueryPurchaseResult() {
        this.orders = Collections.EMPTY_LIST;
    }

    private String a() {
        C0755s w5 = C0755s.w();
        if (w5 == null) {
            return "";
        }
        return F.f(w5.C() + X.M().getPackageName());
    }

    public QueryPurchaseResult(Set<Purchase> set) {
        set = set == null ? Collections.EMPTY_SET : set;
        ArrayList arrayList = new ArrayList(set.size());
        String a5 = a();
        Iterator<Purchase> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(new Order(it.next(), a5));
        }
        this.orders = DesugarCollections.unmodifiableList(arrayList);
    }
}
