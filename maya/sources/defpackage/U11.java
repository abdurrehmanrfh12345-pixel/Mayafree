package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class U11 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ UG1 T;
    public final /* synthetic */ EnumC2336Wl2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U11(MayaForegroundService mayaForegroundService, UG1 ug1, EnumC2336Wl2 enumC2336Wl2, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
        this.T = ug1;
        this.U = enumC2336Wl2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((U11) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new U11(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C1310Mp0 c1310Mp0 = C0996Jo1.p;
            Context applicationContext = this.S.getApplicationContext();
            String str = (String) this.T.N;
            String str2 = this.S.J2.N;
            EnumC2336Wl2 enumC2336Wl2 = this.U;
            this.R = 1;
            obj = c1310Mp0.I(applicationContext, str, str2, enumC2336Wl2, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return obj;
    }
}
