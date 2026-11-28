package defpackage;

/* renamed from: o52, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6237o52 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC5580lT T;
    public final /* synthetic */ InterfaceC1047Kb0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6237o52(InterfaceC5580lT interfaceC5580lT, InterfaceC1047Kb0 interfaceC1047Kb0, CS cs) {
        super(2, cs);
        this.T = interfaceC5580lT;
        this.U = interfaceC1047Kb0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6237o52) r((CS) obj2, (RC1) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6237o52 c6237o52 = new C6237o52(this.T, this.U, cs);
        c6237o52.S = obj;
        return c6237o52;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            RC1 rc1 = (RC1) this.S;
            F30 f30 = F30.N;
            InterfaceC5580lT interfaceC5580lT = this.T;
            boolean b = TX2.b(interfaceC5580lT, f30);
            InterfaceC1047Kb0 interfaceC1047Kb0 = this.U;
            if (b) {
                C1358Nb0 c1358Nb0 = new C1358Nb0(rc1, 2);
                this.R = 1;
                if (interfaceC1047Kb0.a(c1358Nb0, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                C5987n52 c5987n52 = new C5987n52(interfaceC1047Kb0, rc1, null);
                this.R = 2;
                if (KX2.h(interfaceC5580lT, c5987n52, this) == enumC7579tT) {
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
