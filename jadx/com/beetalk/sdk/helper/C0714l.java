package com.beetalk.sdk.helper;

import android.os.Build;
import kotlin.Metadata;

@Metadata
/* renamed from: com.beetalk.sdk.helper.l, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0714l {

    /* renamed from: a, reason: collision with root package name */
    public static final C0714l f10287a = new C0714l();

    @Metadata
    /* renamed from: com.beetalk.sdk.helper.l$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final a f10288a = new a();

        private a() {
        }

        public final int a() {
            return Build.VERSION.SDK_INT;
        }

        public final boolean b() {
            return a() >= 26;
        }
    }

    private C0714l() {
    }
}
