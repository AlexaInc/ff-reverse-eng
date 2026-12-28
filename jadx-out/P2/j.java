package P2;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class j {
    public static java.util.Map a(com.garena.android.vodka.model.VodkaNetConfigs vodkaNetConfigs) {
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        if (vodkaNetConfigs == null) {
            return linkedHashMap;
        }
        linkedHashMap.put("ptime", java.lang.String.valueOf(vodkaNetConfigs.getAudioPtime()));
        linkedHashMap.put("maxplaybackrate", java.lang.String.valueOf(vodkaNetConfigs.getAudioOpusMaxPlaybackRate()));
        linkedHashMap.put("inputsamplerate", java.lang.String.valueOf(vodkaNetConfigs.getAudioOpusSampleRate()));
        linkedHashMap.put("outputsamplerate", java.lang.String.valueOf(vodkaNetConfigs.getAudioOpusOutputSampleRate()));
        linkedHashMap.put("maxaveragebitrate", java.lang.String.valueOf(vodkaNetConfigs.getAudioOpusMaxAverageBitRate()));
        linkedHashMap.put("complexity", java.lang.String.valueOf(vodkaNetConfigs.getAudioOpusComplexity()));
        int audioOpusSignalType = vodkaNetConfigs.getAudioOpusSignalType();
        if (audioOpusSignalType != -1) {
            linkedHashMap.put("signaltype", java.lang.String.valueOf(audioOpusSignalType));
        }
        linkedHashMap.put("useinbandfec", java.lang.String.valueOf(vodkaNetConfigs.getAudioOpusUseInbandFec()));
        linkedHashMap.put("usedtx", java.lang.String.valueOf(vodkaNetConfigs.getAudioOpusUseDtx()));
        linkedHashMap.put("sprop-stereo", java.lang.String.valueOf(vodkaNetConfigs.getAudioOpusSpropStereo()));
        linkedHashMap.put("stereo", java.lang.String.valueOf(vodkaNetConfigs.getAudioOpusStereo()));
        return linkedHashMap;
    }

    private static java.util.Set b(com.garena.android.vodka.model.VodkaNetConfigs vodkaNetConfigs) {
        java.util.HashSet hashSet = new java.util.HashSet();
        if (!vodkaNetConfigs.isAudioRtpExtensionAudioLevelEnabled()) {
            hashSet.add("urn:ietf:params:rtp-hdrext:ssrc-audio-level");
        }
        if (!vodkaNetConfigs.isAudioRtpExtensionAbsSendTimeEnabled()) {
            hashSet.add("http://www.webrtc.org/experiments/rtp-hdrext/abs-send-time");
        }
        if (!vodkaNetConfigs.isAudioRtpExtensionTransportCcEnabled()) {
            hashSet.add("http://www.ietf.org/id/draft-holmer-rmcat-transport-wide-cc-extensions-01");
        }
        return hashSet;
    }

    private static java.util.Set c(java.util.Set set) {
        if (set.isEmpty()) {
            return java.util.Collections.EMPTY_SET;
        }
        java.util.HashSet hashSet = new java.util.HashSet();
        if (set.contains("http://www.ietf.org/id/draft-holmer-rmcat-transport-wide-cc-extensions-01")) {
            hashSet.add("transport-cc");
        }
        if (set.contains("http://www.webrtc.org/experiments/rtp-hdrext/abs-send-time")) {
            hashSet.add("goog-remb");
        }
        return hashSet;
    }

    private static boolean d(java.lang.String str, java.util.Set set) {
        int indexOf;
        if (!str.startsWith("a=extmap:") || (indexOf = str.indexOf(32)) < 0) {
            return false;
        }
        java.lang.String trim = str.substring(indexOf + 1).trim();
        int indexOf2 = trim.indexOf(32);
        if (indexOf2 >= 0) {
            trim = trim.substring(0, indexOf2);
        }
        return set.contains(trim);
    }

    private static boolean e(java.lang.String str, java.util.Set set) {
        int indexOf;
        if (set.isEmpty() || !str.startsWith("a=rtcp-fb:") || (indexOf = str.indexOf(32)) < 0) {
            return false;
        }
        java.lang.String trim = str.substring(indexOf + 1).trim();
        int indexOf2 = trim.indexOf(32);
        if (indexOf2 >= 0) {
            trim = trim.substring(0, indexOf2);
        }
        return set.contains(trim);
    }

    public static java.lang.String f(java.lang.String str, int i9, java.util.Map map) {
        if (str == null || str.isEmpty()) {
            O8.a.b("modifyFMTP: sdp is null or empty", new java.lang.Object[0]);
            return str;
        }
        if (map == null || map.isEmpty()) {
            O8.a.h("modifyFMTP: keyValues is null or empty", new java.lang.Object[0]);
            return str;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        java.lang.String format = java.lang.String.format("a=fmtp:%s ", java.lang.Integer.valueOf(i9));
        for (java.lang.String str2 : str.split("\n")) {
            java.lang.String trim = str2.trim();
            if (trim.startsWith(format)) {
                java.lang.String trim2 = trim.length() > format.length() ? trim.substring(format.length()).trim() : "";
                java.util.LinkedList linkedList = new java.util.LinkedList();
                java.util.HashMap hashMap = new java.util.HashMap();
                if (!trim2.isEmpty()) {
                    for (java.lang.String str3 : trim2.split(";")) {
                        java.lang.String trim3 = str3.trim();
                        java.util.Iterator it = map.entrySet().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                java.util.Map.Entry entry = (java.util.Map.Entry) it.next();
                                java.lang.String str4 = (java.lang.String) entry.getKey();
                                if (trim3.startsWith(str4 + "=")) {
                                    trim3 = str4 + "=" + ((java.lang.String) entry.getValue());
                                    hashMap.put(str4, java.lang.Boolean.TRUE);
                                    break;
                                }
                            }
                        }
                        linkedList.add(trim3);
                    }
                }
                for (java.util.Map.Entry entry2 : map.entrySet()) {
                    java.lang.String str5 = (java.lang.String) entry2.getKey();
                    java.lang.String str6 = (java.lang.String) entry2.getValue();
                    if (!hashMap.containsKey(str5)) {
                        linkedList.add(str5 + "=" + str6);
                    }
                }
                trim = format + P2.i.a(";", linkedList);
            }
            sb.append(trim);
            sb.append("\n");
        }
        return sb.toString();
    }

    public static java.lang.String g(java.util.Map map) {
        if (map == null || map.isEmpty()) {
            return "";
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (java.util.Map.Entry entry : map.entrySet()) {
            if (sb.length() > 0) {
                sb.append(';');
            }
            sb.append((java.lang.String) entry.getKey());
            sb.append('=');
            sb.append((java.lang.String) entry.getValue());
        }
        return sb.toString();
    }

    public static java.lang.String h(java.lang.String str, com.garena.android.vodka.model.VodkaNetConfigs vodkaNetConfigs) {
        if (str == null || str.isEmpty() || vodkaNetConfigs == null) {
            return str;
        }
        java.util.Set b9 = b(vodkaNetConfigs);
        return b9.isEmpty() ? str : i(str, b9, c(b9));
    }

    private static java.lang.String i(java.lang.String str, java.util.Set set, java.util.Set set2) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder(str.length());
        int i9 = 0;
        for (java.lang.String str2 : str.split("\n")) {
            java.lang.String trim = str2.trim();
            if (d(trim, set) || e(trim, set2)) {
                i9++;
            } else {
                sb.append(str2);
                sb.append('\n');
            }
        }
        if (i9 > 0) {
            O8.a.a("stripDisabledRtpHeaderExtensions: dropped %d SDP line(s) for disabled extensions: %s", java.lang.Integer.valueOf(i9), set);
        }
        int length = sb.length();
        if (length > 0) {
            int i10 = length - 1;
            if (sb.charAt(i10) == '\n' && !str.endsWith("\n")) {
                sb.deleteCharAt(i10);
            }
        }
        return sb.toString();
    }

    public static java.lang.String j(java.lang.String str) {
        if (str == null || str.isEmpty()) {
            return "<empty>";
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        boolean z9 = false;
        int i9 = 0;
        boolean z10 = false;
        for (java.lang.String str2 : str.split("\n")) {
            java.lang.String trim = str2.trim();
            if (trim.startsWith("m=")) {
                boolean startsWith = trim.startsWith("m=audio");
                if (startsWith) {
                    z10 = true;
                }
                if (z9 && !startsWith) {
                    break;
                }
                z9 = startsWith;
            } else if (z9 && trim.startsWith("a=extmap:")) {
                java.lang.String substring = trim.substring(9);
                if (i9 > 0) {
                    sb.append("  ");
                }
                sb.append('[');
                sb.append(substring);
                sb.append(']');
                i9++;
            }
        }
        return !z10 ? "<no audio m-line>" : i9 == 0 ? "<none>" : sb.toString();
    }
}
