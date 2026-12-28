package com.google.android.material.timepicker;

import W.X;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.r;
import com.google.android.material.internal.v;
import com.google.android.material.textfield.TextInputLayout;
import w4.g;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class ChipTextInputComboView extends FrameLayout implements Checkable {

    /* renamed from: a, reason: collision with root package name */
    private final Chip f18054a;

    /* renamed from: b, reason: collision with root package name */
    private final TextInputLayout f18055b;

    /* renamed from: c, reason: collision with root package name */
    private final EditText f18056c;

    /* renamed from: d, reason: collision with root package name */
    private TextWatcher f18057d;

    /* renamed from: e, reason: collision with root package name */
    private TextView f18058e;

    private class b extends r {
        private b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable)) {
                ChipTextInputComboView.this.f18054a.setText(ChipTextInputComboView.this.c("00"));
                return;
            }
            String c5 = ChipTextInputComboView.this.c(editable);
            Chip chip = ChipTextInputComboView.this.f18054a;
            if (TextUtils.isEmpty(c5)) {
                c5 = ChipTextInputComboView.this.c("00");
            }
            chip.setText(c5);
        }
    }

    public ChipTextInputComboView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c(CharSequence charSequence) {
        return TimeModel.i(getResources(), charSequence);
    }

    private void d() {
        LocaleList locales;
        if (Build.VERSION.SDK_INT >= 24) {
            locales = getContext().getResources().getConfiguration().getLocales();
            this.f18056c.setImeHintLocales(locales);
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f18054a.isChecked();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        d();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z5) {
        this.f18054a.setChecked(z5);
        this.f18056c.setVisibility(z5 ? 0 : 4);
        this.f18054a.setVisibility(z5 ? 8 : 0);
        if (isChecked()) {
            v.k(this.f18056c, false);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f18054a.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setTag(int i5, Object obj) {
        this.f18054a.setTag(i5, obj);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        this.f18054a.toggle();
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        LayoutInflater from = LayoutInflater.from(context);
        Chip chip = (Chip) from.inflate(g.f23454g, (ViewGroup) this, false);
        this.f18054a = chip;
        chip.setAccessibilityClassName("android.view.View");
        TextInputLayout textInputLayout = (TextInputLayout) from.inflate(g.f23455h, (ViewGroup) this, false);
        this.f18055b = textInputLayout;
        EditText editText = textInputLayout.getEditText();
        this.f18056c = editText;
        editText.setVisibility(4);
        b bVar = new b();
        this.f18057d = bVar;
        editText.addTextChangedListener(bVar);
        d();
        addView(chip);
        addView(textInputLayout);
        this.f18058e = (TextView) findViewById(w4.e.f23433n);
        editText.setId(X.m());
        X.A0(this.f18058e, editText.getId());
        editText.setSaveEnabled(false);
        editText.setLongClickable(false);
    }
}
