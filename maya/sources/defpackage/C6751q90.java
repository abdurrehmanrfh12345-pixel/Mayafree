package defpackage;

import java.util.List;

/* renamed from: q90, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6751q90 {
    public final long a;
    public final String b;
    public final List c;
    public final List d;
    public final boolean e;

    public C6751q90(long j, String str, List list, List list2, boolean z) {
        this.a = j;
        this.b = str;
        this.c = list;
        this.d = list2;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6751q90)) {
            return false;
        }
        C6751q90 c6751q90 = (C6751q90) obj;
        return this.a == c6751q90.a && TX2.b(this.b, c6751q90.b) && TX2.b(this.c, c6751q90.c) && TX2.b(this.d, c6751q90.d) && this.e == c6751q90.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + AbstractC8232w42.d(this.d, AbstractC8232w42.d(this.c, AbstractC2628Zg2.i(Long.hashCode(this.a) * 31, this.b, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Sighting(at=");
        sb.append(this.a);
        sb.append(", lens=");
        sb.append(this.b);
        sb.append(", seen=");
        sb.append(this.c);
        sb.append(", stable=");
        sb.append(this.d);
        sb.append(", ready=");
        return YK1.c(sb, this.e, ")");
    }
}
