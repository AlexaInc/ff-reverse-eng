package com.dts.freefireth;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.speech.RecognitionListener;
import android.speech.RecognitionSupport;
import android.speech.RecognitionSupportCallback;
import android.speech.SpeechRecognizer;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.unity3d.player.UnityPlayerActivity;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class SpeechRecognition {
    private static final String LOG_TAG = "SpeechRecognition";
    private static boolean _AutoRestart;
    private static boolean _Debug;
    private static boolean _DictationMode;
    private static boolean _LanguageDetection;
    private static String _Locale;
    private static boolean _MaximizeStandby;
    private static boolean _PreferOffline;
    private static boolean _ReportPartialResults;
    private static boolean _ReportRmsChanged;
    private static String _UnitySendMessageGameObjectName;
    private static ArrayList<Integer> _RestartErrors = new ArrayList<>();
    private static Gson gson = new Gson();
    private static SpeechRecognizer _SpeechRecognizer = null;
    private static boolean _IsRecordingAndRecognizing = false;

    private static class CheckRecognitionSupportResult {

        @SerializedName("Error")
        public int Error;

        @SerializedName("InstalledOnDevice")
        public String[] InstalledOnDevice;

        @SerializedName("Online")
        public String[] Online;

        @SerializedName("PendingOnDevice")
        public String[] PendingOnDevice;

        @SerializedName("SupportedOnDevice")
        public String[] SupportedOnDevice;

        private CheckRecognitionSupportResult() {
        }
    }

    private static class GetLanguageDetailsResult {

        @SerializedName("Error")
        public String Error;

        @SerializedName("Preferred")
        public String Preferred;

        @SerializedName("Supported")
        public String[] Supported;

        private GetLanguageDetailsResult() {
        }
    }

    private static class RecognitionListenerImpl implements RecognitionListener {
        private boolean _restarted;

        private static class RecognitionResults {

            @SerializedName("Results")
            public String[] Results;

            private RecognitionResults() {
            }
        }

        private RecognitionListenerImpl() {
            this._restarted = false;
        }

        private void Log(String str) {
            if (SpeechRecognition._Debug) {
                Log.v(SpeechRecognition.LOG_TAG, String.format("@RecgonitionListnerImpl(%d) %s", Integer.valueOf(hashCode()), str));
            }
        }

        @Override // android.speech.RecognitionListener
        public void onBeginningOfSpeech() {
            if (this._restarted) {
                Log("onBeginningOfSpeech: _restarted");
            } else {
                SpeechRecognition.sendToUnity("OnSpeechStarted", "");
            }
        }

        @Override // android.speech.RecognitionListener
        public void onBufferReceived(byte[] bArr) {
        }

        @Override // android.speech.RecognitionListener
        public void onEndOfSpeech() {
            if (this._restarted) {
                Log("onEndOfSpeech: _restarted");
                return;
            }
            SpeechRecognition.sendToUnity("OnSpeechStopped", "");
            if (!SpeechRecognition._AutoRestart || this._restarted) {
                return;
            }
            Log("onEndOfSpeech: restarting");
            this._restarted = true;
            SpeechRecognition._restart();
        }

        @Override // android.speech.RecognitionListener
        public void onError(int i5) {
            Log("onError: " + i5);
            if (this._restarted) {
                Log("onError: _restarted");
                return;
            }
            SpeechRecognition.sendToUnity("OnError", i5 + "");
            if (this._restarted || !SpeechRecognition._RestartErrors.contains(Integer.valueOf(i5))) {
                return;
            }
            Log("onError: restarting");
            this._restarted = true;
            SpeechRecognition._restart();
        }

        @Override // android.speech.RecognitionListener
        public void onEvent(int i5, Bundle bundle) {
            if (this._restarted) {
                Log("onEvent: _restarted");
                return;
            }
            SpeechRecognizerEvent speechRecognizerEvent = new SpeechRecognizerEvent();
            speechRecognizerEvent.EventType = i5;
            speechRecognizerEvent.EventParams = bundle;
            String json = SpeechRecognition.gson.toJson(speechRecognizerEvent);
            Log("onEvent: " + json);
            SpeechRecognition.sendToUnity("OnEvent", json);
        }

        @Override // android.speech.RecognitionListener
        public void onLanguageDetection(@NonNull Bundle bundle) {
            bundle.getStringArrayList("top_locale_alternatives");
            SpeechRecognition.sendToUnity("OnLanguageDetection", bundle.getString("detected_language"));
        }

        @Override // android.speech.RecognitionListener
        public void onPartialResults(Bundle bundle) {
            if (this._restarted) {
                Log("onPartialResults: _restarted");
                return;
            }
            ArrayList<String> stringArrayList = bundle.getStringArrayList("results_recognition");
            if (stringArrayList != null) {
                RecognitionResults recognitionResults = new RecognitionResults();
                String[] strArr = new String[stringArrayList.size()];
                recognitionResults.Results = strArr;
                stringArrayList.toArray(strArr);
                SpeechRecognition.sendToUnity("OnPartialResults", SpeechRecognition.gson.toJson(recognitionResults));
            }
        }

        @Override // android.speech.RecognitionListener
        public void onReadyForSpeech(Bundle bundle) {
            if (this._restarted) {
                Log("onReadyForSpeech: _restarted");
            } else {
                SpeechRecognition.sendToUnity("OnReadyForSpeech", SpeechRecognition.gson.toJson(bundle));
            }
        }

        @Override // android.speech.RecognitionListener
        public void onResults(Bundle bundle) {
            if (this._restarted) {
                Log("onResults: _restarted");
                return;
            }
            ArrayList<String> stringArrayList = bundle.getStringArrayList("results_recognition");
            RecognitionResults recognitionResults = new RecognitionResults();
            if (stringArrayList != null) {
                String[] strArr = new String[stringArrayList.size()];
                recognitionResults.Results = strArr;
                stringArrayList.toArray(strArr);
            }
            String json = SpeechRecognition.gson.toJson(recognitionResults);
            Log("onResults: " + json);
            SpeechRecognition.sendToUnity("OnResults", json);
            if (!SpeechRecognition._AutoRestart || this._restarted) {
                return;
            }
            Log("onResults: restarting");
            this._restarted = true;
            SpeechRecognition._restart();
        }

        @Override // android.speech.RecognitionListener
        public void onRmsChanged(float f5) {
            if (SpeechRecognition._ReportRmsChanged) {
                SpeechRecognition.sendToUnity("OnRmsChanged", f5 + "");
            }
        }
    }

    private static class SpeechRecognizerEvent {

        @SerializedName("EventParams")
        public Bundle EventParams;

        @SerializedName("EventType")
        public int EventType;

        private SpeechRecognizerEvent() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void _restart() {
        _stop();
        FFAPI.MainActivity.runOnUiThread(new Runnable() { // from class: com.dts.freefireth.SpeechRecognition.5
            @Override // java.lang.Runnable
            public void run() {
                SpeechRecognition._start();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void _start() {
        try {
            if (_SpeechRecognizer == null) {
                SpeechRecognizer createSpeechRecognizer = SpeechRecognizer.createSpeechRecognizer(FFAPI.MainActivity);
                _SpeechRecognizer = createSpeechRecognizer;
                createSpeechRecognizer.setRecognitionListener(new RecognitionListenerImpl());
            }
            _SpeechRecognizer.startListening(getRecognizerIntent());
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void _stop() {
        try {
            _SpeechRecognizer.stopListening();
            _SpeechRecognizer.destroy();
            _SpeechRecognizer = null;
        } catch (Throwable th) {
            Log.e(LOG_TAG, "@stopRecordingAndRecognizing", th);
        }
    }

    public static boolean checkRecognitionSupport() {
        if (FFAPI.MainActivity == null || Build.VERSION.SDK_INT < 33) {
            return false;
        }
        FFAPI.MainActivity.runOnUiThread(new Runnable() { // from class: com.dts.freefireth.SpeechRecognition.2
            @Override // java.lang.Runnable
            public void run() {
                Executor mainExecutor;
                final SpeechRecognizer createSpeechRecognizer = SpeechRecognizer.createSpeechRecognizer(FFAPI.MainActivity);
                createSpeechRecognizer.setRecognitionListener(new RecognitionListenerImpl());
                Intent recognizerIntent = SpeechRecognition.getRecognizerIntent();
                mainExecutor = FFAPI.MainActivity.getMainExecutor();
                createSpeechRecognizer.checkRecognitionSupport(recognizerIntent, mainExecutor, new RecognitionSupportCallback() { // from class: com.dts.freefireth.SpeechRecognition.2.1
                    @Override // android.speech.RecognitionSupportCallback
                    public void onError(int i5) {
                        Log.w(SpeechRecognition.LOG_TAG, "checkRecognitionSupport.onError: " + i5);
                        CheckRecognitionSupportResult checkRecognitionSupportResult = new CheckRecognitionSupportResult();
                        checkRecognitionSupportResult.Error = i5;
                        createSpeechRecognizer.destroy();
                        SpeechRecognition.sendToUnity("OnCheckRecognitionSupport", SpeechRecognition.gson.toJson(checkRecognitionSupportResult));
                    }

                    @Override // android.speech.RecognitionSupportCallback
                    public void onSupportResult(@NonNull RecognitionSupport recognitionSupport) {
                        List onlineLanguages;
                        List supportedOnDeviceLanguages;
                        List installedOnDeviceLanguages;
                        List pendingOnDeviceLanguages;
                        List pendingOnDeviceLanguages2;
                        List installedOnDeviceLanguages2;
                        List supportedOnDeviceLanguages2;
                        List onlineLanguages2;
                        CheckRecognitionSupportResult checkRecognitionSupportResult = new CheckRecognitionSupportResult();
                        String[] strArr = new String[0];
                        onlineLanguages = recognitionSupport.getOnlineLanguages();
                        if (onlineLanguages != null) {
                            onlineLanguages2 = recognitionSupport.getOnlineLanguages();
                            checkRecognitionSupportResult.Online = (String[]) onlineLanguages2.toArray(strArr);
                        }
                        supportedOnDeviceLanguages = recognitionSupport.getSupportedOnDeviceLanguages();
                        if (supportedOnDeviceLanguages != null) {
                            supportedOnDeviceLanguages2 = recognitionSupport.getSupportedOnDeviceLanguages();
                            checkRecognitionSupportResult.SupportedOnDevice = (String[]) supportedOnDeviceLanguages2.toArray(strArr);
                        }
                        installedOnDeviceLanguages = recognitionSupport.getInstalledOnDeviceLanguages();
                        if (installedOnDeviceLanguages != null) {
                            installedOnDeviceLanguages2 = recognitionSupport.getInstalledOnDeviceLanguages();
                            checkRecognitionSupportResult.InstalledOnDevice = (String[]) installedOnDeviceLanguages2.toArray(strArr);
                        }
                        pendingOnDeviceLanguages = recognitionSupport.getPendingOnDeviceLanguages();
                        if (pendingOnDeviceLanguages != null) {
                            pendingOnDeviceLanguages2 = recognitionSupport.getPendingOnDeviceLanguages();
                            checkRecognitionSupportResult.PendingOnDevice = (String[]) pendingOnDeviceLanguages2.toArray(strArr);
                        }
                        createSpeechRecognizer.destroy();
                        SpeechRecognition.sendToUnity("OnCheckRecognitionSupport", SpeechRecognition.gson.toJson(checkRecognitionSupportResult));
                    }
                });
            }
        });
        return true;
    }

    public static boolean getLanguageDetails(String str) {
        if (FFAPI.MainActivity == null) {
            return false;
        }
        Intent intent = new Intent("android.speech.action.GET_LANGUAGE_DETAILS");
        if (str != null && str.length() > 0) {
            intent.setPackage(str);
        }
        try {
            FFAPI.MainActivity.sendOrderedBroadcast(intent, null, new BroadcastReceiver() { // from class: com.dts.freefireth.SpeechRecognition.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent2) {
                    GetLanguageDetailsResult getLanguageDetailsResult = new GetLanguageDetailsResult();
                    Bundle resultExtras = getResultExtras(true);
                    if (resultExtras != null) {
                        getLanguageDetailsResult.Preferred = resultExtras.getString("android.speech.extra.LANGUAGE_PREFERENCE");
                        ArrayList<String> stringArrayList = resultExtras.getStringArrayList("android.speech.extra.SUPPORTED_LANGUAGES");
                        if (stringArrayList != null) {
                            String[] strArr = new String[stringArrayList.size()];
                            getLanguageDetailsResult.Supported = strArr;
                            stringArrayList.toArray(strArr);
                        }
                    }
                    SpeechRecognition.sendToUnity("OnGetLanguageDetails", SpeechRecognition.gson.toJson(getLanguageDetailsResult));
                }
            }, null, -1, null, null);
            return true;
        } catch (Exception e5) {
            GetLanguageDetailsResult getLanguageDetailsResult = new GetLanguageDetailsResult();
            getLanguageDetailsResult.Error = e5.getMessage();
            sendToUnity("OnGetLanguageDetails", gson.toJson(getLanguageDetailsResult));
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Intent getRecognizerIntent() {
        Intent intent = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        intent.putExtra("calling_package", FFAPI.MainActivity.getApplication().getPackageName());
        if (_Debug) {
            Log.v(LOG_TAG, String.format("getRecognizerIntent: dictation mode: %b", Boolean.valueOf(_DictationMode)));
            Log.v(LOG_TAG, String.format("getRecognizerIntent: maximize standby: %b", Boolean.valueOf(_MaximizeStandby)));
        }
        if (_DictationMode) {
            intent.putExtra("android.speech.extra.DICTATION_MODE", true);
        }
        if (_MaximizeStandby) {
            intent.putExtra("android.speech.extras.SPEECH_INPUT_MINIMUM_LENGTH_MILLIS", Integer.MAX_VALUE);
            intent.putExtra("android.speech.extras.SPEECH_INPUT_COMPLETE_SILENCE_LENGTH_MILLIS", Integer.MAX_VALUE);
            intent.putExtra("android.speech.extras.SPEECH_INPUT_POSSIBLY_COMPLETE_SILENCE_LENGTH_MILLIS", Integer.MAX_VALUE);
        }
        if (_PreferOffline) {
            if (Build.VERSION.SDK_INT >= 23) {
                intent.putExtra("android.speech.extra.PREFER_OFFLINE", true);
            } else {
                intent.putExtra("android.speech.extra.PREFER_OFFLINE", true);
            }
        }
        intent.putExtra("android.speech.extra.PARTIAL_RESULTS", _ReportPartialResults);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form");
        String str = _Locale;
        if (str != null) {
            intent.putExtra("android.speech.extra.LANGUAGE", str);
            return intent;
        }
        if (Build.VERSION.SDK_INT < 34 || !_LanguageDetection) {
            intent.putExtra("android.speech.extra.LANGUAGE", Locale.getDefault().toString());
            return intent;
        }
        intent.putExtra("android.speech.extra.ENABLE_LANGUAGE_DETECTION", true);
        intent.putExtra("android.speech.extra.ENABLE_LANGUAGE_SWITCH", "balanced");
        return intent;
    }

    public static boolean isRecordingAndRecognizing() {
        return _SpeechRecognizer != null && _IsRecordingAndRecognizing;
    }

    public static void preferOffline(boolean z5) {
        _PreferOffline = z5;
    }

    public static void reportPartialResults(boolean z5) {
        _ReportPartialResults = z5;
    }

    public static void reportRmsChanged(boolean z5) {
        _ReportRmsChanged = z5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sendToUnity(String str, String str2) {
        String str3 = _UnitySendMessageGameObjectName;
        if (str3 == null || str3.length() <= 0) {
            return;
        }
        FFMainActivity.FFSendToUnity(_UnitySendMessageGameObjectName, str, str2);
    }

    public static void setAutoRestart(boolean z5) {
        _AutoRestart = z5;
    }

    public static void setDebug(boolean z5) {
        _Debug = z5;
    }

    public static void setDictationMode(boolean z5) {
        _DictationMode = z5;
    }

    public static void setLanguageDetection(boolean z5) {
        _LanguageDetection = z5;
    }

    public static boolean setLocale(String str) {
        if (str == null || str.length() <= 0) {
            _Locale = null;
            return false;
        }
        _Locale = str;
        return true;
    }

    public static void setMaximizeStandby(boolean z5) {
        _MaximizeStandby = z5;
    }

    public static boolean setRestartOnError(int i5, boolean z5) {
        if (z5) {
            if (_RestartErrors.contains(Integer.valueOf(i5))) {
                return false;
            }
            _RestartErrors.add(Integer.valueOf(i5));
            return true;
        }
        if (!_RestartErrors.contains(Integer.valueOf(i5))) {
            return false;
        }
        _RestartErrors.remove(i5);
        return true;
    }

    public static void setUnitySendMessageGameObjectName(String str) {
        _UnitySendMessageGameObjectName = str;
    }

    public static boolean startRecordingAndRecognizing() {
        if (FFAPI.MainActivity == null) {
            return false;
        }
        if (isRecordingAndRecognizing()) {
            return true;
        }
        try {
            FFAPI.MainActivity.runOnUiThread(new Runnable() { // from class: com.dts.freefireth.SpeechRecognition.3
                @Override // java.lang.Runnable
                public void run() {
                    boolean unused = SpeechRecognition._IsRecordingAndRecognizing = true;
                    SpeechRecognition._start();
                }
            });
            return true;
        } catch (Throwable th) {
            Log.e(LOG_TAG, "@startRecordingAndRecognizing", th);
            return false;
        }
    }

    public static boolean stopRecordingAndRecognizing() {
        UnityPlayerActivity unityPlayerActivity = FFAPI.MainActivity;
        if (unityPlayerActivity == null || _SpeechRecognizer == null) {
            return false;
        }
        unityPlayerActivity.runOnUiThread(new Runnable() { // from class: com.dts.freefireth.SpeechRecognition.4
            @Override // java.lang.Runnable
            public void run() {
                SpeechRecognition._stop();
                boolean unused = SpeechRecognition._IsRecordingAndRecognizing = false;
            }
        });
        return true;
    }

    public static boolean supportSpeechRecognition() {
        return SpeechRecognizer.isRecognitionAvailable(FFAPI.MainActivity);
    }
}
