package defpackage;

import android.content.Context;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* renamed from: bt0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3180bt0 implements InterfaceC8133vg1, InterfaceC4551hM, InterfaceC0152Bl1 {
    public final /* synthetic */ int N;

    public /* synthetic */ C3180bt0(int i) {
        this.N = i;
    }

    public static final boolean a(String str, String str2) {
        Map map = C8408wm2.b;
        if (TX2.b(str, str2)) {
            return true;
        }
        if (Math.abs(str.length() - str2.length()) <= 1) {
            String str3 = str.length() <= str2.length() ? str : str2;
            if (str.length() <= str2.length()) {
                str = str2;
            }
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (i < str3.length() && i2 < str.length()) {
                if (str3.charAt(i) != str.charAt(i2)) {
                    i3++;
                    if (i3 > 1) {
                        break;
                    }
                    if (str3.length() != str.length()) {
                        i2++;
                    }
                }
                i++;
                i2++;
            }
            if ((str3.length() - i) + (str.length() - i2) + i3 <= 1) {
                return true;
            }
        }
        return false;
    }

    public static final List b(String str) {
        Map map = C8408wm2.b;
        if (AbstractC2396Xa2.p(str)) {
            return H30.N;
        }
        String g = AbstractC1815Rl1.g(" ", AbstractC5749m82.h(AbstractC5749m82.e(str)), " ");
        List list = C8408wm2.h;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (AbstractC1564Pa2.x(g, " " + ((String) ((C1727Qp1) obj).N), false)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            YK.w(AbstractC1564Pa2.d0((CharSequence) ((C1727Qp1) it.next()).O, new char[]{' '}, 0, 6), arrayList2);
        }
        return arrayList2;
    }

    public static final void c(C5435kt0 c5435kt0) {
        M92 m92;
        InterfaceC6686pt1 interfaceC6686pt1;
        C6436ot1 c6436ot1;
        M92 m922 = C7025rF1.v;
        do {
            m92 = C7025rF1.v;
            interfaceC6686pt1 = (InterfaceC6686pt1) m92.getValue();
            c6436ot1 = (C6436ot1) interfaceC6686pt1;
            C3681dt1 c3681dt1 = c6436ot1.P;
            C4289gJ0 c4289gJ0 = (C4289gJ0) c3681dt1.get(c5435kt0);
            if (c4289gJ0 != null) {
                int hashCode = c5435kt0 != null ? c5435kt0.hashCode() : 0;
                C6421op2 c6421op2 = c3681dt1.N;
                C6421op2 v = c6421op2.v(c5435kt0, hashCode, 0);
                if (c6421op2 != v) {
                    c3681dt1 = v == null ? C3681dt1.P : new C3681dt1(v, c3681dt1.O - 1);
                }
                C7363sb1 c7363sb1 = C7363sb1.g0;
                Object obj = c4289gJ0.a;
                boolean z = obj != c7363sb1;
                Object obj2 = c4289gJ0.b;
                if (z) {
                    c3681dt1 = c3681dt1.b(obj, new C4289gJ0(((C4289gJ0) c3681dt1.get(obj)).a, obj2));
                }
                if (obj2 != c7363sb1) {
                    c3681dt1 = c3681dt1.b(obj2, new C4289gJ0(obj, ((C4289gJ0) c3681dt1.get(obj2)).b));
                }
                Object obj3 = obj != c7363sb1 ? c6436ot1.N : obj2;
                if (obj2 != c7363sb1) {
                    obj = c6436ot1.O;
                }
                c6436ot1 = new C6436ot1(obj3, obj, c3681dt1);
            }
            if (interfaceC6686pt1 == c6436ot1) {
                return;
            }
        } while (!m92.h(interfaceC6686pt1, c6436ot1));
    }

    public static C4275gF2 g(Set set, Collection collection) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            String str2 = (String) C8408wm2.g.get(str);
            if (str2 != null) {
                linkedHashSet.addAll(AbstractC1564Pa2.d0(str2, new char[]{' '}, 0, 6));
            }
            Iterator it2 = r(str).iterator();
            while (it2.hasNext()) {
                String str3 = (String) C8408wm2.g.get((String) it2.next());
                if (str3 != null) {
                    linkedHashSet.addAll(AbstractC1564Pa2.d0(str3, new char[]{' '}, 0, 6));
                }
            }
        }
        linkedHashSet.removeAll(set);
        linkedHashSet.removeAll(C8408wm2.e);
        Iterator it3 = collection.iterator();
        while (it3.hasNext()) {
            String str4 = (String) it3.next();
            if (!set.contains(str4)) {
                linkedHashSet.add(str4);
            }
        }
        return new C4275gF2(17, set, linkedHashSet);
    }

    public static EnumC5425kq2 h(String str) {
        String obj;
        Object obj2 = null;
        if (str == null || (obj = AbstractC1564Pa2.s0(str).toString()) == null) {
            return null;
        }
        if (obj.length() <= 0) {
            obj = null;
        }
        if (obj == null) {
            return null;
        }
        C2980b50 c2980b50 = EnumC5425kq2.X;
        C2957b0 j = AbstractC3637di0.j(c2980b50, c2980b50);
        while (true) {
            if (!j.hasNext()) {
                break;
            }
            Object next = j.next();
            if (TX2.b(((EnumC5425kq2) next).N, obj)) {
                obj2 = next;
                break;
            }
        }
        return (EnumC5425kq2) obj2;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [Ss, java.lang.Object] */
    public static C5173jq1 l(String str, boolean z) {
        C2677Zt c2677Zt = AbstractC3206c.a;
        ?? obj = new Object();
        obj.v0(str);
        return AbstractC3206c.d(obj, z);
    }

    public static C5173jq1 q(File file) {
        String str = C5173jq1.O;
        return l(file.toString(), false);
    }

    public static List r(String str) {
        if (str.length() < 4) {
            return H30.N;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String s = AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(str, "oo", "u", false), "ee", "i", false), "aa", "a", false);
        if (s.length() > 3 && AbstractC2396Xa2.m(s, "h", false)) {
            s = AbstractC1564Pa2.B(1, s);
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet(CP0.e(2));
        AbstractC6140ni.I(new String[]{str, s}, linkedHashSet2);
        Iterator it = linkedHashSet2.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (!TX2.b(str2, str)) {
                linkedHashSet.add(str2);
            }
            for (String str3 : C8408wm2.i) {
                if (AbstractC2396Xa2.m(str2, str3, false) && str2.length() - str3.length() >= 3) {
                    linkedHashSet.add(AbstractC1564Pa2.B(str3.length(), str2));
                }
            }
        }
        return SK.q0(linkedHashSet);
    }

    public static List s(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        boolean z = AbstractC1564Pa2.x(lowerCase, "both", false) || AbstractC1564Pa2.x(lowerCase, "dono", false);
        boolean z2 = z || AbstractC1564Pa2.x(lowerCase, "insta", false) || new C6534pH1("\\W+").h(0, lowerCase).contains("ig");
        boolean z3 = z || AbstractC1564Pa2.x(lowerCase, "face", false) || new C6534pH1("\\W+").h(0, lowerCase).contains("fb");
        boolean z4 = AbstractC1564Pa2.x(lowerCase, "whatsapp", false) || AbstractC1564Pa2.x(lowerCase, "watsapp", false);
        if (z2 && z3) {
            return TK.m(EnumC7197rw1.Q, EnumC7197rw1.R);
        }
        if (z3) {
            return Collections.singletonList(EnumC7197rw1.R);
        }
        if (!z2 && z4) {
            return H30.N;
        }
        return Collections.singletonList(EnumC7197rw1.Q);
    }

    public static Set t(String str) {
        List p = AbstractC8195vw.p("[^a-z0-9]+", 0, AbstractC5749m82.e(str).toLowerCase(Locale.ROOT));
        ArrayList arrayList = new ArrayList();
        for (Object obj : p) {
            String str2 = (String) obj;
            if (str2.length() > 1 && !C8408wm2.e.contains(str2)) {
                arrayList.add(obj);
            }
        }
        return SK.t0(arrayList);
    }

    @Override // defpackage.InterfaceC8133vg1
    public void d(UD0 ud0, long j, C8410wn0 c8410wn0, boolean z, boolean z2) {
        XO xo = ud0.j0;
        AbstractC8883yg1 abstractC8883yg1 = (AbstractC8883yg1) xo.d;
        TK1 tk1 = AbstractC8883yg1.t0;
        ((AbstractC8883yg1) xo.d).d1(AbstractC8883yg1.x0, abstractC8883yg1.W0(j, true), c8410wn0, true, z2);
    }

    @Override // defpackage.InterfaceC8133vg1
    public boolean e(AbstractC0112Bb1 abstractC0112Bb1) {
        return false;
    }

    @Override // defpackage.InterfaceC8133vg1
    public int f() {
        return 8;
    }

    @Override // defpackage.InterfaceC4551hM
    public Object i(OK1 ok1) {
        switch (this.N) {
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return new SI1(ok1.h(RI1.class));
            default:
                return new UG(0);
        }
    }

    public IQ0 j(Context context) {
        IQ0 iq0 = IQ0.l;
        if (iq0 == null) {
            synchronized (this) {
                iq0 = IQ0.l;
                if (iq0 == null) {
                    iq0 = new IQ0(context.getApplicationContext());
                    IQ0.l = iq0;
                }
            }
        }
        return iq0;
    }

    @Override // defpackage.InterfaceC8133vg1
    public boolean k(UD0 ud0) {
        C6332oT1 o = ud0.o();
        boolean z = false;
        if (o != null && o.P) {
            z = true;
        }
        return !z;
    }

    @Override // defpackage.InterfaceC0152Bl1
    public void m(Exception exc) {
    }

    public C3455cz1 n(Context context) {
        C3455cz1 c3455cz1 = C3455cz1.i;
        if (c3455cz1 == null) {
            synchronized (this) {
                c3455cz1 = C3455cz1.i;
                if (c3455cz1 == null) {
                    c3455cz1 = new C3455cz1(context.getApplicationContext(), 1);
                    C3455cz1.i = c3455cz1;
                }
            }
        }
        return c3455cz1;
    }

    public DC1 o(Context context) {
        DC1 dc1 = DC1.g;
        if (dc1 == null) {
            synchronized (this) {
                dc1 = DC1.g;
                if (dc1 == null) {
                    dc1 = new DC1(context.getApplicationContext(), 0);
                    DC1.g = dc1;
                }
            }
        }
        return dc1;
    }

    public synchronized C2994b82 p(Context context) {
        WY1 wy1;
        C2994b82 c2994b82 = C2994b82.e;
        if (c2994b82 != null) {
            return c2994b82;
        }
        try {
            wy1 = new WY1(context);
        } catch (Throwable unused) {
            wy1 = null;
        }
        C2994b82 c2994b822 = new C2994b82(wy1);
        C2994b82.e = c2994b822;
        return c2994b822;
    }

    public String toString() {
        switch (this.N) {
            case 0:
                return "Metadata{mIsReversedHorizontal=false, mIsReversedVertical=false, mLocation=null}";
            default:
                return super.toString();
        }
    }
}
