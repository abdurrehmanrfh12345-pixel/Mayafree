package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class L21 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L21(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((L21) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        L21 l21 = new L21(this.T, cs);
        l21.S = obj;
        return l21;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        F82 f82;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.S = (InterfaceC7329sT) this.S;
            this.R = 1;
            if (AbstractC4040fJ2.d(5000L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        MayaForegroundService mayaForegroundService = this.T;
        U41 u41 = mayaForegroundService.O;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (u41 == null && (((f82 = mayaForegroundService.c2) == null || !f82.c()) && !this.T.d0)) {
            this.T.i2 = false;
            try {
                MayaForegroundService.d3(this.T, false, false, MayaForegroundService.u5, 8);
            } catch (Throwable unused) {
            }
            this.T.v1(MayaForegroundService.u5);
        }
        return c0589Fq2;
    }
}
