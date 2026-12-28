package M4;

import android.graphics.RectF;
import java.util.Arrays;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class i implements c {

    /* renamed from: a, reason: collision with root package name */
    private final float f1501a;

    public i(float f5) {
        this.f1501a = f5;
    }

    private static float b(RectF rectF) {
        return Math.min(rectF.width(), rectF.height());
    }

    @Override // M4.c
    public float a(RectF rectF) {
        return this.f1501a * b(rectF);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && this.f1501a == ((i) obj).f1501a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f1501a)});
    }
}
