package com.dts.freefireth;

/* loaded from: /home/user/ff_apk/classes.dex */
class _NtfTask implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.dts.freefireth._NtfTask> CREATOR = new android.os.Parcelable.Creator<com.dts.freefireth._NtfTask>() { // from class: com.dts.freefireth._NtfTask.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public com.dts.freefireth._NtfTask createFromParcel(android.os.Parcel parcel) {
            return new com.dts.freefireth._NtfTask(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public com.dts.freefireth._NtfTask[] newArray(int i9) {
            return new com.dts.freefireth._NtfTask[i9];
        }
    };
    public java.lang.String channel_id;
    public java.lang.String content;
    public java.lang.String guid;
    public int notification_id;
    public int notify_type;
    public int repeat_interval_ms;
    public int repeat_times;
    public long time_ms;
    public java.lang.String title;
    public java.lang.String uri;

    public _NtfTask(android.os.Parcel parcel) {
        this.notification_id = parcel.readInt();
        this.time_ms = parcel.readLong();
        this.repeat_times = parcel.readInt();
        this.repeat_interval_ms = parcel.readInt();
        this.title = parcel.readString();
        this.content = parcel.readString();
        this.uri = parcel.readString();
        this.channel_id = parcel.readString();
        this.notify_type = parcel.readInt();
        this.guid = parcel.readString();
    }

    public boolean IsExpired() {
        return java.lang.System.currentTimeMillis() > this.time_ms + ((long) (this.repeat_times * this.repeat_interval_ms));
    }

    public long NextTime() {
        if (IsExpired()) {
            return -1L;
        }
        return (((long) java.lang.Math.ceil((java.lang.System.currentTimeMillis() - this.time_ms) / this.repeat_interval_ms)) * this.repeat_interval_ms) + this.time_ms;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeInt(this.notification_id);
        parcel.writeLong(this.time_ms);
        parcel.writeInt(this.repeat_times);
        parcel.writeInt(this.repeat_interval_ms);
        parcel.writeString(this.title);
        parcel.writeString(this.content);
        parcel.writeString(this.uri);
        parcel.writeString(this.channel_id);
        parcel.writeInt(this.notify_type);
        parcel.writeString(this.guid);
    }

    public _NtfTask() {
    }
}
