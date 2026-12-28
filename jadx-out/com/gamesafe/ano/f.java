package com.gamesafe.ano;

/* loaded from: /home/user/ff_apk/classes.dex */
class f implements android.widget.SeekBar.OnSeekBarChangeListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ android.widget.TextView f14667a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.gamesafe.ano.d f14668b;

    f(com.gamesafe.ano.d dVar, android.widget.TextView textView) {
        this.f14668b = dVar;
        this.f14667a = textView;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(android.widget.SeekBar seekBar, int i9, boolean z9) {
        java.lang.String str;
        android.widget.TextView textView = this.f14667a;
        java.util.Locale locale = java.util.Locale.ENGLISH;
        str = this.f14668b.f14660e;
        textView.setText(java.lang.String.format(locale, "%s%d", str, java.lang.Integer.valueOf(i9)));
        this.f14668b.f14663h = i9;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(android.widget.SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(android.widget.SeekBar seekBar) {
        int i9;
        java.util.Locale locale = java.util.Locale.ENGLISH;
        java.lang.String a9 = com.gamesafe.ano.a.a("VyyVijOjpxcZqzio:xvko_kmjx=%y");
        i9 = this.f14668b.f14663h;
        com.gamesafe.ano.AnoSdk.ioctl(java.lang.String.format(locale, a9, java.lang.Integer.valueOf(i9)));
        seekBar.setProgress(0);
    }
}
