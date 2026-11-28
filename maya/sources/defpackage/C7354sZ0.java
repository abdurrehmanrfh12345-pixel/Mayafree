package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: sZ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7354sZ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7354sZ0(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7354sZ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7354sZ0 c7354sZ0 = new C7354sZ0(this.T, cs);
        c7354sZ0.S = obj;
        return c7354sZ0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                C2876ag q = C2876ag.i.q(this.T.getApplicationContext());
                this.R = 1;
                obj = KX2.h(AbstractC7349sY.b, new C2309Wf(q, null), this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            ((Boolean) obj).getClass();
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
