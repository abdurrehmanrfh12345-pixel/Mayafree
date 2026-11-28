package defpackage;

/* loaded from: classes.dex */
public final class IH0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C4536hI0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IH0(C4536hI0 c4536hI0, CS cs) {
        super(2, cs);
        this.T = c4536hI0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((IH0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        IH0 ih0 = new IH0(this.T, cs);
        ih0.S = obj;
        return ih0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                B02 i2 = B02.g.i(this.T.a);
                i2.n();
                this.R = 1;
                obj = i2.l(this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            new Integer(((Number) obj).intValue());
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
