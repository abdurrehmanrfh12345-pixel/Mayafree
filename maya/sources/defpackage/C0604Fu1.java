package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: Fu1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0604Fu1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C0812Hu1 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0604Fu1(C0812Hu1 c0812Hu1, String str, int i, CS cs) {
        super(2, cs);
        this.R = c0812Hu1;
        this.S = str;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0604Fu1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0604Fu1(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C0812Hu1 c0812Hu1 = this.R;
        c0812Hu1.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List d0 = AbstractC1564Pa2.d0(this.S, new char[]{'\n', ',', ';'}, 0, 6);
        ArrayList arrayList = new ArrayList(UK.t(d0, 10));
        Iterator it = d0.iterator();
        while (it.hasNext()) {
            AbstractC8195vw.w((String) it.next(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((String) next).length() > 0) {
                arrayList2.add(next);
            }
        }
        boolean isEmpty = arrayList2.isEmpty();
        C4493h71 c4493h71 = c0812Hu1.c;
        if (isEmpty) {
            Iterator it3 = JR2.c(c0812Hu1.a, BU2.l(this.T, 1, 10)).iterator();
            while (it3.hasNext()) {
                C4242g71 f = c4493h71.f(((C4130fg0) it3.next()).b);
                if (f != null) {
                    linkedHashMap.put(f.b.toString(), f);
                }
            }
        } else {
            for (String str : SK.l0(arrayList2, 10)) {
                if (!V61.b(str)) {
                    boolean c = V61.c(str);
                    EnumC3991f71 enumC3991f71 = EnumC3991f71.N;
                    C4242g71 e = c ? c4493h71.e(str) : c4493h71.c(str, enumC3991f71);
                    if (e != null && e.c == enumC3991f71) {
                        linkedHashMap.put(str, e);
                    }
                }
            }
        }
        return linkedHashMap;
    }
}
