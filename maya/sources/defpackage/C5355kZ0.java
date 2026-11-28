package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: kZ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5355kZ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ U41 T;
    public final /* synthetic */ MayaForegroundService U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5355kZ0(CS cs, U41 u41, MayaForegroundService mayaForegroundService) {
        super(2, cs);
        this.T = u41;
        this.U = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5355kZ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5355kZ0 c5355kZ0 = new C5355kZ0(cs, this.T, this.U);
        c5355kZ0.S = obj;
        return c5355kZ0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                IW1 d = IW1.g.d(this.U.getApplicationContext());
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
            ((V41) obj).getClass();
            rk1 = new Float(1.0f);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object f = new Float(1.0f);
        if (rk1 instanceof RK1) {
            rk1 = f;
        }
        this.T.Y(((Number) rk1).floatValue());
        return C0589Fq2.a;
    }
}
