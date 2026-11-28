package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: ij0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4894ij0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6145nj0 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;
    public final /* synthetic */ JSONObject U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4894ij0(C6145nj0 c6145nj0, String str, String str2, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.R = c6145nj0;
        this.S = str;
        this.T = str2;
        this.U = jSONObject;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4894ij0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4894ij0(this.R, this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        String optString = this.U.optString("files");
        List list = C6145nj0.e;
        C6145nj0 c6145nj0 = this.R;
        c6145nj0.getClass();
        boolean z = !AbstractC2396Xa2.p(optString);
        String str = this.S;
        char c = '/';
        if (z) {
            List e0 = AbstractC1564Pa2.e0(optString, new String[]{","});
            ArrayList arrayList = new ArrayList(UK.t(e0, 10));
            Iterator it = e0.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC1564Pa2.t0(AbstractC1564Pa2.s0((String) it.next()).toString(), '/'));
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                String str2 = (String) next;
                if (str2.length() > 0 && c6145nj0.f().h(str, str2) != null) {
                    arrayList2.add(next);
                }
            }
            return SK.l0(arrayList2, 4);
        }
        List p = AbstractC8195vw.p("[^a-z0-9_.]+", 0, this.T.toLowerCase(Locale.ROOT));
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : p) {
            String str3 = (String) obj2;
            if (str3.length() >= 4 && !C6145nj0.f.contains(str3)) {
                arrayList3.add(obj2);
            }
        }
        List<String> E = SK.E(arrayList3);
        if (E.isEmpty()) {
            return H30.N;
        }
        C3891ej0 f = c6145nj0.f();
        Set set = C3891ej0.b;
        List g = f.g(str, 1500, "");
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : g) {
            String str4 = (String) obj3;
            List list2 = C6145nj0.e;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it3 = list2.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    if (AbstractC2396Xa2.m(str4, (String) it3.next(), false)) {
                        arrayList4.add(obj3);
                        break;
                    }
                }
            }
        }
        ArrayList arrayList5 = new ArrayList(UK.t(arrayList4, 10));
        Iterator it4 = arrayList4.iterator();
        while (it4.hasNext()) {
            String str5 = (String) it4.next();
            String lowerCase = AbstractC1564Pa2.j0(str5, c, str5).toLowerCase(Locale.ROOT);
            int i = 0;
            for (String str6 : E) {
                if (AbstractC1564Pa2.x(lowerCase, str6, false)) {
                    i += 10;
                } else if (AbstractC1564Pa2.x(str5.toLowerCase(Locale.ROOT), str6, false)) {
                    i += 4;
                }
            }
            if (i > 0) {
                String h = c6145nj0.f().h(str, str5);
                String lowerCase2 = h != null ? h.toLowerCase(Locale.ROOT) : null;
                if (lowerCase2 != null) {
                    Iterator it5 = E.iterator();
                    while (it5.hasNext()) {
                        if (AbstractC1564Pa2.x(lowerCase2, (String) it5.next(), false)) {
                            i++;
                        }
                    }
                }
            }
            arrayList5.add(new C1727Qp1(str5, Integer.valueOf(i)));
            c = '/';
        }
        ArrayList arrayList6 = new ArrayList();
        Iterator it6 = arrayList5.iterator();
        while (it6.hasNext()) {
            Object next2 = it6.next();
            if (((Number) ((C1727Qp1) next2).O).intValue() > 0) {
                arrayList6.add(next2);
            }
        }
        List l0 = SK.l0(SK.k0(arrayList6, new IT(24)), 4);
        ArrayList arrayList7 = new ArrayList(UK.t(l0, 10));
        Iterator it7 = l0.iterator();
        while (it7.hasNext()) {
            arrayList7.add((String) ((C1727Qp1) it7.next()).N);
        }
        return arrayList7;
    }
}
