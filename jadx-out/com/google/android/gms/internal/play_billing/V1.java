package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class V1 extends java.util.LinkedHashMap {

    /* renamed from: b, reason: collision with root package name */
    private static final com.google.android.gms.internal.play_billing.V1 f18508b;

    /* renamed from: a, reason: collision with root package name */
    private boolean f18509a;

    static {
        com.google.android.gms.internal.play_billing.V1 v12 = new com.google.android.gms.internal.play_billing.V1();
        f18508b = v12;
        v12.f18509a = false;
    }

    private V1() {
        this.f18509a = true;
    }

    public static com.google.android.gms.internal.play_billing.V1 c() {
        return f18508b;
    }

    private static int j(java.lang.Object obj) {
        if (!(obj instanceof byte[])) {
            if (obj instanceof com.google.android.gms.internal.play_billing.H1) {
                throw new java.lang.UnsupportedOperationException();
            }
            return obj.hashCode();
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = com.google.android.gms.internal.play_billing.L1.f18324b;
        int length = bArr.length;
        int b9 = com.google.android.gms.internal.play_billing.L1.b(length, bArr, 0, length);
        if (b9 == 0) {
            return 1;
        }
        return b9;
    }

    private final void k() {
        if (!this.f18509a) {
            throw new java.lang.UnsupportedOperationException();
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        k();
        super.clear();
    }

    public final com.google.android.gms.internal.play_billing.V1 d() {
        return isEmpty() ? new com.google.android.gms.internal.play_billing.V1() : new com.google.android.gms.internal.play_billing.V1(this);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final java.util.Set entrySet() {
        return isEmpty() ? java.util.Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(java.lang.Object obj) {
        if (!(obj instanceof java.util.Map)) {
            return false;
        }
        java.util.Map map = (java.util.Map) obj;
        if (this == map) {
            return true;
        }
        if (size() != map.size()) {
            return false;
        }
        java.util.Iterator it = entrySet().iterator();
        while (it.hasNext()) {
            java.util.Map.Entry entry = (java.util.Map.Entry) it.next();
            if (!map.containsKey(entry.getKey())) {
                return false;
            }
            java.lang.Object value = entry.getValue();
            java.lang.Object obj2 = map.get(entry.getKey());
            if (!(((value instanceof byte[]) && (obj2 instanceof byte[])) ? java.util.Arrays.equals((byte[]) value, (byte[]) obj2) : value.equals(obj2))) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        this.f18509a = false;
    }

    public final void g(com.google.android.gms.internal.play_billing.V1 v12) {
        k();
        if (v12.isEmpty()) {
            return;
        }
        putAll(v12);
    }

    public final boolean h() {
        return this.f18509a;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        java.util.Iterator it = entrySet().iterator();
        int i9 = 0;
        while (it.hasNext()) {
            java.util.Map.Entry entry = (java.util.Map.Entry) it.next();
            i9 += j(entry.getValue()) ^ j(entry.getKey());
        }
        return i9;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final java.lang.Object put(java.lang.Object obj, java.lang.Object obj2) {
        k();
        byte[] bArr = com.google.android.gms.internal.play_billing.L1.f18324b;
        obj.getClass();
        obj2.getClass();
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(java.util.Map map) {
        k();
        for (java.lang.Object obj : map.keySet()) {
            byte[] bArr = com.google.android.gms.internal.play_billing.L1.f18324b;
            obj.getClass();
            map.get(obj).getClass();
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final java.lang.Object remove(java.lang.Object obj) {
        k();
        return super.remove(obj);
    }

    private V1(java.util.Map map) {
        super(map);
        this.f18509a = true;
    }
}
