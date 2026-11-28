package defpackage;

/* loaded from: classes.dex */
public final class EI {
    public final long a;
    public final String b;
    public final String c;
    public final boolean d;
    public final int e;
    public final int f;
    public final String g;

    public EI(long j, String str, String str2, boolean z, int i, int i2, String str3) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = z;
        this.e = i;
        this.f = i2;
        this.g = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EI)) {
            return false;
        }
        EI ei = (EI) obj;
        return this.a == ei.a && TX2.b(this.b, ei.b) && TX2.b(this.c, ei.c) && this.d == ei.d && this.e == ei.e && this.f == ei.f && TX2.b(this.g, ei.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + IB0.d(this.f, IB0.d(this.e, AbstractC2628Zg2.h(AbstractC2628Zg2.i(AbstractC2628Zg2.i(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31), 31, this.d), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Revision(at=");
        sb.append(this.a);
        sb.append(", request=");
        sb.append(this.b);
        sb.append(", summary=");
        sb.append(this.c);
        sb.append(", ok=");
        sb.append(this.d);
        sb.append(", filesTouched=");
        sb.append(this.e);
        sb.append(", turns=");
        sb.append(this.f);
        sb.append(", brainNote=");
        return AbstractC6454oy.g(sb, this.g, ")");
    }
}
