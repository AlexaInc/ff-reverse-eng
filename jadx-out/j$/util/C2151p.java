package j$.util;

/* renamed from: j$.util.p, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class C2151p implements java.util.Map.Entry {

    /* renamed from: a, reason: collision with root package name */
    public final java.util.Map.Entry f25463a;

    public C2151p(java.util.Map.Entry entry) {
        this.f25463a = (java.util.Map.Entry) j$.util.Objects.requireNonNull(entry);
    }

    @Override // java.util.Map.Entry
    public final java.lang.Object getKey() {
        return this.f25463a.getKey();
    }

    @Override // java.util.Map.Entry
    public final java.lang.Object getValue() {
        return this.f25463a.getValue();
    }

    @Override // java.util.Map.Entry
    public final java.lang.Object setValue(java.lang.Object obj) {
        throw new java.lang.UnsupportedOperationException();
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f25463a.hashCode();
    }

    @Override // java.util.Map.Entry
    public final boolean equals(java.lang.Object obj) {
        boolean equals;
        boolean equals2;
        if (this != obj) {
            if (obj instanceof java.util.Map.Entry) {
                java.util.Map.Entry entry = (java.util.Map.Entry) obj;
                java.util.Map.Entry entry2 = this.f25463a;
                java.lang.Object key = entry2.getKey();
                java.lang.Object key2 = entry.getKey();
                if (key == null) {
                    equals = key2 == null;
                } else {
                    equals = key.equals(key2);
                }
                if (equals) {
                    java.lang.Object value = entry2.getValue();
                    java.lang.Object value2 = entry.getValue();
                    if (value == null) {
                        equals2 = value2 == null;
                    } else {
                        equals2 = value.equals(value2);
                    }
                    if (equals2) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final java.lang.String toString() {
        return this.f25463a.toString();
    }
}
