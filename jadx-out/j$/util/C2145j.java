package j$.util;

/* renamed from: j$.util.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class C2145j extends j$.util.C2141f implements java.util.Set, j$.util.Set {
    private static final long serialVersionUID = 487447009682186044L;

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(java.lang.Object obj) {
        boolean equals;
        if (this == obj) {
            return true;
        }
        synchronized (this.f25414b) {
            equals = this.f25413a.equals(obj);
        }
        return equals;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int hashCode;
        synchronized (this.f25414b) {
            hashCode = this.f25413a.hashCode();
        }
        return hashCode;
    }
}
