package com.dts.freefireth.network;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.net.TransportInfo;
import android.net.wifi.WifiInfo;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import com.dts.freefireth.FFAndroidModule;
import com.dts.freefireth.FFMainActivity;
import java.io.FileDescriptor;
import java.lang.reflect.Field;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class FFNetworkConnectionManager extends FFAndroidModule {
    protected static final String LOG_TAG = "FFDataConnStateMgr";
    private static FFNetworkConnectionManager _I;

    public static class BindSocketErrors {
        public static final String EPERM = "EPERM";
        public static final String NO_FD = "NO_FD";
        public static final String NO_NET = "NO_NET";
        public static final String SDK_INT = "SDK_INT";
    }

    private static final class FFNetworkConnectionManager_16_TO_20 extends FFNetworkConnectionManager {
        private static final String NETWORK_CALLBACK_LEGACY = "OnNetworkCallbackLegacy";
        private BroadcastReceiver _ConnectivityActionBroadcastReceiver;
        private boolean[] _MonitoringNetworkTypes;

        private FFNetworkConnectionManager_16_TO_20() {
            this._MonitoringNetworkTypes = new boolean[3];
        }

        private synchronized void _registerConnectivityAction() {
            if (this._ConnectivityActionBroadcastReceiver == null) {
                this._ConnectivityActionBroadcastReceiver = new BroadcastReceiver() { // from class: com.dts.freefireth.network.FFNetworkConnectionManager.FFNetworkConnectionManager_16_TO_20.1
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        int i5;
                        int i6;
                        NetworkInfo[] allNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getAllNetworkInfo();
                        int i7 = 0;
                        if (allNetworkInfo != null) {
                            int length = allNetworkInfo.length;
                            i5 = 0;
                            i6 = 0;
                            int i8 = 0;
                            while (i7 < length) {
                                NetworkInfo networkInfo = allNetworkInfo[i7];
                                if (networkInfo != null && networkInfo.isConnected()) {
                                    int type = networkInfo.getType();
                                    if (type == 0) {
                                        i6++;
                                    } else if (type == 1) {
                                        i5++;
                                    } else if (type == 17) {
                                        i8++;
                                    }
                                }
                                i7++;
                            }
                            i7 = i8;
                        } else {
                            i5 = 0;
                            i6 = 0;
                        }
                        FFMainActivity.FFSendToUnity(((FFAndroidModule) FFNetworkConnectionManager_16_TO_20.this)._UnityHandler, FFNetworkConnectionManager_16_TO_20.NETWORK_CALLBACK_LEGACY, i7 + "|" + i5 + "|" + i6);
                    }
                };
                try {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                    this._MainActivity.registerReceiver(this._ConnectivityActionBroadcastReceiver, intentFilter);
                } catch (Throwable unused) {
                }
            }
        }

        private synchronized void _unregisterConnectivityAction() {
            BroadcastReceiver broadcastReceiver = this._ConnectivityActionBroadcastReceiver;
            if (broadcastReceiver != null) {
                try {
                    this._MainActivity.unregisterReceiver(broadcastReceiver);
                } catch (Throwable unused) {
                }
                this._ConnectivityActionBroadcastReceiver = null;
            }
        }

        @Override // com.dts.freefireth.network.FFNetworkConnectionManager
        public String BindSocket(int i5, int i6) {
            return BindSocketErrors.SDK_INT;
        }

        @Override // com.dts.freefireth.network.FFNetworkConnectionManager
        public String GetAddrByName(int i5, String str) {
            return null;
        }

        @Override // com.dts.freefireth.network.FFNetworkConnectionManager
        public void ReleaseNetwork(int i5) {
        }

        @Override // com.dts.freefireth.network.FFNetworkConnectionManager
        public void RequestNetwork(int i5) {
        }

        @Override // com.dts.freefireth.network.FFNetworkConnectionManager
        public void StartMonitoring(int i5) {
            if (i5 >= 0) {
                boolean[] zArr = this._MonitoringNetworkTypes;
                if (i5 < zArr.length && !zArr[i5]) {
                    zArr[i5] = true;
                    _registerConnectivityAction();
                }
            }
        }

        @Override // com.dts.freefireth.network.FFNetworkConnectionManager
        public void StopMonitoring(int i5) {
            if (i5 >= 0) {
                boolean[] zArr = this._MonitoringNetworkTypes;
                if (i5 < zArr.length && zArr[i5]) {
                    zArr[i5] = false;
                    boolean z5 = false;
                    for (boolean z6 : zArr) {
                        z5 |= z6;
                    }
                    if (z5) {
                        return;
                    }
                    _unregisterConnectivityAction();
                }
            }
        }

        @Override // com.dts.freefireth.network.FFNetworkConnectionManager
        public boolean SupportBindSocket() {
            return false;
        }

        @Override // com.dts.freefireth.network.FFNetworkConnectionManager
        public boolean SupportGetAddrByName() {
            return false;
        }

        @Override // com.dts.freefireth.network.FFNetworkConnectionManager
        public boolean SupportNetworkRequests() {
            return false;
        }
    }

    private static final class FFNetworkConnectionManager_21_ABOVE extends FFNetworkConnectionManager {
        private static final String NETWORK_CALLBACK = "OnNetworkCallback";
        private final NetworkDelegate[] _NetworkDelegates;

        private class CellularNetworkDelegate extends NetworkDelegate {
            private CellularNetworkDelegate() {
                super();
            }

            @Override // com.dts.freefireth.network.FFNetworkConnectionManager.FFNetworkConnectionManager_21_ABOVE.NetworkDelegate
            protected NetworkRequest.Builder NetworkRequestBuilder() {
                NetworkRequest.Builder builder = new NetworkRequest.Builder();
                builder.addCapability(12);
                builder.addTransportType(0);
                return builder;
            }

            @Override // com.dts.freefireth.network.FFNetworkConnectionManager.FFNetworkConnectionManager_21_ABOVE.NetworkDelegate
            public String NetworkTypeForCallback() {
                return "Cellular";
            }
        }

        protected static class NetworkCallbackEvent {
            public int Capability_Internet;
            public int Capability_NotMetered;
            public int Capability_NotVPN;
            public int Capability_Validated;
            public String Event;
            public int Transport_Cellular;
            public int Transport_VPN;
            public int Transport_Wifi;
            public String Type;

            public static class Types {
                public static final String AVAILABLE = "available";
                public static final String BLOCKED = "blocked";
                public static final String CAPABILITIES_CHANGED = "capabilities_changed";
                public static final String LOSING = "losing";
                public static final String LOST = "lost";
                public static final String UNAVAILABLE = "unavailable";
                public static final String UNBLOCKED = "unblocked";
            }

            public NetworkCallbackEvent(String str, String str2) {
                this(str, str2, 0, 0, 0, 0, 0, 0, 0);
            }

            public NetworkCallbackEvent(String str, String str2, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
                this.Type = str;
                this.Event = str2;
                this.Capability_Internet = i5;
                this.Capability_Validated = i6;
                this.Transport_Wifi = i7;
                this.Transport_Cellular = i8;
                this.Transport_VPN = i9;
                this.Capability_NotMetered = i10;
                this.Capability_NotVPN = i11;
            }
        }

        private abstract class NetworkDelegate extends ConnectivityManager.NetworkCallback {
            private volatile Network _AndroidNetwork;
            private volatile boolean _Monitoring;
            private volatile boolean _Requested;

            private NetworkDelegate() {
                this._Monitoring = false;
                this._Requested = false;
            }

            private synchronized void _registerNetworkCallback() {
                try {
                    ConnectivityManager().registerNetworkCallback(NetworkRequestBuilder().build(), this);
                } finally {
                }
            }

            private synchronized void _requestNetwork() {
                try {
                    ConnectivityManager().requestNetwork(NetworkRequestBuilder().build(), this);
                } finally {
                }
            }

            private synchronized void _unregisterNetworkCallback() {
                try {
                    ConnectivityManager().unregisterNetworkCallback(this);
                } finally {
                }
            }

            protected ConnectivityManager ConnectivityManager() {
                return (ConnectivityManager) ((FFAndroidModule) FFNetworkConnectionManager_21_ABOVE.this)._MainActivity.getApplicationContext().getSystemService("connectivity");
            }

            public synchronized InetAddress[] GetAllByName(String str) {
                if (this._AndroidNetwork == null) {
                    return null;
                }
                try {
                    return this._AndroidNetwork.getAllByName(str);
                } catch (UnknownHostException unused) {
                    return null;
                }
            }

            public synchronized Network GetNetwork() {
                return this._AndroidNetwork;
            }

            public synchronized boolean IsMonitoring() {
                return this._Monitoring;
            }

            public synchronized boolean IsRequested() {
                return this._Requested;
            }

            protected abstract NetworkRequest.Builder NetworkRequestBuilder();

            protected abstract String NetworkTypeForCallback();

            protected synchronized void ReleaseNetwork() {
                if (this._Requested) {
                    this._Requested = false;
                    _unregisterNetworkCallback();
                    if (this._Monitoring) {
                        _registerNetworkCallback();
                    }
                }
            }

            protected synchronized void RequestNetwork() {
                try {
                    if (!this._Requested) {
                        if (this._Monitoring) {
                            _unregisterNetworkCallback();
                        }
                        this._Requested = true;
                        _requestNetwork();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }

            protected synchronized void SetNetwork(Network network) {
                this._AndroidNetwork = network;
            }

            protected synchronized void StartMonitoring() {
                if (!this._Monitoring) {
                    this._Monitoring = true;
                    if (!this._Requested) {
                        _registerNetworkCallback();
                    }
                }
            }

            protected synchronized void StopMonitoring() {
                if (this._Monitoring) {
                    this._Monitoring = false;
                    if (!this._Monitoring && !this._Requested) {
                        _unregisterNetworkCallback();
                    }
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(@NonNull Network network) {
                super.onAvailable(network);
                SetNetwork(network);
                FFMainActivity.FFSendToUnity(((FFAndroidModule) FFNetworkConnectionManager_21_ABOVE.this)._UnityHandler, FFNetworkConnectionManager_21_ABOVE.NETWORK_CALLBACK, FFAndroidModule.gson().toJson(new NetworkCallbackEvent(NetworkTypeForCallback(), NetworkCallbackEvent.Types.AVAILABLE)));
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onBlockedStatusChanged(@NonNull Network network, boolean z5) {
                super.onBlockedStatusChanged(network, z5);
                FFMainActivity.FFSendToUnity(((FFAndroidModule) FFNetworkConnectionManager_21_ABOVE.this)._UnityHandler, FFNetworkConnectionManager_21_ABOVE.NETWORK_CALLBACK, FFAndroidModule.gson().toJson(new NetworkCallbackEvent(NetworkTypeForCallback(), z5 ? NetworkCallbackEvent.Types.BLOCKED : NetworkCallbackEvent.Types.UNBLOCKED)));
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onCapabilitiesChanged(@NonNull Network network, @NonNull NetworkCapabilities networkCapabilities) {
                if (networkCapabilities != null) {
                    FFMainActivity.FFSendToUnity(((FFAndroidModule) FFNetworkConnectionManager_21_ABOVE.this)._UnityHandler, FFNetworkConnectionManager_21_ABOVE.NETWORK_CALLBACK, FFAndroidModule.gson().toJson(new NetworkCallbackEvent(NetworkTypeForCallback(), NetworkCallbackEvent.Types.CAPABILITIES_CHANGED, networkCapabilities.hasCapability(12) ? 1 : -1, networkCapabilities.hasCapability(16) ? 1 : -1, networkCapabilities.hasTransport(1) ? 1 : -1, networkCapabilities.hasTransport(0) ? 1 : -1, networkCapabilities.hasTransport(4) ? 1 : -1, networkCapabilities.hasCapability(11) ? 1 : -1, networkCapabilities.hasCapability(15) ? 1 : -1)));
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLosing(@NonNull Network network, int i5) {
                super.onLosing(network, i5);
                FFMainActivity.FFSendToUnity(((FFAndroidModule) FFNetworkConnectionManager_21_ABOVE.this)._UnityHandler, FFNetworkConnectionManager_21_ABOVE.NETWORK_CALLBACK, FFAndroidModule.gson().toJson(new NetworkCallbackEvent(NetworkTypeForCallback(), NetworkCallbackEvent.Types.LOSING)));
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(@NonNull Network network) {
                super.onLost(network);
                SetNetwork(null);
                FFMainActivity.FFSendToUnity(((FFAndroidModule) FFNetworkConnectionManager_21_ABOVE.this)._UnityHandler, FFNetworkConnectionManager_21_ABOVE.NETWORK_CALLBACK, FFAndroidModule.gson().toJson(new NetworkCallbackEvent(NetworkTypeForCallback(), NetworkCallbackEvent.Types.LOST)));
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onUnavailable() {
                super.onUnavailable();
                SetNetwork(null);
                FFMainActivity.FFSendToUnity(((FFAndroidModule) FFNetworkConnectionManager_21_ABOVE.this)._UnityHandler, FFNetworkConnectionManager_21_ABOVE.NETWORK_CALLBACK, FFAndroidModule.gson().toJson(new NetworkCallbackEvent(NetworkTypeForCallback(), NetworkCallbackEvent.Types.UNAVAILABLE)));
            }
        }

        private class VPNNetworkDelegate extends NetworkDelegate {
            private VPNNetworkDelegate() {
                super();
            }

            @Override // com.dts.freefireth.network.FFNetworkConnectionManager.FFNetworkConnectionManager_21_ABOVE.NetworkDelegate
            protected NetworkRequest.Builder NetworkRequestBuilder() {
                NetworkRequest.Builder builder = new NetworkRequest.Builder();
                builder.addCapability(12);
                builder.removeCapability(15);
                builder.addTransportType(4);
                return builder;
            }

            @Override // com.dts.freefireth.network.FFNetworkConnectionManager.FFNetworkConnectionManager_21_ABOVE.NetworkDelegate
            protected String NetworkTypeForCallback() {
                return "VPN";
            }
        }

        private class WifiNetworkDelegate extends NetworkDelegate {
            private WifiNetworkDelegate() {
                super();
            }

            @Override // com.dts.freefireth.network.FFNetworkConnectionManager.FFNetworkConnectionManager_21_ABOVE.NetworkDelegate
            protected NetworkRequest.Builder NetworkRequestBuilder() {
                NetworkRequest.Builder builder = new NetworkRequest.Builder();
                builder.addCapability(12);
                builder.addTransportType(1);
                return builder;
            }

            @Override // com.dts.freefireth.network.FFNetworkConnectionManager.FFNetworkConnectionManager_21_ABOVE.NetworkDelegate
            protected String NetworkTypeForCallback() {
                return "WIFI";
            }

            @Override // com.dts.freefireth.network.FFNetworkConnectionManager.FFNetworkConnectionManager_21_ABOVE.NetworkDelegate, android.net.ConnectivityManager.NetworkCallback
            public void onCapabilitiesChanged(@NonNull Network network, @NonNull NetworkCapabilities networkCapabilities) {
                TransportInfo transportInfo;
                if (networkCapabilities != null && Build.VERSION.SDK_INT >= 29) {
                    try {
                        transportInfo = networkCapabilities.getTransportInfo();
                        FFNetworkAPI.updateWifiInfo((WifiInfo) transportInfo);
                    } catch (Throwable unused) {
                    }
                }
                super.onCapabilitiesChanged(network, networkCapabilities);
            }
        }

        private FFNetworkConnectionManager_21_ABOVE() {
            this._NetworkDelegates = new NetworkDelegate[]{new WifiNetworkDelegate(), new CellularNetworkDelegate(), new VPNNetworkDelegate()};
        }

        private static FileDescriptor getFD(int i5) {
            try {
                FileDescriptor fileDescriptor = new FileDescriptor();
                Field declaredField = FileDescriptor.class.getDeclaredField("descriptor");
                declaredField.setAccessible(true);
                declaredField.setInt(fileDescriptor, i5);
                return fileDescriptor;
            } catch (IllegalAccessException e5) {
                Log.e(FFNetworkConnectionManager.LOG_TAG, "bindSocket(), fetch fd fail, no access: " + e5.getMessage());
                return null;
            } catch (IllegalArgumentException e6) {
                Log.e(FFNetworkConnectionManager.LOG_TAG, "bindSocket(), fetch fd fail, ill arg: " + e6.getMessage());
                return null;
            } catch (NoSuchFieldException e7) {
                Log.e(FFNetworkConnectionManager.LOG_TAG, "bindSocket(), fetch fd fail, no such field: " + e7.getMessage());
                return null;
            } catch (NullPointerException e8) {
                Log.e(FFNetworkConnectionManager.LOG_TAG, "bindSocket(), fetch fd fail, null pointer: " + e8.getMessage());
                return null;
            } catch (Exception e9) {
                Log.e(FFNetworkConnectionManager.LOG_TAG, "bindSocket(), fetch fd fail, ex: " + e9.getMessage());
                return null;
            }
        }

        @Override // com.dts.freefireth.network.FFNetworkConnectionManager
        public String BindSocket(int i5, int i6) {
            Network GetNetwork;
            if (!SupportBindSocket()) {
                return BindSocketErrors.SDK_INT;
            }
            if (i6 >= 0) {
                NetworkDelegate[] networkDelegateArr = this._NetworkDelegates;
                if (i6 >= networkDelegateArr.length || (GetNetwork = networkDelegateArr[i6].GetNetwork()) == null) {
                    return BindSocketErrors.NO_NET;
                }
                FileDescriptor fd = getFD(i5);
                if (fd == null) {
                    Log.e(FFNetworkConnectionManager.LOG_TAG, "bindSocket(), fail, no fd=" + i5);
                    return BindSocketErrors.NO_FD;
                }
                try {
                    GetNetwork.bindSocket(fd);
                    return "";
                } catch (SocketException e5) {
                    return e5.getMessage().contains(BindSocketErrors.EPERM) ? BindSocketErrors.EPERM : "";
                } catch (Exception e6) {
                    Log.e(FFNetworkConnectionManager.LOG_TAG, "bindSocket() fd: " + i5, e6);
                    return e6.getMessage();
                }
            }
            return BindSocketErrors.NO_NET;
        }

        @Override // com.dts.freefireth.network.FFNetworkConnectionManager
        public String GetAddrByName(int i5, String str) {
            GetAddrByNameResult getAddrByNameResult = new GetAddrByNameResult();
            getAddrByNameResult.Networktype = i5;
            getAddrByNameResult.Host = str;
            if (i5 >= 0) {
                NetworkDelegate[] networkDelegateArr = this._NetworkDelegates;
                if (i5 < networkDelegateArr.length) {
                    InetAddress[] GetAllByName = networkDelegateArr[i5].GetAllByName(str);
                    if (GetAllByName == null) {
                        return FFAndroidModule.gson().toJson(getAddrByNameResult);
                    }
                    getAddrByNameResult.Results = new HostAddr[GetAllByName.length];
                    for (int i6 = 0; i6 < GetAllByName.length; i6++) {
                        getAddrByNameResult.Results[i6] = new HostAddr();
                        getAddrByNameResult.Results[i6].IP = GetAllByName[i6].getHostAddress();
                        try {
                            getAddrByNameResult.Results[i6].HostName = GetAllByName[i6].getHostName();
                        } catch (Throwable unused) {
                        }
                        try {
                            getAddrByNameResult.Results[i6].CanonicalHostName = GetAllByName[i6].getCanonicalHostName();
                        } catch (Throwable unused2) {
                        }
                    }
                    return FFAndroidModule.gson().toJson(getAddrByNameResult);
                }
            }
            return FFAndroidModule.gson().toJson(getAddrByNameResult);
        }

        @Override // com.dts.freefireth.network.FFNetworkConnectionManager
        public void ReleaseNetwork(int i5) {
            if (i5 >= 0) {
                NetworkDelegate[] networkDelegateArr = this._NetworkDelegates;
                if (i5 >= networkDelegateArr.length) {
                    return;
                }
                networkDelegateArr[i5].ReleaseNetwork();
            }
        }

        @Override // com.dts.freefireth.network.FFNetworkConnectionManager
        public void RequestNetwork(int i5) {
            if (i5 >= 0) {
                NetworkDelegate[] networkDelegateArr = this._NetworkDelegates;
                if (i5 >= networkDelegateArr.length) {
                    return;
                }
                networkDelegateArr[i5].RequestNetwork();
            }
        }

        @Override // com.dts.freefireth.network.FFNetworkConnectionManager
        public void StartMonitoring(int i5) {
            if (i5 >= 0) {
                NetworkDelegate[] networkDelegateArr = this._NetworkDelegates;
                if (i5 >= networkDelegateArr.length) {
                    return;
                }
                networkDelegateArr[i5].StartMonitoring();
            }
        }

        @Override // com.dts.freefireth.network.FFNetworkConnectionManager
        public void StopMonitoring(int i5) {
            if (i5 >= 0) {
                NetworkDelegate[] networkDelegateArr = this._NetworkDelegates;
                if (i5 >= networkDelegateArr.length) {
                    return;
                }
                networkDelegateArr[i5].StopMonitoring();
            }
        }

        @Override // com.dts.freefireth.network.FFNetworkConnectionManager
        public boolean SupportBindSocket() {
            return Build.VERSION.SDK_INT >= 23;
        }

        @Override // com.dts.freefireth.network.FFNetworkConnectionManager
        public boolean SupportGetAddrByName() {
            return true;
        }

        @Override // com.dts.freefireth.network.FFNetworkConnectionManager
        public boolean SupportNetworkRequests() {
            return true;
        }
    }

    public class GetAddrByNameResult {
        public String Host;
        public int Networktype;
        public HostAddr[] Results;

        public GetAddrByNameResult() {
        }
    }

    public class HostAddr {
        public String CanonicalHostName;
        public String HostName;
        public String IP;

        public HostAddr() {
        }
    }

    public static final class NetworkTypes {
        public static final int CELLULAR = 1;
        public static final int VPN = 2;
        public static final int WIFI = 0;
    }

    public static synchronized FFNetworkConnectionManager I() {
        FFNetworkConnectionManager fFNetworkConnectionManager;
        synchronized (FFNetworkConnectionManager.class) {
            try {
                if (_I == null) {
                    _I = new FFNetworkConnectionManager_21_ABOVE();
                }
                fFNetworkConnectionManager = _I;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fFNetworkConnectionManager;
    }

    public static String bindSocket(int i5, int i6) {
        return I().BindSocket(i5, i6);
    }

    public static synchronized String getAddrByName(int i5, String str) {
        String GetAddrByName;
        synchronized (FFNetworkConnectionManager.class) {
            GetAddrByName = I().GetAddrByName(i5, str);
        }
        return GetAddrByName;
    }

    public static synchronized void releaseNetwork(int i5) {
        synchronized (FFNetworkConnectionManager.class) {
            I().ReleaseNetwork(i5);
        }
    }

    public static synchronized void requestNetwork(int i5) {
        synchronized (FFNetworkConnectionManager.class) {
            I().RequestNetwork(i5);
        }
    }

    public static synchronized void startMonitoring(int i5) {
        synchronized (FFNetworkConnectionManager.class) {
            I().StartMonitoring(i5);
        }
    }

    public static synchronized void stopMonitoring(int i5) {
        synchronized (FFNetworkConnectionManager.class) {
            I().StopMonitoring(i5);
        }
    }

    public static boolean supportBindSocket() {
        return I().SupportBindSocket();
    }

    public static boolean supportGetAddrByName() {
        return I().SupportGetAddrByName();
    }

    public static boolean supportNetworkRequests() {
        return I().SupportNetworkRequests();
    }

    public abstract String BindSocket(int i5, int i6);

    public abstract String GetAddrByName(int i5, String str);

    public abstract void ReleaseNetwork(int i5);

    public abstract void RequestNetwork(int i5);

    public abstract void StartMonitoring(int i5);

    public abstract void StopMonitoring(int i5);

    public abstract boolean SupportBindSocket();

    public abstract boolean SupportGetAddrByName();

    public abstract boolean SupportNetworkRequests();
}
