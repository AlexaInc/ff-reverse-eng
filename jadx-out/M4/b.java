package M4;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class b implements M4.c {

    /* renamed from: a, reason: collision with root package name */
    private final M4.c f2496a;

    /* renamed from: b, reason: collision with root package name */
    private final float f2497b;

    public b(float f9, M4.c cVar) {
        while (cVar instanceof M4.b) {
            cVar = ((M4.b) cVar).f2496a;
            f9 += ((M4.b) cVar).f2497b;
        }
        this.f2496a = cVar;
        this.f2497b = f9;
    }

    @Override // M4.c
    public float a(android.graphics.RectF rectF) {
        return java.lang.Math.max(0.0f, this.f2496a.a(rectF) + this.f2497b);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M4.b)) {
            return false;
        }
        M4.b bVar = (M4.b) obj;
        return this.f2496a.equals(bVar.f2496a) && this.f2497b == bVar.f2497b;
    }

    public int hashCode() {
        return java.util.Arrays.hashCode(new java.lang.Object[]{this.f2496a, java.lang.Float.valueOf(this.f2497b)});
    }
}
