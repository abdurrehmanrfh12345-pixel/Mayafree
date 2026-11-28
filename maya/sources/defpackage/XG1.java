package defpackage;

/* loaded from: classes.dex */
public final class XG1 implements InterfaceC0601Ft2 {
    public final int N;
    public long O;
    public long P;
    public final Object Q;

    public XG1(InterfaceC0705Gt2 interfaceC0705Gt2, int i, long j) {
        this.Q = interfaceC0705Gt2;
        this.N = i;
        this.O = (interfaceC0705Gt2.n() + interfaceC0705Gt2.f()) * 1000000;
        this.P = j * 1000000;
    }

    @Override // defpackage.InterfaceC0601Ft2
    public boolean a() {
        return true;
    }

    @Override // defpackage.InterfaceC0601Ft2
    public long b(AbstractC7869ud abstractC7869ud, AbstractC7869ud abstractC7869ud2, AbstractC7869ud abstractC7869ud3) {
        return Long.MAX_VALUE;
    }

    public long c(long j) {
        long j2 = j + this.P;
        if (j2 <= 0) {
            return 0L;
        }
        long j3 = this.O;
        long j4 = j2 / j3;
        return (this.N == 1 || j4 % ((long) 2) == 0) ? j2 - (j4 * j3) : ((j4 + 1) * j3) - j2;
    }

    public AbstractC7869ud d(long j, AbstractC7869ud abstractC7869ud, AbstractC7869ud abstractC7869ud2, AbstractC7869ud abstractC7869ud3) {
        long j2 = this.P;
        long j3 = j + j2;
        long j4 = this.O;
        return j3 > j4 ? ((InterfaceC0705Gt2) this.Q).m(j4 - j2, abstractC7869ud, abstractC7869ud3, abstractC7869ud2) : abstractC7869ud2;
    }

    @Override // defpackage.InterfaceC0601Ft2
    public AbstractC7869ud m(long j, AbstractC7869ud abstractC7869ud, AbstractC7869ud abstractC7869ud2, AbstractC7869ud abstractC7869ud3) {
        return ((InterfaceC0705Gt2) this.Q).m(c(j), abstractC7869ud, abstractC7869ud2, d(j, abstractC7869ud, abstractC7869ud3, abstractC7869ud2));
    }

    @Override // defpackage.InterfaceC0601Ft2
    public AbstractC7869ud o(long j, AbstractC7869ud abstractC7869ud, AbstractC7869ud abstractC7869ud2, AbstractC7869ud abstractC7869ud3) {
        return ((InterfaceC0705Gt2) this.Q).o(c(j), abstractC7869ud, abstractC7869ud2, d(j, abstractC7869ud, abstractC7869ud3, abstractC7869ud2));
    }

    public XG1(int i) {
        this.N = i;
        this.Q = new byte[i * 2];
    }
}
