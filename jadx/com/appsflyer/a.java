package com.appsflyer;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ int a(double d5) {
        long doubleToLongBits = Double.doubleToLongBits(d5);
        return (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
    }
}
