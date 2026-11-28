package defpackage;

/* loaded from: classes.dex */
public final class S12 implements T12 {
    public final C8970z12 a;
    public final int b;
    public final String c;

    public S12(C8970z12 c8970z12, int i, String str) {
        this.a = c8970z12;
        this.b = i;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S12)) {
            return false;
        }
        S12 s12 = (S12) obj;
        return TX2.b(this.a, s12.a) && this.b == s12.b && TX2.b(this.c, s12.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + IB0.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ok(device=");
        sb.append(this.a);
        sb.append(", ch=");
        sb.append(this.b);
        sb.append(", state=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
