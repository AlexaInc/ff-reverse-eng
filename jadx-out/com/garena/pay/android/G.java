package com.garena.pay.android;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class G extends com.garena.pay.android.E {

    /* renamed from: g, reason: collision with root package name */
    private final java.util.List f15028g;

    /* renamed from: h, reason: collision with root package name */
    private final s7.InterfaceC3236i f15029h;

    @kotlin.Metadata
    static final class a extends G7.n implements kotlin.jvm.functions.Function0<com.garena.pay.android.C1159a.C0247a> {
        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final com.garena.pay.android.C1159a.C0247a invoke() {
            java.util.List g9 = com.garena.pay.android.G.this.g();
            java.util.ArrayList arrayList = new java.util.ArrayList();
            java.util.Iterator it = g9.iterator();
            while (it.hasNext()) {
                kotlin.collections.CollectionsKt.z(arrayList, ((com.garena.pay.android.C1159a) it.next()).b());
            }
            int size = arrayList.size();
            int i9 = 0;
            while (i9 < size) {
                java.lang.Object obj = arrayList.get(i9);
                i9++;
                com.garena.pay.android.C1159a.C0247a c0247a = (com.garena.pay.android.C1159a.C0247a) obj;
                if (c0247a.b() == null) {
                    return c0247a;
                }
            }
            throw new java.util.NoSuchElementException("Collection contains no element matching the predicate.");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(@org.jetbrains.annotations.NotNull com.android.billingclient.api.C1016p productDetails, @org.jetbrains.annotations.NotNull java.util.List<com.android.billingclient.api.C1016p.e> subscriptionDetails) {
        super(productDetails, null);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(productDetails, "productDetails");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(subscriptionDetails, "subscriptionDetails");
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        for (java.lang.Object obj : subscriptionDetails) {
            java.lang.String a9 = ((com.android.billingclient.api.C1016p.e) obj).a();
            java.lang.Object obj2 = linkedHashMap.get(a9);
            if (obj2 == null) {
                obj2 = new java.util.ArrayList();
                linkedHashMap.put(a9, obj2);
            }
            ((java.util.List) obj2).add(obj);
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.util.Map.Entry entry : linkedHashMap.entrySet()) {
            java.lang.Object key = entry.getKey();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
            com.garena.pay.android.C1159a c1159a = new com.garena.pay.android.C1159a((java.lang.String) key, (java.util.List) entry.getValue(), productDetails);
            c1159a = c1159a.b().isEmpty() ? null : c1159a;
            if (c1159a != null) {
                arrayList.add(c1159a);
            }
        }
        this.f15028g = arrayList;
        this.f15029h = s7.AbstractC3237j.a(new com.garena.pay.android.G.a());
    }

    public final java.util.List g() {
        return this.f15028g;
    }

    public final com.garena.pay.android.C1159a.C0247a h() {
        return (com.garena.pay.android.C1159a.C0247a) this.f15029h.getValue();
    }
}
