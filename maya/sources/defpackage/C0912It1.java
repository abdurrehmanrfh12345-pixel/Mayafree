package defpackage;

/* renamed from: It1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0912It1 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final String e;
    public final C1854Rv0 f;

    public C0912It1(long j, long j2, long j3, long j4, String str, C1854Rv0 c1854Rv0) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = str;
        this.f = c1854Rv0;
    }

    public final OI0 a() {
        if (!JZ2.i()) {
            return UG.g0(TK.m(new ZK(this.b), new ZK(this.c)), 0.0f, 0.0f, 14);
        }
        int i = AbstractC2772aG.b;
        return UG.g0(TK.m(new ZK(JZ2.j() ? AbstractC6278oG.a : AbstractC7277sG.a), new ZK(JZ2.j() ? AbstractC6278oG.a : AbstractC7277sG.a)), 0.0f, 0.0f, 14);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0912It1)) {
            return false;
        }
        C0912It1 c0912It1 = (C0912It1) obj;
        return ZK.c(this.a, c0912It1.a) && ZK.c(this.b, c0912It1.b) && ZK.c(this.c, c0912It1.c) && ZK.c(this.d, c0912It1.d) && TX2.b(this.e, c0912It1.e) && TX2.b(this.f, c0912It1.f);
    }

    public final int hashCode() {
        int i = ZK.i;
        return this.f.hashCode() + AbstractC2628Zg2.i(YK1.b(this.d, YK1.b(this.c, YK1.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), this.e, 31);
    }

    public final String toString() {
        String i = ZK.i(this.a);
        String i2 = ZK.i(this.b);
        String i3 = ZK.i(this.c);
        String i4 = ZK.i(this.d);
        StringBuilder o = AbstractC8195vw.o("PersonaTheme(accent=", i, ", bgTop=", i2, ", bgBottom=");
        AbstractC3637di0.o(o, i3, ", glow=", i4, ", name=");
        o.append(this.e);
        o.append(", icon=");
        o.append(this.f);
        o.append(")");
        return o.toString();
    }
}
