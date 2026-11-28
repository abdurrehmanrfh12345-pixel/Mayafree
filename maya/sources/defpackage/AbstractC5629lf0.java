package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: lf0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5629lf0 {
    public static final Set a = AbstractC7835uU1.h("ji", "bhai", "bhaiya", "sir", "ko", "se", "ke", "saath", "sath");

    public static String a(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        ArrayList arrayList = new ArrayList(lowerCase.length());
        int i = 0;
        while (true) {
            char c = ' ';
            if (i >= lowerCase.length()) {
                break;
            }
            char charAt = lowerCase.charAt(i);
            if (Character.isLetterOrDigit(charAt)) {
                c = charAt;
            }
            arrayList.add(Character.valueOf(c));
            i++;
        }
        List d0 = AbstractC1564Pa2.d0(AbstractC1564Pa2.s0(SK.R(arrayList, "", null, null, null, 62)).toString(), new char[]{' '}, 0, 6);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : d0) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!a.contains((String) next)) {
                arrayList3.add(next);
            }
        }
        return SK.R(arrayList3, " ", null, null, null, 62);
    }

    public static AbstractC7074rR2 b(String str, List list) {
        Object obj;
        String a2 = a(str);
        int length = a2.length();
        C5128jf0 c5128jf0 = C5128jf0.a;
        if (length == 0 || list.isEmpty()) {
            return c5128jf0;
        }
        String d = AbstractC3583dU2.d(str);
        if (d != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (TX2.b(((C4628hf0) obj).a, d)) {
                    break;
                }
            }
            C4628hf0 c4628hf0 = (C4628hf0) obj;
            if (c4628hf0 != null) {
                return new C5379kf0(c4628hf0);
            }
        }
        for (InterfaceC0543Ff0 interfaceC0543Ff0 : TK.m(new J8(a2, 8), new J8(a2, 9), new J8(a2, 10), new J8(a2, 11))) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                C4628hf0 c4628hf02 = (C4628hf0) obj2;
                if ((!AbstractC2396Xa2.p(c4628hf02.b)) && ((Boolean) interfaceC0543Ff0.l(c4628hf02)).booleanValue()) {
                    arrayList.add(obj2);
                }
            }
            if (arrayList.size() == 1) {
                return new C5379kf0((C4628hf0) arrayList.get(0));
            }
            if (arrayList.size() > 1) {
                return new C4878if0(arrayList);
            }
        }
        return c5128jf0;
    }
}
