package org.webrtc;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class SessionDescription {
    public final java.lang.String description;
    public final org.webrtc.SessionDescription.Type type;

    public enum Type {
        OFFER,
        PRANSWER,
        ANSWER,
        ROLLBACK;

        public java.lang.String canonicalForm() {
            return name().toLowerCase(java.util.Locale.US);
        }
    }

    @org.webrtc.CalledByNative
    public SessionDescription(org.webrtc.SessionDescription.Type type, java.lang.String str) {
        this.type = type;
        this.description = str;
    }

    @org.webrtc.CalledByNative
    java.lang.String getDescription() {
        return this.description;
    }

    @org.webrtc.CalledByNative
    java.lang.String getTypeInCanonicalForm() {
        return this.type.canonicalForm();
    }
}
