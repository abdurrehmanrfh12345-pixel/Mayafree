package defpackage;

/* loaded from: classes.dex */
public final class F81 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ G81 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F81(G81 g81, CS cs) {
        super(2, cs);
        this.T = g81;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((F81) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        F81 f81 = new F81(this.T, cs);
        f81.S = obj;
        return f81;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        Object obj2 = C0589Fq2.a;
        try {
            if (i == 0) {
                LX2.c(obj);
                G81 g81 = this.T;
                C7680ts0 c7680ts0 = g81.k;
                C5248k81 c5248k81 = new C5248k81(g81, 4);
                this.R = 1;
                Object j = c7680ts0.j(c5248k81, this);
                if (j != enumC7579tT) {
                    j = obj2;
                }
                if (j == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
        } catch (Throwable th) {
            obj2 = new RK1(th);
        }
        return new SK1(obj2);
    }
}
