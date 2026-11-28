package defpackage;

/* loaded from: classes.dex */
public final class UU extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public AU R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C4838iV U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UU(C4838iV c4838iV, CS cs) {
        super(2, cs);
        this.U = c4838iV;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((UU) r((CS) obj2, (InterfaceC1151Lb0) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        UU uu = new UU(this.U, cs);
        uu.T = obj;
        return uu;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c1  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC1151Lb0 interfaceC1151Lb0;
        I92 i92;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        C4838iV c4838iV = this.U;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC1151Lb0 interfaceC1151Lb02 = (InterfaceC1151Lb0) this.T;
            this.T = interfaceC1151Lb02;
            this.S = 1;
            Object h = KX2.h(c4838iV.P.i(), new C3083bV(c4838iV, null), this);
            if (h == enumC7579tT) {
                return enumC7579tT;
            }
            interfaceC1151Lb0 = interfaceC1151Lb02;
            obj = h;
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        LX2.c(obj);
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i92 = this.R;
                interfaceC1151Lb0 = (InterfaceC1151Lb0) this.T;
                LX2.c(obj);
                C2398Xb0 c2398Xb0 = new C2398Xb0((M92) c4838iV.T.O, new AbstractC8122vd2(2, null), 2);
                SU su = new SU(i92, null);
                this.T = null;
                this.R = null;
                this.S = 3;
                if (!(interfaceC1151Lb0 instanceof C1089Kl2)) {
                    throw ((C1089Kl2) interfaceC1151Lb0).N;
                }
                Object a = c2398Xb0.a(new C6000n9(new Object(), new C4738i6(interfaceC1151Lb0, 3), su, 3), this);
                if (a != enumC7579tT) {
                    a = c0589Fq2;
                }
                if (a != enumC7579tT) {
                    a = c0589Fq2;
                }
                if (a != enumC7579tT) {
                    a = c0589Fq2;
                }
                return a == enumC7579tT ? enumC7579tT : c0589Fq2;
            }
            InterfaceC1151Lb0 interfaceC1151Lb03 = (InterfaceC1151Lb0) this.T;
            LX2.c(obj);
            interfaceC1151Lb0 = interfaceC1151Lb03;
        }
        i92 = (I92) obj;
        if (i92 instanceof AU) {
            Object obj2 = ((AU) i92).b;
            this.T = interfaceC1151Lb0;
            this.R = (AU) i92;
            this.S = 2;
            if (interfaceC1151Lb0.n(obj2, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i92 instanceof C8424wq2) {
                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542".toString());
            }
            if (i92 instanceof IE1) {
                throw ((IE1) i92).b;
            }
            if (i92 instanceof C2602Za0) {
                return c0589Fq2;
            }
        }
        C2398Xb0 c2398Xb02 = new C2398Xb0((M92) c4838iV.T.O, new AbstractC8122vd2(2, null), 2);
        SU su2 = new SU(i92, null);
        this.T = null;
        this.R = null;
        this.S = 3;
        if (!(interfaceC1151Lb0 instanceof C1089Kl2)) {
        }
    }
}
