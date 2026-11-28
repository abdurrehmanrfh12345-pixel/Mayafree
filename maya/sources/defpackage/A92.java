package defpackage;

/* loaded from: classes.dex */
public final class A92 implements InterfaceC0601Ft2 {
    public final InterfaceC0601Ft2 N;
    public final long O;

    public A92(InterfaceC0601Ft2 interfaceC0601Ft2, long j) {
        this.N = interfaceC0601Ft2;
        this.O = j;
    }

    @Override // defpackage.InterfaceC0601Ft2
    public final boolean a() {
        return this.N.a();
    }

    @Override // defpackage.InterfaceC0601Ft2
    public final long b(AbstractC7869ud abstractC7869ud, AbstractC7869ud abstractC7869ud2, AbstractC7869ud abstractC7869ud3) {
        return this.N.b(abstractC7869ud, abstractC7869ud2, abstractC7869ud3) + this.O;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof A92)) {
            return false;
        }
        A92 a92 = (A92) obj;
        return a92.O == this.O && TX2.b(a92.N, this.N);
    }

    public final int hashCode() {
        return Long.hashCode(this.O) + (this.N.hashCode() * 31);
    }

    @Override // defpackage.InterfaceC0601Ft2
    public final AbstractC7869ud m(long j, AbstractC7869ud abstractC7869ud, AbstractC7869ud abstractC7869ud2, AbstractC7869ud abstractC7869ud3) {
        long j2 = this.O;
        return j < j2 ? abstractC7869ud3 : this.N.m(j - j2, abstractC7869ud, abstractC7869ud2, abstractC7869ud3);
    }

    @Override // defpackage.InterfaceC0601Ft2
    public final AbstractC7869ud o(long j, AbstractC7869ud abstractC7869ud, AbstractC7869ud abstractC7869ud2, AbstractC7869ud abstractC7869ud3) {
        long j2 = this.O;
        return j < j2 ? abstractC7869ud : this.N.o(j - j2, abstractC7869ud, abstractC7869ud2, abstractC7869ud3);
    }
}
