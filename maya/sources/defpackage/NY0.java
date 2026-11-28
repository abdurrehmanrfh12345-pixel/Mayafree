package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class NY0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ C1531Os1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NY0(MayaForegroundService mayaForegroundService, C1531Os1 c1531Os1, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
        this.T = c1531Os1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((NY0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new NY0(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        MayaForegroundService mayaForegroundService = this.S;
        try {
            if (i == 0) {
                LX2.c(obj);
                AbstractC0389Ds2.a.incrementAndGet();
                M92 m92 = MayaForegroundService.P5;
                Boolean bool = Boolean.TRUE;
                m92.getClass();
                m92.j(null, bool);
                String str = this.T.c;
                this.R = 1;
                obj = MayaForegroundService.B0(this, mayaForegroundService, str);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            AbstractC2951ay2 abstractC2951ay2 = (AbstractC2951ay2) obj;
            M92 m922 = MayaForegroundService.P5;
            Boolean bool2 = Boolean.FALSE;
            m922.getClass();
            m922.j(null, bool2);
            if (abstractC2951ay2 instanceof C2696Zx2) {
                C2696Zx2 c2696Zx2 = (C2696Zx2) abstractC2951ay2;
                mayaForegroundService.F2(new QC(AbstractC6454oy.g(AbstractC8232w42.g("✓ Bhej diya — '", c2696Zx2.a, "' ki chat me, "), c2696Zx2.b, " me."), true, false));
            } else if (abstractC2951ay2 instanceof C2592Yx2) {
                mayaForegroundService.F2(new QC(((C2592Yx2) abstractC2951ay2).a, true, false));
            } else {
                mayaForegroundService.F2(new QC("Preview purana ho gaya tha, isliye bheja NAHI. Dobara likho, main phir se dikha dungi.", true, false));
            }
            return C0589Fq2.a;
        } catch (Throwable th) {
            M92 m923 = MayaForegroundService.P5;
            Boolean bool3 = Boolean.FALSE;
            m923.getClass();
            m923.j(null, bool3);
            throw th;
        }
    }
}
