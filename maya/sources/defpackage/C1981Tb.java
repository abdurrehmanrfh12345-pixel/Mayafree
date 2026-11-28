package defpackage;

/* renamed from: Tb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1981Tb extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0439Ef0 P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1981Tb(InterfaceC2754aB1 interfaceC2754aB1, InterfaceC0439Ef0 interfaceC0439Ef0, C3005bB1 c3005bB1, C5802mM c5802mM, int i, int i2) {
        super(2);
        this.O = 0;
        this.S = interfaceC2754aB1;
        this.P = interfaceC0439Ef0;
        this.T = c3005bB1;
        this.U = c5802mM;
        this.Q = i;
        this.R = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.Q | 1);
                int i = this.R;
                C5802mM c5802mM = (C5802mM) ((InterfaceC0959Jf0) this.U);
                AbstractC2293Wb.a((InterfaceC2754aB1) this.S, this.P, (C3005bB1) this.T, c5802mM, (TO) obj, h, i);
                return C0589Fq2.a;
            case 1:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.Q | 1);
                String str = (String) this.U;
                InterfaceC0439Ef0 interfaceC0439Ef0 = this.P;
                C6035nH2.i((String) this.S, (InterfaceC0216Cb1) this.T, str, interfaceC0439Ef0, (TO) obj, h2, this.R);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h3 = LU2.h(this.Q | 1);
                InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) this.U;
                InterfaceC0439Ef0 interfaceC0439Ef02 = this.P;
                AbstractC4508hB0.c((IW1) this.S, (C4363gb2) this.T, interfaceC0543Ff0, interfaceC0439Ef02, (TO) obj, h3, this.R);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1981Tb(Object obj, Object obj2, Object obj3, InterfaceC0439Ef0 interfaceC0439Ef0, int i, int i2, int i3) {
        super(2);
        this.O = i3;
        this.S = obj;
        this.T = obj2;
        this.U = obj3;
        this.P = interfaceC0439Ef0;
        this.Q = i;
        this.R = i2;
    }
}
