package defpackage;

/* renamed from: bo, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3159bo {
    public final long a;
    public final int b;
    public final float c;
    public final boolean d;
    public final boolean e;

    public C3159bo(long j, int i, float f, boolean z, boolean z2) {
        this.a = j;
        this.b = i;
        this.c = f;
        this.d = z;
        this.e = z2;
    }

    public static C3159bo a(C3159bo c3159bo, int i, float f, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = c3159bo.b;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            f = c3159bo.c;
        }
        float f2 = f;
        if ((i2 & 16) != 0) {
            z = c3159bo.e;
        }
        return new C3159bo(c3159bo.a, i3, f2, c3159bo.d, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3159bo)) {
            return false;
        }
        C3159bo c3159bo = (C3159bo) obj;
        return this.a == c3159bo.a && this.b == c3159bo.b && Float.compare(this.c, c3159bo.c) == 0 && this.d == c3159bo.d && this.e == c3159bo.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + AbstractC2628Zg2.h(AbstractC3830eU.g(this.c, IB0.d(this.b, Long.hashCode(this.a) * 31, 31), 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BandFrame(micTimeNs=");
        sb.append(this.a);
        sb.append(", bandsOver=");
        sb.append(this.b);
        sb.append(", maxExcessDb=");
        sb.append(this.c);
        sb.append(", refActive=");
        sb.append(this.d);
        sb.append(", calibrating=");
        return YK1.c(sb, this.e, ")");
    }
}
