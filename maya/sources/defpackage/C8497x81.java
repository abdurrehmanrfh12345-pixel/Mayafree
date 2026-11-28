package defpackage;

import java.io.File;

/* renamed from: x81, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8497x81 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ G81 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8497x81(G81 g81, CS cs) {
        super(2, cs);
        this.T = g81;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8497x81) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8497x81 c8497x81 = new C8497x81(this.T, cs);
        c8497x81.S = obj;
        return c8497x81;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.S = (InterfaceC7329sT) this.S;
            this.R = 1;
            if (AbstractC4040fJ2.d(15000L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        G81 g81 = this.T;
        try {
            C3494d81 c3494d81 = C3494d81.a;
            EnumC7743u71 b = C3494d81.b(G81.b(g81).size(), g81.a, ((Boolean) g81.j.a()).booleanValue(), false);
            if (b != EnumC7743u71.HAVE_IT) {
                File file = W5.a;
                W5.c("MEMSEARCH fetch verdict=" + b.N);
            }
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
