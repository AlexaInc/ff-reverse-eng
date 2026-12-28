package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public class AFa1nSDK extends java.util.HashMap<java.lang.Integer, java.lang.String> implements j$.util.Map {
    private static com.appsflyer.internal.AFa1nSDK getRevenue;
    private final java.lang.Object AFAdRevenueData = new java.lang.Object();

    private AFa1nSDK() {
    }

    public static synchronized com.appsflyer.internal.AFa1nSDK afErrorLog() {
        com.appsflyer.internal.AFa1nSDK aFa1nSDK;
        synchronized (com.appsflyer.internal.AFa1nSDK.class) {
            try {
                if (getRevenue == null) {
                    getRevenue = new com.appsflyer.internal.AFa1nSDK();
                }
                aFa1nSDK = getRevenue;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return aFa1nSDK;
    }

    @Override // java.util.HashMap, java.util.Map, j$.util.Map
    public /* synthetic */ java.lang.Object compute(java.lang.Object obj, java.util.function.BiFunction biFunction) {
        return j$.util.Map.CC.$default$compute(this, obj, biFunction);
    }

    @Override // java.util.HashMap, java.util.Map, j$.util.Map
    public /* synthetic */ java.lang.Object computeIfAbsent(java.lang.Object obj, java.util.function.Function function) {
        return j$.util.Map.CC.$default$computeIfAbsent(this, obj, function);
    }

    @Override // java.util.HashMap, java.util.Map, j$.util.Map
    public /* synthetic */ java.lang.Object computeIfPresent(java.lang.Object obj, java.util.function.BiFunction biFunction) {
        return j$.util.Map.CC.$default$computeIfPresent(this, obj, biFunction);
    }

    @Override // java.util.HashMap, java.util.Map, j$.util.Map
    public /* synthetic */ void forEach(java.util.function.BiConsumer biConsumer) {
        j$.util.Map.CC.$default$forEach(this, biConsumer);
    }

    @Override // java.util.HashMap, java.util.Map, j$.util.Map
    public /* synthetic */ java.lang.Object getOrDefault(java.lang.Object obj, java.lang.Object obj2) {
        return j$.util.Map.CC.$default$getOrDefault(this, obj, obj2);
    }

    @Override // java.util.HashMap, java.util.Map, j$.util.Map
    public /* synthetic */ java.lang.Object merge(java.lang.Object obj, java.lang.Object obj2, java.util.function.BiFunction biFunction) {
        return j$.util.Map.CC.$default$merge(this, obj, obj2, biFunction);
    }

    @Override // java.util.HashMap, java.util.Map, j$.util.Map
    public /* synthetic */ java.lang.Object putIfAbsent(java.lang.Object obj, java.lang.Object obj2) {
        return j$.util.Map.CC.$default$putIfAbsent(this, obj, obj2);
    }

    @Override // java.util.HashMap, java.util.Map, j$.util.Map
    public /* synthetic */ java.lang.Object replace(java.lang.Object obj, java.lang.Object obj2) {
        return j$.util.Map.CC.$default$replace(this, obj, obj2);
    }

    @Override // java.util.HashMap, java.util.Map, j$.util.Map
    public /* synthetic */ void replaceAll(java.util.function.BiFunction biFunction) {
        j$.util.Map.CC.$default$replaceAll(this, biFunction);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public java.lang.String put(java.lang.Integer num, java.lang.String str) {
        java.lang.String str2;
        synchronized (this.AFAdRevenueData) {
            str2 = (java.lang.String) super.put((com.appsflyer.internal.AFa1nSDK) num, (java.lang.Integer) str);
        }
        return str2;
    }

    @Override // java.util.HashMap, java.util.Map, j$.util.Map
    public boolean remove(java.lang.Object obj, java.lang.Object obj2) {
        boolean $default$remove;
        synchronized (this.AFAdRevenueData) {
            $default$remove = j$.util.Map.CC.$default$remove(this, obj, obj2);
        }
        return $default$remove;
    }

    @Override // java.util.HashMap, java.util.Map, j$.util.Map
    public /* synthetic */ boolean replace(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3) {
        return j$.util.Map.CC.$default$replace(this, obj, obj2, obj3);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public java.lang.String remove(java.lang.Object obj) {
        java.lang.String str;
        synchronized (this.AFAdRevenueData) {
            str = (java.lang.String) super.remove(obj);
        }
        return str;
    }
}
