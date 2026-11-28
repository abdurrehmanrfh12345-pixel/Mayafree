package defpackage;

import android.net.Uri;

/* loaded from: classes.dex */
public final class HQ {
    public final Uri a;
    public final boolean b;

    public HQ(boolean z, Uri uri) {
        this.a = uri;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!HQ.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        HQ hq = (HQ) obj;
        return TX2.b(this.a, hq.a) && this.b == hq.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }
}
