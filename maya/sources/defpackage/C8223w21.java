package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: w21, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8223w21 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8223w21(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8223w21) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8223w21(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            MayaForegroundService mayaForegroundService = this.S;
            this.R = 1;
            obj = MayaForegroundService.h(15000L, this, mayaForegroundService);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (!booleanValue) {
            return c0589Fq2;
        }
        MayaForegroundService mayaForegroundService2 = this.S;
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        mayaForegroundService2.getClass();
        String r2 = MayaForegroundService.r2("serviceWakeOneShot", new C1727Qp1[0]);
        if (r2 != null) {
            MayaForegroundService mayaForegroundService3 = this.S;
            mayaForegroundService3.N3 = System.currentTimeMillis();
            U41 u41 = mayaForegroundService3.O;
            if (u41 != null) {
                U41.V(u41, r2, false, false, 6);
            }
        }
        return c0589Fq2;
    }
}
