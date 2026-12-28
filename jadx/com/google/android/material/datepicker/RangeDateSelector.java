package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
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
import w4.AbstractC2445c;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class RangeDateSelector implements DateSelector<V.c> {
    public static final Parcelable.Creator<RangeDateSelector> CREATOR = new c();

    /* renamed from: a, reason: collision with root package name */
    private CharSequence f17372a;

    /* renamed from: b, reason: collision with root package name */
    private String f17373b;

    /* renamed from: c, reason: collision with root package name */
    private final String f17374c = " ";

    /* renamed from: d, reason: collision with root package name */
    private Long f17375d = null;

    /* renamed from: e, reason: collision with root package name */
    private Long f17376e = null;

    /* renamed from: f, reason: collision with root package name */
    private Long f17377f = null;

    /* renamed from: g, reason: collision with root package name */
    private Long f17378g = null;

    /* renamed from: h, reason: collision with root package name */
    private SimpleDateFormat f17379h;

    class a extends e {

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ TextInputLayout f17380i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ TextInputLayout f17381j;

        /* renamed from: k, reason: collision with root package name */
        final /* synthetic */ r f17382k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, r rVar) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.f17380i = textInputLayout2;
            this.f17381j = textInputLayout3;
            this.f17382k = rVar;
        }

        @Override // com.google.android.material.datepicker.e
        void d() {
            RangeDateSelector.this.f17377f = null;
            RangeDateSelector.this.y(this.f17380i, this.f17381j, this.f17382k);
        }

        @Override // com.google.android.material.datepicker.e
        void e(Long l5) {
            RangeDateSelector.this.f17377f = l5;
            RangeDateSelector.this.y(this.f17380i, this.f17381j, this.f17382k);
        }
    }

    class b extends e {

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ TextInputLayout f17384i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ TextInputLayout f17385j;

        /* renamed from: k, reason: collision with root package name */
        final /* synthetic */ r f17386k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, r rVar) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.f17384i = textInputLayout2;
            this.f17385j = textInputLayout3;
            this.f17386k = rVar;
        }

        @Override // com.google.android.material.datepicker.e
        void d() {
            RangeDateSelector.this.f17378g = null;
            RangeDateSelector.this.y(this.f17384i, this.f17385j, this.f17386k);
        }

        @Override // com.google.android.material.datepicker.e
        void e(Long l5) {
            RangeDateSelector.this.f17378g = l5;
            RangeDateSelector.this.y(this.f17384i, this.f17385j, this.f17386k);
        }
    }

    class c implements Parcelable.Creator {
        c() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RangeDateSelector createFromParcel(Parcel parcel) {
            RangeDateSelector rangeDateSelector = new RangeDateSelector();
            rangeDateSelector.f17375d = (Long) parcel.readValue(Long.class.getClassLoader());
            rangeDateSelector.f17376e = (Long) parcel.readValue(Long.class.getClassLoader());
            return rangeDateSelector;
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RangeDateSelector[] newArray(int i5) {
            return new RangeDateSelector[i5];
        }
    }

    private void p(TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        if (textInputLayout.getError() != null && this.f17373b.contentEquals(textInputLayout.getError())) {
            textInputLayout.setError(null);
        }
        if (textInputLayout2.getError() == null || !" ".contentEquals(textInputLayout2.getError())) {
            return;
        }
        textInputLayout2.setError(null);
    }

    private boolean r(long j5, long j6) {
        return j5 <= j6;
    }

    private void v(TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        textInputLayout.setError(this.f17373b);
        textInputLayout2.setError(" ");
    }

    private void w(TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        if (!TextUtils.isEmpty(textInputLayout.getError())) {
            this.f17372a = textInputLayout.getError();
        } else if (TextUtils.isEmpty(textInputLayout2.getError())) {
            this.f17372a = null;
        } else {
            this.f17372a = textInputLayout2.getError();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(TextInputLayout textInputLayout, TextInputLayout textInputLayout2, r rVar) {
        Long l5 = this.f17377f;
        if (l5 == null || this.f17378g == null) {
            p(textInputLayout, textInputLayout2);
            rVar.a();
        } else if (r(l5.longValue(), this.f17378g.longValue())) {
            this.f17375d = this.f17377f;
            this.f17376e = this.f17378g;
            rVar.b(W1());
        } else {
            v(textInputLayout, textInputLayout2);
            rVar.a();
        }
        w(textInputLayout, textInputLayout2);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public String L(Context context) {
        Resources resources = context.getResources();
        Long l5 = this.f17375d;
        if (l5 == null && this.f17376e == null) {
            return resources.getString(w4.h.f23470C);
        }
        Long l6 = this.f17376e;
        if (l6 == null) {
            return resources.getString(w4.h.f23468A, j.c(l5.longValue()));
        }
        if (l5 == null) {
            return resources.getString(w4.h.f23507z, j.c(l6.longValue()));
        }
        V.c a5 = j.a(l5, l6);
        return resources.getString(w4.h.f23469B, a5.f2903a, a5.f2904b);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public Collection M1() {
        ArrayList arrayList = new ArrayList();
        Long l5 = this.f17375d;
        if (l5 != null) {
            arrayList.add(l5);
        }
        Long l6 = this.f17376e;
        if (l6 != null) {
            arrayList.add(l6);
        }
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public Collection Q() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new V.c(this.f17375d, this.f17376e));
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public View T0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints calendarConstraints, r rVar) {
        View inflate = layoutInflater.inflate(w4.g.f23467t, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) inflate.findViewById(w4.e.f23406F);
        TextInputLayout textInputLayout2 = (TextInputLayout) inflate.findViewById(w4.e.f23405E);
        EditText editText = textInputLayout.getEditText();
        EditText editText2 = textInputLayout2.getEditText();
        if (com.google.android.material.internal.e.b()) {
            editText.setInputType(17);
            editText2.setInputType(17);
        }
        this.f17373b = inflate.getResources().getString(w4.h.f23503v);
        SimpleDateFormat simpleDateFormat = this.f17379h;
        boolean z5 = simpleDateFormat != null;
        if (!z5) {
            simpleDateFormat = A.g();
        }
        SimpleDateFormat simpleDateFormat2 = simpleDateFormat;
        Long l5 = this.f17375d;
        if (l5 != null) {
            editText.setText(simpleDateFormat2.format(l5));
            this.f17377f = this.f17375d;
        }
        Long l6 = this.f17376e;
        if (l6 != null) {
            editText2.setText(simpleDateFormat2.format(l6));
            this.f17378g = this.f17376e;
        }
        String pattern = z5 ? simpleDateFormat2.toPattern() : A.h(inflate.getResources(), simpleDateFormat2);
        textInputLayout.setPlaceholderText(pattern);
        textInputLayout2.setPlaceholderText(pattern);
        editText.addTextChangedListener(new a(pattern, simpleDateFormat2, textInputLayout, calendarConstraints, textInputLayout, textInputLayout2, rVar));
        editText2.addTextChangedListener(new b(pattern, simpleDateFormat2, textInputLayout2, calendarConstraints, textInputLayout, textInputLayout2, rVar));
        h.c(editText, editText2);
        return inflate;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public String k1(Context context) {
        Resources resources = context.getResources();
        V.c a5 = j.a(this.f17375d, this.f17376e);
        Object obj = a5.f2903a;
        String string = obj == null ? resources.getString(w4.h.f23495n) : (String) obj;
        Object obj2 = a5.f2904b;
        return resources.getString(w4.h.f23493l, string, obj2 == null ? resources.getString(w4.h.f23495n) : (String) obj2);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public int p1(Context context) {
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        return J4.b.d(context, Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) > resources.getDimensionPixelSize(AbstractC2445c.f23350O) ? AbstractC2443a.f23326w : AbstractC2443a.f23324u, n.class.getCanonicalName());
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public void p2(long j5) {
        Long l5 = this.f17375d;
        if (l5 == null) {
            this.f17375d = Long.valueOf(j5);
        } else if (this.f17376e == null && r(l5.longValue(), j5)) {
            this.f17376e = Long.valueOf(j5);
        } else {
            this.f17376e = null;
            this.f17375d = Long.valueOf(j5);
        }
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public V.c W1() {
        return new V.c(this.f17375d, this.f17376e);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeValue(this.f17375d);
        parcel.writeValue(this.f17376e);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public boolean z1() {
        Long l5 = this.f17375d;
        return (l5 == null || this.f17376e == null || !r(l5.longValue(), this.f17376e.longValue())) ? false : true;
    }
}
