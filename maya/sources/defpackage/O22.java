package defpackage;

import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public final class O22 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ String T;
    public final /* synthetic */ ML U;
    public final /* synthetic */ C2723a32 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O22(String str, NL nl, C2723a32 c2723a32, CS cs) {
        super(2, cs);
        this.T = str;
        this.U = nl;
        this.V = c2723a32;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((O22) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        O22 o22 = new O22(this.T, (NL) this.U, this.V, cs);
        o22.S = obj;
        return o22;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006b  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object rk1;
        C1727Qp1 c1727Qp1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (i == 0) {
            LX2.c(obj);
            this.S = (InterfaceC7329sT) this.S;
            this.R = 1;
            if (AbstractC4040fJ2.d(1200L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                rk1 = (Map) obj;
                if (rk1 instanceof RK1) {
                    rk1 = null;
                }
                Map map = (Map) rk1;
                c1727Qp1 = map != null ? (C1727Qp1) map.get(this.T.toLowerCase(Locale.ROOT)) : null;
                if (c1727Qp1 != null) {
                    InterfaceC1974Sz0 interfaceC1974Sz0 = this.U;
                    if (!((C5004jA0) interfaceC1974Sz0).d0()) {
                        ((NL) interfaceC1974Sz0).h0(c1727Qp1.N);
                    }
                }
                return C0589Fq2.a;
            }
            LX2.c(obj);
        }
        C2723a32 c2723a32 = this.V;
        this.S = null;
        this.R = 2;
        obj = C2723a32.j(60000L, this, c2723a32);
        if (obj == enumC7579tT) {
            return enumC7579tT;
        }
        rk1 = (Map) obj;
        if (rk1 instanceof RK1) {
        }
        Map map2 = (Map) rk1;
        if (map2 != null) {
        }
        if (c1727Qp1 != null) {
        }
        return C0589Fq2.a;
    }
}
