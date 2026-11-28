package defpackage;

/* renamed from: Zw0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2690Zw0 implements InterfaceC6370od {
    public final S10 a;
    public final int b;
    public final long c;

    public C2690Zw0(S10 s10, int i, long j) {
        this.a = s10;
        this.b = i;
        this.c = j;
    }

    @Override // defpackage.InterfaceC6370od
    public final InterfaceC0601Ft2 a(C0897Ip2 c0897Ip2) {
        return new XG1(this.a.a(c0897Ip2), this.b, this.c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2690Zw0)) {
            return false;
        }
        C2690Zw0 c2690Zw0 = (C2690Zw0) obj;
        if (TX2.b(c2690Zw0.a, this.a) && c2690Zw0.b == this.b) {
            return c2690Zw0.c == this.c;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + AbstractC3637di0.i(this.b, this.a.hashCode() * 31, 31);
    }
}
