package defpackage;

import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class HQ1 {
    public final String a;
    public final String b;
    public final List c;
    public final G40 d;
    public final InterfaceC7669tp1 e;
    public final long f;
    public final Set g;
    public final String h;

    public HQ1(String str, String str2, List list, G40 g40, InterfaceC7669tp1 interfaceC7669tp1) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = g40;
        this.e = interfaceC7669tp1;
        Iterator it = list.iterator();
        long j = 0;
        while (it.hasNext()) {
            j += ((C4919ip1) it.next()).c;
        }
        this.f = j;
        Iterator it2 = this.c.iterator();
        while (it2.hasNext()) {
            long j2 = ((C4919ip1) it2.next()).e;
        }
        List<C4919ip1> list2 = this.c;
        ArrayList arrayList = new ArrayList();
        for (C4919ip1 c4919ip1 : list2) {
            List list3 = AbstractC6670pp1.a;
            String str3 = c4919ip1.a;
            String str4 = null;
            str3 = AbstractC2396Xa2.u(str3, "voice/", false) ? str3 : null;
            if (str3 != null) {
                String X = AbstractC1564Pa2.X("voice/", str3);
                if (X.length() > 0) {
                    str4 = X;
                }
            }
            if (str4 != null) {
                arrayList.add(str4);
            }
        }
        this.g = SK.t0(arrayList);
        this.h = AbstractC1564Pa2.p0(16, AbstractC6140ni.y(MessageDigest.getInstance("SHA-256").digest(SK.R(this.c, "\n", null, null, C3315cQ1.R, 30).getBytes(GC.a)), "", null, null, C3315cQ1.S, 30));
    }

    public final C4919ip1 a(String str) {
        Object obj;
        Iterator it = this.c.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (TX2.b(((C4919ip1) obj).a, str)) {
                break;
            }
        }
        return (C4919ip1) obj;
    }

    public final String b() {
        return this.a;
    }

    public final long c() {
        return this.f;
    }

    public final String d() {
        return this.b;
    }

    public /* synthetic */ HQ1(String str, String str2, List list, G40 g40) {
        this(str, str2, list, g40, C6920qp1.a);
    }
}
