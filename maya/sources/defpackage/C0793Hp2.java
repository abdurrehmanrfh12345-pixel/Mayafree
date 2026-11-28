package defpackage;

/* renamed from: Hp2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0793Hp2 implements S10 {
    public final int a;
    public final int b;
    public final InterfaceC5223k20 c;

    public C0793Hp2(int i, InterfaceC5223k20 interfaceC5223k20, int i2) {
        this((i2 & 1) != 0 ? 300 : i, 0, (i2 & 4) != 0 ? AbstractC5473l20.a : interfaceC5223k20);
    }

    @Override // defpackage.InterfaceC6370od
    public final InterfaceC0601Ft2 a(C0897Ip2 c0897Ip2) {
        return new C1265Me(this.a, this.b, this.c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0793Hp2)) {
            return false;
        }
        C0793Hp2 c0793Hp2 = (C0793Hp2) obj;
        return c0793Hp2.a == this.a && c0793Hp2.b == this.b && TX2.b(c0793Hp2.c, this.c);
    }

    public final int hashCode() {
        return ((this.c.hashCode() + (this.a * 31)) * 31) + this.b;
    }

    @Override // defpackage.S10, defpackage.InterfaceC6370od
    public final InterfaceC0705Gt2 a(C0897Ip2 c0897Ip2) {
        return new C1265Me(this.a, this.b, this.c);
    }

    public C0793Hp2(int i, int i2, InterfaceC5223k20 interfaceC5223k20) {
        this.a = i;
        this.b = i2;
        this.c = interfaceC5223k20;
    }
}
