package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: q21, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6724q21 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ UG1 S;
    public final /* synthetic */ MayaForegroundService T;
    public final /* synthetic */ V41 U;
    public final /* synthetic */ C4536hI0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6724q21(UG1 ug1, MayaForegroundService mayaForegroundService, V41 v41, C4536hI0 c4536hI0, CS cs) {
        super(2, cs);
        this.S = ug1;
        this.T = mayaForegroundService;
        this.U = v41;
        this.V = c4536hI0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6724q21) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6724q21(this.S, this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC5592lW interfaceC5592lW = (InterfaceC5592lW) this.S.N;
            this.R = 1;
            obj = interfaceC5592lW.J(this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        AbstractC5032jH0 abstractC5032jH0 = (AbstractC5032jH0) obj;
        C5744m71 c5744m71 = C2586Yw0.a;
        C2586Yw0.p();
        String str = this.U.h;
        MayaForegroundService mayaForegroundService = this.T;
        InterfaceC1974Sz0 interfaceC1974Sz0 = mayaForegroundService.f2;
        if (interfaceC1974Sz0 != null) {
            interfaceC1974Sz0.g(null);
        }
        R11 r11 = new R11(null, abstractC5032jH0, mayaForegroundService, str);
        AS as = mayaForegroundService.N;
        mayaForegroundService.f2 = KX2.d(as, null, 0, r11, 3);
        C4536hI0 c4536hI0 = this.V;
        if (!c4536hI0.s()) {
            F82 f82 = mayaForegroundService.g2;
            if (f82 != null) {
                f82.g(null);
            }
            mayaForegroundService.g2 = KX2.d(as, null, 0, new Q11(c4536hI0, mayaForegroundService, null), 3);
        }
        return C0589Fq2.a;
    }
}
