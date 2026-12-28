package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import w4.AbstractC2443a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class SingleDateSelector implements DateSelector<Long> {
    public static final Parcelable.Creator<SingleDateSelector> CREATOR = new b();

    /* renamed from: a, reason: collision with root package name */
    private CharSequence f17388a;

    /* renamed from: b, reason: collision with root package name */
    private Long f17389b;

    /* renamed from: c, reason: collision with root package name */
    private SimpleDateFormat f17390c;

    class a extends e {

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ r f17391i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ TextInputLayout f17392j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, r rVar, TextInputLayout textInputLayout2) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.f17391i = rVar;
            this.f17392j = textInputLayout2;
        }

        @Override // com.google.android.material.datepicker.e
        void d() {
            SingleDateSelector.this.f17388a = this.f17392j.getError();
            this.f17391i.a();
        }

        @Override // com.google.android.material.datepicker.e
        void e(Long l5) {
            if (l5 == null) {
                SingleDateSelector.this.n();
            } else {
                SingleDateSelector.this.p2(l5.longValue());
            }
            SingleDateSelector.this.f17388a = null;
            this.f17391i.b(SingleDateSelector.this.W1());
        }
    }

    class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SingleDateSelector createFromParcel(Parcel parcel) {
            SingleDateSelector singleDateSelector = new SingleDateSelector();
            singleDateSelector.f17389b = (Long) parcel.readValue(Long.class.getClassLoader());
            return singleDateSelector;
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SingleDateSelector[] newArray(int i5) {
            return new SingleDateSelector[i5];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        this.f17389b = null;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public String L(Context context) {
        Resources resources = context.getResources();
        Long l5 = this.f17389b;
        if (l5 == null) {
            return resources.getString(w4.h.f23497p);
        }
        return resources.getString(w4.h.f23496o, j.m(l5.longValue()));
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public Collection M1() {
        ArrayList arrayList = new ArrayList();
        Long l5 = this.f17389b;
        if (l5 != null) {
            arrayList.add(l5);
        }
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public Collection Q() {
        return new ArrayList();
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public View T0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints calendarConstraints, r rVar) {
        View inflate = layoutInflater.inflate(w4.g.f23466s, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) inflate.findViewById(w4.e.f23404D);
        EditText editText = textInputLayout.getEditText();
        if (com.google.android.material.internal.e.b()) {
            editText.setInputType(17);
        }
        SimpleDateFormat simpleDateFormat = this.f17390c;
        boolean z5 = simpleDateFormat != null;
        if (!z5) {
            simpleDateFormat = A.g();
        }
        SimpleDateFormat simpleDateFormat2 = simpleDateFormat;
        String pattern = z5 ? simpleDateFormat2.toPattern() : A.h(inflate.getResources(), simpleDateFormat2);
        textInputLayout.setPlaceholderText(pattern);
        Long l5 = this.f17389b;
        if (l5 != null) {
            editText.setText(simpleDateFormat2.format(l5));
        }
        editText.addTextChangedListener(new a(pattern, simpleDateFormat2, textInputLayout, calendarConstraints, rVar, textInputLayout));
        h.c(editText);
        return inflate;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public String k1(Context context) {
        Resources resources = context.getResources();
        Long l5 = this.f17389b;
        return resources.getString(w4.h.f23494m, l5 == null ? resources.getString(w4.h.f23495n) : j.m(l5.longValue()));
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public Long W1() {
        return this.f17389b;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public int p1(Context context) {
        return J4.b.d(context, AbstractC2443a.f23326w, n.class.getCanonicalName());
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public void p2(long j5) {
        this.f17389b = Long.valueOf(j5);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeValue(this.f17389b);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public boolean z1() {
        return this.f17389b != null;
    }
}
