package com.garena.android.vodka.model;

/* loaded from: /home/user/ff_apk/classes.dex */
public enum ErrorCode {
    SUCCESS(0),
    DATA_PARSE_FAILED(1),
    INVALID_PARAMETER(2),
    SERVER_ERROR(3),
    INTERNAL_ERROR(4),
    INVALID_CLIENT_VERSION(5),
    INVALID_URL(6),
    MICROPHONE_NOT_AUTHORIZED(7),
    ERROR_NOT_INIT(8),
    INVALID_STATE(9),
    NETWORK_ERROR(com.FF.voiceengine.FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_EOF),
    MAJOR_LOGIN_FAILED(1001),
    TCP_CONNECT_FAILED(1002),
    TCP_MESSAGE_SEND_FAILED(1005),
    TCP_MESSAGE_RECEIVE_FAILED(1006),
    TCP_MESSAGE_PARSE_FAILED(1007),
    TCP_ClOSE_FAILED(1008),
    TCP_RECONNECT_FAIL_AGAIN(1009),
    TCP_RECONNECT_FAILED_MAX_RETRIED(1010),
    SIGNALING_STREAM_DISCONNECTED(2001),
    SIGNALING_STREAM_INIT_FAILED(2002),
    SIGNALING_STREAM_HEARTBEAT_TIMEOUT(2003),
    JOIN_CHANNEL_FAILED(3001),
    JOIN_CHANNEL_FULL(3002),
    JOIN_CHANNEL_NOT_JOINED(3003),
    JOIN_CHANNEL_RECEIVED_TRICKLE_ERROR(3004),
    JOIN_CHANNEL_LOCAL_SDP_CREATE_FAILED(3005),
    JOIN_CHANNEL_LOCAL_SDP_SET_FAILED(3006),
    JOIN_CHANNEL_REMOTE_SDP_SET_FAILED(3007),
    JOIN_CHANNEL_REMOTE_SDP_NOT_RECEIVED(3008),
    JOIN_CHANNEL_REMOTE_TRICKLE_NOT_RECEIVED(3009),
    JOIN_CHANNEL_ALREADY_CONNECTED(3010),
    ACCOUNT_MULTI_LOGIN(4001),
    ACCOUNT_INVALID_CLIENT(4002),
    ACCOUNT_IN_BLACKLIST(4003),
    ACCOUNT_LEVEL_UP(4004),
    ACCOUNT_ROLE_CHANGED(4005);

    private final int code;

    ErrorCode(int i9) {
        this.code = i9;
    }

    public static com.garena.android.vodka.model.ErrorCode fromCode(int i9) {
        for (com.garena.android.vodka.model.ErrorCode errorCode : values()) {
            if (errorCode.code == i9) {
                return errorCode;
            }
        }
        throw new java.lang.IllegalArgumentException("Invalid GvErrorCode: " + i9);
    }

    public int getCode() {
        return this.code;
    }

    @Override // java.lang.Enum
    public java.lang.String toString() {
        return java.lang.String.valueOf(this.code);
    }
}
