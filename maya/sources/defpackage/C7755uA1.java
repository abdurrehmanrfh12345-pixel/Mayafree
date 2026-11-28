package defpackage;

/* renamed from: uA1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7755uA1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC3872ee1 R;
    public J40 S;
    public int T;
    public final /* synthetic */ J40 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7755uA1(J40 j40, CS cs) {
        super(2, cs);
        this.U = j40;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7755uA1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7755uA1(this.U, cs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [ee1] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C4625he1 c4625he1;
        J40 j40;
        InterfaceC3872ee1 interfaceC3872ee1;
        Throwable th;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        try {
            if (i == 0) {
                LX2.c(obj);
                c4625he1 = GA1.d;
                this.R = c4625he1;
                j40 = this.U;
                this.S = j40;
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
                        InterfaceC6756qA1 interfaceC6756qA1 = (InterfaceC6756qA1) obj;
                        ((C4625he1) interfaceC3872ee1).f(null);
                        return interfaceC6756qA1;
                    } catch (Throwable th2) {
                        th = th2;
                        ((C4625he1) interfaceC3872ee1).f(null);
                        throw th;
                    }
                }
                j40 = this.S;
                ?? r3 = this.R;
                LX2.c(obj);
                c4625he1 = r3;
            }
            GA1 ga1 = GA1.a;
            V50 b = GA1.b();
            C0652Gg1 c0652Gg1 = C0652Gg1.O;
            b.getClass();
            InterfaceC5580lT c = AbstractC6588pV.c(b, c0652Gg1);
            C7505tA1 c7505tA1 = new C7505tA1(j40, null);
            this.R = c4625he1;
            this.S = null;
            this.T = 2;
            Object h = KX2.h(c, c7505tA1, this);
            if (h == enumC7579tT) {
                return enumC7579tT;
            }
            interfaceC3872ee1 = c4625he1;
            obj = h;
            InterfaceC6756qA1 interfaceC6756qA12 = (InterfaceC6756qA1) obj;
            ((C4625he1) interfaceC3872ee1).f(null);
            return interfaceC6756qA12;
        } catch (Throwable th3) {
            interfaceC3872ee1 = c4625he1;
            th = th3;
            ((C4625he1) interfaceC3872ee1).f(null);
            throw th;
        }
    }
}
