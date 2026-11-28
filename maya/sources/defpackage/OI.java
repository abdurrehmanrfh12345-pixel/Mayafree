package defpackage;

/* loaded from: classes.dex */
public final class OI {
    public final boolean a;
    public final String b;
    public final int c;

    public OI(String str, int i, boolean z) {
        this.a = z;
        this.b = str;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OI)) {
            return false;
        }
        OI oi = (OI) obj;
        return this.a == oi.a && TX2.b(this.b, oi.b) && this.c == oi.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC2628Zg2.i(Boolean.hashCode(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Export(ok=");
        sb.append(this.a);
        sb.append(", where=");
        sb.append(this.b);
        sb.append(", files=");
        return AbstractC5894mj.m(sb, this.c, ")");
    }
}
