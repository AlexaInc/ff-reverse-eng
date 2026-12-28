package com.google.android.material.datepicker;

import android.content.Context;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class p extends BaseAdapter {

    /* renamed from: g, reason: collision with root package name */
    static final int f17510g = A.r().getMaximum(4);

    /* renamed from: h, reason: collision with root package name */
    private static final int f17511h = (A.r().getMaximum(5) + A.r().getMaximum(7)) - 1;

    /* renamed from: a, reason: collision with root package name */
    final Month f17512a;

    /* renamed from: b, reason: collision with root package name */
    final DateSelector f17513b;

    /* renamed from: c, reason: collision with root package name */
    private Collection f17514c;

    /* renamed from: d, reason: collision with root package name */
    C1432b f17515d;

    /* renamed from: e, reason: collision with root package name */
    final CalendarConstraints f17516e;

    /* renamed from: f, reason: collision with root package name */
    final DayViewDecorator f17517f;

    p(Month month, DateSelector dateSelector, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator) {
        this.f17512a = month;
        this.f17513b = dateSelector;
        this.f17516e = calendarConstraints;
        this.f17517f = dayViewDecorator;
        this.f17514c = dateSelector.M1();
    }

    private String c(Context context, long j5) {
        return j.e(context, j5, l(j5), k(j5), g(j5));
    }

    private void f(Context context) {
        if (this.f17515d == null) {
            this.f17515d = new C1432b(context);
        }
    }

    private boolean j(long j5) {
        Iterator it = this.f17513b.M1().iterator();
        while (it.hasNext()) {
            if (A.a(j5) == A.a(((Long) it.next()).longValue())) {
                return true;
            }
        }
        return false;
    }

    private boolean l(long j5) {
        return A.p().getTimeInMillis() == j5;
    }

    private void o(TextView textView, long j5, int i5) {
        C1431a c1431a;
        boolean z5;
        if (textView == null) {
            return;
        }
        Context context = textView.getContext();
        String c5 = c(context, j5);
        textView.setContentDescription(c5);
        boolean v12 = this.f17516e.q().v1(j5);
        if (v12) {
            textView.setEnabled(true);
            boolean j6 = j(j5);
            textView.setSelected(j6);
            c1431a = j6 ? this.f17515d.f17401b : l(j5) ? this.f17515d.f17402c : this.f17515d.f17400a;
            z5 = j6;
        } else {
            textView.setEnabled(false);
            c1431a = this.f17515d.f17406g;
            z5 = false;
        }
        DayViewDecorator dayViewDecorator = this.f17517f;
        if (dayViewDecorator == null || i5 == -1) {
            c1431a.d(textView);
            return;
        }
        Month month = this.f17512a;
        int i6 = month.f17367c;
        int i7 = month.f17366b;
        c1431a.e(textView, dayViewDecorator.i(context, i6, i7, i5, v12, z5), this.f17517f.q(context, i6, i7, i5, v12, z5));
        textView.setCompoundDrawables(this.f17517f.m(context, i6, i7, i5, v12, z5), this.f17517f.o(context, i6, i7, i5, v12, z5), this.f17517f.n(context, i6, i7, i5, v12, z5), this.f17517f.l(context, i6, i7, i5, v12, z5));
        textView.setContentDescription(this.f17517f.p(context, i6, i7, i5, v12, z5, c5));
    }

    private void p(MaterialCalendarGridView materialCalendarGridView, long j5) {
        if (Month.q(j5).equals(this.f17512a)) {
            int y5 = this.f17512a.y(j5);
            o((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().a(y5) - materialCalendarGridView.getFirstVisiblePosition()), j5, y5);
        }
    }

    int a(int i5) {
        return b() + (i5 - 1);
    }

    int b() {
        return this.f17512a.v(this.f17516e.v());
    }

    @Override // android.widget.Adapter
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i5) {
        if (i5 < b() || i5 > m()) {
            return null;
        }
        return Long.valueOf(this.f17512a.w(n(i5)));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0064  */
    @Override // android.widget.Adapter
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.widget.TextView getView(int r6, android.view.View r7, android.view.ViewGroup r8) {
        /*
            r5 = this;
            r0 = 1
            android.content.Context r1 = r8.getContext()
            r5.f(r1)
            r1 = r7
            android.widget.TextView r1 = (android.widget.TextView) r1
            r2 = 0
            if (r7 != 0) goto L1f
            android.content.Context r7 = r8.getContext()
            android.view.LayoutInflater r7 = android.view.LayoutInflater.from(r7)
            int r1 = w4.g.f23458k
            android.view.View r7 = r7.inflate(r1, r8, r2)
            r1 = r7
            android.widget.TextView r1 = (android.widget.TextView) r1
        L1f:
            int r7 = r5.b()
            int r7 = r6 - r7
            if (r7 < 0) goto L54
            com.google.android.material.datepicker.Month r8 = r5.f17512a
            int r3 = r8.f17369e
            if (r7 < r3) goto L2e
            goto L54
        L2e:
            int r7 = r7 + r0
            r1.setTag(r8)
            android.content.res.Resources r8 = r1.getResources()
            android.content.res.Configuration r8 = r8.getConfiguration()
            java.util.Locale r8 = r8.locale
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r4 = new java.lang.Object[r0]
            r4[r2] = r3
            java.lang.String r3 = "%d"
            java.lang.String r8 = java.lang.String.format(r8, r3, r4)
            r1.setText(r8)
            r1.setVisibility(r2)
            r1.setEnabled(r0)
            goto L5d
        L54:
            r7 = 8
            r1.setVisibility(r7)
            r1.setEnabled(r2)
            r7 = -1
        L5d:
            java.lang.Long r6 = r5.getItem(r6)
            if (r6 != 0) goto L64
            return r1
        L64:
            long r2 = r6.longValue()
            r5.o(r1, r2, r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.p.getView(int, android.view.View, android.view.ViewGroup):android.widget.TextView");
    }

    boolean g(long j5) {
        Iterator it = this.f17513b.Q().iterator();
        while (it.hasNext()) {
            Object obj = ((V.c) it.next()).f2904b;
            if (obj != null && ((Long) obj).longValue() == j5) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return f17511h;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i5) {
        return i5 / this.f17512a.f17368d;
    }

    boolean h(int i5) {
        return i5 % this.f17512a.f17368d == 0;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    boolean i(int i5) {
        return (i5 + 1) % this.f17512a.f17368d == 0;
    }

    boolean k(long j5) {
        Iterator it = this.f17513b.Q().iterator();
        while (it.hasNext()) {
            Object obj = ((V.c) it.next()).f2903a;
            if (obj != null && ((Long) obj).longValue() == j5) {
                return true;
            }
        }
        return false;
    }

    int m() {
        return (b() + this.f17512a.f17369e) - 1;
    }

    int n(int i5) {
        return (i5 - b()) + 1;
    }

    public void q(MaterialCalendarGridView materialCalendarGridView) {
        Iterator it = this.f17514c.iterator();
        while (it.hasNext()) {
            p(materialCalendarGridView, ((Long) it.next()).longValue());
        }
        DateSelector dateSelector = this.f17513b;
        if (dateSelector != null) {
            Iterator it2 = dateSelector.M1().iterator();
            while (it2.hasNext()) {
                p(materialCalendarGridView, ((Long) it2.next()).longValue());
            }
            this.f17514c = this.f17513b.M1();
        }
    }

    boolean r(int i5) {
        return i5 >= b() && i5 <= m();
    }
}
