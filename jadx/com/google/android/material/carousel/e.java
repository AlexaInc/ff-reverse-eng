package com.google.android.material.carousel;

import android.content.Context;
import com.google.android.material.carousel.f;
import w4.AbstractC2445c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class e {
    static float a(float f5, float f6, int i5) {
        return f5 + (Math.max(0, i5 - 1) * f6);
    }

    static float b(float f5, float f6, int i5) {
        return i5 > 0 ? f5 + (f6 / 2.0f) : f5;
    }

    static f c(Context context, float f5, float f6, a aVar) {
        float f7;
        float f8;
        float min = Math.min(f(context) + f5, aVar.f17182f);
        float f9 = min / 2.0f;
        float f10 = 0.0f - f9;
        float b5 = b(0.0f, aVar.f17178b, aVar.f17179c);
        float j5 = j(0.0f, a(b5, aVar.f17178b, (int) Math.floor(aVar.f17179c / 2.0f)), aVar.f17178b, aVar.f17179c);
        float b6 = b(j5, aVar.f17181e, aVar.f17180d);
        float j6 = j(j5, a(b6, aVar.f17181e, (int) Math.floor(aVar.f17180d / 2.0f)), aVar.f17181e, aVar.f17180d);
        float b7 = b(j6, aVar.f17182f, aVar.f17183g);
        float j7 = j(j6, a(b7, aVar.f17182f, aVar.f17183g), aVar.f17182f, aVar.f17183g);
        float b8 = b(j7, aVar.f17181e, aVar.f17180d);
        float b9 = b(j(j7, a(b8, aVar.f17181e, (int) Math.ceil(aVar.f17180d / 2.0f)), aVar.f17181e, aVar.f17180d), aVar.f17178b, aVar.f17179c);
        float f11 = f9 + f6;
        float b10 = d.b(min, aVar.f17182f, f5);
        float b11 = d.b(aVar.f17178b, aVar.f17182f, f5);
        float b12 = d.b(aVar.f17181e, aVar.f17182f, f5);
        f.b a5 = new f.b(aVar.f17182f, f6).a(f10, b10, min);
        if (aVar.f17179c > 0) {
            f7 = f11;
            f8 = 2.0f;
            a5.g(b5, b11, aVar.f17178b, (int) Math.floor(r7 / 2.0f));
        } else {
            f7 = f11;
            f8 = 2.0f;
        }
        if (aVar.f17180d > 0) {
            a5.g(b6, b12, aVar.f17181e, (int) Math.floor(r4 / f8));
        }
        a5.h(b7, 0.0f, aVar.f17182f, aVar.f17183g, true);
        if (aVar.f17180d > 0) {
            a5.g(b8, b12, aVar.f17181e, (int) Math.ceil(r4 / f8));
        }
        if (aVar.f17179c > 0) {
            a5.g(b9, b11, aVar.f17178b, (int) Math.ceil(r0 / f8));
        }
        a5.a(f7, b10, min);
        return a5.i();
    }

    static f d(Context context, float f5, float f6, a aVar, int i5) {
        return i5 == 1 ? c(context, f5, f6, aVar) : e(context, f5, f6, aVar);
    }

    static f e(Context context, float f5, float f6, a aVar) {
        float min = Math.min(f(context) + f5, aVar.f17182f);
        float f7 = min / 2.0f;
        float f8 = 0.0f - f7;
        float b5 = b(0.0f, aVar.f17182f, aVar.f17183g);
        float j5 = j(0.0f, a(b5, aVar.f17182f, aVar.f17183g), aVar.f17182f, aVar.f17183g);
        float b6 = b(j5, aVar.f17181e, aVar.f17180d);
        float b7 = b(j(j5, b6, aVar.f17181e, aVar.f17180d), aVar.f17178b, aVar.f17179c);
        float f9 = f7 + f6;
        float b8 = d.b(min, aVar.f17182f, f5);
        float b9 = d.b(aVar.f17178b, aVar.f17182f, f5);
        float b10 = d.b(aVar.f17181e, aVar.f17182f, f5);
        f.b h5 = new f.b(aVar.f17182f, f6).a(f8, b8, min).h(b5, 0.0f, aVar.f17182f, aVar.f17183g, true);
        if (aVar.f17180d > 0) {
            h5.b(b6, b10, aVar.f17181e);
        }
        int i5 = aVar.f17179c;
        if (i5 > 0) {
            h5.g(b7, b9, aVar.f17178b, i5);
        }
        h5.a(f9, b8, min);
        return h5.i();
    }

    static float f(Context context) {
        return context.getResources().getDimension(AbstractC2445c.f23379o);
    }

    static float g(Context context) {
        return context.getResources().getDimension(AbstractC2445c.f23380p);
    }

    static float h(Context context) {
        return context.getResources().getDimension(AbstractC2445c.f23381q);
    }

    static int i(int[] iArr) {
        int i5 = Integer.MIN_VALUE;
        for (int i6 : iArr) {
            if (i6 > i5) {
                i5 = i6;
            }
        }
        return i5;
    }

    static float j(float f5, float f6, float f7, int i5) {
        return i5 > 0 ? f6 + (f7 / 2.0f) : f5;
    }
}
