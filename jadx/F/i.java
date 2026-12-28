package F;

import java.util.Arrays;
import java.util.HashSet;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class i {

    /* renamed from: o, reason: collision with root package name */
    private static int f457o = 1;

    /* renamed from: a, reason: collision with root package name */
    public boolean f458a;

    /* renamed from: b, reason: collision with root package name */
    private String f459b;

    /* renamed from: f, reason: collision with root package name */
    public float f463f;

    /* renamed from: j, reason: collision with root package name */
    a f467j;

    /* renamed from: c, reason: collision with root package name */
    public int f460c = -1;

    /* renamed from: d, reason: collision with root package name */
    int f461d = -1;

    /* renamed from: e, reason: collision with root package name */
    public int f462e = 0;

    /* renamed from: g, reason: collision with root package name */
    public boolean f464g = false;

    /* renamed from: h, reason: collision with root package name */
    float[] f465h = new float[9];

    /* renamed from: i, reason: collision with root package name */
    float[] f466i = new float[9];

    /* renamed from: k, reason: collision with root package name */
    b[] f468k = new b[16];

    /* renamed from: l, reason: collision with root package name */
    int f469l = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f470m = 0;

    /* renamed from: n, reason: collision with root package name */
    HashSet f471n = null;

    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public i(a aVar, String str) {
        this.f467j = aVar;
    }

    static void b() {
        f457o++;
    }

    public final void a(b bVar) {
        int i5 = 0;
        while (true) {
            int i6 = this.f469l;
            if (i5 >= i6) {
                b[] bVarArr = this.f468k;
                if (i6 >= bVarArr.length) {
                    this.f468k = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f468k;
                int i7 = this.f469l;
                bVarArr2[i7] = bVar;
                this.f469l = i7 + 1;
                return;
            }
            if (this.f468k[i5] == bVar) {
                return;
            } else {
                i5++;
            }
        }
    }

    public final void c(b bVar) {
        int i5 = this.f469l;
        int i6 = 0;
        while (i6 < i5) {
            if (this.f468k[i6] == bVar) {
                while (i6 < i5 - 1) {
                    b[] bVarArr = this.f468k;
                    int i7 = i6 + 1;
                    bVarArr[i6] = bVarArr[i7];
                    i6 = i7;
                }
                this.f469l--;
                return;
            }
            i6++;
        }
    }

    public void d() {
        this.f459b = null;
        this.f467j = a.UNKNOWN;
        this.f462e = 0;
        this.f460c = -1;
        this.f461d = -1;
        this.f463f = 0.0f;
        this.f464g = false;
        int i5 = this.f469l;
        for (int i6 = 0; i6 < i5; i6++) {
            this.f468k[i6] = null;
        }
        this.f469l = 0;
        this.f470m = 0;
        this.f458a = false;
        Arrays.fill(this.f466i, 0.0f);
    }

    public void e(d dVar, float f5) {
        this.f463f = f5;
        this.f464g = true;
        int i5 = this.f469l;
        for (int i6 = 0; i6 < i5; i6++) {
            this.f468k[i6].B(dVar, this, false);
        }
        this.f469l = 0;
    }

    public void f(a aVar, String str) {
        this.f467j = aVar;
    }

    public final void g(b bVar) {
        int i5 = this.f469l;
        for (int i6 = 0; i6 < i5; i6++) {
            this.f468k[i6].C(bVar, false);
        }
        this.f469l = 0;
    }

    public String toString() {
        if (this.f459b != null) {
            return "" + this.f459b;
        }
        return "" + this.f460c;
    }
}
