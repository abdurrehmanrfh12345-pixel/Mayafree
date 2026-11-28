package defpackage;

/* loaded from: classes.dex */
public final class TP0 {
    public final boolean a;
    public final boolean b;
    public final String c;
    public final String d;

    public TP0(String str, String str2, boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
        this.c = str;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TP0)) {
            return false;
        }
        TP0 tp0 = (TP0) obj;
        return this.a == tp0.a && this.b == tp0.b && TX2.b(this.c, tp0.c) && TX2.b(this.d, tp0.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.h(Boolean.hashCode(this.a) * 31, 31, this.b), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Result(success=");
        sb.append(this.a);
        sb.append(", partial=");
        sb.append(this.b);
        sb.append(", message=");
        sb.append(this.c);
        sb.append(", board=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}
