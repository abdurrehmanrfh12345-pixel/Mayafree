package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class W51 {
    public static final Set a = AbstractC7835uU1.h("html", "htm", "css", "js", "mjs", "json", "txt", "svg", "xml", "md", "csv", "webmanifest", "map");
    public static final C6534pH1 b;
    public static final C6534pH1 c;
    public static final V51 d;

    static {
        EnumC6784qH1 enumC6784qH1 = EnumC6784qH1.IGNORE_CASE;
        b = new C6534pH1("(?:src|href)\\s*=\\s*[\"']([^\"']+)[\"']", enumC6784qH1);
        c = new C6534pH1("url\\(\\s*[\"']?([^\"')]+)[\"']?\\s*\\)", enumC6784qH1);
        d = new V51("Is phone me licence key nahi hai, isliye website publish nahi ho sakti. Pehle app me licence activate karo.", "unlicensed", false);
    }

    public static D51 a(LinkedHashMap linkedHashMap) {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (a.contains(BI.a(str))) {
                if (str.length() != 0 && str.length() <= 160) {
                    List<String> d0 = AbstractC1564Pa2.d0(str, new char[]{'/'}, 0, 6);
                    if (d0.size() <= 6) {
                        if (!d0.isEmpty()) {
                            for (String str3 : d0) {
                                if (str3.length() > 0 && str3.length() <= 64 && b(str3.charAt(0))) {
                                    for (int i = 0; i < str3.length(); i++) {
                                        char charAt = str3.charAt(i);
                                        if (b(charAt) || charAt == '.' || charAt == '_' || charAt == '-') {
                                        }
                                    }
                                }
                            }
                        }
                        linkedHashMap2.put(str, str2);
                    }
                }
                arrayList.add(new C1727Qp1(str, "file ke naam me space ya special character hai"));
                break;
            }
            arrayList.add(new C1727Qp1(str, "ye file type website pe nahi chalta"));
        }
        return new D51(linkedHashMap2, arrayList);
    }

    public static boolean b(char c2) {
        return ('a' <= c2 && c2 < '{') || ('A' <= c2 && c2 < '[') || ('0' <= c2 && c2 < ':');
    }

    public static List c(LinkedHashMap linkedHashMap) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            boolean equals = BI.a(str).equals("css");
            if (BI.b(str) || equals) {
                String n0 = AbstractC1564Pa2.n0(str, '/', "");
                C8362wb0 c8362wb0 = new C8362wb0(XT1.k(new C0893Io2(C6534pH1.c(b, str2), P31.j0), new C0893Io2(C6534pH1.c(c, str2), P31.k0)));
                while (c8362wb0.a()) {
                    String obj = AbstractC1564Pa2.s0((String) c8362wb0.next()).toString();
                    String str3 = null;
                    if (obj.length() != 0 && !AbstractC2396Xa2.u(obj, "#", false) && !AbstractC2396Xa2.u(obj, "//", false)) {
                        String lowerCase = obj.toLowerCase(Locale.ROOT);
                        int K = AbstractC1564Pa2.K(lowerCase, ':', 0, false, 6);
                        if (K > 0) {
                            String substring = lowerCase.substring(0, K);
                            for (int i = 0; i < substring.length(); i++) {
                                char charAt = substring.charAt(i);
                                if (('a' <= charAt && charAt < '{') || charAt == '+' || charAt == '-') {
                                }
                            }
                        }
                        if (!AbstractC2396Xa2.u(lowerCase, "/_db/", false) && !AbstractC2396Xa2.u(lowerCase, "/_maya/", false) && !lowerCase.equals("/report")) {
                            String l0 = AbstractC1564Pa2.l0(obj, '#', obj);
                            String l02 = AbstractC1564Pa2.l0(l0, '?', l0);
                            if (l02.length() != 0) {
                                ArrayList arrayList = new ArrayList();
                                if (!AbstractC2396Xa2.u(l02, "/", false) && n0.length() > 0) {
                                    arrayList.addAll(AbstractC1564Pa2.d0(n0, new char[]{'/'}, 0, 6));
                                }
                                for (String str4 : AbstractC1564Pa2.d0(AbstractC1564Pa2.x0(l02, '/'), new char[]{'/'}, 0, 6)) {
                                    int hashCode = str4.hashCode();
                                    if (hashCode != 0) {
                                        if (hashCode != 46) {
                                            if (hashCode == 1472 && str4.equals("..")) {
                                                if (!arrayList.isEmpty()) {
                                                    arrayList.remove(arrayList.size() - 1);
                                                }
                                            }
                                            arrayList.add(str4);
                                        } else if (!str4.equals(".")) {
                                            arrayList.add(str4);
                                        }
                                    } else if (!str4.equals("")) {
                                        arrayList.add(str4);
                                    }
                                }
                                if (!arrayList.isEmpty()) {
                                    str3 = SK.R(arrayList, "/", null, null, null, 62);
                                    if (AbstractC2396Xa2.m(l02, "/", false)) {
                                        str3 = str3.concat("/index.html");
                                    }
                                }
                            }
                        }
                    }
                    if (str3 != null && !linkedHashMap.containsKey(str3)) {
                        linkedHashSet.add(str3);
                    }
                }
            }
        }
        return SK.q0(linkedHashSet);
    }

    public static T51 d(JSONObject jSONObject) {
        T51 r51;
        String optString = jSONObject.optString("outcome");
        String optString2 = jSONObject.optString("error");
        U51 c2 = AbstractC3717e13.c(jSONObject.optJSONObject("plan"));
        if (jSONObject.optBoolean("success", false) && TX2.b(optString, "live")) {
            return new K51(jSONObject.optString("name"), jSONObject.optString("url"), jSONObject.optBoolean("created", false), jSONObject.optBoolean("unchanged", false));
        }
        if (TX2.b(optString2, "plan_required")) {
            return new N51(c2, false);
        }
        if (TX2.b(optString2, "plan_expired") || TX2.b(optString, "plan_expired")) {
            return new N51(c2, true);
        }
        if (AbstractC2396Xa2.u(optString2, "hosting_", false)) {
            return new H51(AbstractC1564Pa2.X("hosting_", optString2));
        }
        if (optString2.equals("rate_limited") || TX2.b(optString, "rate_limited")) {
            return O51.a;
        }
        if (TX2.b(optString, "name_taken")) {
            r51 = new L51(jSONObject.optString("name"), h("suggestions", jSONObject));
        } else if (TX2.b(optString, "bad_name")) {
            r51 = new F51(jSONObject.optString("name"), jSONObject.optString("why"), jSONObject.optString("detail"));
        } else if (TX2.b(optString, "rejected")) {
            r51 = new P51(jSONObject.optString("category"), jSONObject.optString("tell_user"));
        } else {
            if (TX2.b(optString, "review_unavailable")) {
                return Q51.a;
            }
            if (TX2.b(optString, "limit_reached")) {
                r51 = new J51(jSONObject.optInt("max_sites", 0), h("sites", jSONObject));
            } else {
                if (TX2.b(optString, "too_big") || TX2.b(optString, "bad_file") || TX2.b(optString, "empty")) {
                    return new G51(optString, jSONObject.optString("detail"));
                }
                if (TX2.b(optString, "owner_blocked")) {
                    r51 = new M51(jSONObject.optString("detail"));
                } else {
                    if (!TX2.b(optString, "site_suspended")) {
                        return optString.length() > 0 ? new S51(optString) : optString2.length() > 0 ? new I51(optString2) : new S51("no answer");
                    }
                    r51 = new R51(jSONObject.optString("name"), jSONObject.optString("detail"));
                }
            }
        }
        return r51;
    }

    public static String e(U51 u51) {
        if (u51 == null) {
            return "Plan yahan se milta hai: https://getmaya.online/sites";
        }
        String R = SK.R(u51.b, ", ya ", null, null, P31.l0, 30);
        StringBuilder i = AbstractC1815Rl1.i(R.length() > 0 ? AbstractC1815Rl1.g("Daam: ", R, ". ") : "Daam website pe likha hai. ", "Plan me ");
        i.append(u51.c);
        i.append(" websites online rakh sakte ho, har site ke saath ");
        i.append(u51.d);
        i.append(" MB ka database. Yahan se lo: ");
        return AbstractC6454oy.g(i, u51.e, " (usi Google account se login karna jisse app kharida tha). App me bhi button hai: Code wali screen kholo, 'Online' tab, wahan 'Get Maya Sites' dabao - wahin tumhari saari online sites bhi dikhti hain.");
    }

    public static V51 f(T51 t51, String str) {
        String str2;
        V51 v51;
        String str3;
        V51 v512;
        String str4;
        String str5;
        String str6;
        String str7;
        String i;
        if (t51 instanceof K51) {
            K51 k51 = (K51) t51;
            String str8 = k51.b;
            if (k51.d) {
                str7 = "' pehle se yahi version dikha rahi hai, kuch badla nahi tha — ";
            } else {
                if (k51.c) {
                    i = AT0.i("'", str, "' ab online hai — ", str8, "\nYe link kisi ko bhi bhej sakte ho.");
                    return new V51(i, null, true);
                }
                str7 = "' update ho gayi, wahi link ab naya version dikhata hai — ";
            }
            i = AbstractC3830eU.k("'", str, str7, str8);
            return new V51(i, null, true);
        }
        if (t51 instanceof N51) {
            N51 n51 = (N51) t51;
            v51 = new V51(AbstractC3830eU.j(n51.b ? "Tumhara Maya Sites plan khatam ho gaya hai, isliye abhi publish nahi ho sakta. Tumhari purani sites delete nahi hui hain, renew karte hi wapas aa jayengi. " : "Website ko online daalne ke liye Maya Sites plan chahiye. ", e(n51.a), " Plan lene ke baad bas dobara bolo 'deploy kar do'."), "needs_permission", false);
        } else {
            str2 = "";
            if (t51 instanceof L51) {
                L51 l51 = (L51) t51;
                v51 = new V51(AbstractC5894mj.n(new StringBuilder("'"), l51.a, "' naam kisi aur ne le rakha hai.", true ^ l51.b.isEmpty() ? AbstractC1815Rl1.g(" Ye naam khaali hain: ", SK.R(l51.b, ", ", null, null, null, 62), ".") : "", " User se poochho kaunsa naam rakhna hai, phir usi naam ke saath dobara bhejo."), "needs_input", false);
            } else if (t51 instanceof F51) {
                F51 f51 = (F51) t51;
                String str9 = f51.b;
                v51 = new V51(AbstractC5894mj.n(new StringBuilder("'"), f51.a, "' naam nahi rakh sakte — ", TX2.b(str9, "brand") ? AbstractC6454oy.g(new StringBuilder("isme kisi asli company ya bank jaisa shabd hai ("), f51.c, "), aur aise naam yahan allowed nahi.") : TX2.b(str9, "reserved") ? "ye naam system ke liye rakha hua hai." : "naam me sirf a-z, 0-9 aur beech me '-' ho sakta hai, 3 se 30 akshar.", " User se koi aur naam poochho."), "needs_input", false);
            } else {
                if (!(t51 instanceof P51)) {
                    if (t51.equals(Q51.a)) {
                        v512 = new V51("Abhi publish nahi ho paaya: har page online jaane se pehle check hota hai, aur wo check is waqt chal nahi raha. Tumhare page me koi galti nahi nikli — use kisi ne dekha hi nahi. Thodi der baad dobara bolo.", "unreachable", false);
                    } else if (t51 instanceof J51) {
                        J51 j51 = (J51) t51;
                        v51 = new V51("Plan me " + j51.a + " websites ki jagah hai aur sab bhari hain" + (true ^ j51.b.isEmpty() ? ": ".concat(SK.R(j51.b, ", ", null, null, null, 62)) : "") + ". Ya to inme se kisi ek ko hatao, ya isi project ko unme se kisi naam pe daal do.", "needs_input", false);
                    } else if (t51 instanceof G51) {
                        G51 g51 = (G51) t51;
                        String str10 = g51.a;
                        boolean b2 = TX2.b(str10, "too_big");
                        String str11 = g51.b;
                        if (b2) {
                            str4 = "Site bahut badi hai (";
                            str5 = "). Badi images ya lambi files kam karo, phir deploy bolo.";
                        } else if (TX2.b(str10, "empty")) {
                            str6 = "Is project me online daalne layak koi HTML page nahi mila.";
                            v51 = new V51(str6, null, false);
                        } else {
                            str4 = "Ek file host nahi ho sakti (";
                            str5 = "). Uska naam ya type badlo, phir deploy bolo.";
                        }
                        str6 = AbstractC1815Rl1.g(str4, str11, str5);
                        v51 = new V51(str6, null, false);
                    } else if (t51 instanceof M51) {
                        String str12 = ((M51) t51).a;
                        v51 = new V51(AbstractC1815Rl1.g("Is licence se website publish karna band kar diya gaya hai", true ^ AbstractC2396Xa2.p(str12) ? " — wajah: ".concat(str12) : "", ". Support se baat karni padegi."), "blocked_by_policy", false);
                    } else if (t51 instanceof R51) {
                        R51 r51 = (R51) t51;
                        String str13 = r51.b;
                        v51 = new V51(AbstractC5894mj.n(new StringBuilder("'"), r51.a, "' ko host ne band kar rakha hai", true ^ AbstractC2396Xa2.p(str13) ? " — wajah: ".concat(str13) : "", ". Dobara deploy karne se wo wapas nahi aayegi; support se baat karni padegi."), "blocked_by_policy", false);
                    } else if (t51.equals(O51.a)) {
                        v512 = new V51("Bahut jaldi-jaldi deploy ho gaya. Thodi der ruk ke dobara bolo.", "unreachable", false);
                    } else if (t51 instanceof H51) {
                        v512 = new V51("Hosting server abhi jawab nahi de raha. Ye hamari taraf ki dikkat hai, tumhari site me kuch galat nahi — aur jo sites pehle se online hain wo chal rahi hain. Thodi der baad dobara bolo.", "unreachable", false);
                    } else if (t51 instanceof I51) {
                        String str14 = ((I51) t51).a;
                        int hashCode = str14.hashCode();
                        if (hashCode == -1661628965) {
                            if (str14.equals("suspended")) {
                                str3 = "Ye licence abhi band hai, isliye publish nahi ho sakta.";
                                v51 = new V51(str3, "unlicensed", false);
                            }
                            str3 = AbstractC1815Rl1.g("Licence check pass nahi hua (", str14, "), isliye publish nahi ho sakta.");
                            v51 = new V51(str3, "unlicensed", false);
                        } else if (hashCode != -293117307) {
                            if (hashCode == 1320085162 && str14.equals("already_activated")) {
                                str3 = "Ye licence key kisi aur phone pe chal rahi hai, isliye is phone se publish nahi ho sakta.";
                                v51 = new V51(str3, "unlicensed", false);
                            }
                            str3 = AbstractC1815Rl1.g("Licence check pass nahi hua (", str14, "), isliye publish nahi ho sakta.");
                            v51 = new V51(str3, "unlicensed", false);
                        } else {
                            if (str14.equals("unbound")) {
                                str3 = "Licence is phone se juda nahi hai. App me licence key dobara daal do.";
                                v51 = new V51(str3, "unlicensed", false);
                            }
                            str3 = AbstractC1815Rl1.g("Licence check pass nahi hua (", str14, "), isliye publish nahi ho sakta.");
                            v51 = new V51(str3, "unlicensed", false);
                        }
                    } else {
                        if (!(t51 instanceof S51)) {
                            throw new RuntimeException();
                        }
                        v51 = new V51(AbstractC6454oy.g(new StringBuilder("Server ne aisa jawab diya jo main samajh nahi paayi ("), ((S51) t51).a, "). Maine kuch publish hua nahi maana. App update karke dobara try karo."), null, false);
                    }
                    return v512;
                }
                P51 p51 = (P51) t51;
                String str15 = p51.a;
                if ((true ^ AbstractC2396Xa2.p(str15)) && !str15.equals("other")) {
                    str2 = AbstractC1815Rl1.g(" (", str15, ")");
                }
                String str16 = p51.b;
                if (AbstractC2396Xa2.p(str16)) {
                    str16 = "Page me kuch aisa hai jo yahan host nahi hota.";
                }
                v51 = new V51("Is page ko online daalne se pehle check kiya gaya, aur wo pass nahi hua" + str2 + ". " + ((Object) str16) + " Kuch bhi publish nahi hua. Wo cheez badal do, phir dobara deploy bolo.", "blocked_by_policy", false);
            }
        }
        return v51;
    }

    public static String g(String str) {
        StringBuilder sb = new StringBuilder();
        String lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        boolean z = true;
        for (int i = 0; i < length; i++) {
            char charAt = lowerCase.charAt(i);
            if (('a' <= charAt && charAt < '{') || ('0' <= charAt && charAt < ':')) {
                sb.append(charAt);
                z = false;
            } else if ((charAt == ' ' || charAt == '_' || charAt == '-' || charAt == '.' || charAt == '\t') && !z) {
                sb.append('-');
                z = true;
            }
        }
        return AbstractC1564Pa2.t0(AbstractC1564Pa2.p0(30, sb.toString()), '-');
    }

    public static List h(String str, JSONObject jSONObject) {
        JSONArray optJSONArray = jSONObject.optJSONArray(str);
        if (optJSONArray == null) {
            return H30.N;
        }
        C9204zy0 v = BU2.v(0, optJSONArray.length());
        ArrayList arrayList = new ArrayList();
        C8954yy0 it = v.iterator();
        while (it.P) {
            String optString = optJSONArray.optString(it.a());
            if (!(!AbstractC2396Xa2.p(optString))) {
                optString = null;
            }
            if (optString != null) {
                arrayList.add(optString);
            }
        }
        return arrayList;
    }

    public static String i(String str) {
        return AbstractC1815Rl1.g("https://", str, ".getmaya.cloud");
    }
}
