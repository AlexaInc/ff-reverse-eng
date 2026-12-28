package q8;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class h {

    /* renamed from: a, reason: collision with root package name */
    private int f30358a;

    /* renamed from: b, reason: collision with root package name */
    int[] f30359b;

    /* renamed from: c, reason: collision with root package name */
    int[] f30360c;

    h() {
    }

    static void a(q8.h hVar, q8.a aVar) {
        int length = hVar.f30360c.length;
        int i9 = 0;
        for (int i10 = 0; i10 < length; i10++) {
            hVar.f30360c[i10] = i9;
            q8.e.n(hVar.f30358a, hVar.f30359b, i9, aVar);
            i9 += 1080;
        }
    }

    static void b(q8.h hVar, int i9, int i10) {
        hVar.f30358a = i9;
        hVar.f30359b = new int[i10 * 1080];
        hVar.f30360c = new int[i10];
    }
}
