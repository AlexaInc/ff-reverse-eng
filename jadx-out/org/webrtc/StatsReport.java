package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class StatsReport {
    public final java.lang.String id;
    public final double timestamp;
    public final java.lang.String type;
    public final org.webrtc.StatsReport.Value[] values;

    public static class Value {
        public final java.lang.String name;
        public final java.lang.String value;

        @org.webrtc.CalledByNative("Value")
        public Value(java.lang.String str, java.lang.String str2) {
            this.name = str;
            this.value = str2;
        }

        public java.lang.String toString() {
            return "[" + this.name + ": " + this.value + "]";
        }
    }

    @org.webrtc.CalledByNative
    public StatsReport(java.lang.String str, java.lang.String str2, double d9, org.webrtc.StatsReport.Value[] valueArr) {
        this.id = str;
        this.type = str2;
        this.timestamp = d9;
        this.values = valueArr;
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("id: ");
        sb.append(this.id);
        sb.append(", type: ");
        sb.append(this.type);
        sb.append(", timestamp: ");
        sb.append(this.timestamp);
        sb.append(", values: ");
        int i9 = 0;
        while (true) {
            org.webrtc.StatsReport.Value[] valueArr = this.values;
            if (i9 >= valueArr.length) {
                return sb.toString();
            }
            sb.append(valueArr[i9].toString());
            sb.append(", ");
            i9++;
        }
    }
}
