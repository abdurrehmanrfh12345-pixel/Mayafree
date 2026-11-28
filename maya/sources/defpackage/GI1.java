package defpackage;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.time.temporal.ChronoUnit;
import java.util.Locale;

/* loaded from: classes.dex */
public final class GI1 {
    public static final ZoneId a = ZoneId.of("Asia/Kolkata");
    public static final DateTimeFormatter b = DateTimeFormatter.ofPattern("d MMMM", Locale.ENGLISH);

    public static String a(ZonedDateTime zonedDateTime) {
        int hour = zonedDateTime.getHour();
        return AbstractC3637di0.l((4 > hour || hour >= 12) ? (12 > hour || hour >= 16) ? (16 > hour || hour >= 20) ? "raat" : "shaam" : "dopahar" : "subah", zonedDateTime.getHour() % 12 != 0 ? zonedDateTime.getHour() % 12 : 12, " ", zonedDateTime.getMinute() == 0 ? "" : AbstractC5894mj.s(":", AbstractC1564Pa2.U(String.valueOf(zonedDateTime.getMinute()), 2, '0')), " baje");
    }

    public static String b(String str) {
        return str.length() == 0 ? "" : AbstractC1815Rl1.g(" Aur photos chahiye to pack is link pe mil jayega: ", str, " - ye link chat me likh do; bolte waqt poora link mat padhna, bas itna bolo ki website pe photo pack le sakte ho.");
    }

    public static String c(long j, long j2, boolean z, ZoneId zoneId) {
        String a2;
        String str;
        if (j <= 0) {
            return z ? "agle hafte" : "kal subah";
        }
        if (j <= j2) {
            return "thodi der me";
        }
        ZonedDateTime atZone = Instant.ofEpochMilli(j2).atZone(zoneId);
        ZonedDateTime atZone2 = Instant.ofEpochMilli(j).atZone(zoneId);
        long between = ChronoUnit.DAYS.between(atZone.toLocalDate(), atZone2.toLocalDate());
        if (between <= 0) {
            a2 = a(atZone2);
            str = "aaj ";
        } else {
            if (between == 1 && atZone2.getHour() < 12) {
                return (atZone.getHour() >= 21 && atZone2.getHour() == 0 && atZone2.getMinute() == 0) ? "aaj raat 12 baje ke baad" : "kal subah";
            }
            if (between != 1) {
                return AbstractC5894mj.j(between < 7 ? atZone2.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ENGLISH) : b.format(atZone2), " ko");
            }
            a2 = a(atZone2);
            str = "kal ";
        }
        return AbstractC5894mj.s(str, a2);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static EI1 d(AI1 ai1, FI1 fi1, long j, boolean z, int i) {
        String str;
        EI1 ei1;
        BI1 bi1;
        Integer num;
        Integer num2;
        int intValue;
        Integer num3;
        String str2;
        boolean z2 = (i & 16) != 0 ? false : z;
        Instant ofEpochMilli = Instant.ofEpochMilli(j);
        ZoneId zoneId = a;
        String localDate = ofEpochMilli.atZone(zoneId).toLocalDate().toString();
        String str3 = z2 ? "Isliye ye edit Gemini/ChatGPT app se karwa rahi hoon - photo aur instruction wahan bhej di. User ko ek line me yahi bolo - in-app limit lagi hai, par Gemini/ChatGPT se karwa rahi hoon, result wahin dikhega. Sirf 'limit khatam' bolke mat ruko. Agli edit maange to bhi edit_photo hi bulao - wo khud Gemini/ChatGPT se karwa dega." : "Isliye ye photo Gemini/ChatGPT app se banwa rahi hoon. User ko ek line me yahi bolo - in-app limit lagi hai, par Gemini/ChatGPT se banwa rahi hoon. Sirf 'limit khatam' bolke mat ruko. Agli photo maange to bhi generate_image hi bulao - wo khud Gemini/ChatGPT se banwa degi.";
        str = "";
        if (ai1 instanceof C8037vI1) {
            if (!TX2.b(fi1.a, localDate) && (bi1 = ((C8037vI1) ai1).c) != null) {
                Integer num4 = null;
                int i2 = bi1.a;
                int i3 = bi1.b;
                if (i3 > 0) {
                    int i4 = i3 - i2;
                    if (i4 < 0) {
                        i4 = 0;
                    }
                    num = Integer.valueOf(i4);
                } else {
                    num = null;
                }
                int i5 = bi1.c;
                int i6 = bi1.d;
                if (i6 > 0) {
                    int i7 = i6 - i5;
                    if (i7 < 0) {
                        i7 = 0;
                    }
                    num2 = Integer.valueOf(i7);
                } else {
                    num2 = null;
                }
                Integer num5 = (Integer) SK.Z(AbstractC6140ni.v(new Integer[]{num, num2}));
                if (num5 != null && (intValue = num5.intValue()) <= 3) {
                    if (i6 > 0) {
                        int i8 = i6 - i5;
                        if (i8 < 0) {
                            i8 = 0;
                        }
                        num3 = Integer.valueOf(i8);
                    } else {
                        num3 = null;
                    }
                    if (num3 != null) {
                        int intValue2 = num3.intValue();
                        if (i3 > 0) {
                            int i9 = i3 - i2;
                            if (i9 < 0) {
                                i9 = 0;
                            }
                            num4 = Integer.valueOf(i9);
                        }
                        if (num4 == null || intValue2 < num4.intValue()) {
                            str2 = "Is hafte ki";
                            str = intValue == 0 ? intValue != 1 ? IB0.g(intValue, str2, " ", " photo aur baaki hain.") : str2.concat(" 1 photo aur baaki hai.") : str2.concat(" ye aakhri photo thi.");
                        }
                    }
                    str2 = "Aaj ki";
                    str = intValue == 0 ? intValue != 1 ? IB0.g(intValue, str2, " ", " photo aur baaki hain.") : str2.concat(" 1 photo aur baaki hai.") : str2.concat(" ye aakhri photo thi.");
                }
            }
            String str4 = str;
            return new EI1(1, 56, str4, null, str4.length() > 0, false, false);
        }
        if (ai1 instanceof C8787yI1) {
            C8787yI1 c8787yI1 = (C8787yI1) ai1;
            String str5 = c8787yI1.a;
            if (AbstractC2396Xa2.o(str5, "promax")) {
                return new EI1(2, 60, "Meri apni photo service abhi band hai.", null, false, false, false);
            }
            boolean b2 = TX2.b(fi1.b, localDate);
            String str6 = c8787yI1.c;
            if (b2) {
                ei1 = new EI1(2, 60, AbstractC5894mj.j(z2 ? "Ek chhoti line me halke se bolo: Pro Max hota to ye photo main yahin edit kar deti." : "Ek chhoti line me halke se bolo: Pro Max hota to ye photo main yahin bana deti.", b(str6)), null, false, false, false);
            } else {
                ei1 = new EI1(2, 52, AbstractC5894mj.j(AT0.i("Ye bhi user ko halke, masti wale andaaz me ek line me bolo (taana nahi): ", z2 ? "Pro Max wale ki photo main khud yahin edit kar deti hoon - bina kisi key ke, seedhi gallery me." : "Pro Max wale ki photo main khud yahin bana deti hoon - kisi bhi size me, bina kisi key ke, seedhi gallery me.", " ", str5.equalsIgnoreCase("licensed") ? "Pro Max add kar lo" : "Pro Max le lo", ", phir photo ka maza yahin!"), b(str6)), null, false, true, false);
            }
        } else {
            boolean z3 = ai1 instanceof C7037rI1;
            String str7 = fi1.c;
            if (z3) {
                if (TX2.b(str7, localDate)) {
                    return new EI1(2, 28, "App ki apni photo limit abhi lagi hui hai.", str3, false, false, false);
                }
                C7037rI1 c7037rI1 = (C7037rI1) ai1;
                int i10 = c7037rI1.c;
                str = i10 > 0 ? AbstractC8195vw.f(i10, " ") : "";
                String c = c(c7037rI1.a, j, false, zoneId);
                String b3 = b(c7037rI1.d);
                StringBuilder o = AbstractC8195vw.o("Meri app ki apni aaj ki ", str, "photo ki limit poori ho gayi - ", c, " phir khulegi.");
                o.append(b3);
                ei1 = new EI1(2, 12, o.toString(), str3, false, false, true);
            } else if (ai1 instanceof C7287sI1) {
                if (TX2.b(str7, localDate)) {
                    return new EI1(2, 28, "App ki apni photo limit abhi lagi hui hai.", str3, false, false, false);
                }
                C7287sI1 c7287sI1 = (C7287sI1) ai1;
                int i11 = c7287sI1.c;
                str = i11 > 0 ? AbstractC8195vw.f(i11, " ") : "";
                String c2 = c(c7287sI1.a, j, true, zoneId);
                String b4 = b(c7287sI1.d);
                StringBuilder o2 = AbstractC8195vw.o("Meri app ki apni is hafte ki ", str, "photo ki limit poori ho gayi - ", c2, " phir khulegi.");
                o2.append(b4);
                ei1 = new EI1(2, 12, o2.toString(), str3, false, false, true);
            } else {
                if (ai1.equals(C6538pI1.a)) {
                    return new EI1(2, 60, "Meri photo service abhi busy hai.", null, false, false, false);
                }
                if (ai1.equals(C7787uI1.a)) {
                    return new EI1(2, 60, "Meri apni photo service abhi band hai.", null, false, false, false);
                }
                if (ai1.equals(C6288oI1.a)) {
                    return new EI1(2, 60, "Meri apni photo service ka aaj ka kota hamari taraf se khatam ho gaya.", null, false, false, false);
                }
                if (ai1 instanceof C6788qI1) {
                    return new EI1(2, 60, "Meri photo service se ye photo nahi ban paayi.", null, false, false, false);
                }
                if (ai1 instanceof C6038nI1) {
                    return new EI1(2, 60, "Meri photo service ne ye photo nahi li (file usko theek nahi lagi).", null, false, false, false);
                }
                if (ai1 instanceof C9037zI1) {
                    return new EI1(2, 60, "Meri photo service tak abhi pahunch nahi paayi.", null, false, false, false);
                }
                if (ai1 instanceof C8537xI1) {
                    return new EI1(2, 60, "Meri photo service ne abhi request nahi maani.", null, false, false, false);
                }
                if (ai1 instanceof C7537tI1) {
                    return new EI1(2, 60, "", null, false, false, false);
                }
                if (!(ai1 instanceof C8287wI1)) {
                    throw new RuntimeException();
                }
                ei1 = new EI1(3, 60, ((C8287wI1) ai1).a.equalsIgnoreCase("provider") ? "Ye photo mana ho gayi - Photo NAHI bani. Isi cheez ko khud shabd badal ke dobara MAT bhejo; user ko bata do aur ek alag idea suggest karo, ya poocho kya banana hai." : "Aisi photo nahi bana sakti. Photo NAHI bani - kisi aur app me bhi nahi banaungi.", null, false, false, false);
            }
        }
        return ei1;
    }
}
