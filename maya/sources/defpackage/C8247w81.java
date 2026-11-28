package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: w81, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8247w81 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public List R;
    public InterfaceC1063Kf0 S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ G81 V;
    public final /* synthetic */ List W;
    public final /* synthetic */ InterfaceC1063Kf0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8247w81(G81 g81, ArrayList arrayList, InterfaceC1063Kf0 interfaceC1063Kf0, CS cs) {
        super(2, cs);
        this.V = g81;
        this.W = arrayList;
        this.X = interfaceC1063Kf0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8247w81) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8247w81 c8247w81 = new C8247w81(this.V, (ArrayList) this.W, this.X, cs);
        c8247w81.U = obj;
        return c8247w81;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x007c  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object rk1;
        Throwable a;
        G81 g81;
        InterfaceC1063Kf0 interfaceC1063Kf0;
        List list;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        try {
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (i == 0) {
            LX2.c(obj);
            g81 = this.V;
            List list2 = this.W;
            interfaceC1063Kf0 = this.X;
            C4536hI0 r = C4536hI0.w.r(g81.a);
            this.U = g81;
            this.R = list2;
            this.S = interfaceC1063Kf0;
            this.T = 1;
            if (r.n(this) == enumC7579tT) {
                return enumC7579tT;
            }
            list = list2;
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                rk1 = new Integer(((Number) obj).intValue());
                a = SK1.a(rk1);
                if (a != null) {
                    a.getMessage();
                }
                return C0589Fq2.a;
            }
            interfaceC1063Kf0 = this.S;
            list = this.R;
            g81 = (G81) this.U;
            LX2.c(obj);
        }
        this.U = null;
        this.R = null;
        this.S = null;
        this.T = 2;
        g81.getClass();
        obj = KX2.h(AbstractC7349sY.b, new C7997v81(g81, list, interfaceC1063Kf0, null), this);
        if (obj == enumC7579tT) {
            return enumC7579tT;
        }
        rk1 = new Integer(((Number) obj).intValue());
        a = SK1.a(rk1);
        if (a != null) {
        }
        return C0589Fq2.a;
    }
}
