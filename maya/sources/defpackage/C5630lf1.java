package defpackage;

/* renamed from: lf1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5630lf1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C5129jf1 P;
    public final /* synthetic */ C4378gf1 Q;
    public final /* synthetic */ InterfaceC0216Cb1 R;
    public final /* synthetic */ P8 S;
    public final /* synthetic */ InterfaceC0543Ff0 T;
    public final /* synthetic */ InterfaceC0543Ff0 U;
    public final /* synthetic */ InterfaceC0543Ff0 V;
    public final /* synthetic */ InterfaceC0543Ff0 W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5630lf1(C5129jf1 c5129jf1, C4378gf1 c4378gf1, InterfaceC0216Cb1 interfaceC0216Cb1, P8 p8, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02, InterfaceC0543Ff0 interfaceC0543Ff03, InterfaceC0543Ff0 interfaceC0543Ff04, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = c5129jf1;
        this.Q = c4378gf1;
        this.R = interfaceC0216Cb1;
        this.S = p8;
        this.T = interfaceC0543Ff0;
        this.U = interfaceC0543Ff02;
        this.V = interfaceC0543Ff03;
        this.W = interfaceC0543Ff04;
        this.X = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.X | 1);
                InterfaceC0543Ff0 interfaceC0543Ff0 = this.T;
                InterfaceC0543Ff0 interfaceC0543Ff02 = this.U;
                AbstractC3042bK2.c(this.P, this.Q, this.R, this.S, interfaceC0543Ff0, interfaceC0543Ff02, this.V, this.W, (TO) obj, h);
                return C0589Fq2.a;
            case 1:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.X | 1);
                InterfaceC0543Ff0 interfaceC0543Ff03 = this.T;
                InterfaceC0543Ff0 interfaceC0543Ff04 = this.U;
                AbstractC3042bK2.c(this.P, this.Q, this.R, this.S, interfaceC0543Ff03, interfaceC0543Ff04, this.V, this.W, (TO) obj, h2);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h3 = LU2.h(this.X | 1);
                InterfaceC0543Ff0 interfaceC0543Ff05 = this.T;
                InterfaceC0543Ff0 interfaceC0543Ff06 = this.U;
                AbstractC3042bK2.c(this.P, this.Q, this.R, this.S, interfaceC0543Ff05, interfaceC0543Ff06, this.V, this.W, (TO) obj, h3);
                return C0589Fq2.a;
        }
    }
}
