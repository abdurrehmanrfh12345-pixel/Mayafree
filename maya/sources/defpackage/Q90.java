package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class Q90 {
    public static final List a = TK.m("CONFIRM_REQUIRED", "DRAFT_READY", "kuch mat bolo", "[Voice Guardian");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(JSONObject jSONObject) {
        String str;
        boolean optBoolean = jSONObject.optBoolean("_own_words", false);
        jSONObject.remove("_own_words");
        boolean optBoolean2 = jSONObject.optBoolean("success", false);
        String optString = jSONObject.optString("_reason");
        String str2 = null;
        if (AbstractC2396Xa2.p(optString)) {
            optString = null;
        }
        String optString2 = jSONObject.optString("message");
        if (!optBoolean2 && !optBoolean) {
            List list = a;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (AbstractC1564Pa2.x(optString2, (String) it.next(), true)) {
                        break;
                    }
                }
            }
            if (optString == null || !(!AbstractC2396Xa2.p(optString))) {
                optString = null;
            }
            if (optString != null) {
                switch (optString.hashCode()) {
                    case -1894225444:
                        if (optString.equals("unlicensed")) {
                            str = null;
                            break;
                        }
                        break;
                    case -1065891116:
                        if (optString.equals("unreachable")) {
                            str = "Ye kaam NAHI hua: internet ya server tak baat nahi ho paayi. User ko ek chhoti line me yahi batao aur thodi der baad dobara bolne ko kaho; 'ho gaya' mat bolna.";
                            break;
                        }
                        break;
                    case -642245720:
                        if (optString.equals("needs_input")) {
                            str = "Ye kaam abhi NAHI hua: aage badhne ke liye user ka jawab chahiye. Upar message wala sawaal user se ek chhoti line me poochho aur jawab ka intezaar karo; 'ho gaya' mat bolna.";
                            break;
                        }
                        break;
                    case -624650567:
                        if (optString.equals("blocked_by_os")) {
                            str = "Ye kaam NAHI hua: phone ne khud mana kar diya. User ko ek chhoti line me batao, aur upar message me jo ek kaam unhe karna hai wahi bolo; 'ho gaya' mat bolna.";
                            break;
                        }
                        break;
                    case -468155295:
                        if (optString.equals("unverified")) {
                            str = "Ye kaam hua ya nahi, pakka nahi pata. 'Ho gaya' mat bolna aur wahi kaam dobara mat karna; upar message jo kehta hai (screen dekhna, ya user se poochhna) wahi karo.";
                            break;
                        }
                        break;
                    case -336459299:
                        if (optString.equals("nothing_to_do")) {
                            str = "Is call se kuch nahi badla (wajah upar message me). Ye user ke kaam ka aakhri kadam tha to unhe ek chhoti line me yahi batao; warna agla sahi kadam lo. 'Ho gaya' mat bolna.";
                            break;
                        }
                        break;
                    case 96784904:
                        if (optString.equals("error")) {
                            str = "Ye kaam NAHI hua (app ki taraf se gadbad). User ko ek chhoti line me sach batao; upar message koi theek karne ka tareeka bataye to wo karo, par bilkul wahi call dobara mat bhejo. 'Ho gaya' mat bolna.";
                            break;
                        }
                        break;
                    case 644332423:
                        if (optString.equals("blocked_by_policy")) {
                            str = "Ye kaam NAHI hua: ek setting ya safety rule ne roka. User ko ek chhoti line me batao kya roka aur wo kya kar sakte hain (upar message me hai); ise kisi doosre raste se mat karo, aur 'ho gaya' mat bolna.";
                            break;
                        }
                        break;
                    case 1052687537:
                        if (optString.equals("needs_permission")) {
                            str = "Ye kaam NAHI hua: ek permission ya setting band hai. User ko ek chhoti line me bolo kaunsi permission chahiye aur kahan se on hogi (upar message me hai), aur on karke dobara bolne ko kaho. 'Ho gaya' mat bolna.";
                            break;
                        }
                        break;
                    case 1615526678:
                        if (optString.equals("not_found")) {
                            str = "Ye kaam NAHI hua: jo dhoondha wo nahi mila. Upar message koi doosra tareeka bataye (sahi label, screen dobara padhna) to wo abhi karo; warna user ko ek chhoti line me batao kya nahi mila aur sahi naam dobara poochho. 'Ho gaya' mat bolna.";
                            break;
                        }
                        break;
                    case 1644168716:
                        if (optString.equals("ambiguous")) {
                            str = "Ye kaam abhi NAHI hua: ek se zyada match mile. Khud mat chuno; user se ek chhoti line me poochho kaunsa chahiye (options upar message me hain); 'ho gaya' mat bolna.";
                            break;
                        }
                        break;
                }
                if (str != null) {
                    str2 = str.concat(" Upar message me koi alag hidayat ho to wahi maano.");
                }
            }
            str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
            if (str != null) {
            }
        }
        if (str2 != null) {
            jSONObject.put("on_failure", str2);
        }
    }
}
