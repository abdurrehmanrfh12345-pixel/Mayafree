package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class TZ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TZ0(CS cs, MayaForegroundService mayaForegroundService, String str) {
        super(2, cs);
        this.S = mayaForegroundService;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((TZ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new TZ0(cs, this.S, this.T);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        U41 u41;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        MayaForegroundService mayaForegroundService = this.S;
        if (i == 0) {
            LX2.c(obj);
            if (mayaForegroundService.O == null) {
                return c0589Fq2;
            }
            this.R = 1;
            if (mayaForegroundService.w1(6000L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        C1727Qp1[] c1727Qp1Arr = {new C1727Qp1("line", this.T)};
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        mayaForegroundService.getClass();
        String r2 = MayaForegroundService.r2("serviceSmartHome", c1727Qp1Arr);
        if (r2 != null && (u41 = mayaForegroundService.O) != null) {
            U41.V(u41, r2, false, false, 6);
        }
        return c0589Fq2;
    }
}
