package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.l;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class B extends RecyclerView.g {

    /* renamed from: c, reason: collision with root package name */
    private final l f17338c;

    class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f17339a;

        a(int i5) {
            this.f17339a = i5;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            B.this.f17338c.d2(B.this.f17338c.U1().p(Month.m(this.f17339a, B.this.f17338c.W1().f17366b)));
            B.this.f17338c.e2(l.EnumC0189l.DAY);
        }
    }

    public static class b extends RecyclerView.B {

        /* renamed from: t, reason: collision with root package name */
        final TextView f17341t;

        b(TextView textView) {
            super(textView);
            this.f17341t = textView;
        }
    }

    B(l lVar) {
        this.f17338c = lVar;
    }

    private View.OnClickListener v(int i5) {
        return new a(i5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int c() {
        return this.f17338c.U1().B();
    }

    int w(int i5) {
        return i5 - this.f17338c.U1().z().f17367c;
    }

    int x(int i5) {
        return this.f17338c.U1().z().f17367c + i5;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void j(b bVar, int i5) {
        int x5 = x(i5);
        bVar.f17341t.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(x5)));
        TextView textView = bVar.f17341t;
        textView.setContentDescription(j.k(textView.getContext(), x5));
        C1432b V12 = this.f17338c.V1();
        Calendar p5 = A.p();
        C1431a c1431a = p5.get(1) == x5 ? V12.f17405f : V12.f17403d;
        Iterator it = this.f17338c.X1().M1().iterator();
        while (it.hasNext()) {
            p5.setTimeInMillis(((Long) it.next()).longValue());
            if (p5.get(1) == x5) {
                c1431a = V12.f17404e;
            }
        }
        c1431a.d(bVar.f17341t);
        bVar.f17341t.setOnClickListener(v(x5));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public b l(ViewGroup viewGroup, int i5) {
        return new b((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(w4.g.f23463p, viewGroup, false));
    }
}
