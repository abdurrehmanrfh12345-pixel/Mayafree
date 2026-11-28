package defpackage;

/* renamed from: Qc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1673Qc extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ C1569Pc T;
    public final /* synthetic */ J92 U;
    public final /* synthetic */ J92 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1673Qc(Object obj, C1569Pc c1569Pc, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, CS cs) {
        super(2, cs);
        this.S = obj;
        this.T = c1569Pc;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1673Qc) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1673Qc(this.S, this.T, (InterfaceC1367Nd1) this.U, (InterfaceC1367Nd1) this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C1569Pc c1569Pc = this.T;
        if (i == 0) {
            LX2.c(obj);
            if (!TX2.b(this.S, c1569Pc.e.getValue())) {
                C8498x82 c8498x82 = AbstractC1881Sc.a;
                InterfaceC6370od interfaceC6370od = (InterfaceC6370od) this.U.getValue();
                this.R = 1;
                if (C1569Pc.c(this.T, this.S, interfaceC6370od, null, this, 12) == enumC7579tT) {
                    return enumC7579tT;
                }
            }
            return C0589Fq2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        LX2.c(obj);
        C8498x82 c8498x822 = AbstractC1881Sc.a;
        InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) this.V.getValue();
        if (interfaceC0543Ff0 != null) {
            interfaceC0543Ff0.l(c1569Pc.d());
        }
        return C0589Fq2.a;
    }
}
