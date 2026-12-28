package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.i, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1337i implements com.google.android.gms.internal.measurement.InterfaceC1407q {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.Double f17747a;

    public C1337i(java.lang.Double d9) {
        if (d9 == null) {
            this.f17747a = java.lang.Double.valueOf(Double.NaN);
        } else {
            this.f17747a = d9;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final com.google.android.gms.internal.measurement.InterfaceC1407q c() {
        return new com.google.android.gms.internal.measurement.C1337i(this.f17747a);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final java.lang.Double d() {
        return this.f17747a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final java.lang.Boolean e() {
        java.lang.Double d9 = this.f17747a;
        boolean z9 = false;
        if (!java.lang.Double.isNaN(d9.doubleValue()) && d9.doubleValue() != 0.0d) {
            z9 = true;
        }
        return java.lang.Boolean.valueOf(z9);
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof com.google.android.gms.internal.measurement.C1337i) {
            return this.f17747a.equals(((com.google.android.gms.internal.measurement.C1337i) obj).f17747a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final java.lang.String g() {
        java.lang.Double d9 = this.f17747a;
        if (java.lang.Double.isNaN(d9.doubleValue())) {
            return "NaN";
        }
        if (java.lang.Double.isInfinite(d9.doubleValue())) {
            return d9.doubleValue() > 0.0d ? "Infinity" : "-Infinity";
        }
        java.math.BigDecimal valueOf = java.math.BigDecimal.valueOf(d9.doubleValue());
        java.math.BigDecimal bigDecimal = valueOf.signum() == 0 ? new java.math.BigDecimal(java.math.BigInteger.ZERO, 0) : M2.t.a(valueOf);
        java.text.DecimalFormat decimalFormat = new java.text.DecimalFormat("0E0");
        decimalFormat.setRoundingMode(java.math.RoundingMode.HALF_UP);
        decimalFormat.setMinimumFractionDigits((bigDecimal.scale() > 0 ? bigDecimal.precision() : bigDecimal.scale()) - 1);
        java.lang.String format = decimalFormat.format(bigDecimal);
        int indexOf = format.indexOf("E");
        if (indexOf <= 0) {
            return format;
        }
        int parseInt = java.lang.Integer.parseInt(format.substring(indexOf + 1));
        return ((parseInt >= 0 || parseInt <= -7) && (parseInt < 0 || parseInt >= 21)) ? format.replace("E-", "e-").replace("E", "e+") : bigDecimal.toPlainString();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final com.google.android.gms.internal.measurement.InterfaceC1407q h(java.lang.String str, com.google.android.gms.internal.measurement.X1 x12, java.util.List list) {
        if ("toString".equals(str)) {
            return new com.google.android.gms.internal.measurement.C1438u(g());
        }
        throw new java.lang.IllegalArgumentException(java.lang.String.format("%s.%s is not a function.", g(), str));
    }

    public final int hashCode() {
        return this.f17747a.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1407q
    public final java.util.Iterator l() {
        return null;
    }

    public final java.lang.String toString() {
        return g();
    }
}
