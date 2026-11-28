package defpackage;

import android.content.Context;
import android.content.Intent;
import com.getmaya.android.core.MayaForegroundService;
import java.util.List;
import java.util.ListIterator;

/* renamed from: hF, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4523hF extends AbstractC5016jD0 implements InterfaceC1167Lf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4523hF(int i, Object obj, Object obj2) {
        super(4);
        this.O = i;
        this.P = obj;
        this.Q = obj2;
    }

    @Override // defpackage.InterfaceC1167Lf0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        Object obj5 = null;
        switch (this.O) {
            case 0:
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                int intValue = ((Number) obj3).intValue();
                boolean booleanValue2 = ((Boolean) obj4).booleanValue();
                GZ2.r((InterfaceC1367Nd1) this.Q, false);
                KX2.d((InterfaceC7329sT) this.P, null, 0, new C4272gF((Integer) obj, booleanValue, intValue, booleanValue2, null), 3);
                return C0589Fq2.a;
            case 1:
                IQ0.a((IQ0) this.P, (String) obj, (String) obj2, ((Number) obj3).doubleValue(), null, (Double) obj4, null, 96);
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                Context context = (Context) this.Q;
                MayaForegroundService mayaForegroundService = MayaForegroundService.V5;
                if (mayaForegroundService != null) {
                    mayaForegroundService.Z2();
                } else {
                    C3160bo0.E(context, new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.REARM_ALERTS"));
                }
                return C0589Fq2.a;
            case 2:
                C2401Xc c2401Xc = (C2401Xc) obj;
                C1995Te1 c1995Te1 = (C1995Te1) obj2;
                TO to = (TO) obj3;
                ((Number) obj4).intValue();
                List list = (List) ((J92) this.Q).getValue();
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        Object previous = listIterator.previous();
                        if (TX2.b(c1995Te1, (C1995Te1) previous)) {
                            obj5 = previous;
                        }
                    }
                }
                C1995Te1 c1995Te12 = (C1995Te1) obj5;
                if (c1995Te12 != null) {
                    SJ2.a(c1995Te12, (C3554dN1) ((InterfaceC3053bN1) this.P), AbstractC1416Np2.j(-1425390790, to, new K8(26, c1995Te12, c2401Xc)), to, 456);
                }
                return C0589Fq2.a;
            default:
                int intValue2 = ((Number) obj2).intValue();
                TO to2 = (TO) obj3;
                int intValue3 = ((Number) obj4).intValue();
                if ((intValue3 & 112) == 0) {
                    intValue3 |= to2.e(intValue2) ? 32 : 16;
                }
                if ((intValue3 & 721) == 144 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC1073Kh2.k((C0341Dg2) ((UJ0) this.P).j.get(intValue2), (C6655pl2) this.Q, false, to2, 392);
                }
                return C0589Fq2.a;
        }
    }
}
