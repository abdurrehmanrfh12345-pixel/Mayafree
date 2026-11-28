package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class MY0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MY0(CS cs, MayaForegroundService mayaForegroundService, String str) {
        super(2, cs);
        this.S = mayaForegroundService;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((MY0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new MY0(cs, this.S, this.T);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        MayaForegroundService mayaForegroundService = this.S;
        try {
            if (i == 0) {
                LX2.c(obj);
                StringBuilder sb = new StringBuilder("↩ ");
                String str = this.T;
                sb.append(str);
                QC qc = new QC(sb.toString(), false, false);
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                mayaForegroundService.F2(qc);
                M92 m92 = MayaForegroundService.P5;
                Boolean bool = Boolean.TRUE;
                m92.getClass();
                m92.j(null, bool);
                this.R = 1;
                obj = MayaForegroundService.m0(mayaForegroundService, str, null, this);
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
            if (abstractC2951ay2 instanceof C2488Xx2) {
                C1531Os1 c1531Os1 = ((C2488Xx2) abstractC2951ay2).a;
                StringBuilder g = AbstractC8232w42.g("↩ '", c1531Os1.a, "' ko ");
                g.append(c1531Os1.b);
                g.append(" me jayega.\n\nMatlab: ");
                mayaForegroundService.F2(new QC(AbstractC6454oy.g(g, c1531Os1.e, "\n\nNeeche **Bhejo** dabao — tab tak kuch bheja NAHI hai."), true, false));
            } else if (abstractC2951ay2 instanceof C2592Yx2) {
                mayaForegroundService.F2(new QC(((C2592Yx2) abstractC2951ay2).a, true, false));
            } else {
                mayaForegroundService.F2(new QC("Reply taiyar nahi ho paaya — dobara likho.", true, false));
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
