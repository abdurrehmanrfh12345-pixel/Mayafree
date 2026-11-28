package defpackage;

/* loaded from: classes.dex */
public final class C81 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ G81 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C81(G81 g81, CS cs) {
        super(2, cs);
        this.T = g81;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C81) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C81 c81 = new C81(this.T, cs);
        c81.S = obj;
        return c81;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x005f  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object rk1;
        Throwable a;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        try {
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (i == 0) {
            LX2.c(obj);
            this.S = (InterfaceC7329sT) this.S;
            this.R = 1;
            if (AbstractC4040fJ2.d(1500L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                rk1 = c0589Fq2;
                a = SK1.a(rk1);
                if (a != null) {
                    a.getMessage();
                }
                return c0589Fq2;
            }
            LX2.c(obj);
        }
        G81 g81 = this.T;
        C7680ts0 c7680ts0 = g81.k;
        C5248k81 c5248k81 = new C5248k81(g81, 3);
        this.S = null;
        this.R = 2;
        Object j = c7680ts0.j(c5248k81, this);
        if (j != enumC7579tT) {
            j = c0589Fq2;
        }
        if (j == enumC7579tT) {
            return enumC7579tT;
        }
        rk1 = c0589Fq2;
        a = SK1.a(rk1);
        if (a != null) {
        }
        return c0589Fq2;
    }
}
