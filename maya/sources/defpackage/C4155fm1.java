package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* renamed from: fm1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4155fm1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C4907im1 T;
    public final /* synthetic */ JSONObject U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4155fm1(C4907im1 c4907im1, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.T = c4907im1;
        this.U = jSONObject;
    }

    public static final String x(C6675pq2 c6675pq2, AU1 au1) {
        String R;
        if (au1.b == 4) {
            R = "phone ki apni settings";
        } else {
            R = SK.R(GU1.b(au1), " > ", null, null, new C2893ak0(c6675pq2, 28), 30);
            if (R.length() == 0) {
                R = "menu";
            }
        }
        return AT0.i("'", c6675pq2.a(new Object[0], au1.c), "' (", R, ")");
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4155fm1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4155fm1 c4155fm1 = new C4155fm1(this.T, this.U, cs);
        c4155fm1.S = obj;
        return c4155fm1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        Object du1;
        String name;
        EnumC2204Ve2 enumC2204Ve2;
        Object d;
        String str;
        Object a;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C4907im1 c4907im1 = this.T;
        try {
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (i == 0) {
            LX2.c(obj);
            Iterator it = C4907im1.c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = null;
                    break;
                }
                str = AbstractC8195vw.k((String) it.next(), this.U);
                if (str.length() <= 0) {
                    str = null;
                }
                if (str != null) {
                    break;
                }
            }
            if (str == null) {
                str = "";
            }
            if (str.length() == 0) {
                JSONObject s = AbstractC8195vw.s("success", "message", "Kaunsi setting ya page kholna hai? query me user ke shabd bhejo (jaise 'battery saver').", false);
                if (!AbstractC2396Xa2.p("needs_input")) {
                    s.put("_reason", "needs_input");
                }
                return s;
            }
            RQ1 rq1 = RQ1.a;
            Context context = c4907im1.a;
            this.S = str;
            this.R = 1;
            a = rq1.a(context, this);
            if (a == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                d = obj;
                return (JSONObject) d;
            }
            str = (String) this.S;
            LX2.c(obj);
            a = obj;
        }
        rk1 = (SU1) a;
        if (SK1.a(rk1) != null) {
            JSONObject s2 = AbstractC8195vw.s("success", "message", "Settings ki search abhi taiyaar nahi ho payi. User ko Settings khud kholne ko bolo.", false);
            if (!AbstractC2396Xa2.p("error")) {
                s2.put("_reason", "error");
            }
            return s2;
        }
        RQ1 rq12 = RQ1.a;
        List b = RQ1.b((SU1) rk1, str, 8);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : b) {
            C0021Ae2 c0021Ae2 = GU1.a;
            AU1 d2 = GU1.d(((OU1) obj2).a);
            if ((d2 != null ? d2.b : 0) != 3) {
                arrayList.add(obj2);
            }
        }
        C6675pq2 c6675pq2 = new C6675pq2(c4907im1.a, EnumC5425kq2.Q);
        File file = W5.a;
        int length = str.length();
        int size = arrayList.size();
        OU1 ou1 = (OU1) SK.M(arrayList);
        AbstractC8195vw.y(AbstractC5894mj.p(length, size, "SETTINGS search q_len=", " hits=", " top="), ou1 != null ? ou1.a : null);
        C0021Ae2 c0021Ae22 = GU1.a;
        boolean isEmpty = arrayList.isEmpty();
        EU1 eu1 = EU1.a;
        if (isEmpty) {
            du1 = eu1;
        } else {
            OU1 ou12 = (OU1) arrayList.get(0);
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (ou12.b - ((OU1) next).b < 0.06f) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                OU1 ou13 = (OU1) it3.next();
                C0021Ae2 c0021Ae23 = GU1.a;
                AU1 d3 = GU1.d(ou13.a);
                if (d3 == null || (name = d3.g) == null) {
                    AU1 d4 = GU1.d(ou13.a);
                    name = (d4 == null || (enumC2204Ve2 = d4.n) == null) ? null : enumC2204Ve2.name();
                }
                if (name != null) {
                    arrayList3.add(name);
                }
            }
            boolean z = SK.E(arrayList3).size() <= 1;
            if (ou12.b < 0.75f || !(arrayList2.size() == 1 || z)) {
                List l0 = SK.l0(arrayList, 3);
                ArrayList arrayList4 = new ArrayList(UK.t(l0, 10));
                Iterator it4 = l0.iterator();
                while (it4.hasNext()) {
                    arrayList4.add(((OU1) it4.next()).a);
                }
                du1 = new DU1(arrayList4);
            } else {
                du1 = new FU1(ou12.a);
            }
        }
        if (du1.equals(eu1)) {
            JSONObject s3 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str, "' naam ki koi Maya setting ya page nahi mila. Phone ki apni setting ho to open_settings; Maya ki koi setting awaaz se badalni ho to maya_settings. Kuch nahi khula."), false);
            if (AbstractC2396Xa2.p("not_found")) {
                return s3;
            }
            s3.put("_reason", "not_found");
            return s3;
        }
        if (!(du1 instanceof DU1)) {
            if (!(du1 instanceof FU1)) {
                throw new RuntimeException();
            }
            C0021Ae2 c0021Ae24 = GU1.a;
            String str2 = ((FU1) du1).a;
            AU1 d5 = GU1.d(str2);
            String x = x(c6675pq2, GU1.d(str2));
            this.S = null;
            this.R = 2;
            d = C4907im1.d(c4907im1, d5, x, this);
            if (d == enumC7579tT) {
                return enumC7579tT;
            }
            return (JSONObject) d;
        }
        C0021Ae2 c0021Ae25 = GU1.a;
        ArrayList arrayList5 = new ArrayList();
        Iterator it5 = ((DU1) du1).a.iterator();
        while (it5.hasNext()) {
            AU1 d6 = GU1.d((String) it5.next());
            if (d6 != null) {
                arrayList5.add(d6);
            }
        }
        ArrayList arrayList6 = new ArrayList(UK.t(arrayList5, 10));
        Iterator it6 = arrayList5.iterator();
        int i2 = 0;
        while (it6.hasNext()) {
            Object next2 = it6.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                TK.s();
                throw null;
            }
            arrayList6.add(i3 + ") " + x(c6675pq2, (AU1) next2));
            i2 = i3;
        }
        JSONObject s4 = AbstractC8195vw.s("success", "message", AT0.i("'", str, "' se ye milte hain: ", SK.R(arrayList6, ", ", null, null, null, 62), ". User se poochho kaunsa kholna hai, phir open_setting query=<uska naam> bhejo. Kuch nahi khula."), false);
        if (AbstractC2396Xa2.p("ambiguous")) {
            return s4;
        }
        s4.put("_reason", "ambiguous");
        return s4;
    }
}
