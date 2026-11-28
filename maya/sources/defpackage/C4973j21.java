package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: j21, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4973j21 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ MayaForegroundService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4973j21(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4973j21) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4973j21 c4973j21 = new C4973j21(this.S, cs);
        c4973j21.R = obj;
        return c4973j21;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [RK1] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        ?? rk1;
        LX2.c(obj);
        try {
            ArrayList t = new JK(this.S.getApplicationContext()).t();
            rk1 = new ArrayList();
            Iterator it = t.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((IK) next).c) {
                    rk1.add(next);
                }
            }
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return rk1 instanceof RK1 ? H30.N : rk1;
    }
}
