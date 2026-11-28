package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class L11 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L11(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((L11) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        L11 l11 = new L11(this.T, cs);
        l11.S = obj;
        return l11;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0037 -> B:5:0x003a). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        long currentTimeMillis;
        String r2;
        U41 u41;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            interfaceC7329sT = (InterfaceC7329sT) this.S;
            if (AbstractC5815mP0.d(interfaceC7329sT)) {
            }
            return C0589Fq2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        interfaceC7329sT = (InterfaceC7329sT) this.S;
        LX2.c(obj);
        if (this.T.f1 && ((Boolean) MayaForegroundService.n6.getValue()).booleanValue()) {
            currentTimeMillis = System.currentTimeMillis();
            if (!this.T.U0 && MayaForegroundService.D5.getValue() == EnumC5732m41.P && currentTimeMillis - this.T.h1 > 800) {
                this.T.h1 = currentTimeMillis;
                this.T.getClass();
                r2 = MayaForegroundService.r2("serviceCommentaryContinue", new C1727Qp1[0]);
                if (r2 != null && (u41 = this.T.O) != null) {
                    U41.V(u41, r2, false, false, 6);
                }
            }
        }
        if (AbstractC5815mP0.d(interfaceC7329sT) || !this.T.f1) {
            return C0589Fq2.a;
        }
        this.S = interfaceC7329sT;
        this.R = 1;
        if (AbstractC4040fJ2.d(1000L, this) == enumC7579tT) {
            return enumC7579tT;
        }
        if (this.T.f1) {
            currentTimeMillis = System.currentTimeMillis();
            if (!this.T.U0) {
                this.T.h1 = currentTimeMillis;
                this.T.getClass();
                r2 = MayaForegroundService.r2("serviceCommentaryContinue", new C1727Qp1[0]);
                if (r2 != null) {
                    U41.V(u41, r2, false, false, 6);
                }
            }
        }
        if (AbstractC5815mP0.d(interfaceC7329sT)) {
        }
        return C0589Fq2.a;
    }
}
