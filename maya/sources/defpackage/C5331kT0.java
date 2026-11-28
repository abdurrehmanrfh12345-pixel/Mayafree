package defpackage;

/* renamed from: kT0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5331kT0 {
    public final int a;
    public final String b;
    public final String c;

    public C5331kT0(String str, int i, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5331kT0)) {
            return false;
        }
        C5331kT0 c5331kT0 = (C5331kT0) obj;
        return this.a == c5331kT0.a && TX2.b(this.b, c5331kT0.b) && TX2.b(this.c, c5331kT0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC2628Zg2.i(AbstractC8195vw.C(this.a) * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScrollOutcome(move=");
        sb.append(IB0.q(this.a));
        sb.append(", how=");
        sb.append(this.b);
        sb.append(", target=");
        return AbstractC6454oy.g(sb, this.c, ")");
    }
}
