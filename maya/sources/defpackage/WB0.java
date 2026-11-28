package defpackage;

import android.content.Context;
import java.util.List;

/* loaded from: classes.dex */
public final class WB0 extends AbstractC8122vd2 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ WB0(Object obj, CS cs, int i) {
        super(1, cs);
        this.R = i;
        this.S = obj;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        CS cs = (CS) obj;
        switch (this.R) {
            case 0:
                return new WB0((ZB0) this.S, cs, 0).u(C0589Fq2.a);
            case 1:
                return new WB0((C4536hI0) this.S, cs, 1).u(C0589Fq2.a);
            case 2:
                return new WB0((Context) this.S, cs, 2).u(C0589Fq2.a);
            case 3:
                return new WB0((C3534dI1) this.S, cs, 3).u(C0589Fq2.a);
            default:
                List list = (List) this.S;
                new WB0(list, cs, 4);
                LX2.c(C0589Fq2.a);
                return list;
        }
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        switch (this.R) {
            case 0:
                LX2.c(obj);
                return new JB0("esc (back)", null, ((ZB0) this.S).a.performGlobalAction(1));
            case 1:
                LX2.c(obj);
                return ((C4536hI0) this.S).F();
            case 2:
                LX2.c(obj);
                int[] iArr = C0723Gy0.a;
                long a = C0723Gy0.a((Context) this.S);
                long currentTimeMillis = System.currentTimeMillis();
                boolean z = false;
                if (AbstractC5857mZ2.a != 0 && a != 0) {
                    long j = a ^ AbstractC5857mZ2.a;
                    long j2 = AbstractC5857mZ2.b;
                    if (j > 0) {
                        long j3 = currentTimeMillis - j;
                        if (j3 >= 0) {
                            z = j3 < BU2.i(BU2.f(j2, 0L) + 90000, 600000L);
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 3:
                LX2.c(obj);
                return C4536hI0.w.r(((C3534dI1) this.S).a).F();
            default:
                LX2.c(obj);
                return (List) this.S;
        }
    }
}
