package defpackage;

import com.getmaya.android.automation.MayaAccessibilityService;

/* loaded from: classes.dex */
public final class BC0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C0641Gd2 S;
    public final /* synthetic */ MayaAccessibilityService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BC0(CS cs, C0641Gd2 c0641Gd2, MayaAccessibilityService mayaAccessibilityService) {
        super(2, cs);
        this.S = c0641Gd2;
        this.T = mayaAccessibilityService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((BC0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new BC0(cs, this.S, this.T);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C0641Gd2 c0641Gd2 = this.S;
            MayaAccessibilityService mayaAccessibilityService = this.T;
            this.R = 1;
            C1865Ry c1865Ry = new C1865Ry(1, UX2.b(this));
            c1865Ry.w();
            if (!mayaAccessibilityService.l(TK.m(new C1727Qp1(new Float(c0641Gd2.a), new Float(c0641Gd2.b)), new C1727Qp1(new Float(c0641Gd2.c), new Float(c0641Gd2.d))), c0641Gd2.e, new AC0(c1865Ry, 0)) && c1865Ry.c()) {
                c1865Ry.k(Boolean.FALSE);
            }
            obj = c1865Ry.u();
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return obj;
    }
}
