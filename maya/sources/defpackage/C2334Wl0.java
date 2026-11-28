package defpackage;

/* renamed from: Wl0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2334Wl0 implements InterfaceC2754aB1 {
    public final P8 a;
    public final InterfaceC9141zi1 b;
    public long c = 0;

    public C2334Wl0(P8 p8, InterfaceC9141zi1 interfaceC9141zi1) {
        this.a = p8;
        this.b = interfaceC9141zi1;
    }

    @Override // defpackage.InterfaceC2754aB1
    public final long a(C0099Ay0 c0099Ay0, long j, HD0 hd0, long j2) {
        long a = this.b.a();
        if (!HO2.f(a)) {
            a = this.c;
        }
        this.c = a;
        return C8454wy0.c(C8454wy0.c(MX2.a(c0099Ay0.a, c0099Ay0.b), MX2.c(a)), this.a.a(j2, 0L, hd0));
    }
}
