package defpackage;

import com.getmaya.android.automation.MayaAccessibilityService;

/* loaded from: classes.dex */
public final class AG1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ IG1 S;
    public final /* synthetic */ C4278gG1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AG1(IG1 ig1, C4278gG1 c4278gG1, CS cs) {
        super(2, cs);
        this.S = ig1;
        this.T = c4278gG1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((AG1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new AG1(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C3707e c3707e = C3707e.a;
            MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.U;
            MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
            if (mayaAccessibilityService2 == null) {
                return null;
            }
            IG1 ig1 = this.S;
            C4278gG1 c4278gG1 = this.T;
            this.R = 1;
            IG1 ig12 = IG1.i;
            if (ig1.d(mayaAccessibilityService2, c4278gG1, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return C0589Fq2.a;
    }
}
