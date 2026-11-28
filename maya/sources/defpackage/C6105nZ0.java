package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: nZ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6105nZ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6105nZ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new AbstractC8122vd2(2, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        String str;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (AbstractC4040fJ2.d(6000L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        M92 m92 = MayaForegroundService.p6;
        T5 t5 = (T5) m92.getValue();
        if (t5 != null && (str = t5.a) != null && AbstractC2396Xa2.u(str, "Code:", false)) {
            m92.i(null);
        }
        return C0589Fq2.a;
    }
}
