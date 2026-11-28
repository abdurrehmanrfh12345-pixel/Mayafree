package defpackage;

/* renamed from: bV, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3083bV extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C4838iV S;
    public final /* synthetic */ boolean T = false;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3083bV(C4838iV c4838iV, CS cs) {
        super(2, cs);
        this.S = c4838iV;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3083bV) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3083bV(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C4838iV c4838iV = this.S;
        try {
            if (i == 0) {
                LX2.c(obj);
                if (c4838iV.T.s() instanceof C2602Za0) {
                    return c4838iV.T.s();
                }
                this.R = 1;
                if (c4838iV.g(this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                    return (I92) obj;
                }
                LX2.c(obj);
            }
            this.R = 2;
            obj = C4838iV.d(c4838iV, this.T, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            return (I92) obj;
        } catch (Throwable th) {
            return new IE1(-1, th);
        }
    }
}
