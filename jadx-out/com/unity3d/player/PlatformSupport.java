package com.unity3d.player;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class PlatformSupport {
    static final boolean MARSHMALLOW_SUPPORT;
    static final boolean NOUGAT_SUPPORT;
    static final boolean PIE_SUPPORT;
    static final boolean RED_VELVET_CAKE_SUPPORT;
    static final boolean SNOW_CONE_SUPPORT;
    static final boolean TIRAMISU_SUPPORT;
    static final boolean UPSIDE_DOWN_CAKE_SUPPORT;
    static final boolean VANILLA_ICE_CREAM_SUPPORT;

    static {
        int i9 = android.os.Build.VERSION.SDK_INT;
        MARSHMALLOW_SUPPORT = i9 >= 23;
        NOUGAT_SUPPORT = i9 >= 24;
        PIE_SUPPORT = i9 >= 28;
        RED_VELVET_CAKE_SUPPORT = i9 >= 30;
        SNOW_CONE_SUPPORT = i9 >= 31;
        TIRAMISU_SUPPORT = i9 >= 33;
        UPSIDE_DOWN_CAKE_SUPPORT = i9 >= 34;
        VANILLA_ICE_CREAM_SUPPORT = i9 >= 35;
    }
}
