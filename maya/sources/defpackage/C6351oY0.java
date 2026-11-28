package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* renamed from: oY0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6351oY0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ C5343kW0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6351oY0(MayaForegroundService mayaForegroundService, C5343kW0 c5343kW0, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
        this.T = c5343kW0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6351oY0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6351oY0(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (AbstractC4040fJ2.d(2000L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        boolean n2 = this.S.n2();
        File file = W5.a;
        W5.c("TASK locked the phone again id=" + this.T.a.a + " ok=" + n2);
        return C0589Fq2.a;
    }
}
