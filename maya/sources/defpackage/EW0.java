package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class EW0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((EW0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new AbstractC8122vd2(2, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (AbstractC4040fJ2.d(15000L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        M92 m92 = MayaForegroundService.F5;
        if (((Boolean) m92.getValue()).booleanValue()) {
            W5.c("LIVE handover-mask expired — showing the real state");
        }
        Boolean bool = Boolean.FALSE;
        m92.getClass();
        m92.j(null, bool);
        return C0589Fq2.a;
    }
}
