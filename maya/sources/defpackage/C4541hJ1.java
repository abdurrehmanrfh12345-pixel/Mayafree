package defpackage;

/* renamed from: hJ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4541hJ1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC3872ee1 R;
    public InterfaceC0959Jf0 S;
    public int T;
    public final /* synthetic */ InterfaceC3872ee1 U;
    public final /* synthetic */ InterfaceC0959Jf0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4541hJ1(InterfaceC3872ee1 interfaceC3872ee1, InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        super(2, cs);
        this.U = interfaceC3872ee1;
        this.V = interfaceC0959Jf0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4541hJ1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4541hJ1(this.U, this.V, cs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [ee1] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC0959Jf0 interfaceC0959Jf0;
        C4625he1 c4625he1;
        InterfaceC3872ee1 interfaceC3872ee1;
        Throwable th;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        try {
            if (i == 0) {
                LX2.c(obj);
                InterfaceC3872ee1 interfaceC3872ee12 = this.U;
                this.R = interfaceC3872ee12;
                interfaceC0959Jf0 = this.V;
                this.S = interfaceC0959Jf0;
                this.T = 1;
                c4625he1 = (C4625he1) interfaceC3872ee12;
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
                interfaceC0959Jf0 = this.S;
                ?? r3 = this.R;
                LX2.c(obj);
                c4625he1 = r3;
            }
            C4290gJ1 c4290gJ1 = new C4290gJ1(interfaceC0959Jf0, null);
            this.R = c4625he1;
            this.S = null;
            this.T = 2;
            if (AbstractC5815mP0.c(c4290gJ1, this) == enumC7579tT) {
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
