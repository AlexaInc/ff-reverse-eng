package com.google.android.material.datepicker;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import com.google.android.material.textfield.TextInputLayout;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Date;
import java.util.Locale;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class e extends com.google.android.material.internal.r {

    /* renamed from: a, reason: collision with root package name */
    private final TextInputLayout f17412a;

    /* renamed from: b, reason: collision with root package name */
    private final String f17413b;

    /* renamed from: c, reason: collision with root package name */
    private final DateFormat f17414c;

    /* renamed from: d, reason: collision with root package name */
    private final CalendarConstraints f17415d;

    /* renamed from: e, reason: collision with root package name */
    private final String f17416e;

    /* renamed from: f, reason: collision with root package name */
    private final Runnable f17417f;

    /* renamed from: g, reason: collision with root package name */
    private Runnable f17418g;

    /* renamed from: h, reason: collision with root package name */
    private int f17419h = 0;

    e(final String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints) {
        this.f17413b = str;
        this.f17414c = dateFormat;
        this.f17412a = textInputLayout;
        this.f17415d = calendarConstraints;
        this.f17416e = textInputLayout.getContext().getString(w4.h.f23506y);
        this.f17417f = new Runnable() { // from class: com.google.android.material.datepicker.c
            @Override // java.lang.Runnable
            public final void run() {
                e.b(e.this, str);
            }
        };
    }

    public static /* synthetic */ void a(e eVar, long j5) {
        eVar.getClass();
        eVar.f17412a.setError(String.format(eVar.f17416e, eVar.g(j.c(j5))));
        eVar.d();
    }

    public static /* synthetic */ void b(e eVar, String str) {
        TextInputLayout textInputLayout = eVar.f17412a;
        DateFormat dateFormat = eVar.f17414c;
        Context context = textInputLayout.getContext();
        textInputLayout.setError(context.getString(w4.h.f23500s) + "\n" + String.format(context.getString(w4.h.f23502u), eVar.g(str)) + "\n" + String.format(context.getString(w4.h.f23501t), eVar.g(dateFormat.format(new Date(A.p().getTimeInMillis())))));
        eVar.d();
    }

    private Runnable c(final long j5) {
        return new Runnable() { // from class: com.google.android.material.datepicker.d
            @Override // java.lang.Runnable
            public final void run() {
                e.a(e.this, j5);
            }
        };
    }

    private String g(String str) {
        return str.replace(' ', (char) 160);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (!Locale.getDefault().getLanguage().equals(Locale.KOREAN.getLanguage()) && editable.length() != 0 && editable.length() < this.f17413b.length() && editable.length() >= this.f17419h) {
            char charAt = this.f17413b.charAt(editable.length());
            if (Character.isLetterOrDigit(charAt)) {
                return;
            }
            editable.append(charAt);
        }
    }

    @Override // com.google.android.material.internal.r, android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
        this.f17419h = charSequence.length();
    }

    abstract void d();

    abstract void e(Long l5);

    public void f(View view, Runnable runnable) {
        view.post(runnable);
    }

    @Override // com.google.android.material.internal.r, android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
        this.f17412a.removeCallbacks(this.f17417f);
        this.f17412a.removeCallbacks(this.f17418g);
        this.f17412a.setError(null);
        e(null);
        if (TextUtils.isEmpty(charSequence) || charSequence.length() < this.f17413b.length()) {
            return;
        }
        try {
            Date parse = this.f17414c.parse(charSequence.toString());
            this.f17412a.setError(null);
            long time = parse.getTime();
            if (this.f17415d.q().v1(time) && this.f17415d.C(time)) {
                e(Long.valueOf(parse.getTime()));
                return;
            }
            Runnable c5 = c(time);
            this.f17418g = c5;
            f(this.f17412a, c5);
        } catch (ParseException unused) {
            f(this.f17412a, this.f17417f);
        }
    }
}
