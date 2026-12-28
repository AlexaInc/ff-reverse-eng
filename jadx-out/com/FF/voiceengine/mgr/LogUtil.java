package com.FF.voiceengine.mgr;

/* loaded from: /home/user/ff_apk/classes.dex */
public class LogUtil {
    public static void SaveLogcat(java.lang.String str) {
        try {
            java.io.BufferedReader bufferedReader = new java.io.BufferedReader(new java.io.InputStreamReader(java.lang.Runtime.getRuntime().exec("logcat -v time -d ").getInputStream()));
            java.io.BufferedWriter bufferedWriter = new java.io.BufferedWriter(new java.io.OutputStreamWriter(new java.io.FileOutputStream(str)));
            while (true) {
                java.lang.String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    bufferedWriter.close();
                    return;
                } else {
                    bufferedWriter.write(readLine);
                    bufferedWriter.write("\n");
                }
            }
        } catch (java.lang.Exception unused) {
        }
    }
}
