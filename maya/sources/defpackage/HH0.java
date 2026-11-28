package defpackage;

/* loaded from: classes.dex */
public final class HH0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C4536hI0 T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HH0(C4536hI0 c4536hI0, String str, CS cs) {
        super(2, cs);
        this.T = c4536hI0;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((HH0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        HH0 hh0 = new HH0(this.T, this.U, cs);
        hh0.S = obj;
        return hh0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                C4536hI0 c4536hI0 = this.T;
                String str = this.U;
                c4536hI0.v();
                C6909qm2 c6909qm2 = C6909qm2.a;
                if (!TX2.b(str, C6909qm2.e)) {
                    this.R = 1;
                    if (C4536hI0.c(c4536hI0, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
