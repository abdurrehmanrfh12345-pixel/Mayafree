package defpackage;

/* loaded from: classes.dex */
public final class JD2 implements InterfaceC4250g91 {
    public final O8 a;
    public final int b;

    public JD2(C2241Vo c2241Vo, int i) {
        this.a = c2241Vo;
        this.b = i;
    }

    @Override // defpackage.InterfaceC4250g91
    public final int a(C0099Ay0 c0099Ay0, long j, int i, HD0 hd0) {
        int i2 = (int) (j >> 32);
        int i3 = this.b;
        if (i >= i2 - (i3 * 2)) {
            return Math.round((1 + (hd0 != HD0.N ? 0.0f * (-1) : 0.0f)) * ((i2 - i) / 2.0f));
        }
        return BU2.l(this.a.a(i, i2, hd0), i3, (i2 - i3) - i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JD2)) {
            return false;
        }
        JD2 jd2 = (JD2) obj;
        return TX2.b(this.a, jd2.a) && this.b == jd2.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Horizontal(alignment=");
        sb.append(this.a);
        sb.append(", margin=");
        return AbstractC5894mj.l(sb, this.b, ')');
    }
}
