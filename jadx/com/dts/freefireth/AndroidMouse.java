package com.dts.freefireth;

import android.view.MotionEvent;
import com.google.gson.Gson;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class AndroidMouse {
    public static final int PRIMARY_BUTTON = 0;
    public static final int SECONDARY_BUTTON = 1;
    public static final int TERTIARY_BUTTON = 2;
    private static MouseStatus_RealTime _InputStatus;
    private static MouseStatus_UnityFrame _OutputStatus;
    private static Gson gson = new Gson();

    private static class ButtonStatus {
        public boolean JustPressed;
        public boolean JustReleased;
        public boolean Pressing;

        private ButtonStatus() {
        }
    }

    private static class MotionEventJSON {
        public String action;
        public boolean left;
        public boolean mid;
        public boolean right;
        public float scroll_h;
        public float scroll_v;
        public String source;

        /* renamed from: x, reason: collision with root package name */
        public float f10941x;

        /* renamed from: y, reason: collision with root package name */
        public float f10942y;

        private MotionEventJSON() {
        }
    }

    private static class MouseStatus_RealTime {
        public boolean[] Buttons;
        public float CapturedPointer_DeltaX;
        public float CapturedPointer_DeltaY;
        public boolean Dirty;
        public float GenericMotionEvent_X;
        public float GenericMotionEvent_Y;
        public float ScrollH;
        public float ScrollV;

        private MouseStatus_RealTime() {
            this.Dirty = false;
            this.CapturedPointer_DeltaX = 0.0f;
            this.CapturedPointer_DeltaY = 0.0f;
            this.GenericMotionEvent_X = 0.0f;
            this.GenericMotionEvent_Y = 0.0f;
            this.ScrollH = 0.0f;
            this.ScrollV = 0.0f;
            this.Buttons = new boolean[]{false, false, false};
        }
    }

    private static class MouseStatus_UnityFrame {
        public ButtonStatus[] Buttons;
        public float DeltaScrollH;
        public float DeltaScrollV;
        public float DeltaX;
        public float DeltaY;
        public boolean HasPointerCapture;
        public float ScrollH;
        public float ScrollV;

        /* renamed from: X, reason: collision with root package name */
        public float f10943X;

        /* renamed from: Y, reason: collision with root package name */
        public float f10944Y;

        private MouseStatus_UnityFrame() {
            this.Buttons = new ButtonStatus[]{new ButtonStatus(), new ButtonStatus(), new ButtonStatus()};
        }
    }

    static {
        _InputStatus = new MouseStatus_RealTime();
        _OutputStatus = new MouseStatus_UnityFrame();
    }

    private static boolean _hasPointerCapture() {
        FFMainActivity fFMainActivity = FFAPI.MainActivity;
        if (fFMainActivity == null) {
            return false;
        }
        return fFMainActivity.hasPointerCapture();
    }

    public static float getDeltaScrollHorizontal() {
        return _OutputStatus.DeltaScrollH;
    }

    public static float getDeltaScrollVertical() {
        return _OutputStatus.DeltaScrollV;
    }

    public static float getMouseDeltaX() {
        return _OutputStatus.DeltaX;
    }

    public static float getMouseDeltaY() {
        return _OutputStatus.DeltaY;
    }

    public static float getMouseX() {
        return _OutputStatus.f10943X;
    }

    public static float getMouseY() {
        return _OutputStatus.f10944Y;
    }

    public static float getScrollHorizontal() {
        return _OutputStatus.ScrollH;
    }

    public static float getScrollVertical() {
        return _OutputStatus.ScrollV;
    }

    public static boolean hasPointerCapture() {
        return _OutputStatus.HasPointerCapture;
    }

    public static boolean isPressingButton(int i5) {
        return _OutputStatus.Buttons[i5].Pressing;
    }

    public static boolean justPressedButton(int i5) {
        return _OutputStatus.Buttons[i5].JustPressed;
    }

    public static boolean justReleasedButton(int i5) {
        return _OutputStatus.Buttons[i5].JustReleased;
    }

    public static void onCapturedPointer(MotionEvent motionEvent) {
        synchronized (_InputStatus) {
            MouseStatus_RealTime mouseStatus_RealTime = _InputStatus;
            mouseStatus_RealTime.Dirty = true;
            mouseStatus_RealTime.CapturedPointer_DeltaX += motionEvent.getX();
            _InputStatus.CapturedPointer_DeltaY += motionEvent.getY();
            updateInputMouseStatus(motionEvent);
        }
    }

    public static void onGenericMotionEvent(MotionEvent motionEvent) {
        synchronized (_InputStatus) {
            MouseStatus_RealTime mouseStatus_RealTime = _InputStatus;
            mouseStatus_RealTime.Dirty = true;
            mouseStatus_RealTime.GenericMotionEvent_X = motionEvent.getX();
            _InputStatus.GenericMotionEvent_Y = motionEvent.getY();
            updateInputMouseStatus(motionEvent);
        }
    }

    public static void onUnityFrame() {
        boolean _hasPointerCapture = _hasPointerCapture();
        synchronized (_InputStatus) {
            try {
                MouseStatus_UnityFrame mouseStatus_UnityFrame = _OutputStatus;
                if (mouseStatus_UnityFrame.HasPointerCapture != _hasPointerCapture) {
                    mouseStatus_UnityFrame.HasPointerCapture = _hasPointerCapture;
                    mouseStatus_UnityFrame.DeltaX = 0.0f;
                    mouseStatus_UnityFrame.DeltaY = 0.0f;
                    MouseStatus_RealTime mouseStatus_RealTime = _InputStatus;
                    if (mouseStatus_RealTime.Dirty) {
                        if (_hasPointerCapture) {
                            mouseStatus_UnityFrame.f10943X = 0.0f;
                            mouseStatus_UnityFrame.f10944Y = 0.0f;
                            mouseStatus_RealTime.CapturedPointer_DeltaX = 0.0f;
                            mouseStatus_RealTime.CapturedPointer_DeltaY = 0.0f;
                        } else {
                            mouseStatus_UnityFrame.f10943X = mouseStatus_RealTime.GenericMotionEvent_X;
                            mouseStatus_UnityFrame.f10944Y = mouseStatus_RealTime.GenericMotionEvent_Y;
                        }
                    }
                } else {
                    MouseStatus_RealTime mouseStatus_RealTime2 = _InputStatus;
                    if (!mouseStatus_RealTime2.Dirty) {
                        mouseStatus_UnityFrame.DeltaX = 0.0f;
                        mouseStatus_UnityFrame.DeltaY = 0.0f;
                    } else if (_hasPointerCapture) {
                        float f5 = mouseStatus_RealTime2.CapturedPointer_DeltaX;
                        mouseStatus_UnityFrame.DeltaX = f5;
                        float f6 = mouseStatus_RealTime2.CapturedPointer_DeltaY;
                        mouseStatus_UnityFrame.DeltaY = f6;
                        mouseStatus_UnityFrame.f10943X += f5;
                        mouseStatus_UnityFrame.f10944Y += f6;
                        mouseStatus_RealTime2.CapturedPointer_DeltaX = 0.0f;
                        mouseStatus_RealTime2.CapturedPointer_DeltaY = 0.0f;
                    } else {
                        float f7 = mouseStatus_RealTime2.GenericMotionEvent_X;
                        mouseStatus_UnityFrame.DeltaX = f7 - mouseStatus_UnityFrame.f10943X;
                        float f8 = mouseStatus_RealTime2.GenericMotionEvent_Y;
                        mouseStatus_UnityFrame.DeltaY = f8 - mouseStatus_UnityFrame.f10944Y;
                        mouseStatus_UnityFrame.f10943X = f7;
                        mouseStatus_UnityFrame.f10944Y = f8;
                    }
                }
                MouseStatus_RealTime mouseStatus_RealTime3 = _InputStatus;
                if (mouseStatus_RealTime3.Dirty) {
                    float f9 = mouseStatus_RealTime3.ScrollH;
                    mouseStatus_UnityFrame.DeltaScrollH = f9 - mouseStatus_UnityFrame.DeltaScrollH;
                    float f10 = mouseStatus_RealTime3.ScrollV;
                    mouseStatus_UnityFrame.DeltaScrollV = f10 - mouseStatus_UnityFrame.DeltaScrollV;
                    mouseStatus_UnityFrame.ScrollH = f9;
                    mouseStatus_UnityFrame.ScrollV = f10;
                    int i5 = 0;
                    while (true) {
                        boolean[] zArr = _InputStatus.Buttons;
                        if (i5 >= zArr.length) {
                            break;
                        }
                        ButtonStatus buttonStatus = _OutputStatus.Buttons[i5];
                        boolean z5 = buttonStatus.Pressing;
                        boolean z6 = true;
                        buttonStatus.JustPressed = !z5 && zArr[i5];
                        if (!z5 || zArr[i5]) {
                            z6 = false;
                        }
                        buttonStatus.JustReleased = z6;
                        buttonStatus.Pressing = zArr[i5];
                        zArr[i5] = false;
                        i5++;
                    }
                } else {
                    mouseStatus_UnityFrame.DeltaScrollH = 0.0f;
                    mouseStatus_UnityFrame.DeltaScrollV = 0.0f;
                    for (int i6 = 0; i6 < _InputStatus.Buttons.length; i6++) {
                        ButtonStatus buttonStatus2 = _OutputStatus.Buttons[i6];
                        buttonStatus2.JustPressed = false;
                        buttonStatus2.JustReleased = false;
                    }
                }
                _InputStatus.Dirty = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void registerCapturedPointerListener() {
        FFMainActivity fFMainActivity = FFAPI.MainActivity;
        if (fFMainActivity == null) {
            return;
        }
        fFMainActivity.registerCapturedPointerListener();
    }

    public static void registerGenericMotionEventListener() {
        FFMainActivity fFMainActivity = FFAPI.MainActivity;
        if (fFMainActivity == null) {
            return;
        }
        fFMainActivity.registerGenericMotionEventListener();
    }

    public static void releasePointerCapture() {
        FFMainActivity fFMainActivity = FFAPI.MainActivity;
        if (fFMainActivity == null) {
            return;
        }
        fFMainActivity.releasePointerCapture();
    }

    public static void requestPointerCapture() {
        FFMainActivity fFMainActivity = FFAPI.MainActivity;
        if (fFMainActivity == null) {
            return;
        }
        fFMainActivity.requestPointerCapture();
    }

    private static void sendMotionEventToUnity(String str, MotionEvent motionEvent) {
    }

    public static void unregisterCapturedPointerListener() {
        FFMainActivity fFMainActivity = FFAPI.MainActivity;
        if (fFMainActivity == null) {
            return;
        }
        fFMainActivity.unregisterCapturedPointerListener();
    }

    public static void unregisterGenericMotionEventListener() {
        FFMainActivity fFMainActivity = FFAPI.MainActivity;
        if (fFMainActivity == null) {
            return;
        }
        fFMainActivity.unregisterGenericMotionEventListener();
    }

    private static void updateInputMouseStatus(MotionEvent motionEvent) {
        _InputStatus.ScrollH = motionEvent.getAxisValue(10);
        _InputStatus.ScrollV = motionEvent.getAxisValue(9);
        int i5 = 0;
        while (true) {
            boolean[] zArr = _InputStatus.Buttons;
            if (i5 >= zArr.length) {
                return;
            }
            zArr[i5] = zArr[i5] | motionEvent.isButtonPressed(1 << i5);
            i5++;
        }
    }
}
