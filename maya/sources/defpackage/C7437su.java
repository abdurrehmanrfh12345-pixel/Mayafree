package defpackage;

/* renamed from: su, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7437su extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C0082Au T;
    public final /* synthetic */ W82 U;
    public final /* synthetic */ InterfaceC0439Ef0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7437su(C0082Au c0082Au, W82 w82, InterfaceC0439Ef0 interfaceC0439Ef0, CS cs) {
        super(2, cs);
        this.T = c0082Au;
        this.U = w82;
        this.V = interfaceC0439Ef0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7437su) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7437su c7437su = new C7437su(this.T, this.U, this.V, cs);
        c7437su.S = obj;
        return c7437su;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        C0082Au c0082Au = this.T;
        if (i == 0) {
            LX2.c(obj);
            interfaceC7329sT = (InterfaceC7329sT) this.S;
            c0082Au.getClass();
            try {
                rk1 = Boolean.valueOf(c0082Au.c.getMode() == 2);
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            Object obj2 = Boolean.FALSE;
            if (rk1 instanceof RK1) {
                rk1 = obj2;
            }
            if (((Boolean) rk1).booleanValue()) {
                W5.c("CALL announce skipped — call already connected");
                return c0589Fq2;
            }
            C7752u92 c7752u92 = C7752u92.a;
            this.S = interfaceC7329sT;
            this.R = 1;
            obj = C7752u92.j(c0082Au.a, this.U, 6000L, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    LX2.c(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC7329sT = (InterfaceC7329sT) this.S;
            LX2.c(obj);
        }
        ((Boolean) obj).getClass();
        if (!AbstractC5815mP0.d(interfaceC7329sT)) {
            return c0589Fq2;
        }
        RV rv = AbstractC7349sY.a;
        C2646Zl0 c2646Zl0 = AbstractC5315kP0.a;
        C0652Gg1 c0652Gg1 = C0652Gg1.O;
        c2646Zl0.getClass();
        InterfaceC5580lT c = AbstractC6588pV.c(c2646Zl0, c0652Gg1);
        C7187ru c7187ru = new C7187ru(c0082Au, this.V, null);
        this.S = null;
        this.R = 2;
        return KX2.h(c, c7187ru, this) == enumC7579tT ? enumC7579tT : c0589Fq2;
    }
}
