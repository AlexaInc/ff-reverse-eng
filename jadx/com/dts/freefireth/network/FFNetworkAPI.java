package com.dts.freefireth.network;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.AsyncTask;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.Log;
import com.dts.freefireth.FFAndroidModule;
import com.dts.freefireth.FFMainActivity;
import com.dts.freefireth.FFNetCommand.TraceRoute.Traceroute;
import com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteCallback;
import com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteResult;
import com.dts.freefireth.FFNetCommand.UCommandStatus;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class FFNetworkAPI extends FFAndroidModule {
    protected static final String LOG_TAG = "FFNetworkAPI";
    public static float WifiSignalLevel = -1.0f;
    private static FFNetworkAPI _I;
    private static boolean _IsRunningTraceRoute;
    private static WifiManager _WifiManager;

    public static synchronized FFNetworkAPI I() {
        FFNetworkAPI fFNetworkAPI;
        synchronized (FFNetworkAPI.class) {
            try {
                if (_I == null) {
                    _I = new FFNetworkAPI();
                }
                fFNetworkAPI = _I;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fFNetworkAPI;
    }

    static String getDataNetworkStateString(int i5) {
        if (i5 == 0) {
            return "disconnected";
        }
        if (i5 == 1) {
            return "connecting";
        }
        if (i5 == 2) {
            return "connected";
        }
        if (i5 != 3) {
            return null;
        }
        return "suspended";
    }

    static String getDataNetworkTypeString(int i5) {
        if (i5 == 20) {
            return "5G";
        }
        switch (i5) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return "2G";
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return "3G";
            case 13:
                return "4G";
            default:
                return null;
        }
    }

    public static String getNetworkType() {
        Network activeNetwork;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        Context applicationContext = I()._MainActivity.getApplicationContext();
        ConnectivityManager connectivityManager = (ConnectivityManager) applicationContext.getSystemService("connectivity");
        boolean z9 = false;
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                activeNetwork = connectivityManager.getActiveNetwork();
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
                if (networkCapabilities != null) {
                    try {
                        z5 = networkCapabilities.hasTransport(1);
                    } catch (Throwable unused) {
                        z5 = false;
                    }
                    try {
                        z6 = networkCapabilities.hasTransport(4);
                    } catch (Throwable unused2) {
                        z6 = false;
                    }
                    try {
                        z9 = networkCapabilities.hasTransport(0);
                    } catch (Throwable unused3) {
                    }
                    z9 |= z5 | z6;
                } else {
                    z5 = false;
                }
            } catch (Throwable unused4) {
                return "Unknown";
            }
        } else {
            try {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo != null) {
                    try {
                        z7 = activeNetworkInfo.isConnected();
                    } catch (Throwable unused5) {
                        z7 = false;
                    }
                    try {
                        z9 = activeNetworkInfo.getType() == 1;
                    } catch (Throwable unused6) {
                    }
                    try {
                        activeNetworkInfo.getType();
                    } catch (Throwable unused7) {
                    }
                    try {
                        activeNetworkInfo.getType();
                    } catch (Throwable unused8) {
                    }
                    z8 = z9;
                    z9 = z7;
                } else {
                    z8 = false;
                }
                z5 = z8;
            } catch (Throwable unused9) {
                return "Unknown";
            }
        }
        if (!z9) {
            return "Unknown";
        }
        if (z5) {
            return "WIFI";
        }
        TelephonyManager telephonyManager = (TelephonyManager) applicationContext.getSystemService("phone");
        if (androidx.core.content.b.a(I()._MainActivity, "android.permission.READ_PHONE_STATE") == 0) {
            String dataNetworkTypeString = getDataNetworkTypeString(Build.VERSION.SDK_INT >= 24 ? telephonyManager.getDataNetworkType() : telephonyManager.getNetworkType());
            if (dataNetworkTypeString != null && dataNetworkTypeString.length() > 0) {
                return dataNetworkTypeString;
            }
        }
        return "Cellular";
    }

    public static float getWifiSignalLevel() {
        return WifiSignalLevel;
    }

    public static boolean isVPN() {
        Network activeNetwork;
        ConnectivityManager connectivityManager = (ConnectivityManager) I()._MainActivity.getApplicationContext().getSystemService("connectivity");
        boolean z5 = false;
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                activeNetwork = connectivityManager.getActiveNetwork();
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
                if (networkCapabilities != null) {
                    z5 = networkCapabilities.hasTransport(4);
                }
            } else {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.getType() == 17) {
                    z5 = true;
                }
            }
        } catch (Throwable unused) {
        }
        return z5;
    }

    public static void traceRoute(final String str, int i5) {
        if (_IsRunningTraceRoute) {
            Log.e("Unity", "<Tracert> Duplicate Call ");
            return;
        }
        try {
            Traceroute traceroute = new Traceroute(new Traceroute.Config(str).setThreadSize(i5), new TracerouteCallback() { // from class: com.dts.freefireth.network.FFNetworkAPI.1
                @Override // com.dts.freefireth.FFNetCommand.TraceRoute.TracerouteCallback
                public void onTracerouteFinish(TracerouteResult tracerouteResult, UCommandStatus uCommandStatus) {
                    String str2;
                    boolean unused = FFNetworkAPI._IsRunningTraceRoute = false;
                    if (tracerouteResult == null) {
                        str2 = "result = null";
                    } else {
                        str2 = "result node length " + tracerouteResult.getTracerouteNodeResults().size();
                    }
                    Log.i("Unity", str2);
                    if (tracerouteResult != null && uCommandStatus == UCommandStatus.CMD_STATUS_SUCCESSFUL) {
                        FFMainActivity.FFSendToUnity("__NetworkDetection__", "OnTraceRouteCompleted", tracerouteResult.toString());
                        return;
                    }
                    if (tracerouteResult == null) {
                        uCommandStatus = UCommandStatus.CMD_STATUS_ERROE_NULL_RESULT;
                    }
                    FFMainActivity.FFSendToUnity("__NetworkDetection__", "OnTraceRouteCompleted", "ErrorCode:" + uCommandStatus.ordinal() + "|TargetIP:" + str);
                }
            });
            _IsRunningTraceRoute = true;
            AsyncTask.execute(traceroute);
        } catch (Exception e5) {
            Log.e("Unity", "<Tracert> TraceRoute With Exception " + e5);
        }
    }

    public static void updateWifi(Intent intent) {
        int calculateSignalLevel;
        int maxSignalLevel;
        if (_WifiManager == null) {
            _WifiManager = (WifiManager) I()._MainActivity.getApplicationContext().getSystemService("wifi");
        }
        if (!_WifiManager.isWifiEnabled()) {
            WifiSignalLevel = -1.0f;
            return;
        }
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 31) {
            WifiInfo connectionInfo = _WifiManager.getConnectionInfo();
            if (connectionInfo == null) {
                WifiSignalLevel = -1.0f;
            } else {
                if (i5 < 30) {
                    WifiSignalLevel = WifiManager.calculateSignalLevel(connectionInfo.getRssi(), 100) / 100;
                    return;
                }
                calculateSignalLevel = _WifiManager.calculateSignalLevel(connectionInfo.getRssi());
                maxSignalLevel = _WifiManager.getMaxSignalLevel();
                WifiSignalLevel = calculateSignalLevel / maxSignalLevel;
            }
        }
    }

    public static void updateWifiInfo(WifiInfo wifiInfo) {
        int calculateSignalLevel;
        int maxSignalLevel;
        if (Build.VERSION.SDK_INT < 30) {
            WifiSignalLevel = WifiManager.calculateSignalLevel(wifiInfo.getRssi(), 100) / 100;
            return;
        }
        if (_WifiManager == null) {
            _WifiManager = (WifiManager) I()._MainActivity.getApplicationContext().getSystemService("wifi");
        }
        calculateSignalLevel = _WifiManager.calculateSignalLevel(wifiInfo.getRssi());
        maxSignalLevel = _WifiManager.getMaxSignalLevel();
        WifiSignalLevel = calculateSignalLevel / maxSignalLevel;
    }

    @Override // com.dts.freefireth.FFAndroidModule
    public void SetMainActivity(FFMainActivity fFMainActivity) {
        super.SetMainActivity(fFMainActivity);
        FFDataConnectionStateManager.I().SetMainActivity(fFMainActivity);
        FFNetworkConnectionManager.I().SetMainActivity(fFMainActivity);
    }

    @Override // com.dts.freefireth.FFAndroidModule
    public void SetUnityHandler(String str) {
        super.SetUnityHandler(str);
        FFDataConnectionStateManager.I().SetUnityHandler(str);
        FFNetworkConnectionManager.I().SetUnityHandler(str);
    }
}
