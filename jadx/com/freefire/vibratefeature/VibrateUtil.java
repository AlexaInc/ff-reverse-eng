package com.freefire.vibratefeature;

import android.app.Activity;
import android.media.AudioAttributes;
import android.os.Build;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.appff.haptic.a.j;
import java.util.HashMap;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class VibrateUtil {
    private static AudioAttributes _AudioAttrs;
    private static VibrationAttributes _VibAttrs;
    private static Vibrator _Vibrator;
    private static HashMap<Integer, long[]> _patternMap = new HashMap<>();
    private static HashMap<Integer, VibrationEffect> _vibEffectMap = new HashMap<>();

    public static void SetupPattern(Activity activity, int i5, long[] jArr) {
        VibrationEffect createWaveform;
        if (_Vibrator == null) {
            _Vibrator = (Vibrator) activity.getSystemService("vibrator");
        }
        _patternMap.put(Integer.valueOf(i5), jArr);
        if (SupportAmplitudeControl()) {
            HashMap<Integer, VibrationEffect> hashMap = _vibEffectMap;
            Integer valueOf = Integer.valueOf(i5);
            createWaveform = VibrationEffect.createWaveform(jArr, -1);
            hashMap.put(valueOf, createWaveform);
        }
    }

    public static boolean StartVibrate(int i5) {
        VibrationEffect a5;
        VibrationAttributes createForUsage;
        if (!SupportAmplitudeControl() || (a5 = j.a(_vibEffectMap.get(Integer.valueOf(i5)))) == null) {
            long[] jArr = _patternMap.get(Integer.valueOf(i5));
            if (jArr == null) {
                return false;
            }
            _Vibrator.vibrate(jArr, -1);
            return true;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            if (_VibAttrs == null) {
                createForUsage = VibrationAttributes.createForUsage(19);
                _VibAttrs = createForUsage;
            }
            _Vibrator.vibrate(a5, _VibAttrs);
        } else {
            if (_AudioAttrs == null) {
                _AudioAttrs = new AudioAttributes.Builder().setContentType(4).setUsage(14).build();
            }
            _Vibrator.vibrate(a5, _AudioAttrs);
        }
        return true;
    }

    public static boolean StopVibrate() {
        Vibrator vibrator = _Vibrator;
        if (vibrator == null) {
            return false;
        }
        vibrator.cancel();
        return true;
    }

    public static boolean SupportAmplitudeControl() {
        return Build.VERSION.SDK_INT >= 26;
    }

    public static void SetupPattern(Activity activity, int i5, long[] jArr, int[] iArr) {
        VibrationEffect createWaveform;
        if (_Vibrator == null) {
            _Vibrator = (Vibrator) activity.getSystemService("vibrator");
        }
        if (SupportAmplitudeControl()) {
            HashMap<Integer, VibrationEffect> hashMap = _vibEffectMap;
            Integer valueOf = Integer.valueOf(i5);
            createWaveform = VibrationEffect.createWaveform(jArr, iArr, -1);
            hashMap.put(valueOf, createWaveform);
        }
    }
}
