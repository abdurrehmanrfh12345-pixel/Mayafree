package defpackage;

/* loaded from: classes.dex */
public final class IH1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C3534dI1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IH1(C3534dI1 c3534dI1, CS cs) {
        super(2, cs);
        this.T = c3534dI1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((IH1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        IH1 ih1 = new IH1(this.T, cs);
        ih1.S = obj;
        return ih1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT2 = (InterfaceC7329sT) this.S;
            this.S = interfaceC7329sT2;
            this.R = 1;
            if (AbstractC4040fJ2.d(15000L, this) == enumC7579tT) {
                return enumC7579tT;
            }
            interfaceC7329sT = interfaceC7329sT2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC7329sT = (InterfaceC7329sT) this.S;
            LX2.c(obj);
        }
        C3534dI1 c3534dI1 = this.T;
        synchronized (c3534dI1.o) {
            if (c3534dI1.q == interfaceC7329sT.i().P(C1779Rc1.S)) {
                c3534dI1.q = null;
            }
        }
        this.T.j();
        return C0589Fq2.a;
    }
}
