package com.google.android.material.carousel;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class c {

    /* renamed from: a, reason: collision with root package name */
    final int f17185a;

    class a extends c {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ CarouselLayoutManager f17186b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i5, CarouselLayoutManager carouselLayoutManager) {
            super(i5, null);
            this.f17186b = carouselLayoutManager;
        }

        @Override // com.google.android.material.carousel.c
        public float d(RecyclerView.p pVar) {
            return ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin;
        }

        @Override // com.google.android.material.carousel.c
        int e() {
            return this.f17186b.b0();
        }

        @Override // com.google.android.material.carousel.c
        int f() {
            return e();
        }

        @Override // com.google.android.material.carousel.c
        int g() {
            return this.f17186b.i0();
        }

        @Override // com.google.android.material.carousel.c
        int h() {
            return this.f17186b.s0() - this.f17186b.j0();
        }

        @Override // com.google.android.material.carousel.c
        int i() {
            return j();
        }

        @Override // com.google.android.material.carousel.c
        int j() {
            return 0;
        }

        @Override // com.google.android.material.carousel.c
        public void k(View view, int i5, int i6) {
            int g5 = g();
            this.f17186b.D0(view, g5, i5, g5 + m(view), i6);
        }

        @Override // com.google.android.material.carousel.c
        public void l(View view, Rect rect, float f5, float f6) {
            view.offsetTopAndBottom((int) (f6 - (rect.top + f5)));
        }

        int m(View view) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return this.f17186b.X(view) + ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
        }
    }

    class b extends c {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ CarouselLayoutManager f17187b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i5, CarouselLayoutManager carouselLayoutManager) {
            super(i5, null);
            this.f17187b = carouselLayoutManager;
        }

        @Override // com.google.android.material.carousel.c
        public float d(RecyclerView.p pVar) {
            return ((ViewGroup.MarginLayoutParams) pVar).rightMargin + ((ViewGroup.MarginLayoutParams) pVar).leftMargin;
        }

        @Override // com.google.android.material.carousel.c
        int e() {
            return this.f17187b.b0() - this.f17187b.h0();
        }

        @Override // com.google.android.material.carousel.c
        int f() {
            return this.f17187b.F2() ? g() : h();
        }

        @Override // com.google.android.material.carousel.c
        int g() {
            return 0;
        }

        @Override // com.google.android.material.carousel.c
        int h() {
            return this.f17187b.s0();
        }

        @Override // com.google.android.material.carousel.c
        int i() {
            return this.f17187b.F2() ? h() : g();
        }

        @Override // com.google.android.material.carousel.c
        int j() {
            return this.f17187b.k0();
        }

        @Override // com.google.android.material.carousel.c
        public void k(View view, int i5, int i6) {
            int j5 = j();
            this.f17187b.D0(view, i5, j5, i6, j5 + m(view));
        }

        @Override // com.google.android.material.carousel.c
        public void l(View view, Rect rect, float f5, float f6) {
            view.offsetLeftAndRight((int) (f6 - (rect.left + f5)));
        }

        int m(View view) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return this.f17187b.W(view) + ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin;
        }
    }

    /* synthetic */ c(int i5, a aVar) {
        this(i5);
    }

    private static c a(CarouselLayoutManager carouselLayoutManager) {
        return new b(0, carouselLayoutManager);
    }

    static c b(CarouselLayoutManager carouselLayoutManager, int i5) {
        if (i5 == 0) {
            return a(carouselLayoutManager);
        }
        if (i5 == 1) {
            return c(carouselLayoutManager);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    private static c c(CarouselLayoutManager carouselLayoutManager) {
        return new a(1, carouselLayoutManager);
    }

    abstract float d(RecyclerView.p pVar);

    abstract int e();

    abstract int f();

    abstract int g();

    abstract int h();

    abstract int i();

    abstract int j();

    abstract void k(View view, int i5, int i6);

    abstract void l(View view, Rect rect, float f5, float f6);

    private c(int i5) {
        this.f17185a = i5;
    }
}
