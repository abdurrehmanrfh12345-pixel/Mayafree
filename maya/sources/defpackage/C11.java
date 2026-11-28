package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class C11 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W = "";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11(MayaForegroundService mayaForegroundService, String str, String str2, String str3, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
        this.T = str;
        this.U = str2;
        this.V = str3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C11) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C11(this.S, this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        U41 u41;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            try {
                if (i == 0) {
                    LX2.c(obj);
                    MayaForegroundService mayaForegroundService = this.S;
                    String str = this.T;
                    String str2 = this.U;
                    String str3 = this.V;
                    String str4 = this.W;
                    this.R = 1;
                    if (MayaForegroundService.w0(mayaForegroundService, str, str2, str3, str4, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
            } catch (Exception e) {
                MayaForegroundService mayaForegroundService2 = this.S;
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                C1727Qp1[] c1727Qp1Arr = {new C1727Qp1("error", message)};
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                mayaForegroundService2.getClass();
                String r2 = MayaForegroundService.r2("serviceSocialFailed", c1727Qp1Arr);
                if (r2 != null && (u41 = this.S.O) != null) {
                    U41.V(u41, r2, false, false, 6);
                }
            }
            return C0589Fq2.a;
        } finally {
            this.S.R1 = false;
        }
    }
}
