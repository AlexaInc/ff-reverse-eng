package com.appsflyer;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ int a(double d9) {
        long doubleToLongBits = java.lang.Double.doubleToLongBits(d9);
        return (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
    }
}
