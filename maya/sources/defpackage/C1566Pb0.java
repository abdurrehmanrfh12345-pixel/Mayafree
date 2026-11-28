package defpackage;

/* renamed from: Pb0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1566Pb0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ InterfaceC5580lT S;
    public final /* synthetic */ InterfaceC1047Kb0 T;
    public final /* synthetic */ RC1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1566Pb0(InterfaceC5580lT interfaceC5580lT, InterfaceC1047Kb0 interfaceC1047Kb0, RC1 rc1, CS cs) {
        super(2, cs);
        this.S = interfaceC5580lT;
        this.T = interfaceC1047Kb0;
        this.U = rc1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1566Pb0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1566Pb0(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            F30 f30 = F30.N;
            InterfaceC5580lT interfaceC5580lT = this.S;
            boolean b = TX2.b(interfaceC5580lT, f30);
            RC1 rc1 = this.U;
            InterfaceC1047Kb0 interfaceC1047Kb0 = this.T;
            if (b) {
                C1358Nb0 c1358Nb0 = new C1358Nb0(rc1, 0);
                this.R = 1;
                if (interfaceC1047Kb0.a(c1358Nb0, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                C1462Ob0 c1462Ob0 = new C1462Ob0(interfaceC1047Kb0, rc1, null);
                this.R = 2;
                if (KX2.h(interfaceC5580lT, c1462Ob0, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return C0589Fq2.a;
    }
}
