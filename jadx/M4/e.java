package M4;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class e extends d {

    /* renamed from: a, reason: collision with root package name */
    float f1450a = -1.0f;

    @Override // M4.d
    public void a(m mVar, float f5, float f6, float f7) {
        mVar.o(0.0f, f7 * f6, 180.0f, 180.0f - f5);
        double d5 = f7;
        double d6 = f6;
        mVar.m((float) (Math.sin(Math.toRadians(f5)) * d5 * d6), (float) (Math.sin(Math.toRadians(90.0f - f5)) * d5 * d6));
    }
}
