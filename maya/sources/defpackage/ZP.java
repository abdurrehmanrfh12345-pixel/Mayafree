package defpackage;

/* loaded from: classes.dex */
public final class ZP {
    public final YP a;
    public final boolean b;
    public final String c;
    public final long d;
    public final long e;

    public ZP(YP yp, boolean z, String str, long j, long j2) {
        this.a = yp;
        this.b = z;
        this.c = str;
        this.d = j;
        this.e = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ZP)) {
            return false;
        }
        ZP zp = (ZP) obj;
        return TX2.b(this.a, zp.a) && this.b == zp.b && TX2.b(this.c, zp.c) && this.d == zp.d && this.e == zp.e;
    }

    public final int hashCode() {
        int h = AbstractC2628Zg2.h(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return Long.hashCode(this.e) + YK1.b(this.d, (h + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConnectorState(spec=");
        sb.append(this.a);
        sb.append(", linked=");
        sb.append(this.b);
        sb.append(", accountLabel=");
        sb.append(this.c);
        sb.append(", linkedAtMs=");
        sb.append(this.d);
        sb.append(", lastUsedAtMs=");
        return AbstractC5894mj.h(this.e, ")", sb);
    }
}
