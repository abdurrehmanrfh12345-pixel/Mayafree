package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: hd1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4621hd1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C5372kd1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4621hd1(C5372kd1 c5372kd1, CS cs) {
        super(2, cs);
        this.R = c5372kd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4621hd1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4621hd1(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        List<C5506lA1> m0;
        LX2.c(obj);
        C3455cz1 g = C3455cz1.f.g(this.R.a);
        synchronized (g.c) {
            m0 = SK.m0(200, g.f());
        }
        ArrayList arrayList = new ArrayList(UK.t(m0, 10));
        for (C5506lA1 c5506lA1 : m0) {
            arrayList.add(new C2853aa0(c5506lA1.d, c5506lA1.a));
        }
        return arrayList;
    }
}
