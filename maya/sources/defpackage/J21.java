package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class J21 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J21(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((J21) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        J21 j21 = new J21(this.T, cs);
        j21.S = obj;
        return j21;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0031 -> B:5:0x0034). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        MayaForegroundService mayaForegroundService;
        F82 f82;
        F82 f822;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            interfaceC7329sT = (InterfaceC7329sT) this.S;
            if (AbstractC5815mP0.d(interfaceC7329sT)) {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC7329sT = (InterfaceC7329sT) this.S;
            LX2.c(obj);
            if (!this.T.d0 || this.T.y0) {
                mayaForegroundService = this.T;
                if (mayaForegroundService.f0 == null && !mayaForegroundService.p0 && !this.T.r0 && !this.T.t0 && !this.T.b4 && (((f82 = this.T.h0) == null || !f82.c()) && ((f822 = this.T.k0) == null || !f822.c()))) {
                    this.T.j3();
                }
            }
            if (AbstractC5815mP0.d(interfaceC7329sT)) {
                this.S = interfaceC7329sT;
                this.R = 1;
                if (AbstractC4040fJ2.d(30000L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                if (!this.T.d0) {
                }
                mayaForegroundService = this.T;
                if (mayaForegroundService.f0 == null) {
                    this.T.j3();
                }
                if (AbstractC5815mP0.d(interfaceC7329sT)) {
                    return C0589Fq2.a;
                }
            }
        }
    }
}
