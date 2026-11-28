package defpackage;

import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;

/* loaded from: classes.dex */
public final class IG2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaAccessibilityService S;
    public final /* synthetic */ long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IG2(MayaAccessibilityService mayaAccessibilityService, long j, CS cs) {
        super(2, cs);
        this.S = mayaAccessibilityService;
        this.T = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((IG2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new IG2(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C7562tO2 c7562tO2 = C7562tO2.T;
            MayaAccessibilityService mayaAccessibilityService = this.S;
            C1477Of c1477Of = new C1477Of(mayaAccessibilityService, 12);
            this.R = 1;
            obj = c7562tO2.I(mayaAccessibilityService, c1477Of, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        File file = W5.a;
        W5.c("YT background ad=" + ((W61) obj) + " after_ms=" + (System.currentTimeMillis() - this.T));
        return C0589Fq2.a;
    }
}
