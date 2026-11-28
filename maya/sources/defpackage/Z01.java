package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.List;

/* loaded from: classes.dex */
public final class Z01 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ String S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z01(CS cs, MayaForegroundService mayaForegroundService, String str) {
        super(2, cs);
        this.S = str;
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((Z01) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new Z01(cs, this.T, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            File file = W5.a;
            AbstractC8195vw.v("DUET voice restart (", this.S, ")");
            this.T.j2 = null;
            U41 u41 = this.T.O;
            if (u41 != null) {
                List list = U41.R0;
                u41.b0(false);
            }
            this.T.O = null;
            this.R = 1;
            if (AbstractC4040fJ2.d(800L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        boolean z = this.T.i2;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (z) {
            return c0589Fq2;
        }
        MayaForegroundService.g3(this.T, true, false, 2);
        return c0589Fq2;
    }
}
