package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class MediaConstraints {
    public final java.util.List<org.webrtc.MediaConstraints.KeyValuePair> mandatory = new java.util.ArrayList();
    public final java.util.List<org.webrtc.MediaConstraints.KeyValuePair> optional = new java.util.ArrayList();

    public static class KeyValuePair {
        private final java.lang.String key;
        private final java.lang.String value;

        public KeyValuePair(java.lang.String str, java.lang.String str2) {
            this.key = str;
            this.value = str2;
        }

        public boolean equals(java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                org.webrtc.MediaConstraints.KeyValuePair keyValuePair = (org.webrtc.MediaConstraints.KeyValuePair) obj;
                if (this.key.equals(keyValuePair.key) && this.value.equals(keyValuePair.value)) {
                    return true;
                }
            }
            return false;
        }

        @org.webrtc.CalledByNative("KeyValuePair")
        public java.lang.String getKey() {
            return this.key;
        }

        @org.webrtc.CalledByNative("KeyValuePair")
        public java.lang.String getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.key.hashCode() + this.value.hashCode();
        }

        public java.lang.String toString() {
            return this.key + ": " + this.value;
        }
    }

    private static java.lang.String stringifyKeyValuePairList(java.util.List<org.webrtc.MediaConstraints.KeyValuePair> list) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder("[");
        for (org.webrtc.MediaConstraints.KeyValuePair keyValuePair : list) {
            if (sb.length() > 1) {
                sb.append(", ");
            }
            sb.append(keyValuePair.toString());
        }
        sb.append("]");
        return sb.toString();
    }

    @org.webrtc.CalledByNative
    java.util.List<org.webrtc.MediaConstraints.KeyValuePair> getMandatory() {
        return this.mandatory;
    }

    @org.webrtc.CalledByNative
    java.util.List<org.webrtc.MediaConstraints.KeyValuePair> getOptional() {
        return this.optional;
    }

    public java.lang.String toString() {
        return "mandatory: " + stringifyKeyValuePairList(this.mandatory) + ", optional: " + stringifyKeyValuePairList(this.optional);
    }
}
