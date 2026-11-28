package defpackage;

/* renamed from: oS0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6327oS0 {
    public final int a;
    public final int b;
    public final int c;

    public C6327oS0(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public static C6327oS0 a(C6327oS0 c6327oS0, int i, int i2, int i3, int i4) {
        if ((i4 & 1) != 0) {
            i = c6327oS0.a;
        }
        if ((i4 & 2) != 0) {
            i2 = c6327oS0.b;
        }
        if ((i4 & 4) != 0) {
            i3 = c6327oS0.c;
        }
        c6327oS0.getClass();
        return new C6327oS0(i, i2, i3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6327oS0)) {
            return false;
        }
        C6327oS0 c6327oS0 = (C6327oS0) obj;
        return this.a == c6327oS0.a && this.b == c6327oS0.b && this.c == c6327oS0.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + IB0.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Values(hotLeadScore=");
        sb.append(this.a);
        sb.append(", leadsDropPct=");
        sb.append(this.b);
        sb.append(", cplRisePct=");
        return AbstractC5894mj.m(sb, this.c, ")");
    }
}
