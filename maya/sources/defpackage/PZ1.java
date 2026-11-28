package defpackage;

import android.content.Context;
import java.io.File;

/* loaded from: classes.dex */
public final class PZ1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ String T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ FI V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PZ1(FI fi, CS cs, Context context, String str) {
        super(2, cs);
        this.T = str;
        this.U = context;
        this.V = fi;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((PZ1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        PZ1 pz1 = new PZ1(this.V, cs, this.U, this.T);
        pz1.S = obj;
        return pz1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        String str = this.T;
        FI fi = this.V;
        try {
            if (i == 0) {
                LX2.c(obj);
                TZ1 tz1 = TZ1.a;
                Context context = this.U;
                this.R = 1;
                obj = TZ1.a(fi, this, context, str);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            rk1 = (LZ1) obj;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Throwable a = SK1.a(rk1);
        if (a != null) {
            rk1 = new LZ1(fi.b, str, new C7605tZ1(3, "Something went wrong on the phone", AbstractC1815Rl1.g("The publish did not finish (", a.getClass().getSimpleName(), "). Try again."), false));
        }
        LZ1 lz1 = (LZ1) rk1;
        File file = W5.a;
        C7605tZ1 c7605tZ1 = lz1.c;
        boolean z = c7605tZ1.a;
        StringBuilder sb = new StringBuilder("SITES ui publish name=");
        sb.append(str);
        sb.append(" good=");
        sb.append(z);
        sb.append(" result=\"");
        AbstractC8195vw.z(sb, c7605tZ1.b, "\"");
        M92 m92 = TZ1.b;
        m92.getClass();
        m92.j(null, lz1);
        return C0589Fq2.a;
    }
}
