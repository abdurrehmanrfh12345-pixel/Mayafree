package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: p11, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6470p11 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C0267Co0 S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6470p11(C0267Co0 c0267Co0, MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.S = c0267Co0;
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6470p11) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6470p11(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        XO xo;
        XO xo2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (AbstractC4040fJ2.d(45000L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        if (this.S.a && ((xo = this.T.Q) == null || !xo.g())) {
            this.S.a = false;
            if (this.T.f1 && ((xo2 = this.T.Q) == null || !xo2.g())) {
                this.T.f1 = false;
                this.T.g1 = null;
            }
            W5.c("SCREEN permission not granted in time — standing down");
        }
        return C0589Fq2.a;
    }
}
