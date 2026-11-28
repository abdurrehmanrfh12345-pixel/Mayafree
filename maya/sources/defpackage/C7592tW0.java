package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: tW0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7592tW0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaForegroundService T;
    public final /* synthetic */ C1929So U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7592tW0(MayaForegroundService mayaForegroundService, C1929So c1929So, CS cs) {
        super(2, cs);
        this.T = mayaForegroundService;
        this.U = c1929So;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7592tW0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7592tW0 c7592tW0 = new C7592tW0(this.T, this.U, cs);
        c7592tW0.S = obj;
        return c7592tW0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                IW1 d = IW1.g.d(this.T.getApplicationContext());
                this.R = 1;
                obj = AbstractC7070rQ2.i(d.f, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            rk1 = (V41) obj;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        V41 v41 = (V41) rk1;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (v41 == null) {
            return c0589Fq2;
        }
        MayaForegroundService mayaForegroundService = this.T;
        mayaForegroundService.D0 = false;
        this.U.getClass();
        mayaForegroundService.F0 = 0 * 60000;
        return c0589Fq2;
    }
}
