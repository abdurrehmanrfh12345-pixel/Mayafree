package defpackage;

/* renamed from: Ak1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0044Ak1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC0439Ef0 T;
    public final /* synthetic */ C0460Ek1 U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0044Ak1(InterfaceC0439Ef0 interfaceC0439Ef0, C0460Ek1 c0460Ek1, Object obj, CS cs) {
        super(2, cs);
        this.T = interfaceC0439Ef0;
        this.U = c0460Ek1;
        this.V = obj;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0044Ak1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C0044Ak1 c0044Ak1 = new C0044Ak1(this.T, this.U, this.V, cs);
        c0044Ak1.S = obj;
        return c0044Ak1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            interfaceC7329sT = (InterfaceC7329sT) this.S;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC7329sT = (InterfaceC7329sT) this.S;
            LX2.c(obj);
        }
        do {
            if (AbstractC5815mP0.d(interfaceC7329sT)) {
                if (((Boolean) this.T.a()).booleanValue()) {
                    ((GA1) this.U.b).a(this.V);
                } else {
                    this.S = interfaceC7329sT;
                    this.R = 1;
                }
            }
            return C0589Fq2.a;
        } while (AbstractC4040fJ2.d(100L, this) != enumC7579tT);
        return enumC7579tT;
    }
}
