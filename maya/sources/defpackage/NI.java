package defpackage;

/* loaded from: classes.dex */
public final class NI extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ InterfaceC0439Ef0 P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ int S;
    public final /* synthetic */ int T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ InterfaceC0751Hf0 W;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI(FI fi, int i, boolean z, D1 d1, II ii, C1461Ob c1461Ob, C6468p1 c6468p1, II ii2, int i2) {
        super(2);
        this.U = fi;
        this.S = i;
        this.R = z;
        this.P = d1;
        this.Q = ii;
        this.V = c1461Ob;
        this.W = c6468p1;
        this.X = ii2;
        this.T = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                int h = LU2.h(this.T | 1);
                AbstractC2961b03.c((FI) this.U, this.S, this.R, (D1) this.P, (II) this.Q, (C1461Ob) ((InterfaceC0439Ef0) this.V), (C6468p1) ((InterfaceC0439Ef0) this.W), (II) ((InterfaceC0439Ef0) this.X), to, h);
                return C0589Fq2.a;
            default:
                int h2 = LU2.h(this.S | 1);
                AbstractC8082vT2.b((String) this.U, this.P, (String) this.V, (InterfaceC0959Jf0) this.W, (String) this.X, this.Q, this.R, to, h2, this.T);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NI(String str, InterfaceC0439Ef0 interfaceC0439Ef0, String str2, InterfaceC0959Jf0 interfaceC0959Jf0, String str3, InterfaceC0439Ef0 interfaceC0439Ef02, boolean z, int i, int i2) {
        super(2);
        this.U = str;
        this.P = interfaceC0439Ef0;
        this.V = str2;
        this.W = interfaceC0959Jf0;
        this.X = str3;
        this.Q = interfaceC0439Ef02;
        this.R = z;
        this.S = i;
        this.T = i2;
    }
}
