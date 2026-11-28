package defpackage;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* renamed from: Bn2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0161Bn2 {
    public static final C0161Bn2 a = new Object();
    public static final List b = TK.m("seal", "capture", "tell_owner", "warn_intruder", "siren");

    public static final long a(long j, TimeZone timeZone) {
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(j);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static String b(EnumC0057An2 enumC0057An2) {
        int ordinal = enumC0057An2.ordinal();
        if (ordinal == 0) {
            return "Screen was woken";
        }
        if (ordinal == 1) {
            return "Phone was picked up";
        }
        if (ordinal == 2) {
            return "Charger was pulled out";
        }
        if (ordinal == 3) {
            return "Someone else tried to switch it off";
        }
        if (ordinal == 4) {
            return "Phone was unlocked with the passcode";
        }
        throw new RuntimeException();
    }

    public static String c(EnumC0057An2 enumC0057An2, int i, int i2, EnumC8912yn2 enumC8912yn2, boolean z, String str) {
        String str2;
        StringBuilder sb = new StringBuilder("[SYSTEM EVENT - TOUCH GUARD] ");
        if (z) {
            sb.append("GOD MODE on hai. ");
        }
        sb.append("Phone ko kisi ne chhua (");
        sb.append(b(enumC0057An2));
        sb.append("). Is arming ka strike ");
        sb.append(i);
        sb.append(" hai. ");
        if (i2 > 0) {
            sb.append("Front camera se ");
            sb.append(i2);
            sb.append(" photo le li gayi hai. ");
        }
        if (!AbstractC2396Xa2.p(str)) {
            sb.append(str);
            sb.append(" ");
        }
        int ordinal = enumC8912yn2.ordinal();
        if (ordinal == 0) {
            str2 = "Stealth mode hai - kuch bola ya bajaya nahi gaya, sirf record hua.";
        } else if (ordinal == 1) {
            str2 = "Warning bol di gayi hai, siren abhi nahi bajaya.";
        } else if (ordinal == 2) {
            str2 = "Warning ke baad siren baja diya gaya hai.";
        } else {
            if (ordinal != 3) {
                throw new RuntimeException();
            }
            str2 = "Siren baj raha hai aur SOS contacts ko location bhej di gayi hai.";
        }
        return AbstractC6454oy.g(sb, str2, " Boss ko turant batao ki kya hua. Koi tool mat chalao - bas bol do, aur pooch lo ki touch guard band karna hai ya chalu rehne dena hai.");
    }

    public static String d(String str) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        return AbstractC1564Pa2.x(obj, "maya", true) ? "" : obj;
    }

    public static final String e(long j, TimeZone timeZone, String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, Locale.US);
        simpleDateFormat.setTimeZone(timeZone);
        return simpleDateFormat.format(new Date(j));
    }

    public static String f(int i, List list) {
        ArrayList arrayList = new ArrayList();
        if (!list.isEmpty()) {
            arrayList.add(SK.R(SK.E(list), ", ", null, null, null, 62).concat(" (saved chehra)"));
        }
        if (i == 1) {
            arrayList.add("ek anjaan chehra");
        }
        if (i > 1) {
            arrayList.add(i + " anjaan chehre");
        }
        return arrayList.isEmpty() ? "" : AbstractC1815Rl1.g("Photo me dikhe: ", SK.R(arrayList, " aur ", null, null, null, 62), ".");
    }

    public static ArrayList g(C9162zn2 c9162zn2) {
        List E = SK.E(c9162zn2.b);
        ArrayList arrayList = new ArrayList();
        for (Object obj : E) {
            if (!AbstractC2396Xa2.p((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        if (c9162zn2.c > 0) {
            arrayList2.add("anjaan");
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add("chehra nahi pehchana gaya");
        }
        return arrayList2;
    }
}
