package com.gamesafe.ano;

import android.widget.SeekBar;
import android.widget.TextView;
import java.util.Locale;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class f implements SeekBar.OnSeekBarChangeListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ TextView f11584a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ d f11585b;

    f(d dVar, TextView textView) {
        this.f11585b = dVar;
        this.f11584a = textView;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i5, boolean z5) {
        String str;
        TextView textView = this.f11584a;
        Locale locale = Locale.ENGLISH;
        str = this.f11585b.f11577e;
        textView.setText(String.format(locale, "%s%d", str, Integer.valueOf(i5)));
        this.f11585b.f11580h = i5;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        int i5;
        Locale locale = Locale.ENGLISH;
        String a5 = a.a("VyyVijOjpxcZqzio:xvko_kmjx=%y");
        i5 = this.f11585b.f11580h;
        AnoSdk.ioctl(String.format(locale, a5, Integer.valueOf(i5)));
        seekBar.setProgress(0);
    }
}
