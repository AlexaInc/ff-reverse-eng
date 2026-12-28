package M4;

import android.graphics.RectF;
import java.util.Arrays;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class a implements c {

    /* renamed from: a, reason: collision with root package name */
    private final float f1447a;

    public a(float f5) {
        this.f1447a = f5;
    }

    @Override // M4.c
    public float a(RectF rectF) {
        return this.f1447a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f1447a == ((a) obj).f1447a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f1447a)});
    }
}
