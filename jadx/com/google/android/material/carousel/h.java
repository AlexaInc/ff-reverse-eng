package com.google.android.material.carousel;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class h extends d {

    /* renamed from: d, reason: collision with root package name */
    private static final int[] f17218d = {1};

    /* renamed from: e, reason: collision with root package name */
    private static final int[] f17219e = {1, 0};

    /* renamed from: c, reason: collision with root package name */
    private int f17220c = 0;

    @Override // com.google.android.material.carousel.d
    f g(b bVar, View view) {
        float b5 = bVar.b();
        if (bVar.f()) {
            b5 = bVar.a();
        }
        float f5 = b5;
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        float f6 = ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin;
        float measuredHeight = view.getMeasuredHeight();
        if (bVar.f()) {
            f6 = ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
            measuredHeight = view.getMeasuredWidth();
        }
        float f7 = f6;
        float d5 = d() + f7;
        float max = Math.max(c() + f7, d5);
        float min = Math.min(measuredHeight + f7, f5);
        float a5 = P.a.a((measuredHeight / 3.0f) + f7, d5 + f7, max + f7);
        float f8 = (min + a5) / 2.0f;
        int[] iArr = f17218d;
        if (f5 < 2.0f * d5) {
            iArr = new int[]{0};
        }
        int[] iArr2 = f17219e;
        if (bVar.d() == 1) {
            iArr = d.a(iArr);
            iArr2 = d.a(iArr2);
        }
        int[] iArr3 = iArr2;
        int[] iArr4 = iArr;
        int max2 = (int) Math.max(1.0d, Math.floor(((f5 - (e.i(iArr3) * f8)) - (e.i(iArr4) * max)) / min));
        int ceil = (int) Math.ceil(f5 / min);
        int i5 = (ceil - max2) + 1;
        int[] iArr5 = new int[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            iArr5[i6] = ceil - i6;
        }
        a c5 = a.c(f5, a5, d5, max, iArr4, f8, iArr3, min, iArr5);
        this.f17220c = c5.e();
        if (i(c5, bVar.e())) {
            c5 = a.c(f5, a5, d5, max, new int[]{c5.f17179c}, f8, new int[]{c5.f17180d}, min, new int[]{c5.f17183g});
        }
        return e.d(view.getContext(), f7, f5, c5, bVar.d());
    }

    @Override // com.google.android.material.carousel.d
    boolean h(b bVar, int i5) {
        if (i5 >= this.f17220c || bVar.e() < this.f17220c) {
            return i5 >= this.f17220c && bVar.e() < this.f17220c;
        }
        return true;
    }

    boolean i(a aVar, int i5) {
        int e5 = aVar.e() - i5;
        boolean z5 = e5 > 0 && (aVar.f17179c > 0 || aVar.f17180d > 1);
        while (e5 > 0) {
            int i6 = aVar.f17179c;
            if (i6 > 0) {
                aVar.f17179c = i6 - 1;
            } else {
                int i7 = aVar.f17180d;
                if (i7 > 1) {
                    aVar.f17180d = i7 - 1;
                }
            }
            e5--;
        }
        return z5;
    }
}
