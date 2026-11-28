package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class W11 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ QG1 T;
    public final /* synthetic */ QG1 U;
    public final /* synthetic */ QG1 V;
    public final /* synthetic */ UG1 W;
    public final /* synthetic */ UG1 X;
    public final /* synthetic */ UG1 Y;
    public final /* synthetic */ SG1 Z;
    public final /* synthetic */ SG1 a0;
    public final /* synthetic */ QG1 b0;
    public final /* synthetic */ UG1 c0;
    public final /* synthetic */ UG1 d0;
    public final /* synthetic */ UG1 e0;
    public final /* synthetic */ M31 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W11(MayaForegroundService mayaForegroundService, QG1 qg1, QG1 qg12, QG1 qg13, UG1 ug1, UG1 ug12, UG1 ug13, SG1 sg1, SG1 sg12, QG1 qg14, UG1 ug14, UG1 ug15, UG1 ug16, M31 m31, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
        this.T = qg1;
        this.U = qg12;
        this.V = qg13;
        this.W = ug1;
        this.X = ug12;
        this.Y = ug13;
        this.Z = sg1;
        this.a0 = sg12;
        this.b0 = qg14;
        this.c0 = ug14;
        this.d0 = ug15;
        this.e0 = ug16;
        this.f0 = m31;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((W11) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new W11(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        MayaForegroundService mayaForegroundService = this.S;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                return c0589Fq2;
            }
            LX2.c(obj);
            C5367kc0 c5367kc0 = new C5367kc0(IW1.g.d(mayaForegroundService.getApplicationContext()).f, mayaForegroundService.Z1, new MU(3, null));
            ME1 me1 = C4536hI0.w.r(mayaForegroundService.getApplicationContext()).p;
            C3533dI0 c3533dI0 = new C3533dI0(3, 1, null);
            try {
                V11 v11 = new V11(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.S, this.b0, this.c0, this.d0, this.e0, this.f0);
                this.R = 1;
                Object h = AbstractC5967n03.h(this, v11, C3309cP.o0, new C3362cc0(c3533dI0, null, 1), new InterfaceC1047Kb0[]{c5367kc0, me1});
                if (h != enumC7579tT) {
                    h = c0589Fq2;
                }
                return h == enumC7579tT ? enumC7579tT : c0589Fq2;
            } catch (Exception unused) {
                return c0589Fq2;
            }
        } catch (CancellationException e) {
            throw e;
        }
    }
}
