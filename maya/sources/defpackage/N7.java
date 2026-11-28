package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class N7 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ O7 O;
    public final /* synthetic */ QG1 P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ SG1 S;
    public final /* synthetic */ InterfaceC1974Sz0 T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ int X;
    public final /* synthetic */ JSONObject Y;
    public final /* synthetic */ QG1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N7(O7 o7, QG1 qg1, String str, boolean z, SG1 sg1, OL ol, boolean z2, boolean z3, boolean z4, int i, JSONObject jSONObject, QG1 qg12) {
        super(3);
        this.O = o7;
        this.P = qg1;
        this.Q = str;
        this.R = z;
        this.S = sg1;
        this.T = ol;
        this.U = z2;
        this.V = z3;
        this.W = z4;
        this.X = i;
        this.Y = jSONObject;
        this.Z = qg12;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x063d  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0709  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x05c1  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x05e0  */
    @Override // defpackage.InterfaceC1063Kf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, Object obj2, Object obj3) {
        boolean z;
        String str;
        AbstractC8320wQ2 abstractC8320wQ2;
        Object obj4;
        Long valueOf;
        boolean z2;
        boolean z3;
        AbstractC8320wQ2 abstractC8320wQ22;
        boolean z4;
        AbstractC8320wQ2 abstractC8320wQ23;
        O7 o7;
        boolean z5;
        AbstractC8320wQ2 abstractC8320wQ24;
        Integer num;
        int i;
        Long valueOf2;
        AbstractC8320wQ2 abstractC8320wQ25;
        O7 o72;
        char charAt;
        String str2;
        AbstractC8320wQ2 abstractC8320wQ26;
        AbstractC8320wQ2 abstractC8320wQ27;
        Integer num2;
        String str3;
        boolean z6;
        boolean z7;
        H7 h7;
        boolean z8;
        InterfaceC1024Jv1 interfaceC1024Jv1;
        Object rk1;
        int intValue = ((Number) obj).intValue();
        String str4 = (String) obj2;
        AbstractC8828yS2 i2 = this.O.e != null ? AS2.i(str4, intValue, ((Boolean) obj3).booleanValue()) : null;
        boolean z9 = false;
        if (i2 != null) {
            if (i2.equals(C6198nw1.a)) {
                QG1 qg1 = this.P;
                if (qg1.N) {
                    h7 = new H7(EnumC5044jK0.W, AbstractC5894mj.i("plan: a freshly minted bearer was refused too (HTTP ", intValue, ")"), null, intValue, AbstractC1564Pa2.p0(600, str4), new C2479Xv1("unauthenticated"), 4);
                    return h7;
                }
                qg1.N = true;
                InterfaceC1024Jv1 interfaceC1024Jv12 = this.O.e;
                if (interfaceC1024Jv12 != null) {
                    ((C1543Ov1) interfaceC1024Jv12).g(this.Q);
                }
                this.O.h.l("AGENTIC plan bearer refused (HTTP " + intValue + ") - minting a new one, once");
                return null;
            }
            if (i2 instanceof C6698pw1) {
                if (this.R) {
                    try {
                        rk1 = new JSONObject(str4).optString("reason");
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    if (rk1 instanceof RK1) {
                        rk1 = "";
                    }
                    String str5 = (String) rk1;
                    EnumC5044jK0 enumC5044jK0 = EnumC5044jK0.e0;
                    if (str5.length() == 0) {
                        str5 = "-";
                    }
                    h7 = new H7(enumC5044jK0, "speculative call: plan busy reason=" + ((Object) str5) + " - not waited for", null, intValue, AbstractC1564Pa2.p0(600, str4), new C1959Sv1(((C6698pw1) i2).a), 4);
                } else {
                    SG1 sg1 = this.S;
                    int i3 = sg1.N;
                    if (i3 < 2) {
                        sg1.N = i3 + 1;
                        C6698pw1 c6698pw1 = (C6698pw1) i2;
                        this.O.h.l(AbstractC6454oy.e(intValue, BU2.l(c6698pw1.a, 1, 8), "AGENTIC plan busy (HTTP ", ") - waiting ", "s as asked, then sending again"));
                        O7 o73 = this.O;
                        int i4 = c6698pw1.a;
                        InterfaceC1974Sz0 interfaceC1974Sz0 = this.T;
                        o73.getClass();
                        long l = (BU2.l(i4, 1, 8) * 1000) + System.currentTimeMillis();
                        while (true) {
                            if (System.currentTimeMillis() >= l) {
                                if (interfaceC1974Sz0 != null && !interfaceC1974Sz0.c()) {
                                    z9 = true;
                                }
                                z9 = !z9;
                            } else {
                                if (interfaceC1974Sz0 != null && !interfaceC1974Sz0.c()) {
                                    break;
                                }
                                try {
                                    Thread.sleep(200L);
                                } catch (InterruptedException unused) {
                                    Thread.currentThread().interrupt();
                                }
                            }
                        }
                        if (!z9) {
                            return new H7(EnumC5044jK0.W, "cancelled while the plan was busy", null, 0, null, null, 60);
                        }
                        return null;
                    }
                    h7 = new H7(EnumC5044jK0.e0, AbstractC5894mj.i("plan still busy after ", i3, " wait(s)"), null, intValue, AbstractC1564Pa2.p0(600, str4), new C1959Sv1(((C6698pw1) i2).a), 4);
                }
            } else {
                if (!(i2 instanceof C6448ow1)) {
                    throw new RuntimeException();
                }
                C6448ow1 c6448ow1 = (C6448ow1) i2;
                AbstractC6829qS2 abstractC6829qS2 = c6448ow1.b;
                if (abstractC6829qS2 != null && (interfaceC1024Jv1 = this.O.e) != null) {
                    ((C1543Ov1) interfaceC1024Jv1).m(abstractC6829qS2);
                }
                InterfaceC0543Ff0 interfaceC0543Ff0 = this.O.h;
                String str6 = c6448ow1.c;
                EnumC5044jK0 enumC5044jK02 = c6448ow1.a;
                String i5 = O7.i(c6448ow1.b);
                StringBuilder q = AbstractC5894mj.q("AGENTIC plan refused word=", intValue, str6, " http=", " fault=");
                q.append(enumC5044jK02);
                q.append(i5);
                interfaceC0543Ff0.l(q.toString());
                h7 = new H7(c6448ow1.a, AbstractC8195vw.j("plan: ", c6448ow1.c, " (HTTP ", intValue, ")"), null, intValue, AbstractC1564Pa2.p0(600, str4), c6448ow1.b, 4);
            }
            return h7;
        }
        if (this.U && intValue == 400 && AbstractC1564Pa2.x(str4, "temperature", true)) {
            this.O.o.c = true;
        } else if (this.V && intValue == 400 && AbstractC1564Pa2.x(str4, "stream_options", true)) {
            this.O.o.g = true;
            O7 o74 = this.O;
            o74.h.l("AGENTIC llm stream_options refused (HTTP " + intValue + ") - sending again without it, kept for " + o74.b);
        } else {
            if (!this.O.o.h && (intValue == 400 || intValue == 422)) {
                List list = O7.q;
                String lowerCase = str4.toLowerCase(Locale.ROOT);
                List list2 = O7.q;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (AbstractC1564Pa2.x(lowerCase, (String) it.next(), false)) {
                            z8 = true;
                            break;
                        }
                    }
                }
                z8 = false;
                if (z8) {
                    this.O.o.h = true;
                    O7 o75 = this.O;
                    o75.h.l("AGENTIC llm user messages in a row refused (HTTP " + intValue + ") - sending again with them joined, kept for " + o75.b);
                }
            }
            if (this.W && ((intValue == 400 || intValue == 422) && (AbstractC1564Pa2.x(str4, "reasoning", true) || AbstractC1564Pa2.x(str4, "thinking", true)))) {
                this.O.o.a = true;
                O7 o76 = this.O;
                o76.h.l("AGENTIC llm no-thinking field refused (HTTP " + intValue + ") - sending again without it, kept for " + o76.b);
            } else {
                O7 o77 = this.O;
                int i6 = this.X;
                o77.getClass();
                int[] iArr = AbstractC8665xo1.a;
                AbstractC8320wQ2 abstractC8320wQ28 = C8415wo1.a;
                AbstractC8320wQ2 abstractC8320wQ29 = C8415wo1.c;
                AbstractC8320wQ2 abstractC8320wQ210 = C8415wo1.b;
                if (intValue == 400 || intValue == 402 || intValue == 413 || intValue == 422 || intValue == 429) {
                    String lowerCase2 = str4.toLowerCase(Locale.ROOT);
                    List list3 = AbstractC8665xo1.c;
                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                        Iterator it2 = list3.iterator();
                        while (it2.hasNext()) {
                            if (AbstractC1564Pa2.x(lowerCase2, (String) it2.next(), false)) {
                                z = true;
                                break;
                            }
                        }
                    }
                    z = false;
                    if (intValue == 429) {
                        abstractC8320wQ24 = z ? abstractC8320wQ210 : abstractC8320wQ28;
                        str = str4;
                        abstractC8320wQ23 = abstractC8320wQ210;
                        abstractC8320wQ22 = abstractC8320wQ28;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        int i7 = 0;
                        while (i7 < lowerCase2.length()) {
                            char charAt2 = lowerCase2.charAt(i7);
                            if ('0' > charAt2 || charAt2 >= ':') {
                                i7++;
                                abstractC8320wQ28 = abstractC8320wQ28;
                                str4 = str4;
                                abstractC8320wQ29 = abstractC8320wQ29;
                            } else {
                                int i8 = i7;
                                long j = 0;
                                while (i8 < lowerCase2.length() && '0' <= (charAt = lowerCase2.charAt(i8)) && charAt < ':') {
                                    if (i8 - i7 < 9) {
                                        str2 = str4;
                                        abstractC8320wQ26 = abstractC8320wQ28;
                                        abstractC8320wQ27 = abstractC8320wQ29;
                                        j = (j * 10) + (lowerCase2.charAt(i8) - '0');
                                    } else {
                                        str2 = str4;
                                        abstractC8320wQ26 = abstractC8320wQ28;
                                        abstractC8320wQ27 = abstractC8320wQ29;
                                    }
                                    i8++;
                                    abstractC8320wQ28 = abstractC8320wQ26;
                                    str4 = str2;
                                    abstractC8320wQ29 = abstractC8320wQ27;
                                }
                                String str7 = str4;
                                AbstractC8320wQ2 abstractC8320wQ211 = abstractC8320wQ28;
                                AbstractC8320wQ2 abstractC8320wQ212 = abstractC8320wQ29;
                                long j2 = j;
                                if (i8 - i7 <= 9) {
                                    arrayList.add(new C7915uo1(j2, i7, i8));
                                }
                                abstractC8320wQ28 = abstractC8320wQ211;
                                i7 = i8;
                                str4 = str7;
                                abstractC8320wQ29 = abstractC8320wQ212;
                            }
                        }
                        str = str4;
                        AbstractC8320wQ2 abstractC8320wQ213 = abstractC8320wQ28;
                        abstractC8320wQ2 = abstractC8320wQ29;
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            Object next = it3.next();
                            AbstractC8320wQ2 abstractC8320wQ214 = abstractC8320wQ210;
                            if (((C7915uo1) next).a != intValue) {
                                arrayList2.add(next);
                            }
                            abstractC8320wQ210 = abstractC8320wQ214;
                        }
                        Object obj5 = abstractC8320wQ210;
                        int L = AbstractC1564Pa2.L(lowerCase2, "afford", 0, false, 6);
                        String str8 = " \t\"'`:*([";
                        if (L >= 0) {
                            int i9 = L + 6;
                            while (i9 < lowerCase2.length() && AbstractC1564Pa2.y(" \t\"'`:*([", lowerCase2.charAt(i9))) {
                                i9++;
                            }
                            Iterator it4 = arrayList2.iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    obj4 = null;
                                    break;
                                }
                                obj4 = it4.next();
                                if (((C7915uo1) obj4).b == i9) {
                                    break;
                                }
                            }
                            C7915uo1 c7915uo1 = (C7915uo1) obj4;
                            if (c7915uo1 != null) {
                                valueOf = Long.valueOf(c7915uo1.a);
                                if (valueOf == null) {
                                    long longValue = valueOf.longValue();
                                    if (longValue < 2048) {
                                        abstractC8320wQ24 = abstractC8320wQ213;
                                        abstractC8320wQ22 = abstractC8320wQ24;
                                    } else {
                                        long j3 = longValue / 2;
                                        if (j3 >= 2048) {
                                            longValue = j3;
                                        }
                                        abstractC8320wQ24 = longValue < ((long) i6) ? new C8165vo1((int) longValue) : abstractC8320wQ213;
                                        abstractC8320wQ22 = abstractC8320wQ213;
                                    }
                                    abstractC8320wQ23 = obj5;
                                    o7 = o77;
                                    if (abstractC8320wQ24 instanceof C8165vo1) {
                                        O7 o78 = o7;
                                        C8165vo1 c8165vo1 = (C8165vo1) abstractC8320wQ24;
                                        o78.o.e = c8165vo1.a;
                                        InterfaceC0543Ff0 interfaceC0543Ff02 = o78.h;
                                        int i10 = c8165vo1.a;
                                        String str9 = o78.b;
                                        StringBuilder p = AbstractC5894mj.p(i6, intValue, "AGENTIC llm output cap ", " refused (HTTP ", ") - the server allows ");
                                        p.append(i10);
                                        p.append("; sent again, kept for ");
                                        p.append(str9);
                                        interfaceC0543Ff02.l(p.toString());
                                    } else {
                                        O7 o79 = o7;
                                        if (abstractC8320wQ24.equals(abstractC8320wQ2)) {
                                            if (TX2.b(o79.o.b, "max_tokens")) {
                                                o79.o.b = "max_completion_tokens";
                                            }
                                            if (intValue == 400 || !TX2.b(o79.o.b, "max_tokens")) {
                                                str3 = str;
                                                z6 = false;
                                            } else {
                                                int[] iArr2 = AbstractC8665xo1.a;
                                                str3 = str;
                                                String lowerCase3 = str3.toLowerCase(Locale.ROOT);
                                                z6 = false;
                                                if (AbstractC1564Pa2.x(lowerCase3, "max_tokens", false) || AbstractC1564Pa2.x(lowerCase3, "max_completion_tokens", false) || AbstractC1564Pa2.x(lowerCase3, "unsupported_parameter", false)) {
                                                    o79.o.b = "max_completion_tokens";
                                                    z7 = true;
                                                }
                                            }
                                            z7 = z6;
                                        } else {
                                            if (abstractC8320wQ24.equals(abstractC8320wQ23)) {
                                                int[] iArr3 = AbstractC8665xo1.a;
                                                int i11 = 0;
                                                while (true) {
                                                    if (i11 >= 3) {
                                                        num2 = null;
                                                        break;
                                                    }
                                                    int i12 = iArr3[i11];
                                                    if (i12 < i6) {
                                                        num2 = Integer.valueOf(i12);
                                                        break;
                                                    }
                                                    i11++;
                                                }
                                                if (num2 != null) {
                                                    o79.o.e = num2.intValue();
                                                    InterfaceC0543Ff0 interfaceC0543Ff03 = o79.h;
                                                    String str10 = o79.b;
                                                    StringBuilder p2 = AbstractC5894mj.p(i6, intValue, "AGENTIC llm output cap ", " refused (HTTP ", ") with no limit named - stepping down to ");
                                                    p2.append(num2);
                                                    p2.append(" for ");
                                                    p2.append(str10);
                                                    interfaceC0543Ff03.l(p2.toString());
                                                }
                                            } else {
                                                abstractC8320wQ24.equals(abstractC8320wQ22);
                                            }
                                            if (intValue == 400) {
                                            }
                                            str3 = str;
                                            z6 = false;
                                            z7 = z6;
                                        }
                                        if (!z7) {
                                            return null;
                                        }
                                        List list4 = AbstractC7803uM1.a;
                                        int a = AbstractC7803uM1.a(this.Y, intValue, str3);
                                        if (a == 0) {
                                            if (!this.Z.N && !this.O.o.f) {
                                                int[] iArr4 = AbstractC8665xo1.a;
                                                if ((this.X <= 2048 || 400 > intValue || intValue >= 500 || intValue == 401 || intValue == 402 || intValue == 403 || intValue == 408) ? z6 : true) {
                                                    this.O.o.f = true;
                                                    this.Z.N = true;
                                                    this.O.h.l(AbstractC6454oy.e(this.X, intValue, "AGENTIC llm output cap ", ": HTTP ", " says nothing about it - one try at 2048 before it is believed"));
                                                }
                                            }
                                            C6534pH1 c6534pH1 = EnumC5044jK0.N;
                                            EnumC5044jK0 a2 = NZ2.a(intValue, str3);
                                            this.O.getClass();
                                            h7 = new H7(a2, AT0.d(intValue, "HTTP ", ": ", AbstractC1564Pa2.p0(160, O7.d(str3))), null, intValue, AbstractC1564Pa2.p0(600, str3), null, 36);
                                            return h7;
                                        }
                                        InterfaceC0543Ff0 interfaceC0543Ff04 = this.O.h;
                                        StringBuilder h = AbstractC1815Rl1.h("AGENTIC llm routing preference refused (HTTP ", intValue, ") - sending again at ");
                                        h.append(a != 1 ? a != 2 ? a != 3 ? "null" : "OFF" : "SORT_ONLY" : "FULL");
                                        interfaceC0543Ff04.l(h.toString());
                                        this.O.o.d = a;
                                    }
                                    str3 = str;
                                    z7 = true;
                                    z6 = false;
                                    if (!z7) {
                                    }
                                } else {
                                    List list5 = AbstractC8665xo1.b;
                                    if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                                        Iterator it5 = list5.iterator();
                                        while (true) {
                                            if (!it5.hasNext()) {
                                                z2 = false;
                                                z3 = false;
                                                break;
                                            }
                                            z2 = false;
                                            if (AbstractC1564Pa2.x(lowerCase2, (String) it5.next(), false)) {
                                                z3 = true;
                                                break;
                                            }
                                        }
                                    } else {
                                        z3 = false;
                                        z2 = false;
                                    }
                                    if (z3) {
                                        if (AbstractC1564Pa2.x(lowerCase2, "context length", z2) || AbstractC1564Pa2.x(lowerCase2, "context window", z2)) {
                                            abstractC8320wQ22 = abstractC8320wQ213;
                                            z4 = z;
                                            abstractC8320wQ23 = obj5;
                                            o7 = o77;
                                            z5 = z3;
                                        } else {
                                            Iterator it6 = arrayList2.iterator();
                                            long j4 = -1;
                                            while (it6.hasNext()) {
                                                Iterator it7 = it6;
                                                C7915uo1 c7915uo12 = (C7915uo1) it6.next();
                                                Object obj6 = obj5;
                                                int i13 = c7915uo12.b;
                                                while (true) {
                                                    abstractC8320wQ25 = abstractC8320wQ213;
                                                    if (i13 <= 0 || !AbstractC1564Pa2.y(str8, lowerCase2.charAt(i13 - 1))) {
                                                        break;
                                                    }
                                                    i13--;
                                                    abstractC8320wQ213 = abstractC8320wQ25;
                                                }
                                                String str11 = str8;
                                                String substring = lowerCase2.substring(Math.max(0, i13 - 32), i13);
                                                List list6 = AbstractC8665xo1.d;
                                                if (!(list6 instanceof Collection) || !list6.isEmpty()) {
                                                    Iterator it8 = list6.iterator();
                                                    while (true) {
                                                        if (!it8.hasNext()) {
                                                            break;
                                                        }
                                                        Iterator it9 = it8;
                                                        if (AbstractC2396Xa2.m(substring, (String) it8.next(), false)) {
                                                            int i14 = c7915uo12.c;
                                                            boolean x = AbstractC1564Pa2.x(lowerCase2.substring(i14, Math.min(lowerCase2.length(), i14 + 14)), "exclusive", false);
                                                            long j5 = c7915uo12.a;
                                                            if (x) {
                                                                j5--;
                                                            }
                                                            if (j5 >= 256) {
                                                                o72 = o77;
                                                                if (j5 < i6 && j5 > j4) {
                                                                    j4 = j5;
                                                                }
                                                            }
                                                        } else {
                                                            it8 = it9;
                                                        }
                                                    }
                                                }
                                                o72 = o77;
                                                o77 = o72;
                                                obj5 = obj6;
                                                it6 = it7;
                                                abstractC8320wQ213 = abstractC8320wQ25;
                                                str8 = str11;
                                            }
                                            abstractC8320wQ22 = abstractC8320wQ213;
                                            abstractC8320wQ23 = obj5;
                                            o7 = o77;
                                            int L2 = AbstractC1564Pa2.L(lowerCase2, "range", 0, false, 6);
                                            if (L2 < 0) {
                                                L2 = AbstractC1564Pa2.L(lowerCase2, "between", 0, false, 6);
                                            }
                                            if (L2 >= 0) {
                                                Iterator it10 = arrayList2.iterator();
                                                int i15 = 0;
                                                while (true) {
                                                    if (!it10.hasNext()) {
                                                        i15 = -1;
                                                        break;
                                                    }
                                                    if (((C7915uo1) it10.next()).b >= L2) {
                                                        break;
                                                    }
                                                    i15++;
                                                }
                                                if (i15 >= 0 && (i = i15 + 1) < arrayList2.size()) {
                                                    C7915uo1 c7915uo13 = (C7915uo1) arrayList2.get(i15);
                                                    C7915uo1 c7915uo14 = (C7915uo1) arrayList2.get(i);
                                                    if (c7915uo13.b - L2 <= 48 && c7915uo14.b - c7915uo13.c <= 48) {
                                                        z4 = z;
                                                        z5 = z3;
                                                        if (c7915uo14.a >= c7915uo13.a) {
                                                            c7915uo13 = c7915uo14;
                                                        }
                                                        int i16 = c7915uo13.c;
                                                        boolean x2 = AbstractC1564Pa2.x(lowerCase2.substring(i16, Math.min(lowerCase2.length(), i16 + 14)), "exclusive", false);
                                                        long j6 = c7915uo13.a;
                                                        if (x2) {
                                                            j6--;
                                                        }
                                                        valueOf2 = Long.valueOf(j6);
                                                        if (valueOf2 != null) {
                                                            long longValue2 = valueOf2.longValue();
                                                            if (longValue2 >= 256 && longValue2 < i6 && longValue2 > j4) {
                                                                j4 = longValue2;
                                                            }
                                                        }
                                                        if (j4 > 0) {
                                                            num = Integer.valueOf((int) j4);
                                                            if (num != null) {
                                                                abstractC8320wQ24 = new C8165vo1(num.intValue());
                                                                if (abstractC8320wQ24 instanceof C8165vo1) {
                                                                }
                                                                str3 = str;
                                                                z7 = true;
                                                                z6 = false;
                                                                if (!z7) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            z5 = z3;
                                            z4 = z;
                                            valueOf2 = null;
                                            if (valueOf2 != null) {
                                            }
                                            if (j4 > 0) {
                                            }
                                        }
                                        num = null;
                                        if (num != null) {
                                        }
                                    } else {
                                        abstractC8320wQ22 = abstractC8320wQ213;
                                        z4 = z;
                                        abstractC8320wQ23 = obj5;
                                        o7 = o77;
                                        z5 = z3;
                                    }
                                    if (intValue != 402) {
                                        if (!AbstractC1564Pa2.x(lowerCase2, "unsupported_parameter", false)) {
                                            if (AbstractC1564Pa2.x(lowerCase2, "max_tokens", false)) {
                                                List list7 = AbstractC8665xo1.e;
                                                if (!(list7 instanceof Collection) || !list7.isEmpty()) {
                                                    Iterator it11 = list7.iterator();
                                                    while (it11.hasNext()) {
                                                        if (AbstractC1564Pa2.x(lowerCase2, (String) it11.next(), false)) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        abstractC8320wQ24 = abstractC8320wQ2;
                                        if (abstractC8320wQ24 instanceof C8165vo1) {
                                        }
                                        str3 = str;
                                        z7 = true;
                                        z6 = false;
                                        if (!z7) {
                                        }
                                    }
                                    abstractC8320wQ24 = (z5 || z4) ? abstractC8320wQ23 : abstractC8320wQ22;
                                    if (abstractC8320wQ24 instanceof C8165vo1) {
                                    }
                                    str3 = str;
                                    z7 = true;
                                    z6 = false;
                                    if (!z7) {
                                    }
                                }
                            }
                        }
                        valueOf = null;
                        if (valueOf == null) {
                        }
                    }
                } else {
                    str = str4;
                    abstractC8320wQ23 = abstractC8320wQ210;
                    abstractC8320wQ24 = abstractC8320wQ28;
                    abstractC8320wQ22 = abstractC8320wQ24;
                }
                abstractC8320wQ2 = abstractC8320wQ29;
                o7 = o77;
                if (abstractC8320wQ24 instanceof C8165vo1) {
                }
                str3 = str;
                z7 = true;
                z6 = false;
                if (!z7) {
                }
            }
        }
        return null;
    }
}
