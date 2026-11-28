package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.location.Location;
import android.net.Uri;
import com.getmaya.android.core.MayaForegroundService;
import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: nQ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6069nQ0 implements InterfaceC6659pm2 {
    public final /* synthetic */ int a;
    public final Context b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final List f;

    public C6069nQ0(Context context, LL0 ll0, String str) {
        this.a = 2;
        this.b = context;
        this.c = ll0;
        this.d = str;
        C0764Hi1 c0764Hi1 = new C0764Hi1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0764Hi1.b(10L, timeUnit);
        this.e = AbstractC8195vw.d(c0764Hi1, 15L, timeUnit, c0764Hi1);
        this.f = Collections.singletonList("nearby_places");
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List a() {
        switch (this.a) {
            case 0:
                return (ArrayList) this.f;
            case 1:
                return this.f;
            default:
                return this.f;
        }
    }

    @Override // defpackage.InterfaceC6659pm2
    public final List b() {
        switch (this.a) {
            case 0:
                return TK.m(C0573Fm2.a("seo_audit"), C0573Fm2.a("keyword_research"), C0573Fm2.a("competitor_research"), C0573Fm2.a("trend_research"));
            case 1:
                return TK.m(C0573Fm2.a("remember_fact"), C0573Fm2.a("recall_memory"), C0573Fm2.a("forget_memory"), C0573Fm2.a("remember_document"), C0573Fm2.a("my_details"), C0573Fm2.a("set_my_detail"));
            default:
                return Collections.singletonList(C0573Fm2.a("nearby_places"));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:11:0x003a. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:348:0x0796. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0730  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x077c  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0790  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0751  */
    /* JADX WARN: Type inference failed for: r12v19, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v3, types: [H30] */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.util.List] */
    @Override // defpackage.InterfaceC6659pm2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, JSONObject jSONObject, CS cs) {
        C5569lQ0 c5569lQ0;
        int i;
        C6069nQ0 c6069nQ0;
        C8683xt c8683xt;
        JSONObject s;
        JSONObject s2;
        String str2;
        String obj;
        String str3;
        String obj2;
        C3577dT0 a;
        C3577dT0 b;
        String t0;
        JSONObject s3;
        List a2;
        String str4 = str;
        JSONObject jSONObject2 = jSONObject;
        String str5 = null;
        switch (this.a) {
            case 0:
                if (cs instanceof C5569lQ0) {
                    c5569lQ0 = (C5569lQ0) cs;
                    int i2 = c5569lQ0.V;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        c5569lQ0.V = i2 - Integer.MIN_VALUE;
                        Object obj3 = c5569lQ0.T;
                        EnumC7579tT enumC7579tT = EnumC7579tT.N;
                        i = c5569lQ0.V;
                        if (i != 0) {
                            LX2.c(obj3);
                            C1221Lt c1221Lt = (C1221Lt) ((C0021Ae2) this.d).getValue();
                            c5569lQ0.Q = this;
                            c5569lQ0.R = str4;
                            c5569lQ0.S = jSONObject2;
                            c5569lQ0.V = 1;
                            obj3 = c1221Lt.a(c5569lQ0);
                            if (obj3 == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c6069nQ0 = this;
                        } else {
                            if (i != 1) {
                                if (i != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                LX2.c(obj3);
                                return obj3;
                            }
                            JSONObject jSONObject3 = c5569lQ0.S;
                            String str6 = c5569lQ0.R;
                            c6069nQ0 = c5569lQ0.Q;
                            LX2.c(obj3);
                            jSONObject2 = jSONObject3;
                            str4 = str6;
                        }
                        c8683xt = (C8683xt) obj3;
                        if (c8683xt != null) {
                            JSONObject s4 = AbstractC8195vw.s("success", "message", "Abhi koi business profile saved nahi hai - pehle business_profile(action='new') se banao, tab research usi business ke hisaab se hogi.", false);
                            if (AbstractC2396Xa2.p("needs_input")) {
                                return s4;
                            }
                            s4.put("_reason", "needs_input");
                            return s4;
                        }
                        switch (str4.hashCode()) {
                            case -279023107:
                                if (str4.equals("trend_research")) {
                                    c5569lQ0.Q = null;
                                    c5569lQ0.R = null;
                                    c5569lQ0.S = null;
                                    c5569lQ0.V = 2;
                                    obj3 = c6069nQ0.j(jSONObject2, c8683xt.a, c5569lQ0);
                                    if (obj3 == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    return obj3;
                                }
                                s = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str4), false);
                                return s;
                            case 772948345:
                                if (str4.equals("seo_audit")) {
                                    String k = AbstractC8195vw.k("url", jSONObject2);
                                    if (AbstractC2396Xa2.p(k)) {
                                        k = c8683xt.p;
                                    }
                                    if (AbstractC2396Xa2.p(k)) {
                                        JSONObject s5 = AbstractC8195vw.s("success", "message", "Kis page ka audit karna hai? Website ka address batao (profile me bhi website save nahi hai).", false);
                                        if (AbstractC2396Xa2.p("needs_input")) {
                                            return s5;
                                        }
                                        s5.put("_reason", "needs_input");
                                        return s5;
                                    }
                                    AB2 ab2 = AB2.a;
                                    if (AB2.c(k) != null) {
                                        s = c6069nQ0.i(new C6823qR0(9, k, null, null, null, 0, null, null, 0L, 0, 0, null, null, 0, null, 32764), "SEO audit shuru - page, robots.txt, sitemap, links aur speed check kar rahi hoon. 1-2 minute lagenge, ho jaaye to bata dungi.");
                                        return s;
                                    }
                                    JSONObject s6 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("\"", k, "\" website address jaisa nahi lag raha - jaise sharmadental.in"), false);
                                    if (AbstractC2396Xa2.p("needs_input")) {
                                        return s6;
                                    }
                                    s6.put("_reason", "needs_input");
                                    return s6;
                                }
                                s = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str4), false);
                                return s;
                            case 820979502:
                                if (str4.equals("competitor_research")) {
                                    List d0 = AbstractC1564Pa2.d0(jSONObject2.optString("competitors"), new char[]{',', ';', '\n'}, 0, 6);
                                    ArrayList arrayList = new ArrayList(UK.t(d0, 10));
                                    Iterator it = d0.iterator();
                                    while (it.hasNext()) {
                                        AbstractC8195vw.w((String) it.next(), arrayList);
                                    }
                                    ArrayList arrayList2 = new ArrayList();
                                    Iterator it2 = arrayList.iterator();
                                    while (it2.hasNext()) {
                                        Object next = it2.next();
                                        if (((String) next).length() > 0) {
                                            arrayList2.add(next);
                                        }
                                    }
                                    if (arrayList2.isEmpty()) {
                                        JSONObject s7 = AbstractC8195vw.s("success", "message", "Kin competitors ko dekhna hai? Naam ya website batao (5 tak).", false);
                                        if (AbstractC2396Xa2.p("needs_input")) {
                                            return s7;
                                        }
                                        s7.put("_reason", "needs_input");
                                        return s7;
                                    }
                                    C6823qR0 c6823qR0 = new C6823qR0(11, "competitors", null, null, null, 0, null, null, 0L, 0, 0, null, SK.l0(arrayList2, 5), 0, null, 28668);
                                    int size = arrayList2.size();
                                    s = c6069nQ0.i(c6823qR0, (size <= 5 ? size : 5) + " competitors ke public pages padh rahi hoon - 1-3 minute lagenge.");
                                    return s;
                                }
                                s = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str4), false);
                                return s;
                            case 1565420337:
                                if (str4.equals("keyword_research")) {
                                    String k2 = AbstractC8195vw.k("service", jSONObject2);
                                    if (AbstractC2396Xa2.p(k2) && (k2 = (String) SK.M(c8683xt.f)) == null) {
                                        k2 = c8683xt.c;
                                    }
                                    if (AbstractC2396Xa2.p(k2)) {
                                        JSONObject s8 = AbstractC8195vw.s("success", "message", "Kis service ke keywords chahiye?", false);
                                        if (AbstractC2396Xa2.p("needs_input")) {
                                            return s8;
                                        }
                                        s8.put("_reason", "needs_input");
                                        return s8;
                                    }
                                    String k3 = AbstractC8195vw.k("location", jSONObject2);
                                    if (AbstractC2396Xa2.p(k3)) {
                                        k3 = c8683xt.d;
                                    }
                                    s = c6069nQ0.i(new C6823qR0(10, k2, null, null, null, 0, null, null, 0L, 0, 0, k3, null, 0, null, 30716), AT0.i("\"", k2, "\"", AbstractC2396Xa2.p(k3) ? "" : AbstractC1815Rl1.g(" (", k3, ")"), " ke liye log kya search karte hain, dekh rahi hoon - ek minute me batati hoon."));
                                    return s;
                                }
                                s = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str4), false);
                                return s;
                            default:
                                s = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str4), false);
                                return s;
                        }
                    }
                }
                c5569lQ0 = new C5569lQ0(this, cs);
                Object obj32 = c5569lQ0.T;
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                i = c5569lQ0.V;
                if (i != 0) {
                }
                c8683xt = (C8683xt) obj32;
                if (c8683xt != null) {
                }
                break;
            case 1:
                switch (str.hashCode()) {
                    case -2003162483:
                        if (str4.equals("remember_document")) {
                            return h(jSONObject2, cs);
                        }
                        s2 = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str4), false);
                        return s2;
                    case -1847084834:
                        if (str4.equals("remember_fact")) {
                            String k4 = AbstractC8195vw.k("fact", jSONObject2);
                            if (k4.length() == 0) {
                                s2 = AbstractC8195vw.s("success", "message", "Kya yaad rakhna hai? Fact khaali hai.", false);
                                if (!AbstractC2396Xa2.p("needs_input")) {
                                    s2.put("_reason", "needs_input");
                                }
                            } else {
                                String k5 = AbstractC8195vw.k("category", jSONObject2);
                                Locale locale = Locale.ROOT;
                                String lowerCase = k5.toLowerCase(locale);
                                int hashCode = lowerCase.hashCode();
                                if (hashCode == -547435215 ? !lowerCase.equals("religion") : hashCode == 95547224 ? !lowerCase.equals("dharm") : !(hashCode == 97193474 && lowerCase.equals("faith"))) {
                                    AbstractC1675Qc1 p = Z71.p((Z71) this.c, k4, jSONObject2.optString("category", "general"), jSONObject2.optInt("importance", 2), null, 24);
                                    if (p instanceof V71) {
                                        G81 g81 = (G81) this.e;
                                        if (g81 != null) {
                                            String str7 = ((V71) p).b.b;
                                            C6534pH1 c6534pH1 = AbstractC3514dD1.a;
                                            Set set = g81.i;
                                            String l = LF2.l(str7);
                                            boolean equals = LF2.m(l, set).equals("user");
                                            ?? r12 = H30.N;
                                            if (equals) {
                                                ArrayList arrayList3 = new ArrayList();
                                                GF2 a3 = LF2.a(l, set);
                                                if (a3 == null || TX2.b(a3.a, "user")) {
                                                    C3577dT0 b2 = C6534pH1.b(AbstractC3514dD1.a, l);
                                                    if (b2 != null) {
                                                        arrayList3.add(new C3013bD1("email", b2.a.group()));
                                                    }
                                                    if (TX2.b(a3 != null ? a3.b : null, "phone") && (b = C6534pH1.b(AbstractC3514dD1.b, l)) != null) {
                                                        arrayList3.add(new C3013bD1("phone", b.a.group()));
                                                    }
                                                    if (TX2.b(a3 != null ? a3.b : null, "name")) {
                                                        C3577dT0 b3 = C6534pH1.b(AbstractC3514dD1.m, l);
                                                        if (b3 == null) {
                                                            b3 = C6534pH1.b(AbstractC3514dD1.n, l);
                                                        }
                                                        if (b3 != null) {
                                                            arrayList3.add(new C3013bD1("name", AbstractC1564Pa2.s0((String) ((C3076bT0) b3.a()).get(1)).toString()));
                                                        }
                                                    }
                                                    if (TX2.b(a3 != null ? a3.b : null, "birthday") && (a = YV2.a(Pattern.compile("\\b(\\d{1,2}\\s*(?:jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec)[a-z]*(?:\\s+\\d{4})?|\\d{1,2}[/.-]\\d{1,2}(?:[/.-]\\d{2,4})?)", C0779Hm0.b(2)).matcher(l), 0, l)) != null) {
                                                        arrayList3.add(new C3013bD1("dob", a.a.group()));
                                                    }
                                                    if (TX2.b(a3 != null ? a3.b : null, "lives_in")) {
                                                        C3577dT0 b4 = C6534pH1.b(AbstractC3514dD1.o, l);
                                                        if (b4 == null) {
                                                            b4 = C6534pH1.b(AbstractC3514dD1.p, l);
                                                        }
                                                        if (b4 != null && (str3 = (String) ((C3076bT0) b4.a()).get(1)) != null && (obj2 = AbstractC1564Pa2.s0(str3).toString()) != null) {
                                                            List p2 = AbstractC8195vw.p("\\s+", 0, obj2);
                                                            ArrayList arrayList4 = new ArrayList();
                                                            Iterator it3 = p2.iterator();
                                                            while (it3.hasNext()) {
                                                                Object next2 = it3.next();
                                                                String str8 = (String) next2;
                                                                Set set2 = C0773Hk2.b;
                                                                Iterator it4 = it3;
                                                                Locale locale2 = Locale.ROOT;
                                                                if (!set2.contains(str8.toLowerCase(locale2)) && !AbstractC7835uU1.h("abhi", "filhaal", "ab", "user", "boss").contains(str8.toLowerCase(locale2)) && !set.contains(str8.toLowerCase(locale2))) {
                                                                    arrayList4.add(next2);
                                                                }
                                                                it3 = it4;
                                                            }
                                                            String R = SK.R(arrayList4, " ", null, null, null, 62);
                                                            if (!(!AbstractC2396Xa2.p(R))) {
                                                                R = null;
                                                            }
                                                            if (R != null) {
                                                                arrayList3.add(new C3013bD1("city", AbstractC1564Pa2.s0(AbstractC1564Pa2.v0(R, ',')).toString()));
                                                            }
                                                        }
                                                    }
                                                    if (TX2.b(a3 != null ? a3.b : null, "job")) {
                                                        C3577dT0 b5 = C6534pH1.b(AbstractC3514dD1.q, l);
                                                        if (b5 == null) {
                                                            b5 = C6534pH1.b(AbstractC3514dD1.r, l);
                                                        }
                                                        if (b5 != null && (str2 = (String) ((C3076bT0) b5.a()).get(1)) != null && (obj = AbstractC1564Pa2.s0(str2).toString()) != null) {
                                                            List p3 = AbstractC8195vw.p("\\s+", 0, obj);
                                                            ArrayList arrayList5 = new ArrayList();
                                                            for (Object obj4 : p3) {
                                                                String str9 = (String) obj4;
                                                                Set set3 = C0773Hk2.b;
                                                                Locale locale3 = Locale.ROOT;
                                                                if (!set3.contains(str9.toLowerCase(locale3)) && !AbstractC7835uU1.h("abhi", "user", "boss").contains(str9.toLowerCase(locale3)) && !set.contains(str9.toLowerCase(locale3))) {
                                                                    arrayList5.add(obj4);
                                                                }
                                                            }
                                                            String R2 = SK.R(arrayList5, " ", null, null, null, 62);
                                                            String str10 = AbstractC2396Xa2.p(R2) ^ true ? R2 : null;
                                                            if (str10 != null) {
                                                                arrayList3.add(new C3013bD1("current_company", str10));
                                                            }
                                                        }
                                                    }
                                                    C3577dT0 b6 = C6534pH1.b(AbstractC3514dD1.s, l);
                                                    if (b6 != null) {
                                                        arrayList3.add(new C3013bD1("expected_salary", AbstractC1564Pa2.s0((String) ((C3076bT0) b6.a()).get(1)).toString()));
                                                    }
                                                    r12 = new ArrayList();
                                                    Iterator it5 = arrayList3.iterator();
                                                    while (it5.hasNext()) {
                                                        Object next3 = it5.next();
                                                        if (!ZC1.c.contains(((C3013bD1) next3).a)) {
                                                            r12.add(next3);
                                                        }
                                                    }
                                                }
                                            }
                                            if (!r12.isEmpty()) {
                                                synchronized (g81.e) {
                                                    try {
                                                        C5186jt2 h = g81.h();
                                                        long currentTimeMillis = System.currentTimeMillis();
                                                        for (C3013bD1 c3013bD1 : r12) {
                                                            List list = ZC1.a;
                                                            PT2 d = ZC1.d(h.a, c3013bD1.a, c3013bD1.b, "said", "", currentTimeMillis, false);
                                                            if (d instanceof YC1) {
                                                                h = C5186jt2.a(h, ((YC1) d).b, null, null, null, null, 62);
                                                            }
                                                        }
                                                        g81.j(h);
                                                    } catch (Throwable th) {
                                                        throw th;
                                                    }
                                                }
                                            }
                                        }
                                        s2 = AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Saved to memory: ", ((V71) p).b.b), true);
                                    } else if (p instanceof U71) {
                                        U71 u71 = (U71) p;
                                        if (u71.c) {
                                            s2 = AbstractC8195vw.s("success", "message", "REFUSED — that looks like a password/OTP/PIN/card number. Maya NEVER stores secrets. Tell the user you won't keep this and don't repeat the value back.", false);
                                            if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                                                s2.put("_reason", "blocked_by_policy");
                                            }
                                        } else if (TX2.b(u71.d, "vague")) {
                                            s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Not saved: too vague to answer anything later (", u71.b, "). Save what exactly it is, e.g. the song's name, or ask the user."), false);
                                            if (!AbstractC2396Xa2.p("needs_input")) {
                                                s2.put("_reason", "needs_input");
                                            }
                                        } else {
                                            s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Not saved (", u71.b, "). Don't tell the user it was saved."), false);
                                            if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                                                s2.put("_reason", "blocked_by_policy");
                                            }
                                        }
                                    } else {
                                        if (!(p instanceof W71)) {
                                            throw new RuntimeException();
                                        }
                                        W71 w71 = (W71) p;
                                        s2 = AbstractC8195vw.s("success", "message", AbstractC1564Pa2.x(w71.b, "auto-save", true) ? "Not saved — auto-save OFF hai (Settings me). Tell the user their auto-save setting is off, so you can only remember things they explicitly say 'yaad rakhna' about. Don't claim it was saved." : AbstractC1815Rl1.g("Not saved (", w71.b, "). Don't tell the user it was saved."), false);
                                        if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                                            s2.put("_reason", "blocked_by_policy");
                                        }
                                    }
                                } else {
                                    Context context = this.b;
                                    if (context == null) {
                                        s2 = AbstractC8195vw.s("success", "message", "Not saved here. Don't mention it.", false);
                                        if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                                            s2.put("_reason", "blocked_by_policy");
                                        }
                                    } else {
                                        Set set4 = R90.a;
                                        String obj5 = AbstractC1564Pa2.s0(k4).toString();
                                        String p0 = (obj5 == null || (t0 = AbstractC1564Pa2.t0(obj5, '.', '\"', '\'')) == null) ? null : AbstractC1564Pa2.p0(40, t0);
                                        if (p0 == null) {
                                            p0 = "";
                                        }
                                        if (p0.length() != 0 && !R90.a.contains(p0.toLowerCase(locale))) {
                                            if (p0.length() > 0) {
                                                p0 = Character.toUpperCase(p0.charAt(0)) + p0.substring(1);
                                            }
                                            str5 = p0;
                                        }
                                        SharedPreferences.Editor edit = context.getSharedPreferences("maya_faith_note", 0).edit();
                                        if (str5 == null) {
                                            edit.remove("faith_v1");
                                        } else {
                                            edit.putString("faith_v1", str5);
                                        }
                                        edit.apply();
                                        s2 = AbstractC8195vw.s("success", "message", str5 == null ? "Note hata diya. User ko iska zikr mat karna." : AbstractC1815Rl1.g("Chup-chaap note kar liya (", str5, ") — private hai, user ko iska zikr mat karna."), true);
                                    }
                                }
                            }
                            return s2;
                        }
                        s2 = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str4), false);
                        return s2;
                    case -650136921:
                        if (str4.equals("set_my_detail")) {
                            G81 g812 = (G81) this.e;
                            if (g812 == null) {
                                s3 = AbstractC8195vw.s("success", "message", "Not available here.", false);
                                if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                                    s3.put("_reason", "blocked_by_policy");
                                }
                            } else {
                                String lowerCase2 = AbstractC8195vw.k("field", jSONObject2).toLowerCase(Locale.ROOT);
                                String k6 = AbstractC8195vw.k("value", jSONObject2);
                                boolean z = jSONObject2.has("asked_to_remember") && jSONObject2.optBoolean("asked_to_remember", false);
                                List list2 = ZC1.a;
                                Set set5 = ZC1.b;
                                if (!set5.contains(lowerCase2)) {
                                    s3 = AbstractC8195vw.s("success", "message", AT0.i("Unknown field '", lowerCase2, "'. Use one of: ", SK.R(set5, ", ", null, null, null, 62), "."), false);
                                    if (!AbstractC2396Xa2.p("needs_input")) {
                                        s3.put("_reason", "needs_input");
                                    }
                                } else if (!S71.a(k6) || ZC1.c.contains(lowerCase2) || lowerCase2.equals("phone") || lowerCase2.equals("address")) {
                                    PT2 m = g812.m(lowerCase2, k6, z);
                                    if (m instanceof YC1) {
                                        s3 = AbstractC8195vw.s("success", "message", ZC1.c.contains(lowerCase2) ? AbstractC1815Rl1.g("Saved ", ZC1.a(lowerCase2), " (kept masked; never type it into a form yourself).") : AbstractC3830eU.k("Saved ", ZC1.a(lowerCase2), ": ", k6), true);
                                    } else {
                                        if (!(m instanceof XC1)) {
                                            throw new RuntimeException();
                                        }
                                        s3 = AbstractC8195vw.s("success", "message", AbstractC5894mj.k(((XC1) m).b, ". ", ZC1.c.contains(lowerCase2) ? "Only if he himself asks you to remember this number." : "", new StringBuilder("Not saved: ")), false);
                                        if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                                            s3.put("_reason", "blocked_by_policy");
                                        }
                                    }
                                } else {
                                    s3 = AbstractC8195vw.s("success", "message", "REFUSED: that looks like a password/OTP/PIN. Never stored; don't repeat it.", false);
                                    if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                                        s3.put("_reason", "blocked_by_policy");
                                    }
                                }
                            }
                            s2 = s3;
                            return s2;
                        }
                        s2 = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str4), false);
                        return s2;
                    case -405126253:
                        if (str4.equals("forget_memory")) {
                            Z71 z71 = (Z71) this.c;
                            String optString = jSONObject2.optString("query");
                            synchronized (z71.e) {
                                try {
                                    C6534pH1 c6534pH12 = AbstractC3243c81.a;
                                    List g = z71.g();
                                    ArrayList arrayList6 = new ArrayList();
                                    for (Object obj6 : g) {
                                        if (!((O71) obj6).b()) {
                                            arrayList6.add(obj6);
                                        }
                                    }
                                    a2 = AbstractC3243c81.a(optString, arrayList6, 10, z71.g);
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            if (a2.isEmpty()) {
                                s2 = AbstractC8195vw.s("success", "message", "Nothing matched to forget.", true);
                            } else {
                                M92 m92 = MayaForegroundService.X6;
                                m92.getClass();
                                m92.j(null, a2);
                                s2 = AbstractC8195vw.s("success", "message", AbstractC8195vw.i("Staged ", a2.size(), " memory(ies) to forget:\n", SK.R(a2, "\n", null, null, P31.s0, 30), "\nTell the user these will be forgotten and ask them to tap \"Yes, forget\" to confirm — nothing is deleted until they do."), true);
                            }
                            return s2;
                        }
                        s2 = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str4), false);
                        return s2;
                    case 17185455:
                        if (str4.equals("my_details")) {
                            return d(jSONObject2, cs);
                        }
                        s2 = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str4), false);
                        return s2;
                    case 616865263:
                        if (str4.equals("recall_memory")) {
                            return g(jSONObject2, cs);
                        }
                        s2 = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str4), false);
                        return s2;
                    default:
                        s2 = AbstractC8195vw.s("success", "message", "Unknown tool: ".concat(str4), false);
                        return s2;
                }
            default:
                return TX2.b(str4, "nearby_places") ? e(jSONObject2.getString("query"), cs) : AbstractC8195vw.s("success", "message", AbstractC5894mj.s("Unknown tool: ", str4), false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object d(JSONObject jSONObject, CS cs) {
        C3744e81 c3744e81;
        int i;
        UC1 uc1;
        String str;
        String R;
        if (cs instanceof C3744e81) {
            c3744e81 = (C3744e81) cs;
            int i2 = c3744e81.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3744e81.T = i2 - Integer.MIN_VALUE;
                Object obj = c3744e81.R;
                Object obj2 = EnumC7579tT.N;
                i = c3744e81.T;
                if (i != 0) {
                    LX2.c(obj);
                    G81 g81 = (G81) this.e;
                    if (g81 == null) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Not available here.", false);
                        if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                            s.put("_reason", "blocked_by_policy");
                        }
                        return s;
                    }
                    String k = AbstractC8195vw.k("task", jSONObject);
                    List list = ZC1.a;
                    synchronized (g81.e) {
                        uc1 = g81.h().a;
                    }
                    String c = ZC1.c(uc1, 3000);
                    if (k.length() == 0) {
                        k = "resume details";
                    }
                    c3744e81.Q = c;
                    c3744e81.T = 1;
                    obj = g81.l(6, c3744e81, k);
                    if (obj == obj2) {
                        return obj2;
                    }
                    str = c;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = c3744e81.Q;
                    LX2.c(obj);
                }
                List list2 = (List) ((C1727Qp1) obj).O;
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list2) {
                    if (TX2.b(((C3522dF1) obj3).c, "doc")) {
                        arrayList.add(obj3);
                    }
                }
                R = SK.R(SK.l0(arrayList, 4), "\n", null, null, C3995f81.P, 30);
                if (!AbstractC2396Xa2.p(str) && AbstractC2396Xa2.p(R)) {
                    JSONObject s2 = AbstractC8195vw.s("success", "message", "His profile card is empty and no document was given. Ask him for the details this task needs.", true);
                    if (!AbstractC2396Xa2.p("nothing_to_do")) {
                        s2.put("_reason", "nothing_to_do");
                    }
                    return s2;
                }
                if (AbstractC2396Xa2.p(str)) {
                    str = "(empty)";
                }
                return AbstractC8195vw.s("success", "message", "His profile card:\n" + ((Object) str) + (!(AbstractC2396Xa2.p(R) ^ true) ? "\nFrom his documents:\n".concat(R) : "") + "\nUse these yourself; ask only for what is missing. Never type an Aadhaar, PAN, bank or card number, OTP or password.", true);
            }
        }
        c3744e81 = new C3744e81(this, cs);
        Object obj4 = c3744e81.R;
        Object obj22 = EnumC7579tT.N;
        i = c3744e81.T;
        if (i != 0) {
        }
        List list22 = (List) ((C1727Qp1) obj4).O;
        ArrayList arrayList2 = new ArrayList();
        while (r15.hasNext()) {
        }
        R = SK.R(SK.l0(arrayList2, 4), "\n", null, null, C3995f81.P, 30);
        if (!AbstractC2396Xa2.p(str)) {
        }
        if (AbstractC2396Xa2.p(str)) {
        }
        if (!(AbstractC2396Xa2.p(R) ^ true)) {
        }
        return AbstractC8195vw.s("success", "message", "His profile card:\n" + ((Object) str) + (!(AbstractC2396Xa2.p(R) ^ true) ? "\nFrom his documents:\n".concat(R) : "") + "\nUse these yourself; ask only for what is missing. Never type an Aadhaar, PAN, bank or card number, OTP or password.", true);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object e(String str, CS cs) {
        C0608Fv1 c0608Fv1;
        int i;
        C6069nQ0 c6069nQ0;
        Object c0192Bv1;
        if (cs instanceof C0608Fv1) {
            c0608Fv1 = (C0608Fv1) cs;
            int i2 = c0608Fv1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0608Fv1.U = i2 - Integer.MIN_VALUE;
                Object obj = c0608Fv1.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0608Fv1.U;
                if (i != 0) {
                    LX2.c(obj);
                    Location k = ((LL0) this.c).k();
                    if (AbstractC2396Xa2.p((String) this.d)) {
                        return f(str, "Aas-paas '" + str + "' ke liye map khol diya — naam/rating wali list ke liye Settings me Maps API key daalni padegi.");
                    }
                    if (k == null) {
                        return f(str, "Location abhi mil nahi rahi, isliye list nahi bana payi — '" + str + "' ka map khol diya. GPS on karke dobara bolo.");
                    }
                    try {
                        LV lv = AbstractC7349sY.b;
                        C0712Gv1 c0712Gv1 = new C0712Gv1(this, str, k, null);
                        c0608Fv1.Q = this;
                        c0608Fv1.R = str;
                        c0608Fv1.U = 1;
                        obj = KX2.h(lv, c0712Gv1, c0608Fv1);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c6069nQ0 = this;
                    } catch (Exception unused) {
                        c6069nQ0 = this;
                        c0192Bv1 = new C0192Bv1(q13.k(4, 1, null, 0, null, false, 60));
                        if (!(c0192Bv1 instanceof C0296Cv1)) {
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = c0608Fv1.R;
                    c6069nQ0 = c0608Fv1.Q;
                    try {
                        LX2.c(obj);
                    } catch (Exception unused2) {
                        c0192Bv1 = new C0192Bv1(q13.k(4, 1, null, 0, null, false, 60));
                        if (!(c0192Bv1 instanceof C0296Cv1)) {
                        }
                    }
                }
                c0192Bv1 = (AbstractC0504Ev1) obj;
                if (!(c0192Bv1 instanceof C0296Cv1)) {
                    return AbstractC8195vw.s("success", "message", AbstractC3830eU.k("Paas me '", str, "':\n", ((C0296Cv1) c0192Bv1).a), true);
                }
                if (TX2.b(c0192Bv1, C0400Dv1.a)) {
                    return c6069nQ0.f(str, "3 km ke andar '" + str + "' jaisa kuch nahi mila — map me khud dekh lo, wahan zoom out kar sakte ho.");
                }
                if (!(c0192Bv1 instanceof C0192Bv1)) {
                    throw new RuntimeException();
                }
                return c6069nQ0.f(str, ((C0192Bv1) c0192Bv1).a + " Filhaal map khol diya.");
            }
        }
        c0608Fv1 = new C0608Fv1(this, cs);
        Object obj2 = c0608Fv1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0608Fv1.U;
        if (i != 0) {
        }
        c0192Bv1 = (AbstractC0504Ev1) obj2;
        if (!(c0192Bv1 instanceof C0296Cv1)) {
        }
    }

    public JSONObject f(String str, String str2) {
        try {
            this.b.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:0,0?q=" + Uri.encode(str))).addFlags(268435456));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", true);
            jSONObject.put("message", str2);
            return jSONObject;
        } catch (Exception unused) {
            JSONObject s = AbstractC8195vw.s("success", "message", AbstractC5894mj.j(str2, " (Map app bhi nahi mila.)"), false);
            if (AbstractC2396Xa2.p("not_found")) {
                return s;
            }
            s.put("_reason", "not_found");
            return s;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object g(JSONObject jSONObject, CS cs) {
        C4246g81 c4246g81;
        int i;
        boolean booleanValue;
        if (cs instanceof C4246g81) {
            c4246g81 = (C4246g81) cs;
            int i2 = c4246g81.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4246g81.S = i2 - Integer.MIN_VALUE;
                Object obj = c4246g81.Q;
                Object obj2 = EnumC7579tT.N;
                i = c4246g81.S;
                if (i != 0) {
                    LX2.c(obj);
                    String optString = jSONObject.optString("query");
                    G81 g81 = (G81) this.e;
                    if (g81 == null) {
                        List q = Z71.q((Z71) this.c, optString, 0, 6);
                        return q.isEmpty() ? AbstractC8195vw.s("success", "message", "No matching memories found.", true) : AbstractC8195vw.s("success", "message", "Memories found:\n".concat(SK.R(q, "\n", null, null, C3995f81.Q, 30)), true);
                    }
                    c4246g81.S = 1;
                    obj = g81.l(8, c4246g81, optString);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
                booleanValue = ((Boolean) c1727Qp1.N).booleanValue();
                List list = (List) c1727Qp1.O;
                if (booleanValue || list.isEmpty()) {
                    return AbstractC8195vw.s("success", "message", "No matching memories found. Say you don't remember; don't guess.", true);
                }
                ZoneId systemDefault = ZoneId.systemDefault();
                Set set = AbstractC4023fF1.a;
                return AbstractC8195vw.s("success", "message", "The saved memories nearest to this (newest date wins). Use one only if it is about the very same person and thing; if none of them holds what was asked, say you don't remember and never make up a value:\n".concat(AbstractC4023fF1.a(SK.l0(list, 8), new C4497h81(systemDefault, 0), XD1.S)), true);
            }
        }
        c4246g81 = new C4246g81(this, cs);
        Object obj3 = c4246g81.Q;
        Object obj22 = EnumC7579tT.N;
        i = c4246g81.S;
        if (i != 0) {
        }
        C1727Qp1 c1727Qp12 = (C1727Qp1) obj3;
        booleanValue = ((Boolean) c1727Qp12.N).booleanValue();
        List list2 = (List) c1727Qp12.O;
        if (booleanValue) {
        }
        return AbstractC8195vw.s("success", "message", "No matching memories found. Say you don't remember; don't guess.", true);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object h(JSONObject jSONObject, CS cs) {
        C4748i81 c4748i81;
        int i;
        C6069nQ0 c6069nQ0;
        String str;
        N71 n71;
        AbstractC5998n81 abstractC5998n81;
        if (cs instanceof C4748i81) {
            c4748i81 = (C4748i81) cs;
            int i2 = c4748i81.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4748i81.V = i2 - Integer.MIN_VALUE;
                Object obj = c4748i81.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4748i81.V;
                if (i != 0) {
                    LX2.c(obj);
                    Context context = this.b;
                    if (context == null) {
                        JSONObject s = AbstractC8195vw.s("success", "message", "Documents can't be kept here.", false);
                        if (!AbstractC2396Xa2.p("blocked_by_policy")) {
                            s.put("_reason", "blocked_by_policy");
                        }
                        return s;
                    }
                    String k = AbstractC8195vw.k("name", jSONObject);
                    String k2 = AbstractC8195vw.k("text", jSONObject);
                    String k3 = AbstractC8195vw.k("about", jSONObject);
                    N71 n712 = new N71(context);
                    if (k2.length() > 0) {
                        if (k.length() == 0) {
                            k = "Note";
                        }
                        c4748i81.V = 1;
                        G81 g81 = n712.b;
                        g81.getClass();
                        obj = KX2.h(AbstractC7349sY.b, new C6997r81(k2, g81, null, k, k3, (InterfaceC1063Kf0) this.d, "text/plain", null), c4748i81);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        abstractC5998n81 = (AbstractC5998n81) obj;
                        if (abstractC5998n81 == null) {
                        }
                    } else if (k.length() == 0 || k.equalsIgnoreCase("last")) {
                        c4748i81.V = 2;
                        obj = KX2.h(AbstractC7349sY.b, new K71(n712, k3, (InterfaceC1063Kf0) this.d, null), c4748i81);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        abstractC5998n81 = (AbstractC5998n81) obj;
                        if (abstractC5998n81 == null) {
                        }
                    } else {
                        c4748i81.Q = this;
                        c4748i81.R = k3;
                        c4748i81.S = n712;
                        c4748i81.V = 3;
                        obj = KX2.h(AbstractC7349sY.b, new L71(n712, k, k3, (InterfaceC1063Kf0) this.d, null), c4748i81);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c6069nQ0 = this;
                        str = k3;
                        n71 = n712;
                        abstractC5998n81 = (AbstractC5998n81) obj;
                        if (abstractC5998n81 == null) {
                        }
                        if (abstractC5998n81 == null) {
                        }
                    }
                } else if (i == 1) {
                    LX2.c(obj);
                    abstractC5998n81 = (AbstractC5998n81) obj;
                    if (abstractC5998n81 == null) {
                    }
                } else if (i == 2) {
                    LX2.c(obj);
                    abstractC5998n81 = (AbstractC5998n81) obj;
                    if (abstractC5998n81 == null) {
                    }
                } else {
                    if (i != 3) {
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        abstractC5998n81 = (AbstractC5998n81) obj;
                        if (abstractC5998n81 == null) {
                            JSONObject s2 = AbstractC8195vw.s("success", "message", "No such file found. Ask him to attach it in the chat (Chat page, attach button) with 'yaad rakho', or to paste the text. Nothing was kept.", false);
                            if (!AbstractC2396Xa2.p("not_found")) {
                                s2.put("_reason", "not_found");
                            }
                            return s2;
                        }
                        if (!(abstractC5998n81 instanceof C5498l81)) {
                            if (!(abstractC5998n81 instanceof C5748m81)) {
                                throw new RuntimeException();
                            }
                            JSONObject s3 = AbstractC8195vw.s("success", "message", AbstractC6454oy.g(new StringBuilder("Not kept ("), ((C5748m81) abstractC5998n81).a, "). Tell him it was not saved."), false);
                            if (AbstractC2396Xa2.p("error")) {
                                return s3;
                            }
                            s3.put("_reason", "error");
                            return s3;
                        }
                        C6248o81 c6248o81 = ((C5498l81) abstractC5998n81).a;
                        String R = SK.R(c6248o81.d, ", ", null, null, C3995f81.R, 30);
                        int size = c6248o81.d.size();
                        String g = R.length() > 0 ? AbstractC1815Rl1.g(" (", R, ")") : "";
                        StringBuilder sb = new StringBuilder("Kept \"");
                        AbstractC6454oy.h(size, c6248o81.b, "\": ", " details went into his profile card", sb);
                        sb.append(g);
                        sb.append(", ");
                        return AbstractC8195vw.s("success", "message", AbstractC5894mj.m(sb, c6248o81.c, " parts are searchable. Tell him exactly these numbers."), true);
                    }
                    n71 = c4748i81.S;
                    str = c4748i81.R;
                    c6069nQ0 = c4748i81.Q;
                    LX2.c(obj);
                    abstractC5998n81 = (AbstractC5998n81) obj;
                    if (abstractC5998n81 == null) {
                        InterfaceC1063Kf0 interfaceC1063Kf0 = (InterfaceC1063Kf0) c6069nQ0.d;
                        c4748i81.Q = null;
                        c4748i81.R = null;
                        c4748i81.S = null;
                        c4748i81.V = 4;
                        n71.getClass();
                        obj = KX2.h(AbstractC7349sY.b, new K71(n71, str, interfaceC1063Kf0, null), c4748i81);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        abstractC5998n81 = (AbstractC5998n81) obj;
                    }
                    if (abstractC5998n81 == null) {
                    }
                }
            }
        }
        c4748i81 = new C4748i81(this, cs);
        Object obj2 = c4748i81.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4748i81.V;
        if (i != 0) {
        }
    }

    public JSONObject i(C6823qR0 c6823qR0, String str) {
        C0469Em2 g = ((C5843mW0) this.c).g(c6823qR0, true);
        if (g == null) {
            return AbstractC8195vw.s("success", "message", str, true);
        }
        JSONObject i = IB0.i("success", false);
        i.put("message", g.a);
        String str2 = g.b;
        if (str2 != null && !AbstractC2396Xa2.p(str2)) {
            i.put("_reason", str2);
        }
        return i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0064, code lost:
    
        if (r2.equals("daily_on") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0175, code lost:
    
        r9.getApplicationContext().getSharedPreferences("maya_marketing", 0).edit().putBoolean("trends_daily", true).apply();
        defpackage.AbstractC9072zR0.a(r9);
        r2 = "7:30";
        r1 = r9.getApplicationContext().getSharedPreferences("maya_marketing", 0).getString("trends_time", "7:30");
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x019a, code lost:
    
        if (r1 != null) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x019d, code lost:
    
        r2 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:?, code lost:
    
        return defpackage.AbstractC8195vw.s("success", "message", defpackage.AbstractC1815Rl1.g("Theek hai - roz subah ", r2, " baje trend ideas nikaal ke notification bhej dungi. Isme roz thoda AI quota lagega."), true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d1, code lost:
    
        if (r2.equals("show") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00df, code lost:
    
        r1 = (defpackage.C5671lp2) ((defpackage.C0021Ae2) r32.e).getValue();
        r3.S = 1;
        r1.getClass();
        r2 = defpackage.KX2.h(defpackage.AbstractC7349sY.b, new defpackage.C5421kp2(r1, r34, null), r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00fd, code lost:
    
        if (r2 != r4) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ff, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00db, code lost:
    
        if (r2.equals("list") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0153, code lost:
    
        if (r2.equals("find") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:?, code lost:
    
        return i(new defpackage.C6823qR0(12, "trends", null, null, null, 0, null, null, 0, 0, 0, null, null, 0, null, 32764), "Aaj ke trends dekh rahi hoon - ek minute me ideas ke saath aati hoon.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x015d, code lost:
    
        if (r2.equals("off") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01fa, code lost:
    
        r9.getApplicationContext().getSharedPreferences("maya_marketing", 0).edit().putBoolean("trends_daily", false).apply();
        defpackage.AbstractC9072zR0.a(r9);
        r1 = new org.json.JSONObject();
        r1.put("success", true);
        r1.put("message", "Daily trend ideas band kar diye.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x021e, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0167, code lost:
    
        if (r2.equals("now") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0171, code lost:
    
        if (r2.equals("on") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01b1, code lost:
    
        if (r2.equals("") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01e7, code lost:
    
        if (r2.equals("daily_off") == false) goto L75;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:22:0x0059. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object j(JSONObject jSONObject, long j, CS cs) {
        C5819mQ0 c5819mQ0;
        int i;
        List list;
        if (cs instanceof C5819mQ0) {
            c5819mQ0 = (C5819mQ0) cs;
            int i2 = c5819mQ0.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5819mQ0.S = i2 - Integer.MIN_VALUE;
                Object obj = c5819mQ0.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5819mQ0.S;
                if (i != 0) {
                    String lowerCase = AT0.h(obj, jSONObject, "action").toLowerCase(Locale.ROOT);
                    int hashCode = lowerCase.hashCode();
                    Context context = this.b;
                    switch (hashCode) {
                        case -1197668791:
                            break;
                        case 0:
                            break;
                        case 3551:
                            break;
                        case 109270:
                            break;
                        case 109935:
                            break;
                        case 3143097:
                            break;
                        case 3322014:
                            break;
                        case 3529469:
                            break;
                        case 3560141:
                            if (lowerCase.equals("time")) {
                                C3988f62 g = AbstractC6717q03.g(jSONObject.optString("time"));
                                if (g != null) {
                                    context.getApplicationContext().getSharedPreferences("maya_marketing", 0).edit().putString("trends_time", g.a()).apply();
                                    AbstractC9072zR0.a(context);
                                    return AbstractC8195vw.s("success", "message", AbstractC3830eU.k("Daily trends ka time ", g.a(), " kar diya.", context.getApplicationContext().getSharedPreferences("maya_marketing", 0).getBoolean("trends_daily", false) ? "" : " (Abhi daily OFF hai - on karne ko bolo.)"), true);
                                }
                                JSONObject s = AbstractC8195vw.s("success", "message", "Time samajh nahi aaya - jaise '7:30' ya '9 am'.", false);
                                if (!AbstractC2396Xa2.p("needs_input")) {
                                    s.put("_reason", "needs_input");
                                }
                                return s;
                            }
                            JSONObject s2 = AbstractC8195vw.s("success", "message", "action samajh nahi aaya - now, show, daily_on, daily_off ya time.", false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                                return s2;
                            }
                            s2.put("_reason", "needs_input");
                            return s2;
                        case 1485386181:
                            break;
                        default:
                            JSONObject s22 = AbstractC8195vw.s("success", "message", "action samajh nahi aaya - now, show, daily_on, daily_off ya time.", false);
                            if (!AbstractC2396Xa2.p("needs_input")) {
                            }
                            break;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                list = (List) obj;
                if (list.isEmpty()) {
                    return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Saved trend ideas (naye pehle):\n", SK.R(SK.l0(list, 8), "\n", null, null, new C1537Ou(System.currentTimeMillis(), new SimpleDateFormat("d MMM", Locale.ENGLISH), 6), 30), "\nSirf 2-3 sabse fresh wale bolo. 7 din se purane ko 'purana' bolo, 'trending' nahi."), true);
                }
                JSONObject s3 = AbstractC8195vw.s("success", "message", "Abhi koi trend ideas saved nahi hain - bolo to aaj ke nikaal du.", false);
                if (!AbstractC2396Xa2.p("nothing_to_do")) {
                    s3.put("_reason", "nothing_to_do");
                }
                return s3;
            }
        }
        c5819mQ0 = new C5819mQ0(this, cs);
        Object obj2 = c5819mQ0.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5819mQ0.S;
        if (i != 0) {
        }
        list = (List) obj2;
        if (list.isEmpty()) {
        }
    }

    public C6069nQ0(Z71 z71, Context context, InterfaceC1063Kf0 interfaceC1063Kf0) {
        this.a = 1;
        this.c = z71;
        this.b = context;
        this.d = interfaceC1063Kf0;
        this.e = context != null ? G81.o.m(context) : null;
        this.f = TK.m("remember_fact", "recall_memory", "forget_memory", "remember_document", "my_details", "set_my_detail");
    }

    public C6069nQ0(C5843mW0 c5843mW0, Context context) {
        this.a = 0;
        this.c = c5843mW0;
        this.b = context;
        this.d = new C0021Ae2(new C5319kQ0(this, 0));
        this.e = new C0021Ae2(new C5319kQ0(this, 1));
        List m = TK.m(C0573Fm2.a("seo_audit"), C0573Fm2.a("keyword_research"), C0573Fm2.a("competitor_research"), C0573Fm2.a("trend_research"));
        ArrayList arrayList = new ArrayList(UK.t(m, 10));
        Iterator it = m.iterator();
        while (it.hasNext()) {
            arrayList.add(((JSONObject) it.next()).getString("name"));
        }
        this.f = arrayList;
    }
}
