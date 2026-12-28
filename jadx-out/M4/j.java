package M4;

/* loaded from: /home/user/ff_apk/classes.dex */
public class j extends M4.d {

    /* renamed from: a, reason: collision with root package name */
    float f2550a = -1.0f;

    @Override // M4.d
    public void a(M4.m mVar, float f9, float f10, float f11) {
        mVar.o(0.0f, f11 * f10, 180.0f, 180.0f - f9);
        float f12 = f11 * 2.0f * f10;
        mVar.a(0.0f, 0.0f, f12, f12, 180.0f, f9);
    }
}
