package defpackage;

/* renamed from: xH1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8533xH1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C3534dI1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8533xH1(C3534dI1 c3534dI1, int i) {
        super(0);
        this.O = i;
        this.P = c3534dI1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                C3534dI1 c3534dI1 = this.P;
                if (c3534dI1.h) {
                    C3534dI1.L("reconnect (link changed)");
                    synchronized (c3534dI1.o) {
                        try {
                            c3534dI1.p++;
                            InterfaceC1974Sz0 interfaceC1974Sz0 = c3534dI1.q;
                            if (interfaceC1974Sz0 != null) {
                                interfaceC1974Sz0.g(null);
                            }
                            c3534dI1.q = null;
                            CB2 cb2 = c3534dI1.g;
                            if (cb2 != null) {
                                ((C3271cF1) cb2).c(1000, "relink");
                            }
                            c3534dI1.g = null;
                            c3534dI1.i = 1000L;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    c3534dI1.G(false);
                    c3534dI1.j();
                }
                C3534dI1 c3534dI12 = this.P;
                KX2.d(c3534dI12.e, null, 0, new C8283wH1(c3534dI12, null), 3);
                return C0589Fq2.a;
            case 1:
                return C1631Pr1.s.p(this.P.a);
            default:
                return C5682ls1.i.m(this.P.a);
        }
    }
}
