package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: w90, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8250w90 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C8610xa2 R;
    public final /* synthetic */ C1851Ru1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8250w90(C8610xa2 c8610xa2, C1851Ru1 c1851Ru1, CS cs) {
        super(2, cs);
        this.R = c8610xa2;
        this.S = c1851Ru1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8250w90) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8250w90(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        boolean z = true;
        LX2.c(obj);
        C5751m90 c5751m90 = C5751m90.a;
        String str = this.R.a;
        C1851Ru1 c1851Ru1 = this.S;
        String str2 = c1851Ru1.a;
        String str3 = c1851Ru1.b;
        synchronized (C5751m90.h) {
            Iterator it = C5751m90.j.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (TX2.b(((C8610xa2) it.next()).a, str)) {
                    break;
                }
                i++;
            }
            if (i < 0) {
                z = false;
            } else {
                ArrayList arrayList = new ArrayList(C5751m90.j);
                C8610xa2 c8610xa2 = (C8610xa2) arrayList.get(i);
                arrayList.set(i, new C8610xa2(c8610xa2.a, c8610xa2.b, c8610xa2.c, c8610xa2.d, c8610xa2.e, c8610xa2.f, AbstractC1564Pa2.p0(80, AbstractC1564Pa2.s0(str2).toString()), AbstractC1564Pa2.p0(24, AbstractC1564Pa2.s0(str3).toString())));
                C5751m90 c5751m902 = C5751m90.a;
                C5751m90.g(arrayList);
                C5751m90.j = arrayList;
            }
        }
        return Boolean.valueOf(z);
    }
}
