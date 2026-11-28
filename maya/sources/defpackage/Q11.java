package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class Q11 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C4536hI0 S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q11(C4536hI0 c4536hI0, MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.S = c4536hI0;
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((Q11) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new Q11(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        MayaForegroundService mayaForegroundService;
        U41 u41;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C4536hI0 c4536hI0 = this.S;
        if (i == 0) {
            LX2.c(obj);
            P11 p11 = new P11(c4536hI0, null);
            this.R = 1;
            obj = AbstractC6067nP2.e(120000L, p11, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        EnumC4787iI0 enumC4787iI0 = (EnumC4787iI0) obj;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (enumC4787iI0 == null || !c4536hI0.s() || (u41 = (mayaForegroundService = this.T).O) == null) {
            return c0589Fq2;
        }
        InterfaceC1974Sz0 interfaceC1974Sz0 = mayaForegroundService.f2;
        if (interfaceC1974Sz0 != null) {
            interfaceC1974Sz0.g(null);
        }
        mayaForegroundService.f2 = null;
        M92 m92 = MayaForegroundService.K6;
        Long l = new Long(-1L);
        m92.getClass();
        m92.j(null, l);
        String r2 = MayaForegroundService.r2("serviceLicenseActive", new C1727Qp1[0]);
        if (r2 != null) {
            u41.W(r2);
        }
        return c0589Fq2;
    }
}
