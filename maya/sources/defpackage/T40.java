package defpackage;

/* loaded from: classes.dex */
public final class T40 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ V40 P;
    public final /* synthetic */ long Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ T40(V40 v40, long j, int i) {
        super(1);
        this.O = i;
        this.P = v40;
        this.Q = j;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        InterfaceC0543Ff0 interfaceC0543Ff0;
        InterfaceC0543Ff0 interfaceC0543Ff02;
        int ordinal;
        InterfaceC0543Ff0 interfaceC0543Ff03;
        InterfaceC0543Ff0 interfaceC0543Ff04;
        switch (this.O) {
            case 0:
                V40 v40 = this.P;
                v40.getClass();
                int ordinal2 = ((O40) obj).ordinal();
                long j = this.Q;
                if (ordinal2 == 0) {
                    C4762iC c4762iC = v40.e0.a.c;
                    if (c4762iC != null && (interfaceC0543Ff0 = c4762iC.b) != null) {
                        j = ((C0411Dy0) interfaceC0543Ff0.l(new C0411Dy0(j))).a;
                    }
                } else if (ordinal2 != 1) {
                    if (ordinal2 != 2) {
                        throw new RuntimeException();
                    }
                    C4762iC c4762iC2 = v40.f0.a.c;
                    if (c4762iC2 != null && (interfaceC0543Ff02 = c4762iC2.b) != null) {
                        j = ((C0411Dy0) interfaceC0543Ff02.l(new C0411Dy0(j))).a;
                    }
                }
                return new C0411Dy0(j);
            case 1:
                O40 o40 = (O40) obj;
                V40 v402 = this.P;
                long j2 = 0;
                if (v402.j0 != null && v402.Q0() != null && !TX2.b(v402.j0, v402.Q0()) && (ordinal = o40.ordinal()) != 0 && ordinal != 1) {
                    if (ordinal != 2) {
                        throw new RuntimeException();
                    }
                    C4762iC c4762iC3 = v402.f0.a.c;
                    if (c4762iC3 != null) {
                        long j3 = this.Q;
                        long j4 = ((C0411Dy0) c4762iC3.b.l(new C0411Dy0(j3))).a;
                        P8 Q0 = v402.Q0();
                        HD0 hd0 = HD0.N;
                        j2 = C8454wy0.b(Q0.a(j3, j4, hd0), v402.j0.a(j3, j4, hd0));
                    }
                }
                return new C8454wy0(j2);
            default:
                O40 o402 = (O40) obj;
                V40 v403 = this.P;
                Q02 q02 = v403.e0.a.b;
                long j5 = this.Q;
                long j6 = 0;
                long j7 = (q02 == null || (interfaceC0543Ff04 = q02.a) == null) ? 0L : ((C8454wy0) interfaceC0543Ff04.l(new C0411Dy0(j5))).a;
                Q02 q022 = v403.f0.a.b;
                long j8 = (q022 == null || (interfaceC0543Ff03 = q022.a) == null) ? 0L : ((C8454wy0) interfaceC0543Ff03.l(new C0411Dy0(j5))).a;
                int ordinal3 = o402.ordinal();
                if (ordinal3 == 0) {
                    j6 = j7;
                } else if (ordinal3 != 1) {
                    if (ordinal3 != 2) {
                        throw new RuntimeException();
                    }
                    j6 = j8;
                }
                return new C8454wy0(j6);
        }
    }
}
