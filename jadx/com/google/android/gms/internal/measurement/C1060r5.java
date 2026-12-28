package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: com.google.android.gms.internal.measurement.r5, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1060r5 extends LinkedHashMap {

    /* renamed from: b, reason: collision with root package name */
    private static final C1060r5 f14872b;

    /* renamed from: a, reason: collision with root package name */
    private boolean f14873a;

    static {
        C1060r5 c1060r5 = new C1060r5();
        f14872b = c1060r5;
        c1060r5.f14873a = false;
    }

    private C1060r5() {
        this.f14873a = true;
    }

    public static C1060r5 c() {
        return f14872b;
    }

    private static int j(Object obj) {
        if (!(obj instanceof byte[])) {
            if (obj instanceof InterfaceC0920b5) {
                throw new UnsupportedOperationException();
            }
            return obj.hashCode();
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = AbstractC0965g5.f14634b;
        int length = bArr.length;
        int b5 = AbstractC0965g5.b(length, bArr, 0, length);
        if (b5 == 0) {
            return 1;
        }
        return b5;
    }

    private final void k() {
        if (!this.f14873a) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        k();
        super.clear();
    }

    public final C1060r5 d() {
        return isEmpty() ? new C1060r5() : new C1060r5(this);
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
        this.f14873a = false;
    }

    public final void g(C1060r5 c1060r5) {
        k();
        if (c1060r5.isEmpty()) {
            return;
        }
        putAll(c1060r5);
    }

    public final boolean h() {
        return this.f14873a;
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
        byte[] bArr = AbstractC0965g5.f14634b;
        obj.getClass();
        obj2.getClass();
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        k();
        for (Object obj : map.keySet()) {
            byte[] bArr = AbstractC0965g5.f14634b;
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

    private C1060r5(Map map) {
        super(map);
        this.f14873a = true;
    }
}
