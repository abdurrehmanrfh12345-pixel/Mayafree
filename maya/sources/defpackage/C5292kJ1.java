package defpackage;

/* renamed from: kJ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5292kJ1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ BI0 T;
    public final /* synthetic */ EnumC6037nI0 U;
    public final /* synthetic */ InterfaceC0959Jf0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5292kJ1(BI0 bi0, EnumC6037nI0 enumC6037nI0, InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        super(2, cs);
        this.T = bi0;
        this.U = enumC6037nI0;
        this.V = interfaceC0959Jf0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5292kJ1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5292kJ1 c5292kJ1 = new C5292kJ1(this.T, this.U, this.V, cs);
        c5292kJ1.S = obj;
        return c5292kJ1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
            RV rv = AbstractC7349sY.a;
            C2646Zl0 c2646Zl0 = AbstractC5315kP0.a.R;
            C5041jJ1 c5041jJ1 = new C5041jJ1(this.T, this.U, interfaceC7329sT, this.V, null);
            this.R = 1;
            if (KX2.h(c2646Zl0, c5041jJ1, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return C0589Fq2.a;
    }
}
