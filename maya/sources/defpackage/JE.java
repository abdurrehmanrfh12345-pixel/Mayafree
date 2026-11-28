package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class JE extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C4625he1 R;
    public C4007fB1 S;
    public int T;
    public final /* synthetic */ C4007fB1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JE(C4007fB1 c4007fB1, CS cs) {
        super(2, cs);
        this.U = c4007fB1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((JE) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new JE(this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C4625he1 c4625he1;
        C4007fB1 c4007fB1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        if (i == 0) {
            LX2.c(obj);
            c4625he1 = KE.d;
            this.R = c4625he1;
            C4007fB1 c4007fB12 = this.U;
            this.S = c4007fB12;
            this.T = 1;
            if (c4625he1.d(this, null) == enumC7579tT) {
                return enumC7579tT;
            }
            c4007fB1 = c4007fB12;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c4007fB1 = this.S;
            c4625he1 = this.R;
            LX2.c(obj);
        }
        try {
            List list = C6782qH.a;
            return new Integer(C6782qH.e(c4007fB1, (C3606da1) KE.h.getValue()));
        } finally {
            c4625he1.f(null);
        }
    }
}
