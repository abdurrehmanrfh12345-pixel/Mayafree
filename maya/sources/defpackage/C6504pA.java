package defpackage;

/* renamed from: pA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6504pA extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ KY1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6504pA(KY1 ky1, CS cs) {
        super(2, cs);
        this.T = ky1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6504pA) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6504pA c6504pA = new C6504pA(this.T, cs);
        c6504pA.S = obj;
        return c6504pA;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
            CA ca = CA.a;
            KY1 ky1 = this.T;
            this.S = interfaceC7329sT;
            this.R = 1;
            obj = ca.g(ky1, false, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        if (((C6004nA) obj).a == null) {
            try {
                C5520lE c5520lE = C5520lE.a;
                InterfaceC0439Ef0 interfaceC0439Ef0 = C5520lE.y;
                if (interfaceC0439Ef0 != null) {
                    interfaceC0439Ef0.a();
                }
            } catch (Throwable unused) {
            }
        }
        return C0589Fq2.a;
    }
}
