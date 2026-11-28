package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: k31, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5228k31 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ MayaForegroundService T;
    public final /* synthetic */ long U;
    public final /* synthetic */ ZoneId V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5228k31(Context context, MayaForegroundService mayaForegroundService, long j, ZoneId zoneId, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = mayaForegroundService;
        this.U = j;
        this.V = zoneId;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5228k31) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5228k31 c5228k31 = new C5228k31(this.S, this.T, this.U, this.V, cs);
        c5228k31.R = obj;
        return c5228k31;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.util.Collection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v7, types: [RK1] */
    /* JADX WARN: Type inference failed for: r1v8 */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        ?? rk1;
        LX2.c(obj);
        C3180bt0 c3180bt0 = C3455cz1.h;
        Context context = this.S;
        List h = c3180bt0.n(context).h();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : h) {
            if (((KI1) obj2).c > 0) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            KI1 ki1 = (KI1) it.next();
            arrayList2.add(new C8460wz2(ki1.c, ki1.b));
        }
        List a = MayaForegroundService.N(this.T).a();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : a) {
            if (((C8811yO1) obj3).b == EnumC8561xO1.P) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList(UK.t(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            C8811yO1 c8811yO1 = (C8811yO1) it2.next();
            arrayList4.add(new C8460wz2(c8811yO1.d, c8811yO1.c));
        }
        ArrayList d0 = SK.d0(arrayList4, arrayList2);
        try {
            ArrayList f = OC.k.v(context).f();
            rk1 = new ArrayList();
            Iterator it3 = f.iterator();
            while (it3.hasNext()) {
                List<PC> list = ((FS) it3.next()).c;
                ArrayList arrayList5 = new ArrayList(UK.t(list, 10));
                for (PC pc : list) {
                    arrayList5.add(new C8710xz2(pc.c, pc.b, !pc.a));
                }
                YK.w(arrayList5, rk1);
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
        List list2 = AbstractC8960yz2.a;
        return AbstractC8960yz2.b(d0, h302, this.U, this.V);
    }
}
