package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: t81, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7497t81 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public G81 R;
    public Iterator S;
    public int T;
    public final /* synthetic */ G81 U;
    public final /* synthetic */ long V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7497t81(G81 g81, long j, CS cs) {
        super(2, cs);
        this.U = g81;
        this.V = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7497t81) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7497t81(this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object obj2;
        Iterator it;
        G81 g81;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        if (i == 0) {
            LX2.c(obj);
            G81 g812 = this.U;
            Object obj3 = g812.e;
            long j = this.V;
            synchronized (obj3) {
                try {
                    C5186jt2 h = g812.h();
                    Iterator it2 = h.b.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        obj2 = it2.next();
                        if (((C4686ht2) obj2).a == j) {
                            break;
                        }
                    }
                    C4686ht2 c4686ht2 = (C4686ht2) obj2;
                    if (c4686ht2 == null) {
                        return Boolean.FALSE;
                    }
                    List list = h.c;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : list) {
                        if (((C4435gt2) obj4).b == j) {
                            arrayList.add(obj4);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        arrayList2.add(new Long(((C4435gt2) it3.next()).a));
                    }
                    g812.j(G81.a(g812, h, j));
                    if (c4686ht2.d.length() > 0) {
                        new File(this.U.c, c4686ht2.d).delete();
                    }
                    G81 g813 = this.U;
                    it = arrayList2.iterator();
                    g81 = g813;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = this.S;
            g81 = this.R;
            LX2.c(obj);
        }
        while (it.hasNext()) {
            long longValue = ((Number) it.next()).longValue();
            C7680ts0 c7680ts0 = g81.k;
            this.R = g81;
            this.S = it;
            this.T = 1;
            if (c7680ts0.k(longValue, this) == enumC7579tT) {
                return enumC7579tT;
            }
        }
        return Boolean.TRUE;
    }
}
