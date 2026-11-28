package defpackage;

import java.util.concurrent.CancellationException;

/* renamed from: rR, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7071rR extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C7321sR T;
    public final /* synthetic */ C0385Dr2 U;
    public final /* synthetic */ InterfaceC4428gs V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7071rR(C7321sR c7321sR, C0385Dr2 c0385Dr2, InterfaceC4428gs interfaceC4428gs, CS cs) {
        super(2, cs);
        this.T = c7321sR;
        this.U = c0385Dr2;
        this.V = interfaceC4428gs;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7071rR) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7071rR c7071rR = new C7071rR(this.T, this.U, this.V, cs);
        c7071rR.S = obj;
        return c7071rR;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C7321sR c7321sR = this.T;
        try {
            try {
                if (i == 0) {
                    LX2.c(obj);
                    InterfaceC1974Sz0 e = AbstractC3599dY2.e(((InterfaceC7329sT) this.S).i());
                    c7321sR.j0 = true;
                    FQ1 fq1 = c7321sR.b0;
                    EnumC2407Xd1 enumC2407Xd1 = EnumC2407Xd1.N;
                    C6822qR c6822qR = new C6822qR(this.U, c7321sR, this.V, e, null);
                    this.R = 1;
                    if (fq1.e(enumC2407Xd1, c6822qR, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                c7321sR.e0.e();
                c7321sR.j0 = false;
                c7321sR.e0.b(null);
                c7321sR.h0 = false;
                return C0589Fq2.a;
            } catch (CancellationException e2) {
                throw e2;
            }
        } catch (Throwable th) {
            c7321sR.j0 = false;
            c7321sR.e0.b(null);
            c7321sR.h0 = false;
            throw th;
        }
    }
}
