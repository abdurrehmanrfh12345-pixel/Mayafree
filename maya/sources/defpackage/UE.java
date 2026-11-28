package defpackage;

/* loaded from: classes.dex */
public final class UE extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0439Ef0 P;
    public final /* synthetic */ C2663Zp1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ UE(AbstractC5016jD0 abstractC5016jD0, C2663Zp1 c2663Zp1, int i) {
        super(0);
        this.O = i;
        this.P = (InterfaceC0439Ef0) abstractC5016jD0;
        this.Q = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                C2663Zp1 c2663Zp1 = this.Q;
                if (c2663Zp1.h() != 0) {
                    GZ2.m(0, c2663Zp1);
                } else {
                    this.P.a();
                }
                return C0589Fq2.a;
            default:
                C2663Zp1 c2663Zp12 = this.Q;
                if (c2663Zp12.h() != 0) {
                    AbstractC5967n03.f(0, c2663Zp12);
                } else {
                    this.P.a();
                }
                return C0589Fq2.a;
        }
    }
}
