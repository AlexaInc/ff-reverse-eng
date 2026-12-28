package com.google.android.material.datepicker;

import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Locale;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class k extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    private static final int f17422d;

    /* renamed from: a, reason: collision with root package name */
    private final Calendar f17423a;

    /* renamed from: b, reason: collision with root package name */
    private final int f17424b;

    /* renamed from: c, reason: collision with root package name */
    private final int f17425c;

    static {
        f17422d = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public k() {
        Calendar r5 = A.r();
        this.f17423a = r5;
        this.f17424b = r5.getMaximum(7);
        this.f17425c = r5.getFirstDayOfWeek();
    }

    private int b(int i5) {
        int i6 = i5 + this.f17425c;
        int i7 = this.f17424b;
        return i6 > i7 ? i6 - i7 : i6;
    }

    @Override // android.widget.Adapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer getItem(int i5) {
        if (i5 >= this.f17424b) {
            return null;
        }
        return Integer.valueOf(b(i5));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f17424b;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i5) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i5, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(w4.g.f23459l, viewGroup, false);
        }
        this.f17423a.set(7, b(i5));
        textView.setText(this.f17423a.getDisplayName(7, f17422d, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(w4.h.f23498q), this.f17423a.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    public k(int i5) {
        Calendar r5 = A.r();
        this.f17423a = r5;
        this.f17424b = r5.getMaximum(7);
        this.f17425c = i5;
    }
}
