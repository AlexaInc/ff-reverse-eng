package com.google.android.gms.internal.drive;

import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class M1 implements Comparable, Map.Entry {

    /* renamed from: a, reason: collision with root package name */
    private final Comparable f13813a;

    /* renamed from: b, reason: collision with root package name */
    private Object f13814b;

    /* renamed from: c, reason: collision with root package name */
    private final /* synthetic */ F1 f13815c;

    M1(F1 f12, Map.Entry entry) {
        this(f12, (Comparable) entry.getKey(), entry.getValue());
    }

    private static boolean a(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return ((Comparable) getKey()).compareTo((Comparable) ((M1) obj).getKey());
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return a(this.f13813a, entry.getKey()) && a(this.f13814b, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f13813a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f13814b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f13813a;
        int hashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f13814b;
        return hashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f13815c.r();
        Object obj2 = this.f13814b;
        this.f13814b = obj;
        return obj2;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f13813a);
        String valueOf2 = String.valueOf(this.f13814b);
        StringBuilder sb = new StringBuilder(valueOf.length() + 1 + valueOf2.length());
        sb.append(valueOf);
        sb.append("=");
        sb.append(valueOf2);
        return sb.toString();
    }

    M1(F1 f12, Comparable comparable, Object obj) {
        this.f13815c = f12;
        this.f13813a = comparable;
        this.f13814b = obj;
    }
}
