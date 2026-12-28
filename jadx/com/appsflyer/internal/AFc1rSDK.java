package com.appsflyer.internal;

import android.content.Context;
import android.util.Base64;
import com.appsflyer.AFLogger;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AFc1rSDK implements AFc1uSDK {

    @NotNull
    private final AFc1sSDK AFAdRevenueData;

    @NotNull
    private final AFc1oSDK getCurrencyIso4217Code;

    @NotNull
    private final AFc1gSDK getMediationNetwork;

    @NotNull
    private final Map<String, Integer> getRevenue;

    public AFc1rSDK(@NotNull AFc1gSDK aFc1gSDK, @NotNull AFc1oSDK aFc1oSDK) {
        Intrinsics.checkNotNullParameter(aFc1gSDK, "");
        Intrinsics.checkNotNullParameter(aFc1oSDK, "");
        this.getMediationNetwork = aFc1gSDK;
        this.getCurrencyIso4217Code = aFc1oSDK;
        this.AFAdRevenueData = new AFc1sSDK(CollectionsKt.n(new AFc1vSDK[]{new AFc1vSDK("ConversionsCache", CollectionsKt.e(AFe1mSDK.CONVERSION), 1), new AFc1vSDK("AttrCache", CollectionsKt.e(AFe1mSDK.ATTR), 1), new AFc1vSDK("OtherCache", CollectionsKt.n(new AFe1mSDK[]{AFe1mSDK.LAUNCH, AFe1mSDK.INAPP, AFe1mSDK.ADREVENUE, AFe1mSDK.ARS_VALIDATE, AFe1mSDK.PURCHASE_VALIDATE, AFe1mSDK.MANUAL_PURCHASE_VALIDATION, AFe1mSDK.SDK_SERVICES}), 40)}));
        this.getRevenue = kotlin.collections.F.m(new Pair[]{s7.u.a("ConversionsCache", 0), s7.u.a("AttrCache", 0), s7.u.a("OtherCache", 0)});
    }

    private final void AFAdRevenueData() {
        for (AFc1vSDK aFc1vSDK : this.AFAdRevenueData.getCurrencyIso4217Code) {
            String str = aFc1vSDK.getCurrencyIso4217Code;
            Context context = this.getMediationNetwork.getRevenue;
            Intrinsics.c(context);
            File file = new File(new File(context.getFilesDir(), "AFRequestCache"), str);
            if (file.exists()) {
                Map<String, Integer> map = this.getRevenue;
                String str2 = aFc1vSDK.getCurrencyIso4217Code;
                File[] listFiles = file.listFiles();
                map.put(str2, Integer.valueOf(listFiles != null ? listFiles.length : 0));
            } else {
                file.mkdirs();
                this.getRevenue.put(aFc1vSDK.getCurrencyIso4217Code, 0);
            }
        }
    }

    private final boolean getMonetizationNetwork(File file) {
        try {
            file.delete();
            AFAdRevenueData();
            return true;
        } catch (Exception e5) {
            AFh1ySDK.e$default(AFLogger.INSTANCE, AFg1cSDK.CACHE, "Could not delete " + file.getName() + " from cache", e5, false, false, false, false, 120, null);
            return false;
        }
    }

    @Override // com.appsflyer.internal.AFc1uSDK
    public final void getCurrencyIso4217Code() {
        try {
            if (this.getCurrencyIso4217Code.getMediationNetwork("AF_CACHE_VERSION", -1) == 1) {
                Context context = this.getMediationNetwork.getRevenue;
                Intrinsics.c(context);
                if (!new File(context.getFilesDir(), "AFRequestCache").exists()) {
                    Context context2 = this.getMediationNetwork.getRevenue;
                    Intrinsics.c(context2);
                    new File(context2.getFilesDir(), "AFRequestCache").mkdir();
                }
            } else {
                this.getCurrencyIso4217Code.getRevenue("AF_CACHE_VERSION", 1);
                Context context3 = this.getMediationNetwork.getRevenue;
                Intrinsics.c(context3);
                if (new File(context3.getFilesDir(), "AFRequestCache").exists()) {
                    Context context4 = this.getMediationNetwork.getRevenue;
                    Intrinsics.c(context4);
                    C7.f.j(new File(context4.getFilesDir(), "AFRequestCache"));
                    Context context5 = this.getMediationNetwork.getRevenue;
                    Intrinsics.c(context5);
                    new File(context5.getFilesDir(), "AFRequestCache").mkdir();
                }
            }
            AFAdRevenueData();
        } catch (Exception e5) {
            AFh1ySDK.e$default(AFLogger.INSTANCE, AFg1cSDK.CACHE, "Could not init cache", e5, false, false, false, false, 120, null);
        }
    }

    @Override // com.appsflyer.internal.AFc1uSDK
    @NotNull
    public final List<AFc1tSDK> getMediationNetwork() {
        int i5;
        AFh1ySDK.i$default(AFLogger.INSTANCE, AFg1cSDK.CACHE, "Get Cached Requests", false, 4, null);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            Context context = this.getMediationNetwork.getRevenue;
            Intrinsics.c(context);
            if (!new File(context.getFilesDir(), "AFRequestCache").exists()) {
                Context context2 = this.getMediationNetwork.getRevenue;
                Intrinsics.c(context2);
                new File(context2.getFilesDir(), "AFRequestCache").mkdir();
            }
            Iterator<T> it = this.AFAdRevenueData.getCurrencyIso4217Code.iterator();
            while (true) {
                i5 = 0;
                if (!it.hasNext()) {
                    break;
                }
                String str = ((AFc1vSDK) it.next()).getCurrencyIso4217Code;
                Context context3 = this.getMediationNetwork.getRevenue;
                Intrinsics.c(context3);
                File file = new File(new File(context3.getFilesDir(), "AFRequestCache"), str);
                if (!file.exists()) {
                    file.mkdirs();
                }
                File[] listFiles = file.listFiles();
                if (listFiles == null) {
                    listFiles = new File[0];
                }
                CollectionsKt.A(arrayList2, listFiles);
            }
            int size = arrayList2.size();
            while (i5 < size) {
                Object obj = arrayList2.get(i5);
                i5++;
                File file2 = (File) obj;
                AFh1ySDK.i$default(AFLogger.INSTANCE, AFg1cSDK.CACHE, "Found cached request: " + file2.getName(), false, 4, null);
                AFc1tSDK AFAdRevenueData = AFAdRevenueData(file2);
                if (AFAdRevenueData != null) {
                    arrayList.add(AFAdRevenueData);
                }
            }
        } catch (Exception e5) {
            AFh1ySDK.e$default(AFLogger.INSTANCE, AFg1cSDK.CACHE, "Could not get cached requests", e5, false, false, false, false, 120, null);
        }
        AFh1ySDK.i$default(AFLogger.INSTANCE, AFg1cSDK.CACHE, "Found " + arrayList.size() + " Cached Requests", false, 4, null);
        return arrayList;
    }

    @Override // com.appsflyer.internal.AFc1uSDK
    public final void getMonetizationNetwork() {
        try {
            Context context = this.getMediationNetwork.getRevenue;
            Intrinsics.c(context);
            if (!new File(context.getFilesDir(), "AFRequestCache").exists()) {
                Context context2 = this.getMediationNetwork.getRevenue;
                Intrinsics.c(context2);
                new File(context2.getFilesDir(), "AFRequestCache").mkdir();
                return;
            }
            Iterator<T> it = this.AFAdRevenueData.getCurrencyIso4217Code.iterator();
            while (it.hasNext()) {
                String str = ((AFc1vSDK) it.next()).getCurrencyIso4217Code;
                Context context3 = this.getMediationNetwork.getRevenue;
                Intrinsics.c(context3);
                File[] listFiles = new File(new File(context3.getFilesDir(), "AFRequestCache"), str).listFiles();
                if (listFiles != null) {
                    Intrinsics.checkNotNullExpressionValue(listFiles, "");
                    for (File file : listFiles) {
                        AFLogger aFLogger = AFLogger.INSTANCE;
                        AFg1cSDK aFg1cSDK = AFg1cSDK.CACHE;
                        AFh1ySDK.i$default(aFLogger, aFg1cSDK, "ClearCache : Found cached request " + file.getName(), false, 4, null);
                        AFh1ySDK.i$default(aFLogger, aFg1cSDK, "Deleting " + file.getName() + " from cache", false, 4, null);
                        file.delete();
                    }
                }
            }
            Context context4 = this.getMediationNetwork.getRevenue;
            Intrinsics.c(context4);
            C7.f.j(new File(context4.getFilesDir(), "AFRequestCache"));
            AFAdRevenueData();
        } catch (Exception e5) {
            AFh1ySDK.e$default(AFLogger.INSTANCE, AFg1cSDK.CACHE, "Could not clearCache request", e5, false, false, false, false, 120, null);
        }
    }

    private static AFc1tSDK AFAdRevenueData(File file) {
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), Charset.defaultCharset());
            try {
                char[] cArr = new char[(int) file.length()];
                inputStreamReader.read(cArr);
                AFc1tSDK aFc1tSDK = new AFc1tSDK(cArr);
                aFc1tSDK.getMediationNetwork = file.getName();
                C7.b.a(inputStreamReader, (Throwable) null);
                return aFc1tSDK;
            } finally {
            }
        } catch (Exception e5) {
            AFLogger.INSTANCE.e(AFg1cSDK.CACHE, "Error while loading request from cache", e5, false, false, true, false);
            return null;
        }
    }

    private final String getCurrencyIso4217Code(AFe1mSDK aFe1mSDK) {
        String str;
        AFc1vSDK monetizationNetwork = getMonetizationNetwork(aFe1mSDK);
        if (monetizationNetwork == null || (str = monetizationNetwork.getCurrencyIso4217Code) == null) {
            throw new UnsupportedOperationException("Cache do not support this type of events");
        }
        return str;
    }

    @Override // com.appsflyer.internal.AFc1uSDK
    public final boolean getCurrencyIso4217Code(String str) {
        if (str == null) {
            return false;
        }
        Context context = this.getMediationNetwork.getRevenue;
        Intrinsics.c(context);
        if (!new File(context.getFilesDir(), "AFRequestCache").exists()) {
            Context context2 = this.getMediationNetwork.getRevenue;
            Intrinsics.c(context2);
            new File(context2.getFilesDir(), "AFRequestCache").mkdir();
            return true;
        }
        AFh1ySDK.i$default(AFLogger.INSTANCE, AFg1cSDK.CACHE, "Deleting " + str + " from cache", false, 4, null);
        Iterator<T> it = this.AFAdRevenueData.getCurrencyIso4217Code.iterator();
        while (it.hasNext()) {
            String str2 = ((AFc1vSDK) it.next()).getCurrencyIso4217Code;
            Context context3 = this.getMediationNetwork.getRevenue;
            Intrinsics.c(context3);
            File file = new File(new File(new File(context3.getFilesDir(), "AFRequestCache"), str2), str);
            if (file.exists()) {
                return getMonetizationNetwork(file);
            }
        }
        return true;
    }

    private final AFc1vSDK getMonetizationNetwork(AFe1mSDK aFe1mSDK) {
        Object obj;
        Iterator<T> it = this.AFAdRevenueData.getCurrencyIso4217Code.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((AFc1vSDK) obj).AFAdRevenueData.contains(aFe1mSDK)) {
                break;
            }
        }
        return (AFc1vSDK) obj;
    }

    @Override // com.appsflyer.internal.AFc1uSDK
    public final String getMonetizationNetwork(@NotNull AFc1tSDK aFc1tSDK) {
        Exception exc;
        File file;
        AFLogger aFLogger;
        AFg1cSDK aFg1cSDK;
        String valueOf;
        String str;
        List P5;
        List<File> j02;
        Intrinsics.checkNotNullParameter(aFc1tSDK, "");
        try {
            AFe1mSDK aFe1mSDK = aFc1tSDK.AFAdRevenueData;
            Intrinsics.checkNotNullExpressionValue(aFe1mSDK, "");
            Context context = this.getMediationNetwork.getRevenue;
            Intrinsics.c(context);
            File file2 = new File(new File(context.getFilesDir(), "AFRequestCache"), getCurrencyIso4217Code(aFe1mSDK));
            if (!file2.exists()) {
                file2.mkdirs();
            }
            aFLogger = AFLogger.INSTANCE;
            aFg1cSDK = AFg1cSDK.CACHE;
            AFh1ySDK.i$default(aFLogger, aFg1cSDK, "Caching request with URL: " + aFc1tSDK.getCurrencyIso4217Code, false, 4, null);
            valueOf = String.valueOf(System.currentTimeMillis());
            file = new File(file2, valueOf);
        } catch (Exception e5) {
            exc = e5;
            file = null;
        }
        try {
            file.createNewFile();
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file.getPath(), true), Charset.defaultCharset());
            try {
                outputStreamWriter.write("version=");
                outputStreamWriter.write(aFc1tSDK.getRevenue);
                outputStreamWriter.write(10);
                outputStreamWriter.write("url=");
                outputStreamWriter.write(aFc1tSDK.getCurrencyIso4217Code);
                outputStreamWriter.write(10);
                outputStreamWriter.write("data=");
                outputStreamWriter.write(Base64.encodeToString(aFc1tSDK.getMonetizationNetwork(), 2));
                outputStreamWriter.write(10);
                AFe1mSDK aFe1mSDK2 = aFc1tSDK.AFAdRevenueData;
                outputStreamWriter.write("type=");
                outputStreamWriter.write(aFe1mSDK2.name());
                outputStreamWriter.write(10);
                outputStreamWriter.flush();
                Unit unit = Unit.a;
                C7.b.a(outputStreamWriter, (Throwable) null);
                AFh1ySDK.i$default(aFLogger, aFg1cSDK, "Cache request: done, cacheKey: " + valueOf, false, 4, null);
                AFe1mSDK aFe1mSDK3 = aFc1tSDK.AFAdRevenueData;
                Intrinsics.checkNotNullExpressionValue(aFe1mSDK3, "");
                AFc1vSDK monetizationNetwork = getMonetizationNetwork(aFe1mSDK3);
                Integer valueOf2 = monetizationNetwork != null ? Integer.valueOf(monetizationNetwork.getMediationNetwork) : null;
                if (valueOf2 == null) {
                    return valueOf;
                }
                int intValue = valueOf2.intValue();
                Map<String, Integer> map = this.getRevenue;
                AFc1vSDK monetizationNetwork2 = getMonetizationNetwork(aFe1mSDK3);
                if (monetizationNetwork2 != null && (str = monetizationNetwork2.getCurrencyIso4217Code) != null) {
                    Integer num = map.get(str);
                    int intValue2 = num != null ? num.intValue() : 0;
                    if (intValue2 >= intValue) {
                        int i5 = (intValue2 + 1) - intValue;
                        AFh1ySDK.i$default(aFLogger, aFg1cSDK, "Cache overflown for type " + aFe1mSDK3 + ", removing " + i5 + " item(s)", false, 4, null);
                        Context context2 = this.getMediationNetwork.getRevenue;
                        Intrinsics.c(context2);
                        File file3 = new File(new File(context2.getFilesDir(), "AFRequestCache"), getCurrencyIso4217Code(aFe1mSDK3));
                        if (!file3.exists()) {
                            file3.mkdirs();
                        }
                        File[] listFiles = file3.listFiles();
                        if (listFiles != null && (P5 = kotlin.collections.j.P(listFiles, new Comparator() { // from class: com.appsflyer.internal.AFc1rSDK.1
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t5, T t6) {
                                return u7.a.a(((File) t5).getName(), ((File) t6).getName());
                            }
                        })) != null && (j02 = CollectionsKt.j0(P5, i5)) != null) {
                            for (File file4 : j02) {
                                file4.delete();
                                AFh1ySDK.i$default(AFLogger.INSTANCE, AFg1cSDK.CACHE, "Cache entry " + file4.getName() + " removed", false, 4, null);
                            }
                        }
                    }
                    AFAdRevenueData();
                    return valueOf;
                }
                throw new UnsupportedOperationException("Cache do not support this type of events");
            } finally {
            }
        } catch (Exception e6) {
            exc = e6;
            if (file != null) {
                file.delete();
            }
            AFh1ySDK.e$default(AFLogger.INSTANCE, AFg1cSDK.CACHE, "Could not cache request", exc, false, false, false, false, 120, null);
            return null;
        }
    }
}
