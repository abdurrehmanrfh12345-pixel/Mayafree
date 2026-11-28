package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class E01 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E01(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((E01) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new E01(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (AbstractC4040fJ2.d(600000L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        boolean z = this.S.w3;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (z && !this.S.y2 && !this.S.i2 && this.S.O == null) {
            W5.c("LIVE park -> standby (no network for 10 min)");
            this.S.w3 = false;
            this.S.j2 = null;
            if (this.S.c0 && this.S.i2()) {
                this.S.v1(MayaForegroundService.u5);
            } else {
                this.S.X2("no network");
            }
        }
        return c0589Fq2;
    }
}
