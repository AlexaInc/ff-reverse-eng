package com.dts.freefireth;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class _NtfTask implements Parcelable {
    public static final Parcelable.Creator<_NtfTask> CREATOR = new Parcelable.Creator<_NtfTask>() { // from class: com.dts.freefireth._NtfTask.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public _NtfTask createFromParcel(Parcel parcel) {
            return new _NtfTask(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public _NtfTask[] newArray(int i5) {
            return new _NtfTask[i5];
        }
    };
    public String channel_id;
    public String content;
    public String guid;
    public int notification_id;
    public int notify_type;
    public int repeat_interval_ms;
    public int repeat_times;
    public long time_ms;
    public String title;
    public String uri;

    public _NtfTask(Parcel parcel) {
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
        return System.currentTimeMillis() > this.time_ms + ((long) (this.repeat_times * this.repeat_interval_ms));
    }

    public long NextTime() {
        if (IsExpired()) {
            return -1L;
        }
        return (((long) Math.ceil((System.currentTimeMillis() - this.time_ms) / this.repeat_interval_ms)) * this.repeat_interval_ms) + this.time_ms;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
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
