package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class D extends LinkedHashMap {

    /* renamed from: b, reason: collision with root package name */
    private static final D f6427b;

    /* renamed from: a, reason: collision with root package name */
    private boolean f6428a;

    static {
        D d5 = new D();
        f6427b = d5;
        d5.q();
    }

    private D() {
        this.f6428a = true;
    }

    static int c(Map map) {
        int i5 = 0;
        for (Map.Entry entry : map.entrySet()) {
            i5 += d(entry.getValue()) ^ d(entry.getKey());
        }
        return i5;
    }

    private static int d(Object obj) {
        return obj instanceof byte[] ? AbstractC0491u.d((byte[]) obj) : obj.hashCode();
    }

    private static void f(Map map) {
        for (Object obj : map.keySet()) {
            AbstractC0491u.a(obj);
            AbstractC0491u.a(map.get(obj));
        }
    }

    public static D g() {
        return f6427b;
    }

    private void h() {
        if (!p()) {
            throw new UnsupportedOperationException();
        }
    }

    private static boolean j(Object obj, Object obj2) {
        return ((obj instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) obj, (byte[]) obj2) : obj.equals(obj2);
    }

    static boolean k(Map map, Map map2) {
        if (map == map2) {
            return true;
        }
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!map2.containsKey(entry.getKey()) || !j(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        h();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        return (obj instanceof Map) && k(this, (Map) obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return c(this);
    }

    public boolean p() {
        return this.f6428a;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        h();
        AbstractC0491u.a(obj);
        AbstractC0491u.a(obj2);
        return super.put(obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void putAll(Map map) {
        h();
        f(map);
        super.putAll(map);
    }

    public void q() {
        this.f6428a = false;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        h();
        return super.remove(obj);
    }

    public void s(D d5) {
        h();
        if (d5.isEmpty()) {
            return;
        }
        putAll(d5);
    }

    public D t() {
        return isEmpty() ? new D() : new D(this);
    }

    private D(Map map) {
        super(map);
        this.f6428a = true;
    }
}
