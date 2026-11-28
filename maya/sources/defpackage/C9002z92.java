package defpackage;

/* renamed from: z92, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9002z92 implements InterfaceC6370od {
    public final InterfaceC6370od a;
    public final long b;

    public C9002z92(InterfaceC6113nb0 interfaceC6113nb0, long j) {
        this.a = interfaceC6113nb0;
        this.b = j;
    }

    @Override // defpackage.InterfaceC6370od
    public final InterfaceC0601Ft2 a(C0897Ip2 c0897Ip2) {
        return new A92(this.a.a(c0897Ip2), this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C9002z92)) {
            return false;
        }
        C9002z92 c9002z92 = (C9002z92) obj;
        return c9002z92.b == this.b && TX2.b(c9002z92.a, this.a);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }
}
