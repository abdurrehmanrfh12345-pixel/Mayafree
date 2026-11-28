package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class FH {
    public final long a;
    public final boolean b;
    public final String c;
    public final List d;

    public FH(long j, boolean z, String str, List list) {
        this.a = j;
        this.b = z;
        this.c = str;
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FH)) {
            return false;
        }
        FH fh = (FH) obj;
        return this.a == fh.a && this.b == fh.b && TX2.b(this.c, fh.c) && TX2.b(this.d, fh.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.h(Long.hashCode(this.a) * 31, 31, this.b), this.c, 31);
    }

    public final String toString() {
        return "Msg(at=" + this.a + ", fromUser=" + this.b + ", text=" + this.c + ", attached=" + this.d + ")";
    }
}
