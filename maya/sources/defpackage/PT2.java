package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public abstract class PT2 {
    public static C1854Rv0 a;

    public static final void a(int i, int i2) {
        if (i > i2) {
            throw new IndexOutOfBoundsException(AbstractC6454oy.e(i, i2, "toIndex (", ") is greater than size (", ")."));
        }
    }

    public static final C1854Rv0 b() {
        C1854Rv0 c1854Rv0 = a;
        if (c1854Rv0 != null) {
            return c1854Rv0;
        }
        C1750Qv0 c1750Qv0 = new C1750Qv0("Rounded.Headphones", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = AbstractC8936yt2.a;
        L62 l62 = new L62(ZK.b);
        C0622Fz c0622Fz = new C0622Fz(3, false);
        c0622Fz.l(3.0f, 12.0f);
        c0622Fz.r(7.0f);
        c0622Fz.g(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        c0622Fz.i(2.0f);
        c0622Fz.g(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        c0622Fz.r(-4.0f);
        c0622Fz.g(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        c0622Fz.h(5.0f);
        c0622Fz.r(-1.0f);
        c0622Fz.g(0.0f, -3.87f, 3.13f, -7.0f, 7.0f, -7.0f);
        c0622Fz.n(7.0f, 3.13f, 7.0f, 7.0f);
        c0622Fz.r(1.0f);
        c0622Fz.i(-2.0f);
        c0622Fz.g(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        c0622Fz.r(4.0f);
        c0622Fz.g(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        c0622Fz.i(2.0f);
        c0622Fz.g(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        c0622Fz.r(-7.0f);
        c0622Fz.g(0.0f, -4.97f, -4.03f, -9.0f, -9.0f, -9.0f);
        c0622Fz.m(3.0f, 7.03f, 3.0f, 12.0f);
        c0622Fz.e();
        C1750Qv0.a(c1750Qv0, c0622Fz.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C1854Rv0 b = c1750Qv0.b();
        a = b;
        return b;
    }

    public static String c(String str, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            DD2 dd2 = (DD2) it.next();
            arrayList2.add(new C1727Qp1(dd2, AbstractC1564Pa2.p0(110, AbstractC1564Pa2.s0(AbstractC1564Pa2.X("-", AbstractC1564Pa2.s0(Pattern.compile("\\s+").matcher(dd2.b.replace('\n', ' ').replace('\r', ' ')).replaceAll(" ")).toString())).toString())));
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (!AbstractC2396Xa2.p((String) ((C1727Qp1) next).O)) {
                arrayList3.add(next);
            }
        }
        return arrayList3.isEmpty() ? "" : AT0.i("\n\n## 📚 TUMHARI APNI NOTEBOOK (", str, " ke baare me)\nYe tumne khud likhi hai — roz raat ko, jo hua usse. Neeche sirf **index** hai:\nhar page ka naam aur ek line summary.\n\n", SK.R(arrayList3, "\n", null, null, C4514hC2.W, 30), "\n\n**Poora page padhna ho to `read_page` tool chalao** (jaise `read_page(\"routine\")`).\nIndex me jo likha hai bas utna hi maan kar mat chalo — page me detail hai. Aur jo\npage me hai wo **guess mat karo**: jab kisi topic pe depth chahiye, page kholo.\n");
    }
}
