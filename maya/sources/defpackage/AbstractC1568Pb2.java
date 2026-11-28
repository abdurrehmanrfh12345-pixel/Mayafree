package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: Pb2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1568Pb2 {
    public static final List a = TK.m("thank you", "thanks for", "thankyou", "success", "successful", "successfully", "submitted", "has been received", "we have received", "received your", "confirmed", "is confirmed", "confirmation number", "booking id", "order id", "order number", "order placed", "order has been placed", "booking confirmed", "payment successful", "payment received", "registration successful", "registered successfully", "application submitted", "message sent", "sent successfully", "we will get back", "we'll get back", "we will contact", "shukriya", "dhanyavaad", "dhanyawad", "safal", "धन्यवाद", "सफल", "सफलतापूर्वक", "प्राप्त");
    public static final List b = TK.m("error", "failed", "failure", "unsuccessful", "invalid", "incorrect", "try again", "went wrong", "not valid", "is required", "required field", "this field is required", "please enter", "please fill", "please select", "declined", "denied", "could not", "couldn't", "unable to", "galat", "asafal", "त्रुटि", "असफल", "विफल", "गलत");
    public static final C6534pH1 c = new C6534pH1("[\\n.!?\\u0964]+");

    public static String a(String str, String str2) {
        Object obj;
        List h = c.h(0, str);
        ArrayList arrayList = new ArrayList(UK.t(h, 10));
        Iterator it = h.iterator();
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
        Iterator it3 = arrayList2.iterator();
        while (true) {
            if (!it3.hasNext()) {
                obj = null;
                break;
            }
            obj = it3.next();
            if (BT2.c(BT2.d((String) obj), str2)) {
                break;
            }
        }
        String str3 = (String) obj;
        return str3 == null ? str2 : str3.length() <= 160 ? str3 : AbstractC5894mj.j(AbstractC1564Pa2.u0(AbstractC1564Pa2.p0(160, str3)).toString(), "...");
    }
}
