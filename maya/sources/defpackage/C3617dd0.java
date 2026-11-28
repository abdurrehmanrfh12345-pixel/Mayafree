package defpackage;

import android.net.Uri;

/* renamed from: dd0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3617dd0 {
    public final long a;
    public final Uri b;
    public final long c;
    public final String d;
    public final String e;

    public C3617dd0(long j, Uri uri, long j2, String str, String str2) {
        this.a = j;
        this.b = uri;
        this.c = j2;
        this.d = str;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3617dd0)) {
            return false;
        }
        C3617dd0 c3617dd0 = (C3617dd0) obj;
        return this.a == c3617dd0.a && TX2.b(this.b, c3617dd0.b) && this.c == c3617dd0.c && TX2.b(this.d, c3617dd0.d) && TX2.b(this.e, c3617dd0.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC2628Zg2.i(YK1.b(this.c, (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31, 31), this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Item(id=");
        sb.append(this.a);
        sb.append(", uri=");
        sb.append(this.b);
        sb.append(", modifiedSec=");
        sb.append(this.c);
        sb.append(", name=");
        sb.append(this.d);
        sb.append(", mime=");
        return AbstractC6454oy.g(sb, this.e, ")");
    }
}
