package defpackage;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/* renamed from: Qv1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1751Qv1 {
    public static final DateTimeFormatter a;
    public static final DateTimeFormatter b;

    static {
        Locale locale = Locale.ENGLISH;
        a = DateTimeFormatter.ofPattern("d MMMM", locale);
        b = DateTimeFormatter.ofPattern("H:mm", locale);
    }

    public static String a(EnumC5044jK0 enumC5044jK0, AbstractC6829qS2 abstractC6829qS2, ZoneId zoneId) {
        if (abstractC6829qS2 != null) {
            return b(abstractC6829qS2, zoneId);
        }
        if (enumC5044jK0 == EnumC5044jK0.b0) {
            return "Is kaam ki apni limit poori ho gayi, isliye ye kaam yahin ruk gaya. Baaki baat chalti rahegi.";
        }
        if (enumC5044jK0.c() || enumC5044jK0 == EnumC5044jK0.Z) {
            return "Agentic plan ke server me abhi dikkat hai, hamari taraf se - tumhe kuch nahi karna. Thodi der normal mode chalega.";
        }
        if (!enumC5044jK0.b() && enumC5044jK0 != EnumC5044jK0.e0) {
            enumC5044jK0 = null;
        }
        if (enumC5044jK0 != null) {
            return enumC5044jK0.a();
        }
        return null;
    }

    public static String b(AbstractC6829qS2 abstractC6829qS2, ZoneId zoneId) {
        String l;
        boolean z = abstractC6829qS2 instanceof C2167Uv1;
        DateTimeFormatter dateTimeFormatter = b;
        if (z) {
            long j = ((C2167Uv1) abstractC6829qS2).a;
            String str = "raat 12 baje";
            if (j > 0) {
                ZonedDateTime atZone = Instant.ofEpochMilli(j).atZone(zoneId);
                if (atZone.getHour() != 0 || atZone.getMinute() != 0) {
                    str = AbstractC5894mj.j(dateTimeFormatter.format(atZone), " baje");
                }
            }
            return AbstractC1815Rl1.g("Agentic plan ki aaj ki limit poori ho gayi. Ye ", str, " phir khul jayegi - tab tak normal mode chalega.");
        }
        boolean z2 = abstractC6829qS2 instanceof C2271Vv1;
        DateTimeFormatter dateTimeFormatter2 = a;
        if (z2) {
            long j2 = ((C2271Vv1) abstractC6829qS2).a;
            if (j2 <= 0) {
                l = "agle hafte";
            } else {
                ZonedDateTime atZone2 = Instant.ofEpochMilli(j2).atZone(zoneId);
                String j3 = AbstractC5894mj.j(dateTimeFormatter2.format(atZone2), " ko");
                l = (atZone2.getHour() == 0 && atZone2.getMinute() == 0) ? j3 : AbstractC2628Zg2.l(j3, " ", dateTimeFormatter.format(atZone2), " baje");
            }
            return AbstractC1815Rl1.g("Agentic plan ki is hafte ki limit poori ho gayi. Ye ", l, " phir khul jayegi - tab tak normal mode chalega.");
        }
        if (abstractC6829qS2.equals(C1855Rv1.d)) {
            return "Is licence pe Agentic plan active nahi hai. Ise hamari website ke dashboard se le sakte ho - tab tak normal mode chalega.";
        }
        if (abstractC6829qS2 instanceof C2063Tv1) {
            long j4 = ((C2063Tv1) abstractC6829qS2).a;
            return AbstractC5894mj.j(j4 > 0 ? AbstractC1815Rl1.g("Tumhara Agentic plan ", dateTimeFormatter2.format(Instant.ofEpochMilli(j4).atZone(zoneId)), " ko khatam ho gaya. ") : "Tumhara Agentic plan khatam ho gaya hai. ", "hamari website ke dashboard pe renew kar lo - tab tak normal mode chalega.");
        }
        if (abstractC6829qS2.equals(C1855Rv1.g)) {
            return "Agentic plan abhi sirf testing me hai, is phone ke liye abhi khula nahi hai. Tab tak normal mode chalega.";
        }
        if (abstractC6829qS2 instanceof C2375Wv1) {
            return "Agentic plan ke liye is phone pe active licence chahiye, aur server ke hisaab se abhi nahi hai. Tab tak normal mode chalega.";
        }
        if (abstractC6829qS2 instanceof C2583Yv1) {
            return "Agentic plan band hai kyunki ye licence ya ye phone block kiya gaya hai. Support se baat karo - tab tak normal mode chalega.";
        }
        if (abstractC6829qS2.equals(C1855Rv1.f)) {
            return "Agentic plan abhi hamare server pe band hai - tumhare phone ya internet me koi dikkat nahi. Tab tak normal mode chalega.";
        }
        if (abstractC6829qS2 instanceof C1959Sv1) {
            return "Agentic plan ka server abhi busy hai. Thodi der me phir bolo.";
        }
        if (abstractC6829qS2 instanceof C2687Zv1) {
            return ((C2687Zv1) abstractC6829qS2).a == 1 ? "Agentic plan ka server abhi nahi mil raha. Internet dekh lo, phir bolo." : "Agentic plan ke server me abhi dikkat hai, hamari taraf se. Thodi der me phir bolo.";
        }
        if (abstractC6829qS2.equals(C1855Rv1.c)) {
            return "Phone ki date ya time galat lag rahi hai, isliye Agentic plan nahi khula. Settings me Date & time theek karo.";
        }
        if (abstractC6829qS2 instanceof C2479Xv1) {
            return "Agentic plan ke server ne abhi request nahi maani. Ek baar phir bolo.";
        }
        if (abstractC6829qS2.equals(C1855Rv1.e) ? true : abstractC6829qS2.equals(C1855Rv1.b)) {
            return null;
        }
        throw new RuntimeException();
    }
}
