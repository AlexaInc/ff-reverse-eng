package M4;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class j extends d {

    /* renamed from: a, reason: collision with root package name */
    float f1502a = -1.0f;

    @Override // M4.d
    public void a(m mVar, float f5, float f6, float f7) {
        mVar.o(0.0f, f7 * f6, 180.0f, 180.0f - f5);
        float f8 = f7 * 2.0f * f6;
        mVar.a(0.0f, 0.0f, f8, f8, 180.0f, f5);
    }
}
