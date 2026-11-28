package defpackage;

import android.net.Uri;

/* renamed from: fg0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4130fg0 {
    public final long a;
    public final Uri b;
    public final long c;
    public final long d;

    public C4130fg0(long j, Uri uri, long j2, long j3) {
        this.a = j;
        this.b = uri;
        this.c = j2;
        this.d = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4130fg0)) {
            return false;
        }
        C4130fg0 c4130fg0 = (C4130fg0) obj;
        return this.a == c4130fg0.a && TX2.b(this.b, c4130fg0.b) && this.c == c4130fg0.c && this.d == c4130fg0.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + YK1.b(this.c, (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Photo(id=");
        sb.append(this.a);
        sb.append(", uri=");
        sb.append(this.b);
        sb.append(", addedSec=");
        sb.append(this.c);
        sb.append(", modifiedSec=");
        return AbstractC5894mj.h(this.d, ")", sb);
    }
}
