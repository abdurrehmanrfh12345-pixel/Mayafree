package defpackage;

import java.util.List;

/* renamed from: o81, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6248o81 {
    public final long a;
    public final String b;
    public final int c;
    public final List d;
    public final boolean e;

    public C6248o81(long j, String str, int i, List list, boolean z) {
        this.a = j;
        this.b = str;
        this.c = i;
        this.d = list;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6248o81)) {
            return false;
        }
        C6248o81 c6248o81 = (C6248o81) obj;
        return this.a == c6248o81.a && TX2.b(this.b, c6248o81.b) && this.c == c6248o81.c && TX2.b(this.d, c6248o81.d) && this.e == c6248o81.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + AbstractC8232w42.d(this.d, IB0.d(this.c, AbstractC2628Zg2.i(Long.hashCode(this.a) * 31, this.b, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DocResult(docId=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", pieces=");
        sb.append(this.c);
        sb.append(", fields=");
        sb.append(this.d);
        sb.append(", modelRan=");
        return YK1.c(sb, this.e, ")");
    }
}
