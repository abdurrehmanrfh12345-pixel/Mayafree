package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: y8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8745y8 {
    public static final C8745y8 a = new Object();
    public static final List b = TK.m(" mat ", " nahi ", " nahin ", " nahee ", " na ", " band ", " bandh ", "chhod", " chod ", "rehne d", "rahane d", "rahne d", " stop", " dont ", " don t ", " do not ", " chup", "disturb", " tang ", "pareshan", " off ", " of kar", " bas ");
    public static final List c = TK.m(" bata", " bol", " suna", " padh", " parh", "inform", "announce", " khabar", " tell ", " read ");
    public static final List d = TK.m("message", "messej", "mesej", "maisej", "masej", "massage", " msg", "whatsapp", "vhats", "vats", "sandesh");
    public static final List e = TK.m("alert", "alart", "notif");

    public static C8495x8 a(List list, boolean z) {
        boolean z2;
        boolean z3;
        String obj = AbstractC1564Pa2.s0(SK.R(list, " ", null, null, G1.j0, 30)).toString();
        if (obj.length() == 0) {
            return new C8495x8(true, 1);
        }
        String g = AbstractC1815Rl1.g(" ", obj, " ");
        if (!z) {
            List list2 = b;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (AbstractC1564Pa2.x(g, (String) it.next(), false)) {
                        return new C8495x8(true, 2);
                    }
                }
            }
            return new C8495x8(false, 4);
        }
        List list3 = c;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                if (AbstractC1564Pa2.x(g, (String) it2.next(), false)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        List list4 = d;
        if (!(list4 instanceof Collection) || !list4.isEmpty()) {
            Iterator it3 = list4.iterator();
            while (it3.hasNext()) {
                if (AbstractC1564Pa2.x(g, (String) it3.next(), false)) {
                    z3 = true;
                    break;
                }
            }
        }
        z3 = false;
        if (!z2 || !z3) {
            List list5 = e;
            if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                Iterator it4 = list5.iterator();
                while (it4.hasNext()) {
                    if (AbstractC1564Pa2.x(g, (String) it4.next(), false)) {
                    }
                }
            }
            return new C8495x8(false, 4);
        }
        return new C8495x8(true, 3);
    }
}
