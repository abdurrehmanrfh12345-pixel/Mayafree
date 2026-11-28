package defpackage;

/* renamed from: Sk0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1914Sk0 {
    public final long a;
    public final long b;
    public final long c;
    public final float d;
    public final InterfaceC5352kY1 e;
    public final C6655pl2 f;
    public final C0794Hq g;

    public C1914Sk0(long j, long j2, long j3, float f, InterfaceC5352kY1 interfaceC5352kY1, C6655pl2 c6655pl2, C0794Hq c0794Hq) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = f;
        this.e = interfaceC5352kY1;
        this.f = c6655pl2;
        this.g = c0794Hq;
    }

    public static C1914Sk0 a(C1914Sk0 c1914Sk0, long j, long j2, long j3, C6655pl2 c6655pl2, int i) {
        long j4 = (i & 1) != 0 ? c1914Sk0.a : j;
        long j5 = (i & 2) != 0 ? c1914Sk0.b : j2;
        long j6 = (i & 4) != 0 ? c1914Sk0.c : j3;
        float f = c1914Sk0.d;
        InterfaceC5352kY1 interfaceC5352kY1 = c1914Sk0.e;
        C6655pl2 c6655pl22 = (i & 32) != 0 ? c1914Sk0.f : c6655pl2;
        C0794Hq c0794Hq = (i & 64) != 0 ? c1914Sk0.g : null;
        c1914Sk0.getClass();
        return new C1914Sk0(j4, j5, j6, f, interfaceC5352kY1, c6655pl22, c0794Hq);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1914Sk0)) {
            return false;
        }
        C1914Sk0 c1914Sk0 = (C1914Sk0) obj;
        return ZK.c(this.a, c1914Sk0.a) && ZK.c(this.b, c1914Sk0.b) && ZK.c(this.c, c1914Sk0.c) && LZ.a(this.d, c1914Sk0.d) && TX2.b(this.e, c1914Sk0.e) && TX2.b(this.f, c1914Sk0.f) && TX2.b(this.g, c1914Sk0.g);
    }

    public final int hashCode() {
        int i = ZK.i;
        int hashCode = (this.f.hashCode() + ((this.e.hashCode() + AbstractC3830eU.g(this.d, YK1.b(this.c, YK1.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31)) * 31)) * 31;
        C0794Hq c0794Hq = this.g;
        return hashCode + (c0794Hq == null ? 0 : c0794Hq.hashCode());
    }

    public final String toString() {
        String i = ZK.i(this.a);
        String i2 = ZK.i(this.b);
        String i3 = ZK.i(this.c);
        String b = LZ.b(this.d);
        StringBuilder o = AbstractC8195vw.o("GzButtonStyle(face=", i, ", content=", i2, ", lip=");
        AbstractC3637di0.o(o, i3, ", lipHeight=", b, ", shape=");
        o.append(this.e);
        o.append(", text=");
        o.append(this.f);
        o.append(", border=");
        o.append(this.g);
        o.append(")");
        return o.toString();
    }
}
