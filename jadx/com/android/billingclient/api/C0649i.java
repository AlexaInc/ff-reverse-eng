package com.android.billingclient.api;

import android.text.TextUtils;
import com.android.billingclient.api.C0656p;
import com.google.android.gms.internal.play_billing.AbstractC1230w;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.android.billingclient.api.i, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0649i {

    /* renamed from: a, reason: collision with root package name */
    private boolean f9662a;

    /* renamed from: b, reason: collision with root package name */
    private String f9663b;

    /* renamed from: c, reason: collision with root package name */
    private String f9664c;

    /* renamed from: d, reason: collision with root package name */
    private c f9665d;

    /* renamed from: e, reason: collision with root package name */
    private com.google.android.gms.internal.play_billing.J f9666e;

    /* renamed from: f, reason: collision with root package name */
    private ArrayList f9667f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f9668g;

    /* renamed from: com.android.billingclient.api.i$a */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private String f9669a;

        /* renamed from: b, reason: collision with root package name */
        private String f9670b;

        /* renamed from: c, reason: collision with root package name */
        private List f9671c;

        /* renamed from: d, reason: collision with root package name */
        private ArrayList f9672d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f9673e;

        /* renamed from: f, reason: collision with root package name */
        private c.a f9674f;

        /* synthetic */ a(i0 i0Var) {
            c.a a5 = c.a();
            c.a.b(a5);
            this.f9674f = a5;
        }

        public C0649i a() {
            ArrayList arrayList = this.f9672d;
            boolean z5 = (arrayList == null || arrayList.isEmpty()) ? false : true;
            List list = this.f9671c;
            boolean z6 = (list == null || list.isEmpty()) ? false : true;
            if (!z5 && !z6) {
                throw new IllegalArgumentException("Details of the products must be provided.");
            }
            if (z5 && z6) {
                throw new IllegalArgumentException("Set SkuDetails or ProductDetailsParams, not both.");
            }
            i0 i0Var = null;
            if (!z5) {
                List list2 = this.f9671c;
                if (list2 != null) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (((b) it.next()) == null) {
                            throw new IllegalArgumentException("ProductDetailsParams cannot be null.");
                        }
                    }
                }
            } else {
                if (this.f9672d.contains(null)) {
                    throw new IllegalArgumentException("SKU cannot be null.");
                }
                if (this.f9672d.size() > 1) {
                    android.support.v4.media.session.b.a(this.f9672d.get(0));
                    throw null;
                }
            }
            C0649i c0649i = new C0649i(i0Var);
            if (z5) {
                android.support.v4.media.session.b.a(this.f9672d.get(0));
                throw null;
            }
            c0649i.f9662a = z6 && !((b) this.f9671c.get(0)).b().i().isEmpty();
            c0649i.f9663b = this.f9669a;
            c0649i.f9664c = this.f9670b;
            c0649i.f9665d = this.f9674f.a();
            ArrayList arrayList2 = this.f9672d;
            c0649i.f9667f = arrayList2 != null ? new ArrayList(arrayList2) : new ArrayList();
            c0649i.f9668g = this.f9673e;
            List list3 = this.f9671c;
            c0649i.f9666e = list3 != null ? com.google.android.gms.internal.play_billing.J.k(list3) : com.google.android.gms.internal.play_billing.J.l();
            return c0649i;
        }

        public a b(boolean z5) {
            this.f9673e = z5;
            return this;
        }

        public a c(String str) {
            this.f9669a = str;
            return this;
        }

        public a d(String str) {
            this.f9670b = str;
            return this;
        }

        public a e(List list) {
            this.f9671c = new ArrayList(list);
            return this;
        }
    }

    /* renamed from: com.android.billingclient.api.i$b */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final C0656p f9675a;

        /* renamed from: b, reason: collision with root package name */
        private final String f9676b;

        /* renamed from: com.android.billingclient.api.i$b$a */
        public static class a {

            /* renamed from: a, reason: collision with root package name */
            private C0656p f9677a;

            /* renamed from: b, reason: collision with root package name */
            private String f9678b;

            /* synthetic */ a(i0 i0Var) {
            }

            public b a() {
                AbstractC1230w.c(this.f9677a, "ProductDetails is required for constructing ProductDetailsParams.");
                return new b(this, null);
            }

            public a b(String str) {
                if (TextUtils.isEmpty(str)) {
                    throw new IllegalArgumentException("offerToken can not be empty");
                }
                this.f9678b = str;
                return this;
            }

            public a c(C0656p c0656p) {
                this.f9677a = c0656p;
                if (c0656p.c() != null) {
                    c0656p.c().getClass();
                    C0656p.b c5 = c0656p.c();
                    if (c5.b() != null) {
                        this.f9678b = c5.b();
                    }
                }
                return this;
            }
        }

        /* synthetic */ b(a aVar, i0 i0Var) {
            this.f9675a = aVar.f9677a;
            this.f9676b = aVar.f9678b;
        }

        public static a a() {
            return new a(null);
        }

        public final C0656p b() {
            return this.f9675a;
        }

        public final String c() {
            return this.f9676b;
        }
    }

    /* renamed from: com.android.billingclient.api.i$c */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        private String f9679a;

        /* renamed from: b, reason: collision with root package name */
        private String f9680b;

        /* renamed from: c, reason: collision with root package name */
        private int f9681c = 0;

        /* renamed from: com.android.billingclient.api.i$c$a */
        public static class a {

            /* renamed from: a, reason: collision with root package name */
            private String f9682a;

            /* renamed from: b, reason: collision with root package name */
            private String f9683b;

            /* renamed from: c, reason: collision with root package name */
            private boolean f9684c;

            /* renamed from: d, reason: collision with root package name */
            private int f9685d = 0;

            /* synthetic */ a(i0 i0Var) {
            }

            static /* synthetic */ a b(a aVar) {
                aVar.f9684c = true;
                return aVar;
            }

            public c a() {
                boolean z5 = true;
                i0 i0Var = null;
                if (TextUtils.isEmpty(this.f9682a) && TextUtils.isEmpty(null)) {
                    z5 = false;
                }
                boolean isEmpty = TextUtils.isEmpty(this.f9683b);
                if (z5 && !isEmpty) {
                    throw new IllegalArgumentException("Please provide Old SKU purchase information(token/id) or original external transaction id, not both.");
                }
                if (!this.f9684c && !z5 && isEmpty) {
                    throw new IllegalArgumentException("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                }
                c cVar = new c(i0Var);
                cVar.f9679a = this.f9682a;
                cVar.f9681c = this.f9685d;
                cVar.f9680b = this.f9683b;
                return cVar;
            }
        }

        /* synthetic */ c(i0 i0Var) {
        }

        public static a a() {
            return new a(null);
        }

        final int b() {
            return this.f9681c;
        }

        final String c() {
            return this.f9679a;
        }

        final String d() {
            return this.f9680b;
        }
    }

    /* synthetic */ C0649i(i0 i0Var) {
    }

    public static a a() {
        return new a(null);
    }

    public int b() {
        return 0;
    }

    public final int c() {
        return this.f9665d.b();
    }

    public long d() {
        return 0L;
    }

    final C0650j e() {
        C0656p.b bVar;
        if (this.f9666e.isEmpty()) {
            return m0.f9710i;
        }
        b bVar2 = (b) this.f9666e.get(0);
        for (int i5 = 1; i5 < this.f9666e.size(); i5++) {
            b bVar3 = (b) this.f9666e.get(i5);
            if (!bVar3.b().f().equals(bVar2.b().f()) && !bVar3.b().f().equals("play_pass_subs")) {
                return m0.a(5, "All products should have same ProductType.");
            }
        }
        String i6 = bVar2.b().i();
        HashMap hashMap = new HashMap();
        HashSet hashSet = new HashSet();
        com.google.android.gms.internal.play_billing.J j5 = this.f9666e;
        int size = j5.size();
        for (int i7 = 0; i7 < size; i7++) {
            b bVar4 = (b) j5.get(i7);
            if (bVar4.b().g() != null && bVar4.c() == null) {
                return m0.a(5, String.format("offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: %s", bVar4.b().e()));
            }
            if (hashMap.containsKey(bVar4.b().e())) {
                return m0.a(5, String.format("ProductId can not be duplicated. Invalid product id: %s.", bVar4.b().e()));
            }
            hashMap.put(bVar4.b().e(), bVar4);
            if (!bVar2.b().f().equals("play_pass_subs") && !bVar4.b().f().equals("play_pass_subs") && !i6.equals(bVar4.b().i())) {
                return m0.a(5, "All products must have the same package name.");
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (hashMap.containsKey(str)) {
                return m0.a(5, String.format("OldProductId must not be one of the products to be purchased. Invalid old product id: %s.", str));
            }
        }
        List d5 = bVar2.b().d();
        String c5 = bVar2.c();
        if (c5 != null && d5 != null) {
            Iterator it2 = d5.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    bVar = null;
                    break;
                }
                bVar = (C0656p.b) it2.next();
                if (c5.equals(bVar.b())) {
                    break;
                }
            }
            if (bVar != null && bVar.e() != null) {
                return m0.a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
            }
        }
        return m0.f9710i;
    }

    public final String f() {
        return this.f9663b;
    }

    public final String g() {
        return this.f9664c;
    }

    public String h() {
        return null;
    }

    public final String i() {
        return this.f9665d.c();
    }

    public final String j() {
        return this.f9665d.d();
    }

    public final ArrayList k() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f9667f);
        return arrayList;
    }

    public final List l() {
        return this.f9666e;
    }

    public final boolean t() {
        return this.f9668g;
    }

    final boolean u() {
        if (this.f9663b != null || this.f9664c != null || this.f9665d.d() != null || this.f9665d.b() != 0 || this.f9662a || this.f9668g) {
            return true;
        }
        com.google.android.gms.internal.play_billing.J j5 = this.f9666e;
        if (j5 != null) {
            int size = j5.size();
            for (int i5 = 0; i5 < size; i5++) {
            }
        }
        return false;
    }
}
