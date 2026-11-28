package defpackage;

/* loaded from: classes.dex */
public final class XO0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ ZO0 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ XO0(ZO0 zo0, int i) {
        super(0);
        this.O = i;
        this.P = zo0;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                GD0 gd0 = (GD0) this.P.n0.getValue();
                return new C7891ui1(gd0 != null ? gd0.W(0L) : 9205357640488583168L);
            case 1:
                return new C7891ui1(this.P.p0);
            default:
                this.P.S0();
                return C0589Fq2.a;
        }
    }
}
