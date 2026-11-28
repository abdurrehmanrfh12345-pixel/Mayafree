package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* renamed from: oe0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6375oe0 {
    public static final List a = TK.m(AbstractC7835uU1.h("name", "naam", "fullname", "full"), AbstractC7835uU1.h("phone", "mobile", "contact", "whatsapp", "tel"), AbstractC7835uU1.h("email", "mail", "e"), AbstractC7835uU1.h("message", "msg", "query", "comment", "comments", "details", "description", "sandesh"), AbstractC7835uU1.h("address", "pata"), AbstractC7835uU1.h("city", "shahar"), AbstractC7835uU1.h("pincode", "pin", "zip", "postal"), AbstractC7835uU1.h("subject", "topic"), AbstractC7835uU1.h("company", "organisation", "organization", "business"));

    public static ArrayList a(String str) {
        if (str == null) {
            str = "";
        }
        List p = AbstractC8195vw.p("[^\\p{L}\\p{N}]+", 0, AbstractC1815Rl1.l("([a-z])([A-Z])", str, "$1 $2").toLowerCase(Locale.ROOT));
        ArrayList arrayList = new ArrayList();
        for (Object obj : p) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
