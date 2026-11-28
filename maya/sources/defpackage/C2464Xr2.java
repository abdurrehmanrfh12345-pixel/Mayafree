package defpackage;

/* renamed from: Xr2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2464Xr2 {
    public final C1727Qp1 a;
    public final C3677ds1 b;
    public final boolean c;
    public final String d;

    public C2464Xr2(C1727Qp1 c1727Qp1, C3677ds1 c3677ds1, boolean z, String str) {
        this.a = c1727Qp1;
        this.b = c3677ds1;
        this.c = z;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2464Xr2)) {
            return false;
        }
        C2464Xr2 c2464Xr2 = (C2464Xr2) obj;
        return TX2.b(this.a, c2464Xr2.a) && TX2.b(this.b, c2464Xr2.b) && this.c == c2464Xr2.c && TX2.b(this.d, c2464Xr2.d);
    }

    public final int hashCode() {
        C1727Qp1 c1727Qp1 = this.a;
        int hashCode = (c1727Qp1 == null ? 0 : c1727Qp1.hashCode()) * 31;
        C3677ds1 c3677ds1 = this.b;
        return this.d.hashCode() + AbstractC2628Zg2.h((hashCode + (c3677ds1 != null ? c3677ds1.hashCode() : 0)) * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UpdateStep(ack=");
        sb.append(this.a);
        sb.append(", tell=");
        sb.append(this.b);
        sb.append(", changed=");
        sb.append(this.c);
        sb.append(", what=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}
