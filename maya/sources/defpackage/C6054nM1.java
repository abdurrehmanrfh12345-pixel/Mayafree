package defpackage;

/* renamed from: nM1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6054nM1 implements InterfaceC5352kY1 {
    public final InterfaceC4830iT N;
    public final InterfaceC4830iT O;
    public final InterfaceC4830iT P;
    public final InterfaceC4830iT Q;

    public C6054nM1(InterfaceC4830iT interfaceC4830iT, InterfaceC4830iT interfaceC4830iT2, InterfaceC4830iT interfaceC4830iT3, InterfaceC4830iT interfaceC4830iT4) {
        this.N = interfaceC4830iT;
        this.O = interfaceC4830iT2;
        this.P = interfaceC4830iT3;
        this.Q = interfaceC4830iT4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [iT] */
    /* JADX WARN: Type inference failed for: r3v2, types: [iT] */
    public static C6054nM1 a(C6054nM1 c6054nM1, MZ mz, MZ mz2, MZ mz3, int i) {
        MZ mz4 = mz;
        if ((i & 1) != 0) {
            mz4 = c6054nM1.N;
        }
        InterfaceC4830iT interfaceC4830iT = c6054nM1.O;
        MZ mz5 = mz2;
        if ((i & 4) != 0) {
            mz5 = c6054nM1.P;
        }
        c6054nM1.getClass();
        return new C6054nM1(mz4, interfaceC4830iT, mz5, mz3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6054nM1)) {
            return false;
        }
        C6054nM1 c6054nM1 = (C6054nM1) obj;
        if (!TX2.b(this.N, c6054nM1.N)) {
            return false;
        }
        if (!TX2.b(this.O, c6054nM1.O)) {
            return false;
        }
        if (TX2.b(this.P, c6054nM1.P)) {
            return TX2.b(this.Q, c6054nM1.Q);
        }
        return false;
    }

    public final int hashCode() {
        return this.Q.hashCode() + ((this.P.hashCode() + ((this.O.hashCode() + (this.N.hashCode() * 31)) * 31)) * 31);
    }

    @Override // defpackage.InterfaceC5352kY1
    public final AbstractC3661do1 j(long j, HD0 hd0, PW pw) {
        float a = this.N.a(j, pw);
        float a2 = this.O.a(j, pw);
        float a3 = this.P.a(j, pw);
        float a4 = this.Q.a(j, pw);
        float c = C5716m02.c(j);
        float f = a + a4;
        if (f > c) {
            float f2 = c / f;
            a *= f2;
            a4 *= f2;
        }
        float f3 = a2 + a3;
        if (f3 > c) {
            float f4 = c / f3;
            a2 *= f4;
            a3 *= f4;
        }
        if (a < 0.0f || a2 < 0.0f || a3 < 0.0f || a4 < 0.0f) {
            throw new IllegalArgumentException(("Corner size in Px can't be negative(topStart = " + a + ", topEnd = " + a2 + ", bottomEnd = " + a3 + ", bottomStart = " + a4 + ")!").toString());
        }
        if (a + a2 + a3 + a4 == 0.0f) {
            return new C3161bo1(XU2.a(0L, j));
        }
        WF1 a5 = XU2.a(0L, j);
        HD0 hd02 = HD0.N;
        float f5 = hd0 == hd02 ? a : a2;
        long a6 = AbstractC7583tU.a(f5, f5);
        if (hd0 == hd02) {
            a = a2;
        }
        long a7 = AbstractC7583tU.a(a, a);
        float f6 = hd0 == hd02 ? a3 : a4;
        long a8 = AbstractC7583tU.a(f6, f6);
        if (hd0 != hd02) {
            a4 = a3;
        }
        return new C3411co1(new C5804mM1(a5.a, a5.b, a5.c, a5.d, a6, a7, a8, AbstractC7583tU.a(a4, a4)));
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.N + ", topEnd = " + this.O + ", bottomEnd = " + this.P + ", bottomStart = " + this.Q + ')';
    }
}
