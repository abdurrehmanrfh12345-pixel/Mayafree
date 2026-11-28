package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: uX0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7846uX0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ MayaForegroundService P;
    public final /* synthetic */ C3534dI1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7846uX0(MayaForegroundService mayaForegroundService, C3534dI1 c3534dI1, int i) {
        super(1);
        this.O = i;
        this.P = mayaForegroundService;
        this.Q = c3534dI1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                String str = (String) obj;
                MayaForegroundService mayaForegroundService = this.P;
                boolean z = false;
                if (mayaForegroundService.O != null && !mayaForegroundService.d0 && !(this.Q.B instanceof C0918Iv)) {
                    String r2 = MayaForegroundService.r2("servicePcNews", new C1727Qp1("news", str), new C1727Qp1("lang", this.P.q3()));
                    if (r2 != null) {
                        MayaForegroundService mayaForegroundService2 = this.P;
                        KX2.d(mayaForegroundService2.N, null, 0, new C7596tX0(null, mayaForegroundService2, r2), 3);
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            default:
                String str2 = (String) obj;
                MayaForegroundService mayaForegroundService3 = this.P;
                KX2.d(mayaForegroundService3.N, null, 0, new C8096vX0(mayaForegroundService3, null), 3);
                if (str2.equals("incoming")) {
                    MayaForegroundService mayaForegroundService4 = this.P;
                    KX2.d(mayaForegroundService4.N, null, 0, new C8346wX0(mayaForegroundService4, null), 3);
                } else if ((str2.equals("connected") || str2.equals("role_changed")) && this.Q.r().equals("duet")) {
                    MayaForegroundService mayaForegroundService5 = this.P;
                    if (mayaForegroundService5.O == null) {
                        mayaForegroundService5.P = true;
                    }
                    MayaForegroundService mayaForegroundService6 = this.P;
                    boolean p = this.Q.p();
                    KX2.d(mayaForegroundService6.N, null, 0, new C4212g01(null, mayaForegroundService6, this.Q.o(), p), 3);
                } else if (str2.equals("connected") && this.Q.r().equals("caller")) {
                    MayaForegroundService mayaForegroundService7 = this.P;
                    KX2.d(mayaForegroundService7.N, null, 0, new C8596xX0(mayaForegroundService7, null), 3);
                } else if (str2.equals("ended")) {
                    MayaForegroundService mayaForegroundService8 = this.P;
                    KX2.d(mayaForegroundService8.N, null, 0, new JZ0(mayaForegroundService8, null), 3);
                }
                return C0589Fq2.a;
        }
    }
}
