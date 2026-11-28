package defpackage;

/* renamed from: fd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4117fd extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C1620Po2 T;
    public final /* synthetic */ J92 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4117fd(C1620Po2 c1620Po2, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.T = c1620Po2;
        this.U = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4117fd) r((CS) obj2, (RC1) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4117fd c4117fd = new C4117fd(this.T, (InterfaceC1367Nd1) this.U, cs);
        c4117fd.S = obj;
        return c4117fd;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            RC1 rc1 = (RC1) this.S;
            C1620Po2 c1620Po2 = this.T;
            C1774Rb0 n = AbstractC6217o03.n(new C3866ed(c1620Po2, 0));
            C6000n9 c6000n9 = new C6000n9(rc1, c1620Po2, (InterfaceC1367Nd1) this.U, 1);
            this.R = 1;
            if (n.a(c6000n9, this) == enumC7579tT) {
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
