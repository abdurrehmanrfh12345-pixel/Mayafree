package defpackage;

import java.util.Locale;

/* loaded from: classes.dex */
public abstract class NZ2 {
    public static C1854Rv0 a;

    public static EnumC5044jK0 a(int i, String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        return ((AbstractC1564Pa2.x(lowerCase, "tool", false) || AbstractC1564Pa2.x(lowerCase, "function call", false)) && (AbstractC1564Pa2.x(lowerCase, "support", false) || AbstractC1564Pa2.x(lowerCase, "no endpoints", false) || AbstractC1564Pa2.x(lowerCase, "not available", false))) ? EnumC5044jK0.R : (i == 402 && AbstractC1564Pa2.x(lowerCase, "openrouter_in_flight_budget", false)) ? EnumC5044jK0.S : (i == 402 || (AbstractC1564Pa2.x(lowerCase, "insufficient", false) && (AbstractC1564Pa2.x(lowerCase, "balance", false) || AbstractC1564Pa2.x(lowerCase, "credit", false) || AbstractC1564Pa2.x(lowerCase, "quota", false)))) ? EnumC5044jK0.P : (i == 401 || i == 403 || AbstractC1564Pa2.x(lowerCase, "valid api key", false) || AbstractC1564Pa2.x(lowerCase, "api_key_invalid", false)) ? EnumC5044jK0.O : (i == 404 || (AbstractC1564Pa2.x(lowerCase, "model", false) && (AbstractC1564Pa2.x(lowerCase, "not found", false) || AbstractC1564Pa2.x(lowerCase, "does not exist", false) || AbstractC1564Pa2.x(lowerCase, "invalid model", false) || AbstractC1564Pa2.x(lowerCase, "not a valid model", false) || AbstractC1564Pa2.x(lowerCase, "no such model", false)))) ? EnumC5044jK0.Q : i == 429 ? (AbstractC1564Pa2.x(lowerCase, "exceeded your current quota", false) && (EnumC5044jK0.N.a(lowerCase) || AbstractC1564Pa2.x(lowerCase, "perday", false))) ? EnumC5044jK0.U : AbstractC5325kR2.j(i, str) == 2 ? EnumC5044jK0.T : EnumC5044jK0.S : (i == 0 || i == 408 || i >= 500) ? EnumC5044jK0.W : EnumC5044jK0.Z;
    }

    public static String b(InterfaceC5721m12 interfaceC5721m12) {
        if (interfaceC5721m12 instanceof C4720i12) {
            return ((C4720i12) interfaceC5721m12).a;
        }
        if (interfaceC5721m12 instanceof C5220k12) {
            return ((C5220k12) interfaceC5721m12).a;
        }
        if (interfaceC5721m12 instanceof C5471l12) {
            return ((C5471l12) interfaceC5721m12).a;
        }
        if (interfaceC5721m12 instanceof C4969j12) {
            return String.valueOf(((C4969j12) interfaceC5721m12).a);
        }
        throw new RuntimeException();
    }
}
