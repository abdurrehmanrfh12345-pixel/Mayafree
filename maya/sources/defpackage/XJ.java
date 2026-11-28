package defpackage;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class XJ extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C6544pK S;
    public final /* synthetic */ JSONObject T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XJ(C6544pK c6544pK, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.S = c6544pK;
        this.T = jSONObject;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((XJ) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new XJ(this.S, this.T, cs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.List] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        ArrayList q0;
        C7035rI c7035rI;
        Iterator it;
        String str6;
        String str7;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            return obj;
        }
        LX2.c(obj);
        SimpleDateFormat simpleDateFormat = C6544pK.i;
        C6544pK c6544pK = this.S;
        JSONObject jSONObject = this.T;
        String p = c6544pK.p(jSONObject, true);
        JK jk = c6544pK.e;
        FI e = jk.e(p);
        if (e == null) {
            this.R = 1;
            Object n = c6544pK.n(p, this);
            return n == enumC7579tT ? enumC7579tT : n;
        }
        String k = AbstractC8195vw.k("file", jSONObject);
        if (AbstractC2396Xa2.p(k)) {
            k = e.e;
        }
        int optInt = jSONObject.optInt("from", 0);
        int optInt2 = jSONObject.optInt("to", 0);
        File file = W5.a;
        StringBuilder g = AbstractC8232w42.g("  read_website_code: project='", p, "' -> '");
        String str8 = e.a;
        AbstractC3637di0.o(g, str8, "', file='", k, "', range=");
        g.append(optInt);
        g.append("-");
        g.append(optInt2);
        W5.c(g.toString());
        String str9 = "message";
        String str10 = e.b;
        if (optInt > 0 && optInt2 >= optInt) {
            String n2 = jk.n(optInt, optInt2, str8, k);
            if (n2 == null) {
                return C6544pK.d(c6544pK, e, k);
            }
            String p0 = AbstractC1564Pa2.p0(8000, n2);
            StringBuilder o = AbstractC8195vw.o("'", str10, "' / ", k, ", line ");
            AbstractC8195vw.x(o, optInt, "-", optInt2, ":\n");
            o.append(p0);
            return AbstractC8195vw.s("success", "message", o.toString(), true);
        }
        HK m = jk.m(str8, k);
        if (!(m instanceof EK)) {
            return C6544pK.d(c6544pK, e, k);
        }
        String str11 = ((EK) m).a;
        if (str11.length() == 0) {
            return AbstractC8195vw.s("success", "message", AT0.i("'", str10, "' / ", k, " maujood hai par bilkul khaali hai (0 characters). Isme abhi kuch likha hi nahi gaya."), true);
        }
        if (str11.length() <= 8000) {
            StringBuilder o2 = AbstractC8195vw.o("'", str10, "' / ", k, ":\n");
            o2.append(str11);
            return AbstractC8195vw.s("success", "message", o2.toString(), true);
        }
        C6534pH1 c6534pH1 = AbstractC7285sI.a;
        if (str11.length() == 0) {
            str = str10;
            c7035rI = new C7035rI(k, 0, 0, H30.N, false);
            str4 = "'";
            str5 = "' / ";
            str2 = "message";
            str3 = "success";
        } else {
            str = str10;
            String str12 = "' / ";
            List e0 = AbstractC1564Pa2.e0(str11, new String[]{"\n"});
            ArrayList arrayList = new ArrayList();
            Iterator it2 = e0.iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                Object next = it2.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    TK.s();
                    throw null;
                }
                String obj2 = AbstractC1564Pa2.u0((String) next).toString();
                if (AbstractC2396Xa2.p(obj2)) {
                    it = it2;
                    str6 = str9;
                } else {
                    C3577dT0 b = C6534pH1.b(AbstractC7285sI.b, obj2);
                    if (b != null) {
                        str7 = AT0.i("<", ((String) ((C3076bT0) b.a()).get(1)).toLowerCase(Locale.ROOT), " id=", AbstractC1564Pa2.s0((String) ((C3076bT0) b.a()).get(2)).toString(), ">");
                        it = it2;
                        str6 = str9;
                    } else {
                        C3577dT0 b2 = C6534pH1.b(AbstractC7285sI.c, obj2);
                        if (b2 != null) {
                            it = it2;
                            str6 = str9;
                            String str13 = (String) SK.M(AbstractC1564Pa2.e0(AbstractC1564Pa2.s0((String) ((C3076bT0) b2.a()).get(2)).toString(), new String[]{" "}));
                            if (str13 == null) {
                                str13 = "";
                            }
                            if (str13.length() > 0) {
                                str7 = AT0.i("<", ((String) ((C3076bT0) b2.a()).get(1)).toLowerCase(Locale.ROOT), " .", str13, ">");
                            }
                        } else {
                            it = it2;
                            str6 = str9;
                        }
                        C3577dT0 b3 = C6534pH1.b(AbstractC7285sI.a, obj2);
                        if (b3 != null) {
                            str7 = AbstractC1815Rl1.g("<", ((String) ((C3076bT0) b3.a()).get(1)).toLowerCase(Locale.ROOT), ">");
                        } else {
                            C3577dT0 b4 = C6534pH1.b(AbstractC7285sI.d, obj2);
                            if (b4 != null) {
                                str7 = "function " + ((C3076bT0) b4.a()).get(1) + "()";
                            } else {
                                C3577dT0 b5 = C6534pH1.b(AbstractC7285sI.e, obj2);
                                if (b5 != null) {
                                    str7 = ((C3076bT0) b5.a()).get(1) + " = (…) =>";
                                } else {
                                    C3577dT0 b6 = C6534pH1.b(AbstractC7285sI.f, obj2);
                                    if (b6 != null) {
                                        str7 = ((C3076bT0) b6.a()).get(1) + " " + ((C3076bT0) b6.a()).get(2);
                                    } else {
                                        C3577dT0 b7 = C6534pH1.b(AbstractC7285sI.g, obj2);
                                        if (b7 != null) {
                                            String obj3 = AbstractC1564Pa2.s0((String) ((C3076bT0) b7.a()).get(1)).toString();
                                            if (obj3.length() > 0 && obj3.length() <= 80) {
                                                str7 = obj3.concat(" {");
                                            }
                                        }
                                        str7 = null;
                                    }
                                }
                            }
                        }
                    }
                    if (str7 != null) {
                        arrayList.add(new C6786qI(i3, str7));
                    }
                }
                i2 = i3;
                str9 = str6;
                it2 = it;
            }
            str2 = str9;
            boolean z = arrayList.size() > 60;
            int size = e0.size();
            int length = str11.length();
            if (z) {
                int i4 = 59;
                str3 = "success";
                double size2 = arrayList.size() / 59;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                double d = 0.0d;
                str4 = "'";
                while (true) {
                    if (linkedHashSet.size() >= i4) {
                        str5 = str12;
                        break;
                    }
                    str5 = str12;
                    if (d >= arrayList.size()) {
                        break;
                    }
                    linkedHashSet.add(arrayList.get((int) d));
                    d += size2;
                    str12 = str5;
                    i4 = 59;
                }
                linkedHashSet.add(SK.S(arrayList));
                q0 = SK.q0(linkedHashSet);
            } else {
                str4 = "'";
                str5 = str12;
                q0 = arrayList;
                str3 = "success";
            }
            c7035rI = new C7035rI(k, size, length, q0, z);
        }
        int length2 = str11.length();
        StringBuilder sb = new StringBuilder();
        sb.append(c7035rI.a);
        sb.append(" — ");
        sb.append(c7035rI.b);
        sb.append(" lines, ");
        sb.append(c7035rI.c);
        sb.append(" characters\n");
        List<C6786qI> list = c7035rI.d;
        if (list.isEmpty()) {
            sb.append("(koi landmark nahi mila — poori file chhoti hai ya plain text hai)\n");
        } else {
            for (C6786qI c6786qI : list) {
                sb.append("  ");
                sb.append(AbstractC1564Pa2.U(String.valueOf(c6786qI.a), 5, ' '));
                sb.append("  ");
                sb.append(c6786qI.b);
                sb.append('\n');
            }
            if (c7035rI.e) {
                sb.append("  … (aur bhi landmark hain — LINES <from> <to> se beech ka hissa padho)\n");
            }
        }
        String sb2 = sb.toString();
        String p02 = AbstractC1564Pa2.p0(2500, str11);
        StringBuilder o3 = AbstractC8195vw.o(str4, str, str5, k, " badi file hai (");
        AbstractC8195vw.t(length2, " characters), isliye poori nahi bheji.\n\n", sb2, "\nSHURU KA HISSA:\n", o3);
        return AbstractC8195vw.s(str3, str2, AbstractC6454oy.g(o3, p02, "\n\n(Aur chahiye to `read_website_code` ko 'from' aur 'to' line number ke saath dobara chalao.)"), true);
    }
}
