package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AFh1mSDK extends com.appsflyer.internal.AFh1jSDK {
    private final boolean equals;
    private final boolean toString;

    AFh1mSDK() {
        this(null, null, null);
    }

    protected AFh1mSDK(java.lang.String str, java.lang.Boolean bool, java.lang.Boolean bool2) {
        super(str, null, java.lang.Boolean.valueOf(bool2 != null ? bool2.booleanValue() : false));
        this.equals = bool != null ? bool.booleanValue() : true;
        this.toString = true;
    }
}
