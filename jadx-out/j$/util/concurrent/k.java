package j$.util.concurrent;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class k implements java.util.Map.Entry {

    /* renamed from: a, reason: collision with root package name */
    public final java.lang.Object f25364a;

    /* renamed from: b, reason: collision with root package name */
    public java.lang.Object f25365b;

    /* renamed from: c, reason: collision with root package name */
    public final j$.util.concurrent.ConcurrentHashMap f25366c;

    public k(java.lang.Object obj, java.lang.Object obj2, j$.util.concurrent.ConcurrentHashMap concurrentHashMap) {
        this.f25364a = obj;
        this.f25365b = obj2;
        this.f25366c = concurrentHashMap;
    }

    @Override // java.util.Map.Entry
    public final java.lang.Object getKey() {
        return this.f25364a;
    }

    @Override // java.util.Map.Entry
    public final java.lang.Object getValue() {
        return this.f25365b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f25364a.hashCode() ^ this.f25365b.hashCode();
    }

    public final java.lang.String toString() {
        return j$.com.android.tools.r8.a.X(this.f25364a, this.f25365b);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(java.lang.Object obj) {
        java.util.Map.Entry entry;
        java.lang.Object key;
        java.lang.Object value;
        if (!(obj instanceof java.util.Map.Entry) || (key = (entry = (java.util.Map.Entry) obj).getKey()) == null || (value = entry.getValue()) == null) {
            return false;
        }
        java.lang.Object obj2 = this.f25364a;
        if (key != obj2 && !key.equals(obj2)) {
            return false;
        }
        java.lang.Object obj3 = this.f25365b;
        return value == obj3 || value.equals(obj3);
    }

    @Override // java.util.Map.Entry
    public final java.lang.Object setValue(java.lang.Object obj) {
        obj.getClass();
        java.lang.Object obj2 = this.f25365b;
        this.f25365b = obj;
        this.f25366c.put(this.f25364a, obj);
        return obj2;
    }
}
