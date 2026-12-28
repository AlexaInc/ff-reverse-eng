package E4;

import J4.b;
import android.content.Context;
import android.graphics.Color;
import com.appff.haptic.base.Utils;
import w4.AbstractC2443a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class a {

    /* renamed from: f, reason: collision with root package name */
    private static final int f396f = (int) Math.round(5.1000000000000005d);

    /* renamed from: a, reason: collision with root package name */
    private final boolean f397a;

    /* renamed from: b, reason: collision with root package name */
    private final int f398b;

    /* renamed from: c, reason: collision with root package name */
    private final int f399c;

    /* renamed from: d, reason: collision with root package name */
    private final int f400d;

    /* renamed from: e, reason: collision with root package name */
    private final float f401e;

    public a(Context context) {
        this(b.b(context, AbstractC2443a.f23319p, false), C4.a.b(context, AbstractC2443a.f23318o, 0), C4.a.b(context, AbstractC2443a.f23317n, 0), C4.a.b(context, AbstractC2443a.f23315l, 0), context.getResources().getDisplayMetrics().density);
    }

    private boolean e(int i5) {
        return M.a.k(i5, Utils.MAX_STRENGTH_VALUE) == this.f400d;
    }

    public float a(float f5) {
        if (this.f401e <= 0.0f || f5 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f5 / r0)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    public int b(int i5, float f5) {
        int i6;
        float a5 = a(f5);
        int alpha = Color.alpha(i5);
        int k5 = C4.a.k(M.a.k(i5, Utils.MAX_STRENGTH_VALUE), this.f398b, a5);
        if (a5 > 0.0f && (i6 = this.f399c) != 0) {
            k5 = C4.a.j(k5, M.a.k(i6, f396f));
        }
        return M.a.k(k5, alpha);
    }

    public int c(int i5, float f5) {
        return (this.f397a && e(i5)) ? b(i5, f5) : i5;
    }

    public boolean d() {
        return this.f397a;
    }

    public a(boolean z5, int i5, int i6, int i7, float f5) {
        this.f397a = z5;
        this.f398b = i5;
        this.f399c = i6;
        this.f400d = i7;
        this.f401e = f5;
    }
}
