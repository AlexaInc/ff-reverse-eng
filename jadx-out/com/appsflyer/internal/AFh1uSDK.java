package com.appsflyer.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public enum AFh1uSDK {
    application,
    activity,
    other;

    public static com.appsflyer.internal.AFh1uSDK getRevenue(android.content.Context context) {
        return context instanceof android.app.Activity ? activity : context instanceof android.app.Application ? application : other;
    }
}
