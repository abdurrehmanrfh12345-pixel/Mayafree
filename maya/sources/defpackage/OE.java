package defpackage;

/* loaded from: classes.dex */
public final class OE {
    public final int a;
    public final String b;
    public final boolean c;

    public OE(String str, int i, boolean z) {
        this.a = i;
        this.b = str;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OE)) {
            return false;
        }
        OE oe = (OE) obj;
        return this.a == oe.a && TX2.b(this.b, oe.b) && this.c == oe.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC2628Zg2.i(AbstractC8195vw.C(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Result(kind=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "ENDED" : "ABORTED" : "DRAW" : "LOST" : "WON");
        sb.append(", reason=");
        sb.append(this.b);
        sb.append(", fromRules=");
        return YK1.c(sb, this.c, ")");
    }
}
