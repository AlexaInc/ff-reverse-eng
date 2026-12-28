package com.google.android.gms.measurement.internal;

import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.measurement.internal.y, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1413y extends AbstractC1396v3 {

    /* renamed from: c, reason: collision with root package name */
    private long f16680c;

    /* renamed from: d, reason: collision with root package name */
    private String f16681d;

    C1413y(X2 x22) {
        super(x22);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1396v3
    protected final boolean j() {
        Calendar calendar = Calendar.getInstance();
        this.f16680c = TimeUnit.MINUTES.convert(calendar.get(15) + calendar.get(16), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        this.f16681d = language.toLowerCase(locale2) + "-" + locale.getCountry().toLowerCase(locale2);
        return false;
    }

    public final long o() {
        k();
        return this.f16680c;
    }

    public final String p() {
        k();
        return this.f16681d;
    }
}
