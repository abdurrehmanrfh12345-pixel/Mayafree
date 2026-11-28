package defpackage;

/* loaded from: classes.dex */
public final class Q31 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ long P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ InterfaceC0216Cb1 R;
    public final /* synthetic */ int S;
    public final /* synthetic */ int T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ InterfaceC0751Hf0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q31(C1854Rv0 c1854Rv0, String str, InterfaceC0216Cb1 interfaceC0216Cb1, String str2, long j, InterfaceC0439Ef0 interfaceC0439Ef0, int i, int i2) {
        super(2);
        this.U = c1854Rv0;
        this.Q = str;
        this.R = interfaceC0216Cb1;
        this.V = str2;
        this.P = j;
        this.W = interfaceC0439Ef0;
        this.S = i;
        this.T = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.S | 1);
                long j = this.P;
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) this.W;
                P03.a((C1854Rv0) this.U, this.Q, this.R, (String) this.V, j, interfaceC0439Ef0, (TO) obj, h, this.T);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.S | 1);
                InterfaceC0216Cb1 interfaceC0216Cb1 = this.R;
                InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) this.W;
                AbstractC7478t32.a((A42) this.U, (C3857ea2) this.V, this.P, this.Q, interfaceC0216Cb1, interfaceC0543Ff0, (TO) obj, h2, this.T);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q31(A42 a42, C3857ea2 c3857ea2, long j, String str, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0543Ff0 interfaceC0543Ff0, int i, int i2) {
        super(2);
        this.U = a42;
        this.V = c3857ea2;
        this.P = j;
        this.Q = str;
        this.R = interfaceC0216Cb1;
        this.W = interfaceC0543Ff0;
        this.S = i;
        this.T = i2;
    }
}
