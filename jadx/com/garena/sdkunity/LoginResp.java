package com.garena.sdkunity;

import android.util.Log;
import com.beetalk.sdk.B0;
import com.beetalk.sdk.C0755s;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class LoginResp {
    public String accessToken;
    public int errCode;
    public String exceptionMessage;
    public String exceptionStackTrace;
    public String extraMessage;
    public String openID;
    public int originalPlatform;
    public int platform;
    public int primaryPlatform;
    public int status;

    public static LoginResp OnSessionProcessed(C0755s c0755s, Exception exc) {
        return OnSessionProcessed(c0755s, exc, 0);
    }

    public static LoginResp OnSessionProcessed(C0755s c0755s, Exception exc, int i5) {
        String b5;
        LoginResp loginResp = new LoginResp();
        loginResp.platform = i5;
        if (c0755s != null) {
            loginResp.status = c0755s.G().b();
            loginResp.errCode = c0755s.y();
            if (c0755s.D().intValue() != 0) {
                loginResp.platform = c0755s.D().intValue();
            }
        }
        if (exc != null) {
            loginResp.exceptionMessage = exc.getMessage();
            if ((exc instanceof W2.b) && (b5 = ((W2.b) exc).b()) != null && b5.length() > 0) {
                loginResp.extraMessage = b5;
            }
            StackTraceElement[] stackTrace = exc.getStackTrace();
            if (stackTrace != null && stackTrace.length > 0) {
                String[] strArr = new String[stackTrace.length];
                for (int i6 = 0; i6 < stackTrace.length; i6++) {
                    strArr[i6] = stackTrace[i6].toString();
                }
                loginResp.exceptionStackTrace = com.garena.android.vodka.model.a.a("\n", strArr);
            }
            return loginResp;
        }
        if (c0755s.G() == B0.TOKEN_AVAILABLE) {
            loginResp.openID = c0755s.C();
            loginResp.accessToken = c0755s.H().c();
            if (c0755s.D().intValue() != 0) {
                loginResp.platform = c0755s.D().intValue();
            }
            loginResp.originalPlatform = c0755s.H().i();
            loginResp.primaryPlatform = c0755s.H().j().intValue();
            return loginResp;
        }
        if (c0755s.G() == B0.CLOSED_WITH_ERROR || c0755s.G() == B0.CLOSED) {
            Log.e(Const.LogTag, "Login Fail");
            return loginResp;
        }
        Log.e(Const.LogTag, "Ignoring session status: " + c0755s.G().toString());
        return loginResp;
    }
}
