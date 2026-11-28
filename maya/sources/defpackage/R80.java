package defpackage;

/* loaded from: classes.dex */
public final class R80 implements U80 {
    public final int a;
    public final String b;

    public R80(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof R80)) {
            return false;
        }
        R80 r80 = (R80) obj;
        return this.a == r80.a && TX2.b(this.b, r80.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC8195vw.C(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Failed(reason=");
        sb.append(AbstractC2628Zg2.v(this.a));
        sb.append(", detail=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
