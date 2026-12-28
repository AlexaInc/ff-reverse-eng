package M4;

import android.graphics.RectF;
import java.util.Arrays;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b implements c {

    /* renamed from: a, reason: collision with root package name */
    private final c f1448a;

    /* renamed from: b, reason: collision with root package name */
    private final float f1449b;

    public b(float f5, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f1448a;
            f5 += ((b) cVar).f1449b;
        }
        this.f1448a = cVar;
        this.f1449b = f5;
    }

    @Override // M4.c
    public float a(RectF rectF) {
        return Math.max(0.0f, this.f1448a.a(rectF) + this.f1449b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f1448a.equals(bVar.f1448a) && this.f1449b == bVar.f1449b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f1448a, Float.valueOf(this.f1449b)});
    }
}
