package defpackage;

/* renamed from: Mf2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1272Mf2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C0329Dd2 T;
    public final /* synthetic */ InterfaceC1063Kf0 U;
    public final /* synthetic */ InterfaceC0543Ff0 V;
    public final /* synthetic */ QB1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1272Mf2(C0329Dd2 c0329Dd2, InterfaceC1063Kf0 interfaceC1063Kf0, InterfaceC0543Ff0 interfaceC0543Ff0, QB1 qb1, CS cs) {
        super(2, cs);
        this.T = c0329Dd2;
        this.U = interfaceC1063Kf0;
        this.V = interfaceC0543Ff0;
        this.W = qb1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1272Mf2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1272Mf2 c1272Mf2 = new C1272Mf2(this.T, this.U, this.V, this.W, cs);
        c1272Mf2.S = obj;
        return c1272Mf2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C1169Lf2 c1169Lf2 = new C1169Lf2((InterfaceC7329sT) this.S, this.U, this.V, this.W, null);
            this.R = 1;
            if (AbstractC4574hR2.b(this.T, c1169Lf2, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return C0589Fq2.a;
    }
}
