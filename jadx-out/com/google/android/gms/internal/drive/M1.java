package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
final class M1 implements java.lang.Comparable, java.util.Map.Entry {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Comparable f16896a;

    /* renamed from: b, reason: collision with root package name */
    private java.lang.Object f16897b;

    /* renamed from: c, reason: collision with root package name */
    private final /* synthetic */ com.google.android.gms.internal.drive.F1 f16898c;

    M1(com.google.android.gms.internal.drive.F1 f12, java.util.Map.Entry entry) {
        this(f12, (java.lang.Comparable) entry.getKey(), entry.getValue());
    }

    private static boolean a(java.lang.Object obj, java.lang.Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(java.lang.Object obj) {
        return ((java.lang.Comparable) getKey()).compareTo((java.lang.Comparable) ((com.google.android.gms.internal.drive.M1) obj).getKey());
    }

    @Override // java.util.Map.Entry
    public final boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof java.util.Map.Entry)) {
            return false;
        }
        java.util.Map.Entry entry = (java.util.Map.Entry) obj;
        return a(this.f16896a, entry.getKey()) && a(this.f16897b, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ java.lang.Object getKey() {
        return this.f16896a;
    }

    @Override // java.util.Map.Entry
    public final java.lang.Object getValue() {
        return this.f16897b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        java.lang.Comparable comparable = this.f16896a;
        int hashCode = comparable == null ? 0 : comparable.hashCode();
        java.lang.Object obj = this.f16897b;
        return hashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final java.lang.Object setValue(java.lang.Object obj) {
        this.f16898c.r();
        java.lang.Object obj2 = this.f16897b;
        this.f16897b = obj;
        return obj2;
    }

    public final java.lang.String toString() {
        java.lang.String valueOf = java.lang.String.valueOf(this.f16896a);
        java.lang.String valueOf2 = java.lang.String.valueOf(this.f16897b);
        java.lang.StringBuilder sb = new java.lang.StringBuilder(valueOf.length() + 1 + valueOf2.length());
        sb.append(valueOf);
        sb.append("=");
        sb.append(valueOf2);
        return sb.toString();
    }

    M1(com.google.android.gms.internal.drive.F1 f12, java.lang.Comparable comparable, java.lang.Object obj) {
        this.f16898c = f12;
        this.f16896a = comparable;
        this.f16897b = obj;
    }
}
