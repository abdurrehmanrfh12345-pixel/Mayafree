package defpackage;

/* renamed from: Tp0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2038Tp0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C4625he1 R;
    public C2142Up0 S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ C2142Up0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2038Tp0(C2142Up0 c2142Up0, CS cs) {
        super(2, cs);
        this.V = c2142Up0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2038Tp0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C2038Tp0 c2038Tp0 = new C2038Tp0(this.V, cs);
        c2038Tp0.U = obj;
        return c2038Tp0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C2142Up0 c2142Up0;
        C4625he1 c4625he1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.U;
            C2142Up0 c2142Up02 = this.V;
            C4625he1 c4625he12 = c2142Up02.V;
            this.U = interfaceC7329sT;
            this.R = c4625he12;
            this.S = c2142Up02;
            this.T = 1;
            if (c4625he12.d(this, null) == enumC7579tT) {
                return enumC7579tT;
            }
            c2142Up0 = c2142Up02;
            c4625he1 = c4625he12;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c2142Up0 = this.S;
            c4625he1 = this.R;
            LX2.c(obj);
        }
        try {
            if (!c2142Up0.Y) {
                if (c2142Up0.a().length() == 0) {
                    try {
                        c2142Up0.O.b();
                    } catch (Throwable unused) {
                    }
                }
            }
            c4625he1.f(null);
            return C0589Fq2.a;
        } catch (Throwable th) {
            c4625he1.f(null);
            throw th;
        }
    }
}
