package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class X8 {
    public volatile InterfaceC8416wo2 a = C3841eW2.e0;
    public final int b = 400;
    public final C3886ei c = new C3886ei();
    public final Object d = new Object();

    public final void a(long j) {
        while (true) {
            C3886ei c3886ei = this.c;
            if (!(!c3886ei.isEmpty()) || j - ((W8) c3886ei.first()).a <= 90000) {
                return;
            } else {
                c3886ei.o();
            }
        }
    }

    public final String b(long j) {
        String str;
        synchronized (this.d) {
            a(j);
            if (this.c.isEmpty()) {
                return null;
            }
            Iterator it = this.c.iterator();
            int i = 0;
            while (it.hasNext()) {
                i += ((W8) it.next()).c;
            }
            if (i < 3000) {
                return null;
            }
            C3886ei c3886ei = this.c;
            ArrayList arrayList = new ArrayList(UK.t(c3886ei, 10));
            Iterator it2 = c3886ei.iterator();
            while (it2.hasNext()) {
                arrayList.add(Long.valueOf(((W8) it2.next()).b));
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                Object next = it3.next();
                if (((Number) next).longValue() != 0) {
                    arrayList2.add(next);
                }
            }
            int size = SK.E(arrayList2).size();
            int i2 = i / 1000;
            C3886ei c3886ei2 = this.c;
            ArrayList arrayList3 = new ArrayList();
            Iterator it4 = c3886ei2.iterator();
            while (it4.hasNext()) {
                String str2 = ((W8) it4.next()).e;
                if (str2 != null) {
                    arrayList3.add(str2);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                Object next2 = it5.next();
                if (true ^ AbstractC2396Xa2.p((String) next2)) {
                    arrayList4.add(next2);
                }
            }
            if (!arrayList4.isEmpty()) {
                return "[background context, pichhle 90s: " + AbstractC1564Pa2.p0(this.b, SK.R(arrayList4, " … ", null, null, null, 62)) + "]";
            }
            if (size >= 2) {
                str = size + " alag log";
            } else {
                str = size == 1 ? "koi aur" : "background me koi";
            }
            return "[background: pichhle 90s me " + str + " ~" + i2 + "s baat kar rahe the, par tujhe address nahi kiya — tune wo nahi suna. Agar user kisi aisi baat ka zikr kare jo tune nahi suni, guess mat karna, pooch lena.]";
        }
    }
}
