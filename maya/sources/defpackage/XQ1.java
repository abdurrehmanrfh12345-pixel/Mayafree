package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class XQ1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Iterator R;
    public IQ1 S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ String V;
    public final /* synthetic */ YQ1 W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XQ1(String str, YQ1 yq1, int i, CS cs) {
        super(2, cs);
        this.V = str;
        this.W = yq1;
        this.X = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((XQ1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        XQ1 xq1 = new XQ1(this.V, this.W, this.X, cs);
        xq1.U = obj;
        return xq1;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0157 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0195  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x00c8 -> B:7:0x00cb). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        Iterator it;
        Long l;
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT2 = (InterfaceC7329sT) this.U;
            if (AbstractC2396Xa2.p(this.V)) {
                return H30.N;
            }
            long currentTimeMillis = System.currentTimeMillis();
            List list = this.W.a;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (((IQ1) obj2).b()) {
                    arrayList.add(obj2);
                }
            }
            YQ1 yq1 = this.W;
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                String name = ((IQ1) next).getName();
                yq1.getClass();
                HashMap hashMap = YQ1.b;
                synchronized (hashMap) {
                    l = (Long) hashMap.get(name);
                    if (l == null) {
                        l = 0L;
                    }
                }
                if (l.longValue() <= currentTimeMillis) {
                    arrayList2.add(next);
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList = arrayList2;
            }
            interfaceC7329sT = interfaceC7329sT2;
            it = arrayList.iterator();
            if (it.hasNext()) {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            IQ1 iq1 = this.S;
            it = this.R;
            interfaceC7329sT = (InterfaceC7329sT) this.U;
            try {
                LX2.c(obj);
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            rk1 = (List) obj;
            if (rk1 instanceof RK1) {
                rk1 = null;
            }
            List list2 = (List) rk1;
            if (list2 == null && !list2.isEmpty()) {
                YQ1 yq12 = this.W;
                String name2 = iq1.getName();
                HashMap hashMap2 = YQ1.b;
                yq12.getClass();
                HashMap hashMap3 = YQ1.b;
                synchronized (hashMap3) {
                }
                return list2;
            }
            YQ1 yq13 = this.W;
            String name3 = iq1.getName();
            String a = iq1.a();
            HashMap hashMap4 = YQ1.b;
            yq13.getClass();
            if (a == null) {
                a = "";
            }
            String lowerCase = a.toLowerCase(Locale.ROOT);
            long j = (!AbstractC1564Pa2.x(lowerCase, "429", false) || AbstractC1564Pa2.x(lowerCase, "rate", false) || AbstractC1564Pa2.x(lowerCase, "quota", false)) ? 60000L : (AbstractC1564Pa2.x(lowerCase, "401", false) || AbstractC1564Pa2.x(lowerCase, "403", false) || AbstractC1564Pa2.x(lowerCase, "invalid", false)) ? 600000L : 20000L;
            HashMap hashMap5 = YQ1.b;
            synchronized (hashMap5) {
                hashMap5.put(name3, Long.valueOf(System.currentTimeMillis() + j));
            }
            File file = W5.a;
            String name4 = iq1.getName();
            String a2 = iq1.a();
            if (a2 == null) {
                a2 = "no results";
            }
            W5.c("  SEARCH '" + name4 + "' failed: " + a2 + " — next");
            if (it.hasNext()) {
                return H30.N;
            }
            iq1 = (IQ1) it.next();
            String str = this.V;
            int i2 = this.X;
            this.U = interfaceC7329sT;
            this.R = it;
            this.S = iq1;
            this.T = 1;
            obj = iq1.c(i2, this, str);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            rk1 = (List) obj;
            if (rk1 instanceof RK1) {
            }
            List list22 = (List) rk1;
            if (list22 == null) {
            }
            YQ1 yq132 = this.W;
            String name32 = iq1.getName();
            String a3 = iq1.a();
            HashMap hashMap42 = YQ1.b;
            yq132.getClass();
            if (a3 == null) {
            }
            String lowerCase2 = a3.toLowerCase(Locale.ROOT);
            if (AbstractC1564Pa2.x(lowerCase2, "429", false)) {
            }
            HashMap hashMap52 = YQ1.b;
            synchronized (hashMap52) {
            }
        }
    }
}
