package defpackage;

/* loaded from: classes.dex */
public final class DW extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ EW P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DW(EW ew, int i) {
        super(0);
        this.O = i;
        this.P = ew;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C5300kL1 c5300kL1;
        int i = 0;
        EW ew = this.P;
        switch (this.O) {
            case 0:
                C7799uL1 c7799uL1 = (C7799uL1) AbstractC8216w03.b(ew, AbstractC9049zL1.b);
                return (c7799uL1 == null || (c5300kL1 = c7799uL1.b) == null) ? UO2.a : c5300kL1;
            default:
                if (((C7799uL1) AbstractC8216w03.b(ew, AbstractC9049zL1.b)) == null) {
                    CL1 cl1 = ew.g0;
                    if (cl1 != null) {
                        ew.R0(cl1);
                    }
                } else if (ew.g0 == null) {
                    CW cw = new CW(ew, 0);
                    DW dw = new DW(ew, i);
                    C0793Hp2 c0793Hp2 = AL1.a;
                    boolean z = HL1.a;
                    C7121rd1 c7121rd1 = ew.c0;
                    boolean z2 = ew.d0;
                    float f = ew.e0;
                    CL1 hl = z ? new HL(c7121rd1, z2, f, cw, dw) : new CL1(c7121rd1, z2, f, cw, dw);
                    ew.Q0(hl);
                    ew.g0 = hl;
                }
                return C0589Fq2.a;
        }
    }
}
