package com.dts.freefireth.network;

import android.os.Build;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyManager;
import android.util.Log;
import com.dts.freefireth.FFAndroidModule;
import com.dts.freefireth.FFMainActivity;
import java.util.concurrent.Executor;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class FFDataConnectionStateManager extends FFAndroidModule {
    private static final String DATA_CONNECTION_STATE_CHANGED = "OnDataConnectionStateChanged";
    protected static final String LOG_TAG = "FFDataConnStateMgr";
    private static FFDataConnectionStateManager _I;

    private static final class FFDataConnectionStateManager_16_TO_30 extends FFDataConnectionStateManager {
        private FFPhoneStateListener _PhoneStateListener;

        private class FFPhoneStateListener extends PhoneStateListener {
            private FFPhoneStateListener() {
            }

            @Override // android.telephony.PhoneStateListener
            public void onDataConnectionStateChanged(int i5, int i6) {
                FFMainActivity.FFSendToUnity(((FFAndroidModule) FFDataConnectionStateManager_16_TO_30.this)._UnityHandler, FFDataConnectionStateManager.DATA_CONNECTION_STATE_CHANGED, FFNetworkAPI.getDataNetworkTypeString(i6) + "|" + FFNetworkAPI.getDataNetworkStateString(i5));
            }
        }

        private FFDataConnectionStateManager_16_TO_30() {
        }

        @Override // com.dts.freefireth.network.FFDataConnectionStateManager
        public void StartMonitoring() {
            if (this._PhoneStateListener == null) {
                this._PhoneStateListener = new FFPhoneStateListener();
            }
            try {
                TelephonyManager().listen(this._PhoneStateListener, 64);
            } catch (Throwable th) {
                Log.e(FFDataConnectionStateManager.LOG_TAG, "TelephonyManager.listen LISTEN_DATA_CONNECTION_STATE", th);
            }
        }

        @Override // com.dts.freefireth.network.FFDataConnectionStateManager
        public void StopMonitoring() {
            if (this._PhoneStateListener != null) {
                try {
                    TelephonyManager().listen(this._PhoneStateListener, 0);
                } catch (Throwable th) {
                    Log.e(FFDataConnectionStateManager.LOG_TAG, "TelephonyManager.listen LISTEN_NONE", th);
                }
            }
        }
    }

    private static final class FFDataConnectionStateManager_31_ABOVE extends FFDataConnectionStateManager {
        private FFTelephonyCallback _TelephonyCallback;

        private class FFTelephonyCallback extends TelephonyCallback implements TelephonyCallback.DataConnectionStateListener {
            private FFTelephonyCallback() {
            }

            @Override // android.telephony.TelephonyCallback.DataConnectionStateListener
            public void onDataConnectionStateChanged(int i5, int i6) {
                FFMainActivity.FFSendToUnity(((FFAndroidModule) FFDataConnectionStateManager_31_ABOVE.this)._UnityHandler, FFDataConnectionStateManager.DATA_CONNECTION_STATE_CHANGED, FFNetworkAPI.getDataNetworkTypeString(i6) + "|" + FFNetworkAPI.getDataNetworkStateString(i5));
            }
        }

        private FFDataConnectionStateManager_31_ABOVE() {
        }

        @Override // com.dts.freefireth.network.FFDataConnectionStateManager
        public void StartMonitoring() {
            Executor mainExecutor;
            if (this._TelephonyCallback == null) {
                this._TelephonyCallback = new FFTelephonyCallback();
            }
            try {
                TelephonyManager TelephonyManager = TelephonyManager();
                mainExecutor = this._MainActivity.getMainExecutor();
                TelephonyManager.registerTelephonyCallback(mainExecutor, this._TelephonyCallback);
            } catch (Throwable th) {
                Log.e(FFDataConnectionStateManager.LOG_TAG, "TelephonyManager.registerTelephonyCallback", th);
            }
        }

        @Override // com.dts.freefireth.network.FFDataConnectionStateManager
        public void StopMonitoring() {
            if (this._TelephonyCallback != null) {
                try {
                    TelephonyManager().unregisterTelephonyCallback(this._TelephonyCallback);
                } catch (Throwable th) {
                    Log.e(FFDataConnectionStateManager.LOG_TAG, "TelephonyManager.unregisterTelephonyCallback", th);
                }
            }
        }
    }

    public static synchronized FFDataConnectionStateManager I() {
        FFDataConnectionStateManager fFDataConnectionStateManager;
        synchronized (FFDataConnectionStateManager.class) {
            try {
                if (_I == null) {
                    if (Build.VERSION.SDK_INT >= 31) {
                        _I = new FFDataConnectionStateManager_31_ABOVE();
                    } else {
                        _I = new FFDataConnectionStateManager_16_TO_30();
                    }
                }
                fFDataConnectionStateManager = _I;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fFDataConnectionStateManager;
    }

    public static synchronized void startMonitoringDataConnectionState() {
        synchronized (FFDataConnectionStateManager.class) {
            I().StartMonitoring();
        }
    }

    public static synchronized void stopMonitoringDataConnectionState() {
        synchronized (FFDataConnectionStateManager.class) {
            I().StopMonitoring();
        }
    }

    public abstract void StartMonitoring();

    public abstract void StopMonitoring();

    protected TelephonyManager TelephonyManager() {
        return (TelephonyManager) this._MainActivity.getSystemService("phone");
    }
}
