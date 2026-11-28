package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.List;

/* renamed from: k21, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5224k21 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5224k21(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5224k21) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5224k21(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        String str = null;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            C4973j21 c4973j21 = new C4973j21(this.S, null);
            this.R = 1;
            obj = KX2.h(lv, c4973j21, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        IK ik = (IK) SK.M((List) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (ik == null) {
            return c0589Fq2;
        }
        File file = W5.a;
        IB0.l("CODE RESUME available: '", ik.a.a, "' at ", ik.a());
        MayaForegroundService.j2(this.S, "Code: ".concat(AbstractC1564Pa2.p0(48, ik.a.b)), AbstractC1815Rl1.g("Interrupted at ", ik.a(), " steps — say continue to carry on."), 3, null, 8);
        MayaForegroundService mayaForegroundService = this.S;
        C1727Qp1 c1727Qp1 = new C1727Qp1("name", ik.a.b);
        C1727Qp1 c1727Qp12 = new C1727Qp1("doneOf", ik.a());
        C4446gw1 d = ik.b.d();
        if (d != null) {
            MayaForegroundService mayaForegroundService2 = this.S;
            C1727Qp1[] c1727Qp1Arr = {new C1727Qp1("step", AbstractC1564Pa2.p0(80, d.b))};
            mayaForegroundService2.getClass();
            str = MayaForegroundService.r2("serviceCodingResumeStep", c1727Qp1Arr);
        }
        if (str == null) {
            str = "";
        }
        C1727Qp1[] c1727Qp1Arr2 = {c1727Qp1, c1727Qp12, new C1727Qp1("nextStep", str)};
        mayaForegroundService.getClass();
        mayaForegroundService.f3 = MayaForegroundService.r2("serviceCodingResume", c1727Qp1Arr2);
        return c0589Fq2;
    }
}
