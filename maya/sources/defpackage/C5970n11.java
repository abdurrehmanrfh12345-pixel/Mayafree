package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: n11, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5970n11 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ C3699dy T;
    public final /* synthetic */ MayaForegroundService U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5970n11(int i, C3699dy c3699dy, MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.S = i;
        this.T = c3699dy;
        this.U = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5970n11) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5970n11(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            int i2 = this.S;
            long j = i2 > 0 ? i2 * 1000 : 600000L;
            this.R = 1;
            if (AbstractC4040fJ2.d(j, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                return C0589Fq2.a;
            }
            LX2.c(obj);
        }
        if (this.T.l != null) {
            this.R = 2;
            if (MayaForegroundService.A0(this.U, this) == enumC7579tT) {
                return enumC7579tT;
            }
        }
        return C0589Fq2.a;
    }
}
