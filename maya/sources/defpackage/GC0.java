package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class GC0 {
    public static final HashSet a;
    public static final Set b;
    public static final Set c;

    static {
        HashSet b2 = b("user users यूज़र");
        a = b2;
        b = AbstractC7835uU1.e(b("what which who whom whose where when why how is am are was were be been do does did done my mine me i you your yours it its the a an of to in on at for about tell know please remember us we our mera meri mere mujhe mujhko maine mai main hum humara hamara humari hamari humare hamare tum tumhe tumko tumhara tumhari tumhare aap aapko aapka aapki aapke apna apni apne pata batao bata bataiye bolo bol kaunsa kaunsi kaunse konsa konsi konse kon kis kise kisne kisko kiska kiski kiske kitna kitni kitne kaisa kaisi kaise kyun kyu kahan kaha kab kya hai hain ho tha thi the ka ki ke ko se me mein par pe ne bhi toh to na nahi haan ab abhi sa si do de hu hun hoon raha rahi rahe मेरा मेरी मेरे मुझे मैंने मैं हम तुम तुम्हें तुमको आप आपको पता बताओ बता बोलो कौन कौनसा कौनसी कब कहाँ कहां क्या क्यों कितना कितनी कितने कैसे है हैं था थी थे का की के को से में पर ने भी तो ना नहीं हाँ अब अभी"), b2);
        c = AbstractC7835uU1.e(b("maya maaya haan han ha hmm hm ok okay okk theek thik accha acha achha ji nahi na no yes yeah bye thanks thank shukriya sahi hello hi hey oye suno bolo chalo done good nice wah waah"), b2);
    }

    public static ArrayList a(List list, int i, boolean z, InterfaceC0543Ff0 interfaceC0543Ff0) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            FC0 fc0 = (FC0) obj;
            if (!(a.contains(fc0.a) || (i >= 10 && ((double) ((Number) interfaceC0543Ff0.l(fc0.a)).intValue()) / ((double) i) > 0.4d))) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            FC0 fc02 = (FC0) next;
            if (!b.contains(fc02.a) && (!z || !c.contains(fc02.a))) {
                arrayList2.add(next);
            }
        }
        if (z) {
            return arrayList2;
        }
        if (!arrayList2.isEmpty()) {
            arrayList = arrayList2;
        }
        return arrayList;
    }

    public static HashSet b(String str) {
        List d0 = AbstractC1564Pa2.d0(str, new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : d0) {
            if (!AbstractC2396Xa2.p((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(AbstractC4403gl2.b(AbstractC4403gl2.e((String) it.next())));
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((String) next).length() > 0) {
                arrayList3.add(next);
            }
        }
        return SK.o0(arrayList3);
    }

    public static InterfaceC0543Ff0 c(String str, int i, InterfaceC0543Ff0 interfaceC0543Ff0, boolean z, C2893ak0 c2893ak0) {
        ArrayList a2 = a(d(str), i, z, interfaceC0543Ff0);
        if (a2.isEmpty()) {
            return C0619Fy0.Z;
        }
        int ceil = (int) Math.ceil(a2.size() * 0.5d);
        if (ceil < 1) {
            ceil = 1;
        }
        return new C8640xi0(c2893ak0, a2, ceil, 1);
    }

    public static List d(String str) {
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = AbstractC4403gl2.g(AbstractC4403gl2.e(str).toLowerCase(Locale.ROOT)).iterator();
        while (it.hasNext()) {
            String b2 = AbstractC4403gl2.b((String) it.next());
            if (b2.length() != 0 && !AbstractC4403gl2.f.contains(b2) && !linkedHashMap.containsKey(b2)) {
                if (b2.length() < 2) {
                    for (int i = 0; i < b2.length(); i++) {
                        char charAt = b2.charAt(i);
                        if ('0' > charAt || charAt >= ':') {
                            str2 = null;
                            break;
                        }
                    }
                }
                str2 = b2;
                String f = AbstractC4403gl2.f(b2);
                String concat = f.length() >= 2 ? "#".concat(f) : null;
                if (str2 != null || concat != null) {
                    linkedHashMap.put(b2, new FC0(b2, str2, concat));
                }
            }
        }
        return SK.q0(linkedHashMap.values());
    }
}
