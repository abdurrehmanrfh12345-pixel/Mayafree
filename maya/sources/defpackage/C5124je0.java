package defpackage;

import android.app.Notification;

/* renamed from: je0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5124je0 {
    public final int a;
    public final int b;
    public final Notification c;

    public C5124je0(int i, Notification notification, int i2) {
        this.a = i;
        this.c = notification;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5124je0.class != obj.getClass()) {
            return false;
        }
        C5124je0 c5124je0 = (C5124je0) obj;
        if (this.a == c5124je0.a && this.b == c5124je0.b) {
            return this.c.equals(c5124je0.c);
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + (((this.a * 31) + this.b) * 31);
    }

    public final String toString() {
        return "ForegroundInfo{mNotificationId=" + this.a + ", mForegroundServiceType=" + this.b + ", mNotification=" + this.c + '}';
    }
}
