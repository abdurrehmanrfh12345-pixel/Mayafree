package defpackage;

/* loaded from: classes.dex */
public abstract class NX2 {
    public static final C0099Ay0 a(long j, long j2) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return new C0099Ay0(i, i2, ((int) (j2 >> 32)) + i, ((int) (j2 & 4294967295L)) + i2);
    }

    public static float b(float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = (((((f3 * f6) + ((f2 * f5) + (f * f4))) - (f4 * f5)) - (f2 * f3)) - (f * f6)) * 0.5f;
        return f7 < 0.0f ? -f7 : f7;
    }

    public static float c(float f, float f2, float f3, float f4) {
        return (f * f4) - (f2 * f3);
    }

    public static void d(StringBuilder sb, String str, String str2) {
        String c = PX2.c(str2);
        if (c.length() > 0) {
            sb.append(str);
            sb.append(": ");
            sb.append(c);
            sb.append('\n');
        }
    }

    public static String e(C8683xt c8683xt) {
        if (c8683xt == null) {
            return "BUSINESS PROFILE: none saved. Write generically and do not invent a business name, prices, offers or contact details.";
        }
        String str = c8683xt.b;
        if (AbstractC2396Xa2.p(str)) {
            return "BUSINESS PROFILE: none saved. Write generically and do not invent a business name, prices, offers or contact details.";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("BUSINESS PROFILE (approved facts — the only claims you may make):\n");
        d(sb, "Name", str);
        d(sb, "Type", c8683xt.c);
        d(sb, "Location", c8683xt.d);
        d(sb, "Target audience", c8683xt.e);
        d(sb, "Services/products", SK.R(c8683xt.f, "; ", null, null, null, 62));
        d(sb, "USPs", SK.R(c8683xt.g, "; ", null, null, null, 62));
        d(sb, "Current offers", SK.R(c8683xt.i, "; ", null, null, null, 62));
        d(sb, "FAQs", SK.R(c8683xt.j, " | ", null, null, null, 62));
        d(sb, "Brand tone", c8683xt.h);
        d(sb, "Handle", c8683xt.k);
        d(sb, "Phone/WhatsApp", c8683xt.o);
        d(sb, "Website", c8683xt.p);
        d(sb, "Content pillars", SK.R(c8683xt.c(), ", ", null, null, null, 62));
        sb.append("Write the content in: ");
        sb.append(c8683xt.b());
        if (c8683xt.b().equalsIgnoreCase("Hinglish") || c8683xt.b().equalsIgnoreCase("Hindi")) {
            sb.append(" (Roman/Latin script only, never Devanagari)");
        }
        return AbstractC6454oy.g(sb, ".\n", "RULES: never invent a price, discount, guarantee, award, statistic, testimonial or contact detail that is not listed above. If a detail is missing, write around it.");
    }

    public static final C0099Ay0 f(WF1 wf1) {
        return new C0099Ay0(Math.round(wf1.a), Math.round(wf1.b), Math.round(wf1.c), Math.round(wf1.d));
    }
}
