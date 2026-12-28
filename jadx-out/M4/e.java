package M4;

/* loaded from: /home/user/ff_apk/classes.dex */
public class e extends M4.d {

    /* renamed from: a, reason: collision with root package name */
    float f2498a = -1.0f;

    @Override // M4.d
    public void a(M4.m mVar, float f9, float f10, float f11) {
        mVar.o(0.0f, f11 * f10, 180.0f, 180.0f - f9);
        double d9 = f11;
        double d10 = f10;
        mVar.m((float) (java.lang.Math.sin(java.lang.Math.toRadians(f9)) * d9 * d10), (float) (java.lang.Math.sin(java.lang.Math.toRadians(90.0f - f9)) * d9 * d10));
    }
}
