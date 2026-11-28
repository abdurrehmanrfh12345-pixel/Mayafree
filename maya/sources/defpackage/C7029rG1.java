package defpackage;

import android.net.Uri;

/* renamed from: rG1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7029rG1 {
    public final Uri a;
    public final String b;
    public final String c;

    public C7029rG1(Uri uri, String str, String str2) {
        this.a = uri;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7029rG1)) {
            return false;
        }
        C7029rG1 c7029rG1 = (C7029rG1) obj;
        return TX2.b(this.a, c7029rG1.a) && TX2.b(this.b, c7029rG1.b) && TX2.b(this.c, c7029rG1.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Video(uri=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", mime=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
