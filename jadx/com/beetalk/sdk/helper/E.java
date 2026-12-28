package com.beetalk.sdk.helper;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.TimeZone;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class E {

    /* renamed from: b, reason: collision with root package name */
    private static volatile E f10266b;

    /* renamed from: a, reason: collision with root package name */
    private HashMap f10267a;

    private String a(Context context) {
        if (context == null) {
            return "";
        }
        String[] split = TimeZone.getDefault().getID().toLowerCase().split("/");
        return split.length == 2 ? (String) d(context).get(split[1]) : "";
    }

    public static E b() {
        if (f10266b == null) {
            synchronized (E.class) {
                try {
                    if (f10266b == null) {
                        f10266b = new E();
                    }
                } finally {
                }
            }
        }
        return f10266b;
    }

    private HashMap d(Context context) {
        if (this.f10267a == null) {
            String[] stringArray = context.getResources().getStringArray(Q2.a.f2102a);
            this.f10267a = new HashMap();
            for (String str : stringArray) {
                String[] split = str.split(":");
                this.f10267a.put(split[0], split[1]);
            }
        }
        return this.f10267a;
    }

    public String c(Context context) {
        if (context == null) {
            return "";
        }
        String g5 = A.g(context);
        return !TextUtils.isEmpty(g5) ? g5 : a(context);
    }
}
