package defpackage;

/* renamed from: c7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3237c7 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC0543Ff0 T;
    public final /* synthetic */ C8237w6 U;
    public final /* synthetic */ C8741y7 V;
    public final /* synthetic */ InterfaceC1974Sz0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3237c7(Z6 z6, C8237w6 c8237w6, C8741y7 c8741y7, InterfaceC1974Sz0 interfaceC1974Sz0, CS cs) {
        super(2, cs);
        this.T = z6;
        this.U = c8237w6;
        this.V = c8741y7;
        this.W = interfaceC1974Sz0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3237c7) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3237c7 c3237c7 = new C3237c7((Z6) this.T, this.U, this.V, this.W, cs);
        c3237c7.S = obj;
        return c3237c7;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC1974Sz0 interfaceC1974Sz0;
        Throwable th;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            F82 d = KX2.d((InterfaceC7329sT) this.S, null, 0, new C2987b7(this.U, this.V, this.W, null), 3);
            try {
                InterfaceC0543Ff0 interfaceC0543Ff0 = this.T;
                this.S = d;
                this.R = 1;
                Object l = interfaceC0543Ff0.l(this);
                if (l == enumC7579tT) {
                    return enumC7579tT;
                }
                interfaceC1974Sz0 = d;
                obj = l;
            } catch (Throwable th2) {
                interfaceC1974Sz0 = d;
                th = th2;
                interfaceC1974Sz0.g(null);
                throw th;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC1974Sz0 = (InterfaceC1974Sz0) this.S;
            try {
                LX2.c(obj);
            } catch (Throwable th3) {
                th = th3;
                interfaceC1974Sz0.g(null);
                throw th;
            }
        }
        AbstractC4617hc1 abstractC4617hc1 = (AbstractC4617hc1) obj;
        interfaceC1974Sz0.g(null);
        return abstractC4617hc1;
    }
}
