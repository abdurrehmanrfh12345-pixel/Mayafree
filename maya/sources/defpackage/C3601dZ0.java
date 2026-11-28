package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: dZ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3601dZ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ String T;
    public final /* synthetic */ boolean U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3601dZ0(CS cs, MayaForegroundService mayaForegroundService, String str, boolean z) {
        super(2, cs);
        this.S = mayaForegroundService;
        this.T = str;
        this.U = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3601dZ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3601dZ0(cs, this.S, this.T, this.U);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        U41 u41;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        MayaForegroundService mayaForegroundService = this.S;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (MayaForegroundService.l1(mayaForegroundService, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        C1727Qp1 c1727Qp1 = new C1727Qp1("summary", this.T);
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        String r2 = MayaForegroundService.r2("serviceAgentReport", c1727Qp1, new C1727Qp1("lang", mayaForegroundService.q3()), new C1727Qp1("outcome", this.U ? "poora ho gaya" : "beech me ruk gaya"));
        if (r2 != null && (u41 = mayaForegroundService.O) != null) {
            U41.V(u41, r2, false, false, 6);
        }
        return C0589Fq2.a;
    }
}
