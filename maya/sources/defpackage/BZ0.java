package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class BZ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public MayaForegroundService R;
    public String S;
    public EnumC4381gg0 T;
    public int U;
    public final /* synthetic */ MayaForegroundService V;
    public final /* synthetic */ String W;
    public final /* synthetic */ EnumC4381gg0 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BZ0(MayaForegroundService mayaForegroundService, String str, EnumC4381gg0 enumC4381gg0, CS cs) {
        super(2, cs);
        this.V = mayaForegroundService;
        this.W = str;
        this.X = enumC4381gg0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((BZ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new BZ0(this.V, this.W, this.X, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        MayaForegroundService mayaForegroundService;
        String str;
        EnumC4381gg0 enumC4381gg0;
        U41 u41;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.U;
        if (i == 0) {
            LX2.c(obj);
            mayaForegroundService = this.V;
            if (mayaForegroundService.O != null) {
                this.R = mayaForegroundService;
                str = this.W;
                this.S = str;
                EnumC4381gg0 enumC4381gg02 = this.X;
                this.T = enumC4381gg02;
                this.U = 1;
                if (mayaForegroundService.w1(6000L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                enumC4381gg0 = enumC4381gg02;
            }
            return C0589Fq2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        enumC4381gg0 = this.T;
        str = this.S;
        mayaForegroundService = this.R;
        LX2.c(obj);
        C1727Qp1 c1727Qp1 = new C1727Qp1("name", str);
        int i2 = enumC4381gg0 == null ? -1 : AZ0.a[enumC4381gg0.ordinal()];
        C1727Qp1[] c1727Qp1Arr = {c1727Qp1, new C1727Qp1("reason", i2 != 1 ? i2 != 2 ? i2 != 3 ? "model ya chehra ready nahi" : "photos ki permission nahi" : "rok diya gaya" : "battery 20% se kam")};
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        mayaForegroundService.getClass();
        String r2 = MayaForegroundService.r2("serviceGalleryStopped", c1727Qp1Arr);
        if (r2 != null && (u41 = mayaForegroundService.O) != null) {
            U41.V(u41, r2, false, false, 6);
        }
        return C0589Fq2.a;
    }
}
