package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class GZ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ C5610la1 T;
    public final /* synthetic */ EnumC0371Do0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GZ0(MayaForegroundService mayaForegroundService, C5610la1 c5610la1, EnumC0371Do0 enumC0371Do0, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
        this.T = c5610la1;
        this.U = enumC0371Do0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((GZ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new GZ0(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        String str;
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
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                str = (String) obj;
                if (str != null && (u41 = mayaForegroundService.O) != null) {
                    U41.V(u41, str, false, false, 6);
                }
                return C0589Fq2.a;
            }
            LX2.c(obj);
        }
        this.R = 2;
        obj = MayaForegroundService.b0(mayaForegroundService, this.T, this.U, this);
        if (obj == enumC7579tT) {
            return enumC7579tT;
        }
        str = (String) obj;
        if (str != null) {
            U41.V(u41, str, false, false, 6);
        }
        return C0589Fq2.a;
    }
}
