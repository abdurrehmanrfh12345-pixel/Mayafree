package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class ZW0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZW0(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((ZW0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new ZW0(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        int i;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.R;
        if (i2 == 0) {
            LX2.c(obj);
            this.R = 1;
            if (AbstractC4040fJ2.d(6000L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        T5 t5 = (T5) MayaForegroundService.p6.getValue();
        if (t5 != null && ((i = t5.c) == 4 || i == 5 || i == 6)) {
            this.S.getClass();
            MayaForegroundService.G1();
        }
        return C0589Fq2.a;
    }
}
