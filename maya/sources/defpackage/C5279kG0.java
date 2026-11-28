package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: kG0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5279kG0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6029nG0 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5279kG0(C6029nG0 c6029nG0, String str, String str2, String str3, CS cs) {
        super(2, cs);
        this.R = c6029nG0;
        this.S = str;
        this.T = str2;
        this.U = str3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5279kG0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5279kG0(this.R, this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C8251w91 c8251w91;
        LX2.c(obj);
        C6029nG0 c6029nG0 = this.R;
        Object obj2 = c6029nG0.b;
        String str = this.S;
        String str2 = this.T;
        String str3 = this.U;
        synchronized (obj2) {
            try {
                c6029nG0.e();
                long currentTimeMillis = System.currentTimeMillis();
                Iterable iterable = (Iterable) c6029nG0.g.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : iterable) {
                    if (!TX2.b(((C8251w91) obj3).b, str)) {
                        arrayList.add(obj3);
                    }
                }
                ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new Long(((C8251w91) it.next()).a));
                }
                Long l = (Long) SK.U(arrayList2);
                long longValue = l != null ? l.longValue() : 0L;
                if (currentTimeMillis <= longValue) {
                    currentTimeMillis = longValue + 1;
                }
                c8251w91 = new C8251w91(currentTimeMillis, str, AbstractC2396Xa2.p(str2) ? str : str2, str3, null, false, 48);
                c6029nG0.f((List) c6029nG0.e.getValue(), SK.m0(40, SK.e0(c8251w91, arrayList)));
            } catch (Throwable th) {
                throw th;
            }
        }
        return c8251w91;
    }
}
