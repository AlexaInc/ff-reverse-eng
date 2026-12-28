package co.datadome.sdk;

import Z7.D;
import android.app.Application;
import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import co.datadome.sdk.w;
import com.FF.voiceengine.FFVoiceConst;
import java.lang.ref.WeakReference;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class DataDomeSDK {

    public enum BackBehaviour {
        GO_BACKGROUND,
        BLOCKED,
        GO_BACK
    }

    public static class Builder extends o {

        /* renamed from: A, reason: collision with root package name */
        private static Date f9403A;

        /* renamed from: B, reason: collision with root package name */
        private static Date f9404B;

        /* renamed from: C, reason: collision with root package name */
        private static Date f9405C;

        /* renamed from: z, reason: collision with root package name */
        private VelocityTracker f9406z = null;

        Builder(Application application, String str, String str2) {
            this.f9451e = new WeakReference(application);
            this.f9454h = str;
            this.f9455i = str2;
            L();
        }

        private void L() {
            if (!DataDomeUtils.isValidParameter(this.f9454h).booleanValue()) {
                throw new NullPointerException("[DataDome] Missing DataDome client key.");
            }
            if (DataDomeUtils.isValidParameter(this.f9455i).booleanValue()) {
                return;
            }
            Log.e("DataDome", "Empty application version name.");
        }

        private static void P(Date date) {
            f9405C = date;
        }

        private static void Q(Date date) {
            f9403A = date;
        }

        private static void u(Date date) {
            f9404B = date;
        }

        protected Builder O(String str) {
            this.f9453g = str;
            return this;
        }

        public Builder activateDatadomeLogger(Boolean bool) {
            r(bool);
            return this;
        }

        public Map<String, String> addDataDomeHeaders(Map<String, String> map) {
            if (map == null) {
                map = new HashMap<>();
            }
            String mergeCookie = DataDomeUtils.mergeCookie(o.DATADOME_COOKIE_PREFIX + getCookie(), map.get(o.HTTP_HEADER_COOKIE));
            if (!mergeCookie.equals(o.DATADOME_COOKIE_PREFIX)) {
                map.put(o.HTTP_HEADER_COOKIE, mergeCookie);
            }
            if (!isBypassingAcceptHeader().booleanValue()) {
                map.put(o.HTTP_HEADER_ACCEPT, "application/json");
            }
            return map;
        }

        @Deprecated
        public Builder agent(String str) {
            this.userAgent = str;
            return this;
        }

        public Builder backBehaviour(BackBehaviour backBehaviour) {
            this.f9450d = backBehaviour;
            return this;
        }

        public Builder bypassAcceptHeader(Boolean bool) {
            this.bypassDataDomeAcceptHeader = bool;
            return this;
        }

        @Deprecated
        public void clearDataDomeCookie() {
            u.d((Context) this.f9451e.get(), this.f9454h).f();
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[3];
            Log.w("DataDome", "Please avoid using this method in production. Deleting the DataDome cookie can lead to unwanted response page display!\nCalled from " + stackTraceElement.getFileName() + " by method: " + stackTraceElement.getMethodName() + " at line: " + stackTraceElement.getLineNumber());
        }

        public String getCookie() {
            return i();
        }

        public String getCookieWithAttributes() {
            return y();
        }

        public void handleResponse(Integer num, Map<String, String> map, int i5, String str) {
            s(num, map, i5, str);
        }

        public void handleTouchEvent(MotionEvent motionEvent) {
            if (motionEvent == null) {
                return;
            }
            int actionMasked = motionEvent.getActionMasked();
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            if (actionMasked == 0) {
                VelocityTracker velocityTracker = this.f9406z;
                if (velocityTracker == null) {
                    this.f9406z = VelocityTracker.obtain();
                } else {
                    velocityTracker.clear();
                }
                this.f9406z.addMovement(motionEvent);
                if (f9404B == null || new Date().getTime() - f9404B.getTime() > 100) {
                    logTouchDownEvent(motionEvent.getX(), motionEvent.getY());
                    u(new Date());
                    return;
                }
                return;
            }
            if (actionMasked == 1) {
                if (this.f9406z == null) {
                    this.f9406z = VelocityTracker.obtain();
                }
                if (f9403A == null || new Date().getTime() - f9403A.getTime() > 100) {
                    logTouchUpEvent(motionEvent.getX(), motionEvent.getY());
                    Q(new Date());
                    return;
                }
                return;
            }
            if (actionMasked == 2) {
                if (this.f9406z == null) {
                    this.f9406z = VelocityTracker.obtain();
                }
                this.f9406z.addMovement(motionEvent);
                if (f9405C == null || new Date().getTime() - f9405C.getTime() > 100) {
                    this.f9406z.computeCurrentVelocity(FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF);
                    logTouchDownEvent(this.f9406z.getXVelocity(pointerId), this.f9406z.getYVelocity(pointerId));
                    P(new Date());
                    return;
                }
                return;
            }
            if (actionMasked == 3) {
                VelocityTracker velocityTracker2 = this.f9406z;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                }
                this.f9406z = null;
                return;
            }
            logEvent(a.UNKNOWN_TOUCH_EVENT.a("" + actionMasked));
        }

        public Boolean isBypassingAcceptHeader() {
            return this.bypassDataDomeAcceptHeader;
        }

        public Builder listener(DataDomeSDKListener dataDomeSDKListener) {
            this.f9457k = dataDomeSDKListener;
            return this;
        }

        public void logEvent(int i5, String str, String str2) {
            logEvent(new DataDomeEvent(i5, str, str2));
        }

        public void logTouchDownEvent(float f5, float f6) {
            logEvent(a.TOUCH_DOWN.a(String.format(Locale.getDefault(), "{\"x\":%.3f, \"y\":%.3f}", Float.valueOf(f5), Float.valueOf(f6))));
        }

        public void logTouchMoveEvent(float f5, float f6) {
            logEvent(a.TOUCH_MOVE.a(String.format(Locale.getDefault(), "{\"x\":%.3f, \"y\":%.3f}", Float.valueOf(f5), Float.valueOf(f6))));
        }

        public void logTouchUpEvent(float f5, float f6) {
            logEvent(a.TOUCH_UP.a(String.format(Locale.getDefault(), "{\"x\":%.3f, \"y\":%.3f}", Float.valueOf(f5), Float.valueOf(f6))));
        }

        public Builder manualListener(DataDomeSDKManualIntegrationListener dataDomeSDKManualIntegrationListener) {
            this.f9458l = dataDomeSDKManualIntegrationListener;
            return this;
        }

        public D process(D d5, Map<String, String> map, String str, Z7.e eVar) {
            if (DataDomeUtils.isValidParameter(this.f9453g).booleanValue()) {
                return d(d5, map, str, eVar);
            }
            throw new j();
        }

        public void setCookie(String str) {
            t(str);
        }

        public Builder setResponsePageLanguage(String str) {
            this.f9462p = str;
            return this;
        }

        public Boolean verifyResponse(String str, Map<String, String> map, int i5) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey().equalsIgnoreCase(o.HTTP_HEADER_SET_COOKIE)) {
                    String value = entry.getValue();
                    if (DataDomeUtils.isValidCookie(value).booleanValue()) {
                        setCookie(value);
                    }
                }
            }
            q(w.a.MANUAL);
            O(str).logEvent(a.RESPONSE_VALIDATION.a("sdk"));
            E();
            return Boolean.valueOf((i5 == 403 || i5 == 401) && !DataDomeUtils.isNullOrEmpty(j(map)).booleanValue());
        }

        public void handleResponse(Map<String, String> map, int i5, String str) {
            s(null, map, i5, str);
        }

        public void logEvent(a aVar, String str) {
            logEvent(aVar.a(str));
        }
    }

    public enum ResponseType {
        BLOCK,
        HARD_BLOCK,
        DEVICE_CHECK,
        REDIRECT,
        TRAP
    }

    public enum a {
        NULL_CONTEXT("empty applicationRef"),
        RESPONSE_VALIDATION("response validation"),
        CAPTCHA_SUCCESS("captcha success"),
        CAPTCHA_FAILURE("captcha failure"),
        TOUCH_DOWN("touch down"),
        TOUCH_UP("touch up"),
        TOUCH_MOVE("touch move"),
        SWIPE_LEFT("swipe left"),
        SWIPE_RIGHT("swipe right"),
        UNKNOWN_TOUCH_EVENT("Unknown touch event");


        /* renamed from: a, reason: collision with root package name */
        String f9419a;

        a(String str) {
            this.f9419a = str;
        }

        public DataDomeEvent a(String str) {
            return new DataDomeEvent(ordinal(), this.f9419a, str);
        }
    }

    public static Builder with(Application application, String str, String str2) {
        return new Builder(application, str, str2);
    }
}
