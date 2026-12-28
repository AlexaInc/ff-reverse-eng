package M4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a implements M4.c {

    /* renamed from: a, reason: collision with root package name */
    private final float f2495a;

    public a(float f9) {
        this.f2495a = f9;
    }

    @Override // M4.c
    public float a(android.graphics.RectF rectF) {
        return this.f2495a;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof M4.a) && this.f2495a == ((M4.a) obj).f2495a;
    }

    public int hashCode() {
        return java.util.Arrays.hashCode(new java.lang.Object[]{java.lang.Float.valueOf(this.f2495a)});
    }
}
