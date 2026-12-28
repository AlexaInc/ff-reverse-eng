package P2;

import com.garena.android.vodka.model.VodkaNetConfigs;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class j {
    public static Map a(VodkaNetConfigs vodkaNetConfigs) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (vodkaNetConfigs == null) {
            return linkedHashMap;
        }
        linkedHashMap.put("ptime", String.valueOf(vodkaNetConfigs.getAudioPtime()));
        linkedHashMap.put("maxplaybackrate", String.valueOf(vodkaNetConfigs.getAudioOpusMaxPlaybackRate()));
        linkedHashMap.put("inputsamplerate", String.valueOf(vodkaNetConfigs.getAudioOpusSampleRate()));
        linkedHashMap.put("outputsamplerate", String.valueOf(vodkaNetConfigs.getAudioOpusOutputSampleRate()));
        linkedHashMap.put("maxaveragebitrate", String.valueOf(vodkaNetConfigs.getAudioOpusMaxAverageBitRate()));
        linkedHashMap.put("complexity", String.valueOf(vodkaNetConfigs.getAudioOpusComplexity()));
        int audioOpusSignalType = vodkaNetConfigs.getAudioOpusSignalType();
        if (audioOpusSignalType != -1) {
            linkedHashMap.put("signaltype", String.valueOf(audioOpusSignalType));
        }
        linkedHashMap.put("useinbandfec", String.valueOf(vodkaNetConfigs.getAudioOpusUseInbandFec()));
        linkedHashMap.put("usedtx", String.valueOf(vodkaNetConfigs.getAudioOpusUseDtx()));
        linkedHashMap.put("sprop-stereo", String.valueOf(vodkaNetConfigs.getAudioOpusSpropStereo()));
        linkedHashMap.put("stereo", String.valueOf(vodkaNetConfigs.getAudioOpusStereo()));
        return linkedHashMap;
    }

    private static Set b(VodkaNetConfigs vodkaNetConfigs) {
        HashSet hashSet = new HashSet();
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

    private static Set c(Set set) {
        if (set.isEmpty()) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet();
        if (set.contains("http://www.ietf.org/id/draft-holmer-rmcat-transport-wide-cc-extensions-01")) {
            hashSet.add("transport-cc");
        }
        if (set.contains("http://www.webrtc.org/experiments/rtp-hdrext/abs-send-time")) {
            hashSet.add("goog-remb");
        }
        return hashSet;
    }

    private static boolean d(String str, Set set) {
        int indexOf;
        if (!str.startsWith("a=extmap:") || (indexOf = str.indexOf(32)) < 0) {
            return false;
        }
        String trim = str.substring(indexOf + 1).trim();
        int indexOf2 = trim.indexOf(32);
        if (indexOf2 >= 0) {
            trim = trim.substring(0, indexOf2);
        }
        return set.contains(trim);
    }

    private static boolean e(String str, Set set) {
        int indexOf;
        if (set.isEmpty() || !str.startsWith("a=rtcp-fb:") || (indexOf = str.indexOf(32)) < 0) {
            return false;
        }
        String trim = str.substring(indexOf + 1).trim();
        int indexOf2 = trim.indexOf(32);
        if (indexOf2 >= 0) {
            trim = trim.substring(0, indexOf2);
        }
        return set.contains(trim);
    }

    public static String f(String str, int i5, Map map) {
        if (str == null || str.isEmpty()) {
            O8.a.b("modifyFMTP: sdp is null or empty", new Object[0]);
            return str;
        }
        if (map == null || map.isEmpty()) {
            O8.a.h("modifyFMTP: keyValues is null or empty", new Object[0]);
            return str;
        }
        StringBuilder sb = new StringBuilder();
        String format = String.format("a=fmtp:%s ", Integer.valueOf(i5));
        for (String str2 : str.split("\n")) {
            String trim = str2.trim();
            if (trim.startsWith(format)) {
                String trim2 = trim.length() > format.length() ? trim.substring(format.length()).trim() : "";
                LinkedList linkedList = new LinkedList();
                HashMap hashMap = new HashMap();
                if (!trim2.isEmpty()) {
                    for (String str3 : trim2.split(";")) {
                        String trim3 = str3.trim();
                        Iterator it = map.entrySet().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Map.Entry entry = (Map.Entry) it.next();
                                String str4 = (String) entry.getKey();
                                if (trim3.startsWith(str4 + "=")) {
                                    trim3 = str4 + "=" + ((String) entry.getValue());
                                    hashMap.put(str4, Boolean.TRUE);
                                    break;
                                }
                            }
                        }
                        linkedList.add(trim3);
                    }
                }
                for (Map.Entry entry2 : map.entrySet()) {
                    String str5 = (String) entry2.getKey();
                    String str6 = (String) entry2.getValue();
                    if (!hashMap.containsKey(str5)) {
                        linkedList.add(str5 + "=" + str6);
                    }
                }
                trim = format + i.a(";", linkedList);
            }
            sb.append(trim);
            sb.append("\n");
        }
        return sb.toString();
    }

    public static String g(Map map) {
        if (map == null || map.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            if (sb.length() > 0) {
                sb.append(';');
            }
            sb.append((String) entry.getKey());
            sb.append('=');
            sb.append((String) entry.getValue());
        }
        return sb.toString();
    }

    public static String h(String str, VodkaNetConfigs vodkaNetConfigs) {
        if (str == null || str.isEmpty() || vodkaNetConfigs == null) {
            return str;
        }
        Set b5 = b(vodkaNetConfigs);
        return b5.isEmpty() ? str : i(str, b5, c(b5));
    }

    private static String i(String str, Set set, Set set2) {
        StringBuilder sb = new StringBuilder(str.length());
        int i5 = 0;
        for (String str2 : str.split("\n")) {
            String trim = str2.trim();
            if (d(trim, set) || e(trim, set2)) {
                i5++;
            } else {
                sb.append(str2);
                sb.append('\n');
            }
        }
        if (i5 > 0) {
            O8.a.a("stripDisabledRtpHeaderExtensions: dropped %d SDP line(s) for disabled extensions: %s", new Object[]{Integer.valueOf(i5), set});
        }
        int length = sb.length();
        if (length > 0) {
            int i6 = length - 1;
            if (sb.charAt(i6) == '\n' && !str.endsWith("\n")) {
                sb.deleteCharAt(i6);
            }
        }
        return sb.toString();
    }

    public static String j(String str) {
        if (str == null || str.isEmpty()) {
            return "<empty>";
        }
        StringBuilder sb = new StringBuilder();
        boolean z5 = false;
        int i5 = 0;
        boolean z6 = false;
        for (String str2 : str.split("\n")) {
            String trim = str2.trim();
            if (trim.startsWith("m=")) {
                boolean startsWith = trim.startsWith("m=audio");
                if (startsWith) {
                    z6 = true;
                }
                if (z5 && !startsWith) {
                    break;
                }
                z5 = startsWith;
            } else if (z5 && trim.startsWith("a=extmap:")) {
                String substring = trim.substring(9);
                if (i5 > 0) {
                    sb.append("  ");
                }
                sb.append('[');
                sb.append(substring);
                sb.append(']');
                i5++;
            }
        }
        return !z6 ? "<no audio m-line>" : i5 == 0 ? "<none>" : sb.toString();
    }
}
