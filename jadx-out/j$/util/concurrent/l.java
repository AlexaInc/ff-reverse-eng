package j$.util.concurrent;

/* loaded from: /home/user/ff_apk/classes2.dex */
public class l implements java.util.Map.Entry {

    /* renamed from: a, reason: collision with root package name */
    public final int f25367a;

    /* renamed from: b, reason: collision with root package name */
    public final java.lang.Object f25368b;

    /* renamed from: c, reason: collision with root package name */
    public volatile java.lang.Object f25369c;

    /* renamed from: d, reason: collision with root package name */
    public volatile j$.util.concurrent.l f25370d;

    public l(int i9, java.lang.Object obj, java.lang.Object obj2) {
        this.f25367a = i9;
        this.f25368b = obj;
        this.f25369c = obj2;
    }

    public l(int i9, java.lang.Object obj, java.lang.Object obj2, j$.util.concurrent.l lVar) {
        this(i9, obj, obj2);
        this.f25370d = lVar;
    }

    @Override // java.util.Map.Entry
    public final java.lang.Object getKey() {
        return this.f25368b;
    }

    @Override // java.util.Map.Entry
    public final java.lang.Object getValue() {
        return this.f25369c;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f25368b.hashCode() ^ this.f25369c.hashCode();
    }

    public final java.lang.String toString() {
        return j$.com.android.tools.r8.a.X(this.f25368b, this.f25369c);
    }

    @Override // java.util.Map.Entry
    public final java.lang.Object setValue(java.lang.Object obj) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.Map.Entry
    public final boolean equals(java.lang.Object obj) {
        java.util.Map.Entry entry;
        java.lang.Object key;
        java.lang.Object value;
        if (!(obj instanceof java.util.Map.Entry) || (key = (entry = (java.util.Map.Entry) obj).getKey()) == null || (value = entry.getValue()) == null) {
            return false;
        }
        java.lang.Object obj2 = this.f25368b;
        if (key != obj2 && !key.equals(obj2)) {
            return false;
        }
        java.lang.Object obj3 = this.f25369c;
        return value == obj3 || value.equals(obj3);
    }

    public j$.util.concurrent.l a(int i9, java.lang.Object obj) {
        java.lang.Object obj2;
        j$.util.concurrent.l lVar = this;
        do {
            if (lVar.f25367a == i9 && ((obj2 = lVar.f25368b) == obj || (obj2 != null && obj.equals(obj2)))) {
                return lVar;
            }
            lVar = lVar.f25370d;
        } while (lVar != null);
        return null;
    }
}
