package defpackage;

/* renamed from: sS1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7327sS1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ J92 T;
    public final /* synthetic */ C1569Pc U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7327sS1(J92 j92, C1569Pc c1569Pc, CS cs) {
        super(2, cs);
        this.T = j92;
        this.U = c1569Pc;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7327sS1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7327sS1 c7327sS1 = new C7327sS1(this.T, this.U, cs);
        c7327sS1.S = obj;
        return c7327sS1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
            C1774Rb0 n = AbstractC6217o03.n(new C8179vs(this.T, 8));
            C3112bc0 c3112bc0 = new C3112bc0(8, this.U, interfaceC7329sT);
            this.R = 1;
            if (n.a(c3112bc0, this) == enumC7579tT) {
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
