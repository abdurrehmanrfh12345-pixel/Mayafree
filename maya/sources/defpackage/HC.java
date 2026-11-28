package defpackage;

/* loaded from: classes.dex */
public final class HC extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ long P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HC(C1854Rv0 c1854Rv0, String str, long j, InterfaceC0439Ef0 interfaceC0439Ef0, int i) {
        super(2);
        this.O = 0;
        this.S = c1854Rv0;
        this.T = str;
        this.P = j;
        this.Q = interfaceC0439Ef0;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                AbstractC6107nZ2.a((C1854Rv0) this.S, (String) this.T, this.P, (InterfaceC0439Ef0) this.Q, (TO) obj, LU2.h(this.R | 1));
                return C0589Fq2.a;
            case 1:
                ((Number) obj2).intValue();
                int h = LU2.h(this.R | 1);
                C3417cq c3417cq = (C3417cq) ((InterfaceC0439Ef0) this.Q);
                C3417cq c3417cq2 = (C3417cq) ((InterfaceC0439Ef0) this.T);
                AbstractC6357oZ2.i((C1531Os1) this.S, this.P, c3417cq, c3417cq2, (TO) obj, h);
                return C0589Fq2.a;
            case 2:
                ((Number) obj2).intValue();
                AbstractC0151Bl0.i((String) this.T, (String) this.S, this.P, (InterfaceC0216Cb1) this.Q, (TO) obj, LU2.h(this.R | 1));
                return C0589Fq2.a;
            case 3:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.R | 1);
                String str = (String) this.T;
                AbstractC0699Gs0.b((C0289Ct2) ((AbstractC1519Op1) this.S), str, (InterfaceC0216Cb1) this.Q, this.P, (TO) obj, h2);
                return C0589Fq2.a;
            case 4:
                ((Number) obj2).intValue();
                int h3 = LU2.h(this.R | 1);
                long j = this.P;
                C1461Ob c1461Ob = (C1461Ob) ((InterfaceC0439Ef0) this.Q);
                AbstractC2127Ul1.b((O71) this.S, j, (String) this.T, c1461Ob, (TO) obj, h3);
                return C0589Fq2.a;
            case 5:
                ((Number) obj2).intValue();
                int h4 = LU2.h(this.R | 1);
                C1461Ob c1461Ob2 = (C1461Ob) ((InterfaceC0439Ef0) this.Q);
                GR0 gr0 = (GR0) ((InterfaceC0439Ef0) this.T);
                AbstractC5825mR2.b((C3677ds1) this.S, this.P, c1461Ob2, gr0, (TO) obj, h4);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h5 = LU2.h(this.R | 1);
                VZ1 vz1 = (VZ1) ((InterfaceC0439Ef0) this.Q);
                C6614pb1 c6614pb1 = (C6614pb1) ((InterfaceC0439Ef0) this.T);
                FU2.j((QO0) this.S, this.P, vz1, c6614pb1, (TO) obj, h5);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HC(O71 o71, long j, String str, C1461Ob c1461Ob, int i) {
        super(2);
        this.O = 4;
        this.S = o71;
        this.P = j;
        this.T = str;
        this.Q = c1461Ob;
        this.R = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HC(C0289Ct2 c0289Ct2, String str, InterfaceC0216Cb1 interfaceC0216Cb1, long j, int i) {
        super(2);
        this.O = 3;
        this.S = c0289Ct2;
        this.T = str;
        this.Q = interfaceC0216Cb1;
        this.P = j;
        this.R = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ HC(Object obj, long j, AbstractC5016jD0 abstractC5016jD0, AbstractC5016jD0 abstractC5016jD02, int i, int i2) {
        super(2);
        this.O = i2;
        this.S = obj;
        this.P = j;
        this.Q = abstractC5016jD0;
        this.T = abstractC5016jD02;
        this.R = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HC(String str, String str2, long j, InterfaceC0216Cb1 interfaceC0216Cb1, int i) {
        super(2);
        this.O = 2;
        this.T = str;
        this.S = str2;
        this.P = j;
        this.Q = interfaceC0216Cb1;
        this.R = i;
    }
}
