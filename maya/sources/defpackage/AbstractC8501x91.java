package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: x91, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8501x91 {
    public static final List a = TK.m(new C8251w91(0, "acknowledgement", "Enquiry acknowledgement", "Namaste {name} ji, {business} me enquiry karne ke liye dhanyavaad. {service} ke baare me aapka message mil gaya hai - hum jaldi hi aapse baat karenge. Koi sawaal ho to isi number pe message kar dijiye.", null, true, 17), new C8251w91(0, "follow_up", "Follow-up", "Namaste {name} ji, {business} se bol rahe hain. {service} ke liye aapne enquiry ki thi - kya aapko koi aur jaankari chahiye? Aap chahein to hum call pe 5 minute me sab samjha denge.", null, true, 17), new C8251w91(0, "quotation_follow_up", "Quotation follow-up", "Namaste {name} ji, {service} ka quotation humne bhej diya tha. Kya aapne dekh liya? Koi badlav ya sawaal ho to bataiye, hum turant update kar denge. - {business}", null, true, 17), new C8251w91(0, "appointment_reminder", "Appointment reminder", "Namaste {name} ji, yaad dilana tha - {business} me aapka appointment {when} ko hai. Agar time badalna ho to isi number pe bata dijiye.", null, true, 17), new C8251w91(0, "offer", "Offer message", "Namaste {name} ji, {business} me abhi {offer} chal raha hai. {service} ke liye aap is offer ka fayda le sakte hain. Details ke liye reply kijiye.", null, true, 17), new C8251w91(0, "review_request", "Review request", "Namaste {name} ji, {business} ko chunne ke liye dhanyavaad! Agar aapko hamari service achhi lagi ho to ek chhota sa Google review hamare liye bahut madadgaar hoga: {review_link}", null, true, 17), new C8251w91(0, "no_response", "Gentle last check-in", "Namaste {name} ji, {service} ke liye aapki enquiry ke baare me ek aakhri baar pooch rahe hain - agar abhi zaroorat nahi hai to koi baat nahi. Jab bhi zaroorat ho, {business} yahin hai.", null, true, 17));

    public static LinkedHashMap a(VF0 vf0, C8683xt c8683xt, Map map) {
        C7314sP0 c7314sP0 = new C7314sP0();
        if (vf0 != null) {
            c7314sP0.put("name", vf0.c);
            c7314sP0.put("service", vf0.g);
            c7314sP0.put("location", vf0.i);
            c7314sP0.put("phone", vf0.d);
        }
        if (c8683xt != null) {
            c7314sP0.put("business", c8683xt.b);
            c7314sP0.put("business_phone", c8683xt.o);
            c7314sP0.put("website", c8683xt.p);
            String str = (String) SK.M(c8683xt.i);
            if (str != null) {
            }
            String str2 = vf0 != null ? vf0.i : null;
            if (str2 == null || AbstractC2396Xa2.p(str2)) {
                c7314sP0.put("location", c8683xt.d);
            }
        }
        c7314sP0.putAll(map);
        C7314sP0 b = c7314sP0.b();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = ((C7564tP0) b.entrySet()).iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!AbstractC2396Xa2.p((String) entry.getValue())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }
}
