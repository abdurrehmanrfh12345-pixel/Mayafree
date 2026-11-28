package defpackage;

import android.net.Uri;

/* renamed from: wl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8401wl {
    public final Uri a;

    public C8401wl(Uri uri) {
        if (uri == null) {
            throw new NullPointerException("Null outputUri");
        }
        this.a = uri;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C8401wl)) {
            return false;
        }
        return this.a.equals(((C8401wl) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "OutputResults{outputUri=" + this.a + "}";
    }
}
