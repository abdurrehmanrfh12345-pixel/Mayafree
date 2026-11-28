package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class TW0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C3699dy S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TW0(C3699dy c3699dy, MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.S = c3699dy;
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((TW0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new TW0(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        String r2;
        U41 u41;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (AbstractC4040fJ2.d(600000L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                C1727Qp1[] c1727Qp1Arr = {new C1727Qp1("result", ((C1134Kx) obj).b)};
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                MayaForegroundService mayaForegroundService = this.T;
                mayaForegroundService.getClass();
                r2 = MayaForegroundService.r2("serviceVideoLimit", c1727Qp1Arr);
                if (r2 != null && (u41 = mayaForegroundService.O) != null) {
                    U41.V(u41, r2, false, false, 6);
                }
                return C0589Fq2.a;
            }
            LX2.c(obj);
        }
        C3699dy c3699dy = this.S;
        if (c3699dy.b != null) {
            this.R = 2;
            RV rv = AbstractC7349sY.a;
            obj = KX2.h(AbstractC5315kP0.a, new C2589Yx(c3699dy, null), this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            C1727Qp1[] c1727Qp1Arr2 = {new C1727Qp1("result", ((C1134Kx) obj).b)};
            C3160bo0 c3160bo02 = MayaForegroundService.p5;
            MayaForegroundService mayaForegroundService2 = this.T;
            mayaForegroundService2.getClass();
            r2 = MayaForegroundService.r2("serviceVideoLimit", c1727Qp1Arr2);
            if (r2 != null) {
                U41.V(u41, r2, false, false, 6);
            }
        }
        return C0589Fq2.a;
    }
}
