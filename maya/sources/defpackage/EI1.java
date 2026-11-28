package defpackage;

/* loaded from: classes.dex */
public final class EI1 {
    public final int a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final String f;

    public EI1(int i, int i2, String str, String str2, boolean z, boolean z2, boolean z3) {
        z = (i2 & 4) != 0 ? false : z;
        z2 = (i2 & 8) != 0 ? false : z2;
        z3 = (i2 & 16) != 0 ? false : z3;
        str2 = (i2 & 32) != 0 ? "" : str2;
        this.a = i;
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EI1)) {
            return false;
        }
        EI1 ei1 = (EI1) obj;
        return this.a == ei1.a && TX2.b(this.b, ei1.b) && this.c == ei1.c && this.d == ei1.d && this.e == ei1.e && TX2.b(this.f, ei1.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC2628Zg2.h(AbstractC2628Zg2.i(AbstractC8195vw.C(this.a) * 31, this.b, 31), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Plan(next=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "STOP" : "IN_APP" : "SAVE");
        sb.append(", line=");
        sb.append(this.b);
        sb.append(", markLeft=");
        sb.append(this.c);
        sb.append(", markUpsell=");
        sb.append(this.d);
        sb.append(", markLimit=");
        sb.append(this.e);
        sb.append(", appGo=");
        return AbstractC6454oy.g(sb, this.f, ")");
    }
}
