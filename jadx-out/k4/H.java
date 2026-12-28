package k4;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class H implements java.util.Map.Entry {
    H() {
    }

    @Override // java.util.Map.Entry
    public final boolean equals(java.lang.Object obj) {
        if (obj instanceof java.util.Map.Entry) {
            java.util.Map.Entry entry = (java.util.Map.Entry) obj;
            if (k4.AbstractC2554p.a(getKey(), entry.getKey()) && k4.AbstractC2554p.a(getValue(), entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public abstract java.lang.Object getKey();

    @Override // java.util.Map.Entry
    public abstract java.lang.Object getValue();

    @Override // java.util.Map.Entry
    public final int hashCode() {
        java.lang.Object key = getKey();
        java.lang.Object value = getValue();
        return (key == null ? 0 : key.hashCode()) ^ (value != null ? value.hashCode() : 0);
    }

    public final java.lang.String toString() {
        return java.lang.String.valueOf(getKey()) + "=" + java.lang.String.valueOf(getValue());
    }
}
