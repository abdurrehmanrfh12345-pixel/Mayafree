package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: g31, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4226g31 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ C8811yO1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4226g31(MayaForegroundService mayaForegroundService, C8811yO1 c8811yO1, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
        this.T = c8811yO1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4226g31) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4226g31(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        MayaForegroundService mayaForegroundService = this.S;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            C3160bo0 c3160bo0 = MayaForegroundService.p5;
            if (mayaForegroundService.K1(this.T, "mic refused from background", this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        C3160bo0 c3160bo02 = MayaForegroundService.p5;
        mayaForegroundService.U2("task promotion refused");
        return C0589Fq2.a;
    }
}
