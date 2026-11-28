package defpackage;

import android.content.Context;
import java.io.File;
import java.security.SecureRandom;

/* renamed from: Fr, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0590Fr extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Context R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0590Fr(CS cs, Context context, String str) {
        super(2, cs);
        this.U = context;
        this.V = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0590Fr) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C0590Fr c0590Fr = new C0590Fr(cs, this.U, this.V);
        c0590Fr.T = obj;
        return c0590Fr;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        Context context;
        C2356Wq2 c2356Wq2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            interfaceC7329sT = (InterfaceC7329sT) this.T;
            Context applicationContext = this.U.getApplicationContext();
            boolean z = !(C5496l8.c.getValue() instanceof C3424cr2);
            this.T = interfaceC7329sT;
            this.R = applicationContext;
            this.S = 1;
            Object g = C5496l8.g(3, 8, 0L, this, applicationContext, z);
            if (g == enumC7579tT) {
                return enumC7579tT;
            }
            context = applicationContext;
            obj = g;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            context = this.R;
            interfaceC7329sT = (InterfaceC7329sT) this.T;
            LX2.c(obj);
        }
        AbstractC3925er2 abstractC3925er2 = (AbstractC3925er2) obj;
        C3424cr2 c3424cr2 = abstractC3925er2 instanceof C3424cr2 ? (C3424cr2) abstractC3925er2 : null;
        if (c3424cr2 == null || (c2356Wq2 = c3424cr2.a) == null) {
            return new C0278Cr(abstractC3925er2);
        }
        C1006Jr K = q13.K(this.V, c2356Wq2, new SecureRandom());
        C0174Br c0174Br = C0174Br.a;
        if (K == null) {
            return c0174Br;
        }
        AbstractC3599dY2.d(interfaceC7329sT.i());
        if (!IW1.g.d(context).G(K.a, K.b)) {
            return c0174Br;
        }
        File file = W5.a;
        AbstractC8195vw.y(new StringBuilder("AGENTIC key saved sealed kid="), c2356Wq2.h);
        return C0174Br.b;
    }
}
