package com.google.android.material.datepicker;

import W.C0352a;
import W.X;
import X.I;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import java.util.Calendar;
import java.util.Iterator;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class MaterialCalendarGridView extends GridView {

    /* renamed from: a, reason: collision with root package name */
    private final Calendar f17362a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f17363b;

    class a extends C0352a {
        a() {
        }

        @Override // W.C0352a
        public void g(View view, I i5) {
            super.g(view, i5);
            i5.m0(null);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a(int i5, Rect rect) {
        if (i5 == 33) {
            setSelection(getAdapter().m());
        } else if (i5 == 130) {
            setSelection(getAdapter().b());
        } else {
            super.onFocusChanged(true, i5, rect);
        }
    }

    private View c(int i5) {
        return getChildAt(i5 - getFirstVisiblePosition());
    }

    private static int d(View view) {
        return view.getLeft() + (view.getWidth() / 2);
    }

    private static boolean e(Long l5, Long l6, Long l7, Long l8) {
        return l5 == null || l6 == null || l7 == null || l8 == null || l7.longValue() > l6.longValue() || l8.longValue() < l5.longValue();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    /* renamed from: b, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public p getAdapter2() {
        return (p) super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getAdapter().notifyDataSetChanged();
    }

    @Override // android.view.View
    protected final void onDraw(Canvas canvas) {
        int a5;
        int d5;
        int a6;
        int d6;
        int i5;
        int i6;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        p adapter = materialCalendarGridView.getAdapter();
        DateSelector dateSelector = adapter.f17513b;
        C1432b c1432b = adapter.f17515d;
        int max = Math.max(adapter.b(), materialCalendarGridView.getFirstVisiblePosition());
        int min = Math.min(adapter.m(), materialCalendarGridView.getLastVisiblePosition());
        Long item = adapter.getItem(max);
        Long item2 = adapter.getItem(min);
        Iterator it = dateSelector.Q().iterator();
        while (it.hasNext()) {
            V.c cVar = (V.c) it.next();
            Object obj = cVar.f2903a;
            if (obj == null) {
                materialCalendarGridView = this;
            } else if (cVar.f2904b != null) {
                Long l5 = (Long) obj;
                long longValue = l5.longValue();
                Long l6 = (Long) cVar.f2904b;
                long longValue2 = l6.longValue();
                if (!e(item, item2, l5, l6)) {
                    boolean h5 = com.google.android.material.internal.v.h(materialCalendarGridView);
                    if (longValue < item.longValue()) {
                        d5 = adapter.h(max) ? 0 : !h5 ? materialCalendarGridView.c(max - 1).getRight() : materialCalendarGridView.c(max - 1).getLeft();
                        a5 = max;
                    } else {
                        materialCalendarGridView.f17362a.setTimeInMillis(longValue);
                        a5 = adapter.a(materialCalendarGridView.f17362a.get(5));
                        d5 = d(materialCalendarGridView.c(a5));
                    }
                    if (longValue2 > item2.longValue()) {
                        d6 = adapter.i(min) ? materialCalendarGridView.getWidth() : !h5 ? materialCalendarGridView.c(min).getRight() : materialCalendarGridView.c(min).getLeft();
                        a6 = min;
                    } else {
                        materialCalendarGridView.f17362a.setTimeInMillis(longValue2);
                        a6 = adapter.a(materialCalendarGridView.f17362a.get(5));
                        d6 = d(materialCalendarGridView.c(a6));
                    }
                    int itemId = (int) adapter.getItemId(a5);
                    int i7 = max;
                    int i8 = min;
                    int itemId2 = (int) adapter.getItemId(a6);
                    while (itemId <= itemId2) {
                        int numColumns = materialCalendarGridView.getNumColumns() * itemId;
                        p pVar = adapter;
                        int numColumns2 = (numColumns + materialCalendarGridView.getNumColumns()) - 1;
                        View c5 = materialCalendarGridView.c(numColumns);
                        int top = c5.getTop() + c1432b.f17400a.c();
                        Iterator it2 = it;
                        int bottom = c5.getBottom() - c1432b.f17400a.b();
                        if (h5) {
                            int i9 = a6 > numColumns2 ? 0 : d6;
                            int width = numColumns > a5 ? getWidth() : d5;
                            i5 = i9;
                            i6 = width;
                        } else {
                            i5 = numColumns > a5 ? 0 : d5;
                            i6 = a6 > numColumns2 ? getWidth() : d6;
                        }
                        canvas.drawRect(i5, top, i6, bottom, c1432b.f17407h);
                        itemId++;
                        materialCalendarGridView = this;
                        adapter = pVar;
                        it = it2;
                    }
                    materialCalendarGridView = this;
                    max = i7;
                    min = i8;
                }
            }
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    protected void onFocusChanged(boolean z5, int i5, Rect rect) {
        if (z5) {
            a(i5, rect);
        } else {
            super.onFocusChanged(false, i5, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i5, KeyEvent keyEvent) {
        if (!super.onKeyDown(i5, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= getAdapter().b()) {
            return true;
        }
        if (19 != i5) {
            return false;
        }
        setSelection(getAdapter().b());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i5, int i6) {
        if (!this.f17363b) {
            super.onMeasure(i5, i6);
            return;
        }
        super.onMeasure(i5, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public void setSelection(int i5) {
        if (i5 < getAdapter().b()) {
            super.setSelection(getAdapter().b());
        } else {
            super.setSelection(i5);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        this.f17362a = A.r();
        if (n.n2(getContext())) {
            setNextFocusLeftId(w4.e.f23420a);
            setNextFocusRightId(w4.e.f23423d);
        }
        this.f17363b = n.p2(getContext());
        X.o0(this, new a());
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof p)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), p.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter);
    }
}
