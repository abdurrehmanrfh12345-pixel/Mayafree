package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: iy2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4955iy2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ C6207ny2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4955iy2(InterfaceC1367Nd1 interfaceC1367Nd1, C6207ny2 c6207ny2, CS cs) {
        super(2, cs);
        this.R = interfaceC1367Nd1;
        this.S = c6207ny2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4955iy2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4955iy2(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        List list = AbstractC2688Zv2.a;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.R;
        ArrayList arrayList = AbstractC0600Ft1.b((EnumC0392Dt1) interfaceC1367Nd1.getValue()) ? AbstractC2688Zv2.b : AbstractC2688Zv2.c;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            EnumC0392Dt1 enumC0392Dt1 = (EnumC0392Dt1) interfaceC1367Nd1.getValue();
            String str = ((C3702dy2) obj2).a;
            C6207ny2 c6207ny2 = this.S;
            c6207ny2.getClass();
            try {
                PZ2.s(c6207ny2.a.getAssets().open(AbstractC2688Zv2.b(enumC0392Dt1, str)), null);
                rk1 = Boolean.TRUE;
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            Object obj3 = Boolean.FALSE;
            if (rk1 instanceof RK1) {
                rk1 = obj3;
            }
            if (((Boolean) rk1).booleanValue()) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(UK.t(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((C3702dy2) it.next()).a);
        }
        return SK.t0(arrayList3);
    }
}
