package defpackage;

import android.content.Context;
import com.getmaya.android.social.SocialAlarmReceiver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class D52 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ SocialAlarmReceiver R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D52(SocialAlarmReceiver socialAlarmReceiver, Context context, int i, CS cs) {
        super(2, cs);
        this.R = socialAlarmReceiver;
        this.S = context;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((D52) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new D52(this.R, this.S, this.T, cs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [RK1] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.ArrayList] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        ?? rk1;
        LX2.c(obj);
        Context context = this.S;
        AS as = SocialAlarmReceiver.a;
        this.R.getClass();
        try {
            ArrayList v = Z71.r.l(context).v();
            rk1 = new ArrayList(UK.t(v, 10));
            Iterator it = v.iterator();
            while (it.hasNext()) {
                O71 o71 = (O71) it.next();
                rk1.add(new X52(o71.b, o71.f, o71.c));
            }
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        H30 h30 = H30.N;
        boolean z = rk1 instanceof RK1;
        H30 h302 = rk1;
        if (z) {
            h302 = h30;
        }
        Set set = C2735a62.a;
        return C2735a62.b(this.T, h302);
    }
}
