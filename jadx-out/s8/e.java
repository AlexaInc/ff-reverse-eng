package s8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class e implements s8.b {
    @Override // s8.b
    public abstract s8.j b();

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s8.b) {
            return b().equals(((s8.b) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return b().hashCode();
    }
}
