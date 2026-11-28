package defpackage;

/* renamed from: qR, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6822qR extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C0385Dr2 T;
    public final /* synthetic */ C7321sR U;
    public final /* synthetic */ InterfaceC4428gs V;
    public final /* synthetic */ InterfaceC1974Sz0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6822qR(C0385Dr2 c0385Dr2, C7321sR c7321sR, InterfaceC4428gs interfaceC4428gs, InterfaceC1974Sz0 interfaceC1974Sz0, CS cs) {
        super(2, cs);
        this.T = c0385Dr2;
        this.U = c7321sR;
        this.V = interfaceC4428gs;
        this.W = interfaceC1974Sz0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6822qR) r((CS) obj2, (CQ1) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6822qR c6822qR = new C6822qR(this.T, this.U, this.V, this.W, cs);
        c6822qR.S = obj;
        return c6822qR;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            CQ1 cq1 = (CQ1) this.S;
            C7321sR c7321sR = this.U;
            InterfaceC4428gs interfaceC4428gs = this.V;
            float Q0 = C7321sR.Q0(c7321sR, interfaceC4428gs);
            C0385Dr2 c0385Dr2 = this.T;
            c0385Dr2.e = Q0;
            A1 a1 = new A1(c7321sR, this.W, cq1, 12);
            C4224g3 c4224g3 = new C4224g3(c7321sR, c0385Dr2, interfaceC4428gs, 16);
            this.R = 1;
            if (c0385Dr2.a(a1, c4224g3, this) == enumC7579tT) {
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
