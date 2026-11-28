package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: c11, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3214c11 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ int T;
    public final /* synthetic */ long U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3214c11(MayaForegroundService mayaForegroundService, int i, long j, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
        this.T = i;
        this.U = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3214c11) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3214c11 c3214c11 = new C3214c11(this.S, this.T, this.U, cs);
        c3214c11.R = obj;
        return c3214c11;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        try {
            rk1 = MayaForegroundService.N(this.S).a();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj2 = H30.N;
        if (rk1 instanceof RK1) {
            rk1 = obj2;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : (Iterable) rk1) {
            Map map = AbstractC8311wO1.a;
            if (AbstractC8311wO1.c(this.T, this.U, (C8811yO1) obj3)) {
                arrayList.add(obj3);
            }
        }
        return arrayList;
    }
}
