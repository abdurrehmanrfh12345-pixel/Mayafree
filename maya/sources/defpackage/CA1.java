package defpackage;

/* loaded from: classes.dex */
public final class CA1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC3872ee1 R;
    public String S;
    public int T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CA1(String str, CS cs) {
        super(2, cs);
        this.U = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((CA1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new CA1(this.U, cs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [ee1] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C4625he1 c4625he1;
        String str;
        InterfaceC3872ee1 interfaceC3872ee1;
        Throwable th;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        try {
            if (i == 0) {
                LX2.c(obj);
                c4625he1 = GA1.d;
                this.R = c4625he1;
                str = this.U;
                this.S = str;
                this.T = 1;
                if (c4625he1.d(this, null) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC3872ee1 = this.R;
                    try {
                        LX2.c(obj);
                        ((C4625he1) interfaceC3872ee1).f(null);
                        return C0589Fq2.a;
                    } catch (Throwable th2) {
                        th = th2;
                        ((C4625he1) interfaceC3872ee1).f(null);
                        throw th;
                    }
                }
                str = this.S;
                ?? r3 = this.R;
                LX2.c(obj);
                c4625he1 = r3;
            }
            GA1 ga1 = GA1.a;
            V50 b = GA1.b();
            C0652Gg1 c0652Gg1 = C0652Gg1.O;
            b.getClass();
            InterfaceC5580lT c = AbstractC6588pV.c(b, c0652Gg1);
            BA1 ba1 = new BA1(str, null);
            this.R = c4625he1;
            this.S = null;
            this.T = 2;
            if (KX2.h(c, ba1, this) == enumC7579tT) {
                return enumC7579tT;
            }
            interfaceC3872ee1 = c4625he1;
            ((C4625he1) interfaceC3872ee1).f(null);
            return C0589Fq2.a;
        } catch (Throwable th3) {
            interfaceC3872ee1 = c4625he1;
            th = th3;
            ((C4625he1) interfaceC3872ee1).f(null);
            throw th;
        }
    }
}
