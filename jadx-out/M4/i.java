package M4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class i implements M4.c {

    /* renamed from: a, reason: collision with root package name */
    private final float f2549a;

    public i(float f9) {
        this.f2549a = f9;
    }

    private static float b(android.graphics.RectF rectF) {
        return java.lang.Math.min(rectF.width(), rectF.height());
    }

    @Override // M4.c
    public float a(android.graphics.RectF rectF) {
        return this.f2549a * b(rectF);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof M4.i) && this.f2549a == ((M4.i) obj).f2549a;
    }

    public int hashCode() {
        return java.util.Arrays.hashCode(new java.lang.Object[]{java.lang.Float.valueOf(this.f2549a)});
    }
}
