package defpackage;

import java.util.concurrent.CancellationException;

/* renamed from: Nc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1361Nc extends AbstractC8122vd2 implements InterfaceC0543Ff0 {
    public C6620pd R;
    public QG1 S;
    public int T;
    public final /* synthetic */ C1569Pc U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ InterfaceC5370kd W;
    public final /* synthetic */ long X;
    public final /* synthetic */ InterfaceC0543Ff0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1361Nc(C1569Pc c1569Pc, Object obj, C4884ig2 c4884ig2, long j, InterfaceC0543Ff0 interfaceC0543Ff0, CS cs) {
        super(1, cs);
        this.U = c1569Pc;
        this.V = obj;
        this.W = c4884ig2;
        this.X = j;
        this.Y = interfaceC0543Ff0;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C4884ig2 c4884ig2 = (C4884ig2) this.W;
        return new C1361Nc(this.U, this.V, c4884ig2, this.X, this.Y, (CS) obj).u(C0589Fq2.a);
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, QG1] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        QG1 qg1;
        C6620pd c6620pd;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        int i2 = 1;
        C1569Pc c1569Pc = this.U;
        try {
            if (i == 0) {
                LX2.c(obj);
                c1569Pc.c.P = (AbstractC7869ud) c1569Pc.a.a.l(this.V);
                c1569Pc.e.setValue(this.W.e());
                c1569Pc.d.setValue(Boolean.TRUE);
                C6620pd c6620pd2 = c1569Pc.c;
                C6620pd c6620pd3 = new C6620pd(c6620pd2.N, c6620pd2.O.getValue(), AbstractC5833mT2.s(c6620pd2.P), c6620pd2.Q, Long.MIN_VALUE, c6620pd2.S);
                ?? obj2 = new Object();
                InterfaceC5370kd interfaceC5370kd = this.W;
                long j = this.X;
                C5480l4 c5480l4 = new C5480l4(c1569Pc, c6620pd3, this.Y, (Object) obj2, 1);
                this.R = c6620pd3;
                this.S = obj2;
                this.T = 1;
                if (AbstractC1416Np2.b(c6620pd3, interfaceC5370kd, j, c5480l4, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                qg1 = obj2;
                c6620pd = c6620pd3;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                qg1 = this.S;
                c6620pd = this.R;
                LX2.c(obj);
            }
            if (!qg1.N) {
                i2 = 2;
            }
            C1569Pc.b(c1569Pc);
            return new C5870md(i2, c6620pd);
        } catch (CancellationException e) {
            C1569Pc.b(c1569Pc);
            throw e;
        }
    }
}
