package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class RTCStats {
    private final java.lang.String id;
    private final java.util.Map<java.lang.String, java.lang.Object> members;
    private final long timestampUs;
    private final java.lang.String type;

    public RTCStats(long j9, java.lang.String str, java.lang.String str2, java.util.Map<java.lang.String, java.lang.Object> map) {
        this.timestampUs = j9;
        this.type = str;
        this.id = str2;
        this.members = map;
    }

    private static void appendValue(java.lang.StringBuilder sb, java.lang.Object obj) {
        if (!(obj instanceof java.lang.Object[])) {
            if (!(obj instanceof java.lang.String)) {
                sb.append(obj);
                return;
            }
            sb.append('\"');
            sb.append(obj);
            sb.append('\"');
            return;
        }
        java.lang.Object[] objArr = (java.lang.Object[]) obj;
        sb.append('[');
        for (int i9 = 0; i9 < objArr.length; i9++) {
            if (i9 != 0) {
                sb.append(", ");
            }
            appendValue(sb, objArr[i9]);
        }
        sb.append(']');
    }

    @org.webrtc.CalledByNative
    static org.webrtc.RTCStats create(long j9, java.lang.String str, java.lang.String str2, java.util.Map map) {
        return new org.webrtc.RTCStats(j9, str, str2, map);
    }

    public java.lang.String getId() {
        return this.id;
    }

    public java.util.Map<java.lang.String, java.lang.Object> getMembers() {
        return this.members;
    }

    public double getTimestampUs() {
        return this.timestampUs;
    }

    public java.lang.String getType() {
        return this.type;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("{ timestampUs: ");
        sb.append(this.timestampUs);
        sb.append(", type: ");
        sb.append(this.type);
        sb.append(", id: ");
        sb.append(this.id);
        for (java.util.Map.Entry<java.lang.String, java.lang.Object> entry : this.members.entrySet()) {
            sb.append(", ");
            sb.append(entry.getKey());
            sb.append(": ");
            appendValue(sb, entry.getValue());
        }
        sb.append(" }");
        return sb.toString();
    }
}
