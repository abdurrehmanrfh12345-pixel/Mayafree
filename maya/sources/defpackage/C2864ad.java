package defpackage;

/* renamed from: ad, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2864ad implements MD0 {
    public final C1101Ko2 b;
    public final J92 c;
    public final /* synthetic */ C3115bd d;

    public C2864ad(C3115bd c3115bd, C1101Ko2 c1101Ko2, InterfaceC1367Nd1 interfaceC1367Nd1) {
        this.d = c3115bd;
        this.b = c1101Ko2;
        this.c = interfaceC1367Nd1;
    }

    @Override // defpackage.MD0
    public final int b(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return f61.d0(i);
    }

    @Override // defpackage.MD0
    public final int c(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return f61.X(i);
    }

    @Override // defpackage.MD0
    public final int g(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return f61.i0(i);
    }

    @Override // defpackage.MD0
    public final J61 h(K61 k61, F61 f61, long j) {
        AbstractC8693xv1 b = f61.b(j);
        C3115bd c3115bd = this.d;
        long a = k61.u() ? OX2.a(b.N, b.O) : ((C0411Dy0) this.b.a(new C1(13, c3115bd, this), new I(c3115bd, 9)).getValue()).a;
        return k61.o((int) (a >> 32), (int) (4294967295L & a), I30.N, new C2609Zc(c3115bd, b, a, 0));
    }

    @Override // defpackage.MD0
    public final int i(InterfaceC5459kz0 interfaceC5459kz0, F61 f61, int i) {
        return f61.e(i);
    }
}
