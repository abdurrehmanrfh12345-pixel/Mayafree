package defpackage;

/* loaded from: classes.dex */
public final class RW1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ I62 T;
    public final /* synthetic */ C1466Oc0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RW1(I62 i62, C1466Oc0 c1466Oc0, CS cs) {
        super(2, cs);
        this.T = i62;
        this.U = c1466Oc0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((RW1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        RW1 rw1 = new RW1(this.T, this.U, cs);
        rw1.S = obj;
        return rw1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.S = (InterfaceC7329sT) this.S;
            this.R = 1;
            if (AbstractC4040fJ2.d(150L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        try {
            this.U.b();
        } catch (Throwable unused) {
        }
        I62 i62 = this.T;
        if (i62 != null) {
            ((BW) i62).b();
        }
        return C0589Fq2.a;
    }
}
