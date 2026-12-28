package com.google.android.material.datepicker;

import W.X;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.l;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class q extends RecyclerView.g {

    /* renamed from: c, reason: collision with root package name */
    private final CalendarConstraints f17518c;

    /* renamed from: d, reason: collision with root package name */
    private final DateSelector f17519d;

    /* renamed from: e, reason: collision with root package name */
    private final DayViewDecorator f17520e;

    /* renamed from: f, reason: collision with root package name */
    private final l.m f17521f;

    /* renamed from: g, reason: collision with root package name */
    private final int f17522g;

    class a implements AdapterView.OnItemClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ MaterialCalendarGridView f17523a;

        a(MaterialCalendarGridView materialCalendarGridView) {
            this.f17523a = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i5, long j5) {
            if (this.f17523a.getAdapter().r(i5)) {
                q.this.f17521f.a(this.f17523a.getAdapter().getItem(i5).longValue());
            }
        }
    }

    public static class b extends RecyclerView.B {

        /* renamed from: t, reason: collision with root package name */
        final TextView f17525t;

        /* renamed from: u, reason: collision with root package name */
        final MaterialCalendarGridView f17526u;

        b(LinearLayout linearLayout, boolean z5) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(w4.e.f23440u);
            this.f17525t = textView;
            X.p0(textView, true);
            this.f17526u = (MaterialCalendarGridView) linearLayout.findViewById(w4.e.f23436q);
            if (z5) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    q(Context context, DateSelector dateSelector, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator, l.m mVar) {
        Month z5 = calendarConstraints.z();
        Month r5 = calendarConstraints.r();
        Month y5 = calendarConstraints.y();
        if (z5.compareTo(y5) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (y5.compareTo(r5) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.f17522g = (p.f17510g * l.Y1(context)) + (n.n2(context) ? l.Y1(context) : 0);
        this.f17518c = calendarConstraints;
        this.f17519d = dateSelector;
        this.f17520e = dayViewDecorator;
        this.f17521f = mVar;
        s(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int c() {
        return this.f17518c.w();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public long d(int i5) {
        return this.f17518c.z().C(i5).B();
    }

    Month v(int i5) {
        return this.f17518c.z().C(i5);
    }

    CharSequence w(int i5) {
        return v(i5).z();
    }

    int x(Month month) {
        return this.f17518c.z().D(month);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void j(b bVar, int i5) {
        Month C5 = this.f17518c.z().C(i5);
        bVar.f17525t.setText(C5.z());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.f17526u.findViewById(w4.e.f23436q);
        if (materialCalendarGridView.getAdapter() == null || !C5.equals(materialCalendarGridView.getAdapter().f17512a)) {
            p pVar = new p(C5, this.f17519d, this.f17518c, this.f17520e);
            materialCalendarGridView.setNumColumns(C5.f17368d);
            materialCalendarGridView.setAdapter((ListAdapter) pVar);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter().q(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new a(materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public b l(ViewGroup viewGroup, int i5) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(w4.g.f23461n, viewGroup, false);
        if (!n.n2(viewGroup.getContext())) {
            return new b(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.p(-1, this.f17522g));
        return new b(linearLayout, true);
    }
}
