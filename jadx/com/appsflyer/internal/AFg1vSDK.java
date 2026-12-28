package com.appsflyer.internal;

import android.content.Context;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public interface AFg1vSDK {

    @NotNull
    public static final AFa1tSDK AFa1tSDK = AFa1tSDK.getRevenue;

    public static final class AFa1tSDK {
        static final /* synthetic */ AFa1tSDK getRevenue = new AFa1tSDK();

        private AFa1tSDK() {
        }
    }

    @NotNull
    Map<String, String> getMediationNetwork(@NotNull Context context);
}
