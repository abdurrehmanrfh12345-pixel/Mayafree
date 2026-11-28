package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: ry0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7204ry0 {
    public static Context a;
    public static Boolean b;
    public static final C0634Gc c = new Object();

    public static final void a(View view, UD0 ud0) {
        long W = ((C5451kx0) ud0.j0.c).W(0L);
        int round = Math.round(C7891ui1.e(W));
        int round2 = Math.round(C7891ui1.f(W));
        view.layout(round, round2, view.getMeasuredWidth() + round, view.getMeasuredHeight() + round2);
    }

    public static InterfaceC5079jT b(InterfaceC5079jT interfaceC5079jT, InterfaceC5330kT interfaceC5330kT) {
        if (TX2.b(interfaceC5079jT.getKey(), interfaceC5330kT)) {
            return interfaceC5079jT;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0016, code lost:
    
        if (defpackage.AbstractC2396Xa2.p(r1) != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List c(String str, String str2, boolean z) {
        if (str2 == null || AbstractC2396Xa2.p(str2)) {
            str2 = "hi-IN";
            if (!z) {
                if (str != null) {
                }
            }
        }
        str = str2;
        return str.equalsIgnoreCase("en-IN") ? Collections.singletonList("en-IN") : TK.m(str, "en-IN");
    }

    public static InterfaceC5580lT d(InterfaceC5079jT interfaceC5079jT, InterfaceC5330kT interfaceC5330kT) {
        return TX2.b(interfaceC5079jT.getKey(), interfaceC5330kT) ? F30.N : interfaceC5079jT;
    }

    public static D71 e(ArrayList arrayList, int i, long j, C2893ak0 c2893ak0) {
        String str;
        boolean isEmpty = arrayList.isEmpty();
        H30 h30 = H30.N;
        if (isEmpty) {
            return new D71("", h30);
        }
        List h = AbstractC4078fT0.h(arrayList, i, j);
        List<String> list = AbstractC4997j81.a;
        ArrayList arrayList2 = new ArrayList(UK.t(list, 10));
        for (String str2 : list) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : h) {
                if (TX2.b(((O71) obj).f, str2)) {
                    arrayList3.add(obj);
                }
            }
            arrayList2.add(new C1727Qp1(str2, arrayList3));
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!((Collection) ((C1727Qp1) next).O).isEmpty()) {
                arrayList4.add(next);
            }
        }
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList5 = new ArrayList(h.size());
        Iterator it2 = arrayList4.iterator();
        while (it2.hasNext()) {
            C1727Qp1 c1727Qp1 = (C1727Qp1) it2.next();
            String str3 = (String) c1727Qp1.N;
            List list2 = (List) c1727Qp1.O;
            List list3 = AbstractC4997j81.a;
            switch (str3.hashCode()) {
                case -1459831589:
                    if (str3.equals("preference")) {
                        str = "Preferences";
                        break;
                    }
                    break;
                case -1335157162:
                    if (str3.equals("device")) {
                        str = "Devices & home";
                        break;
                    }
                    break;
                case -697920873:
                    if (str3.equals("schedule")) {
                        str = "Routine";
                        break;
                    }
                    break;
                case -309310695:
                    if (str3.equals("project")) {
                        str = "Projects";
                        break;
                    }
                    break;
                case -261851592:
                    if (str3.equals("relationship")) {
                        str = "People";
                        break;
                    }
                    break;
                case -135761730:
                    if (str3.equals("identity")) {
                        str = "About you";
                        break;
                    }
                    break;
            }
            str = "Other";
            String concat = str.concat(":");
            if (concat.length() + sb.length() + 2 <= 2400) {
                int length = sb.length();
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(concat);
                sb.append('\n');
                Iterator it3 = list2.iterator();
                boolean z = false;
                while (true) {
                    if (it3.hasNext()) {
                        O71 o71 = (O71) it3.next();
                        String str4 = o71.e;
                        String str5 = TX2.b(str4, "pc") ? "PC · " : TX2.b(str4, "android") ? "Phone · " : "";
                        String str6 = "- " + o71.b + " (" + str5 + c2893ak0.l(Long.valueOf(o71.d)) + ")";
                        if (str6.length() + sb.length() + 1 <= 2400) {
                            sb.append(str6);
                            sb.append('\n');
                            arrayList5.add(o71);
                            z = true;
                        }
                    } else if (!z) {
                        sb.setLength(length);
                    }
                }
            }
            if (arrayList5.isEmpty()) {
                return new D71("", h30);
            }
            return new D71(AbstractC1564Pa2.v0(sb.toString(), '\n'), arrayList5);
        }
        return new D71(AbstractC1564Pa2.v0(sb.toString(), '\n'), arrayList5);
    }
}
