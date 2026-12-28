package com.google.android.gms.internal.play_billing;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class V1 extends LinkedHashMap {

    /* renamed from: b, reason: collision with root package name */
    private static final V1 f15425b;

    /* renamed from: a, reason: collision with root package name */
    private boolean f15426a;

    static {
        V1 v12 = new V1();
        f15425b = v12;
        v12.f15426a = false;
    }

    private V1() {
        this.f15426a = true;
    }

    public static V1 c() {
        return f15425b;
    }

    private static int j(Object obj) {
        if (!(obj instanceof byte[])) {
            if (obj instanceof H1) {
                throw new UnsupportedOperationException();
            }
            return obj.hashCode();
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = L1.f15241b;
        int length = bArr.length;
        int b5 = L1.b(length, bArr, 0, length);
        if (b5 == 0) {
            return 1;
        }
        return b5;
    }

    private final void k() {
        if (!this.f15426a) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        k();
        super.clear();
    }

    public final V1 d() {
        return isEmpty() ? new V1() : new V1(this);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (this == map) {
            return true;
        }
        if (size() != map.size()) {
            return false;
        }
        Iterator it = entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!map.containsKey(entry.getKey())) {
                return false;
            }
            Object value = entry.getValue();
            Object obj2 = map.get(entry.getKey());
            if (!(((value instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) value, (byte[]) obj2) : value.equals(obj2))) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        this.f15426a = false;
    }

    public final void g(V1 v12) {
        k();
        if (v12.isEmpty()) {
            return;
        }
        putAll(v12);
    }

    public final boolean h() {
        return this.f15426a;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        Iterator it = entrySet().iterator();
        int i5 = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            i5 += j(entry.getValue()) ^ j(entry.getKey());
        }
        return i5;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        k();
        byte[] bArr = L1.f15241b;
        obj.getClass();
        obj2.getClass();
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        k();
        for (Object obj : map.keySet()) {
            byte[] bArr = L1.f15241b;
            obj.getClass();
            map.get(obj).getClass();
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        k();
        return super.remove(obj);
    }

    private V1(Map map) {
        super(map);
        this.f15426a = true;
    }
}
