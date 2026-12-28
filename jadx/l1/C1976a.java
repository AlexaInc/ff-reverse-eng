package l1;

import android.content.Context;
import com.appff.haptic.base.Utils;
import com.beetalk.sdk.X;
import com.beetalk.sdk.deviceId.h;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* renamed from: l1.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1976a {

    @SerializedName("ad_aaid")
    @NotNull
    private final String adAAID;

    @SerializedName("android_id")
    @NotNull
    private final String androidId;

    @SerializedName("android_version_release")
    @NotNull
    private final String androidReleaseVersion;

    @SerializedName("android_version_sdk")
    @NotNull
    private final String androidSdkVersion;

    @SerializedName("brand")
    @NotNull
    private final String brand;

    @SerializedName("build_date")
    @NotNull
    private final String buildDate;

    @SerializedName("build_display")
    @NotNull
    private final String buildDisplay;

    @SerializedName("build_id")
    @NotNull
    private final String buildId;

    @SerializedName("cpu_abis")
    @NotNull
    private final String cpuABIs;

    @SerializedName("drm_id")
    @NotNull
    private final String drmID;

    @SerializedName("drm_vendor")
    @NotNull
    private final String drmVendor;

    @SerializedName("fingerprint")
    @NotNull
    private final String fingerprint;

    @SerializedName("gcbooster_uuid")
    @NotNull
    private final String gcboosterUUID;

    @SerializedName("hardware")
    @NotNull
    private final String hardware;

    @SerializedName("imei")
    @NotNull
    private final String imei;

    @SerializedName("model")
    @NotNull
    private final String model;

    @SerializedName("key_mqs_uuid")
    @NotNull
    private final String mqsUUID;

    @SerializedName("product_name")
    @NotNull
    private final String productName;

    @SerializedName("random_uuid")
    @NotNull
    private final String randomUUID;

    @SerializedName("soc_manufacturer")
    @NotNull
    private final String socManufacturer;

    @SerializedName("soc_model")
    @NotNull
    private final String socModel;

    public C1976a() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    public C1976a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, @NotNull String str12, @NotNull String str13, @NotNull String str14) {
        Intrinsics.checkNotNullParameter(str, "randomUUID");
        Intrinsics.checkNotNullParameter(str2, "fingerprint");
        Intrinsics.checkNotNullParameter(str3, "androidReleaseVersion");
        Intrinsics.checkNotNullParameter(str4, "androidSdkVersion");
        Intrinsics.checkNotNullParameter(str5, "model");
        Intrinsics.checkNotNullParameter(str6, "brand");
        Intrinsics.checkNotNullParameter(str7, "productName");
        Intrinsics.checkNotNullParameter(str8, "buildDate");
        Intrinsics.checkNotNullParameter(str9, "buildId");
        Intrinsics.checkNotNullParameter(str10, "buildDisplay");
        Intrinsics.checkNotNullParameter(str11, "cpuABIs");
        Intrinsics.checkNotNullParameter(str12, "socManufacturer");
        Intrinsics.checkNotNullParameter(str13, "socModel");
        Intrinsics.checkNotNullParameter(str14, "hardware");
        this.randomUUID = str;
        this.fingerprint = str2;
        this.androidReleaseVersion = str3;
        this.androidSdkVersion = str4;
        this.model = str5;
        this.brand = str6;
        this.productName = str7;
        this.buildDate = str8;
        this.buildId = str9;
        this.buildDisplay = str10;
        this.cpuABIs = str11;
        this.socManufacturer = str12;
        this.socModel = str13;
        this.hardware = str14;
        Context M5 = X.M();
        com.beetalk.sdk.deviceId.c cVar = com.beetalk.sdk.deviceId.c.f10217a;
        Intrinsics.c(M5);
        this.androidId = cVar.b(M5);
        this.gcboosterUUID = cVar.l(M5);
        this.mqsUUID = cVar.o(M5);
        this.adAAID = cVar.a(M5);
        this.imei = cVar.n(M5);
        h hVar = new h();
        try {
            this.drmID = hVar.c();
            this.drmVendor = hVar.d();
            Unit unit = Unit.a;
            D7.a.a(hVar, (Throwable) null);
        } finally {
        }
    }

    public /* synthetic */ C1976a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? com.beetalk.sdk.deviceId.c.f10217a.q() : str, (i5 & 2) != 0 ? com.beetalk.sdk.deviceId.c.f10217a.k() : str2, (i5 & 4) != 0 ? com.beetalk.sdk.deviceId.c.f10217a.c() : str3, (i5 & 8) != 0 ? String.valueOf(com.beetalk.sdk.deviceId.c.f10217a.d()) : str4, (i5 & 16) != 0 ? com.beetalk.sdk.deviceId.c.f10217a.j() : str5, (i5 & 32) != 0 ? com.beetalk.sdk.deviceId.c.f10217a.e() : str6, (i5 & 64) != 0 ? com.beetalk.sdk.deviceId.c.f10217a.p() : str7, (i5 & 128) != 0 ? String.valueOf(com.beetalk.sdk.deviceId.c.f10217a.f()) : str8, (i5 & 256) != 0 ? com.beetalk.sdk.deviceId.c.f10217a.h() : str9, (i5 & 512) != 0 ? com.beetalk.sdk.deviceId.c.f10217a.g() : str10, (i5 & 1024) != 0 ? com.beetalk.sdk.deviceId.c.f10217a.i() : str11, (i5 & 2048) != 0 ? com.beetalk.sdk.deviceId.c.f10217a.s() : str12, (i5 & Utils.CONTINUOUS_EVENT) != 0 ? com.beetalk.sdk.deviceId.c.f10217a.t() : str13, (i5 & 8192) != 0 ? com.beetalk.sdk.deviceId.c.f10217a.m() : str14);
    }
}
