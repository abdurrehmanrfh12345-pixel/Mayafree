package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: s81, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7247s81 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public G81 R;
    public Iterator S;
    public int T;
    public final /* synthetic */ G81 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7247s81(G81 g81, CS cs) {
        super(2, cs);
        this.U = g81;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7247s81) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7247s81(this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        ArrayList d0;
        Iterator it;
        G81 g81;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        if (i == 0) {
            LX2.c(obj);
            G81 g812 = this.U;
            synchronized (g812.e) {
                try {
                    C5186jt2 h = g812.h();
                    List list = h.c;
                    ArrayList arrayList = new ArrayList(UK.t(list, 10));
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(new Long(((C4435gt2) it2.next()).a));
                    }
                    List<C4935it2> list2 = h.d;
                    ArrayList arrayList2 = new ArrayList(UK.t(list2, 10));
                    for (C4935it2 c4935it2 : list2) {
                        C6534pH1 c6534pH1 = NY.a;
                        arrayList2.add(new Long(-c4935it2.a));
                    }
                    d0 = SK.d0(arrayList2, arrayList);
                    g812.j(new C5186jt2());
                } catch (Throwable th) {
                    throw th;
                }
            }
            File[] listFiles = this.U.c.listFiles();
            if (listFiles != null) {
                for (File file : listFiles) {
                    file.delete();
                }
            }
            G81 g813 = this.U;
            it = d0.iterator();
            g81 = g813;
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
        this.U.k();
        return C0589Fq2.a;
    }
}
