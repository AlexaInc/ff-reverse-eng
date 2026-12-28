package G;

import java.util.Arrays;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class j extends e implements i {

    /* renamed from: w0, reason: collision with root package name */
    public e[] f728w0 = new e[4];

    /* renamed from: x0, reason: collision with root package name */
    public int f729x0 = 0;

    @Override // G.i
    public void a() {
        this.f729x0 = 0;
        Arrays.fill(this.f728w0, (Object) null);
    }

    @Override // G.i
    public void b(e eVar) {
        if (eVar == this || eVar == null) {
            return;
        }
        int i5 = this.f729x0 + 1;
        e[] eVarArr = this.f728w0;
        if (i5 > eVarArr.length) {
            this.f728w0 = (e[]) Arrays.copyOf(eVarArr, eVarArr.length * 2);
        }
        e[] eVarArr2 = this.f728w0;
        int i6 = this.f729x0;
        eVarArr2[i6] = eVar;
        this.f729x0 = i6 + 1;
    }

    @Override // G.i
    public void c(f fVar) {
    }
}
