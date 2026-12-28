package com.freefire.vibratefeature;

/* loaded from: /home/user/ff_apk/classes.dex */
public class VibrateUtil {
    private static android.media.AudioAttributes _AudioAttrs;
    private static android.os.VibrationAttributes _VibAttrs;
    private static android.os.Vibrator _Vibrator;
    private static java.util.HashMap<java.lang.Integer, long[]> _patternMap = new java.util.HashMap<>();
    private static java.util.HashMap<java.lang.Integer, android.os.VibrationEffect> _vibEffectMap = new java.util.HashMap<>();

    public static void SetupPattern(android.app.Activity activity, int i9, long[] jArr) {
        android.os.VibrationEffect createWaveform;
        if (_Vibrator == null) {
            _Vibrator = (android.os.Vibrator) activity.getSystemService("vibrator");
        }
        _patternMap.put(java.lang.Integer.valueOf(i9), jArr);
        if (SupportAmplitudeControl()) {
            java.util.HashMap<java.lang.Integer, android.os.VibrationEffect> hashMap = _vibEffectMap;
            java.lang.Integer valueOf = java.lang.Integer.valueOf(i9);
            createWaveform = android.os.VibrationEffect.createWaveform(jArr, -1);
            hashMap.put(valueOf, createWaveform);
        }
    }

    public static boolean StartVibrate(int i9) {
        android.os.VibrationEffect a9;
        android.os.VibrationAttributes createForUsage;
        if (!SupportAmplitudeControl() || (a9 = com.appff.haptic.a.j.a(_vibEffectMap.get(java.lang.Integer.valueOf(i9)))) == null) {
            long[] jArr = _patternMap.get(java.lang.Integer.valueOf(i9));
            if (jArr == null) {
                return false;
            }
            _Vibrator.vibrate(jArr, -1);
            return true;
        }
        if (android.os.Build.VERSION.SDK_INT >= 33) {
            if (_VibAttrs == null) {
                createForUsage = android.os.VibrationAttributes.createForUsage(19);
                _VibAttrs = createForUsage;
            }
            _Vibrator.vibrate(a9, _VibAttrs);
        } else {
            if (_AudioAttrs == null) {
                _AudioAttrs = new android.media.AudioAttributes.Builder().setContentType(4).setUsage(14).build();
            }
            _Vibrator.vibrate(a9, _AudioAttrs);
        }
        return true;
    }

    public static boolean StopVibrate() {
        android.os.Vibrator vibrator = _Vibrator;
        if (vibrator == null) {
            return false;
        }
        vibrator.cancel();
        return true;
    }

    public static boolean SupportAmplitudeControl() {
        return android.os.Build.VERSION.SDK_INT >= 26;
    }

    public static void SetupPattern(android.app.Activity activity, int i9, long[] jArr, int[] iArr) {
        android.os.VibrationEffect createWaveform;
        if (_Vibrator == null) {
            _Vibrator = (android.os.Vibrator) activity.getSystemService("vibrator");
        }
        if (SupportAmplitudeControl()) {
            java.util.HashMap<java.lang.Integer, android.os.VibrationEffect> hashMap = _vibEffectMap;
            java.lang.Integer valueOf = java.lang.Integer.valueOf(i9);
            createWaveform = android.os.VibrationEffect.createWaveform(jArr, iArr, -1);
            hashMap.put(valueOf, createWaveform);
        }
    }
}
