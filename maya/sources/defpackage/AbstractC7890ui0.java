package defpackage;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* renamed from: ui0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7890ui0 {
    public static final DateTimeFormatter a = DateTimeFormatter.ofPattern("d MMMM", Locale.ENGLISH);

    /* JADX WARN: Removed duplicated region for block: B:11:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0095 A[LOOP:1: B:28:0x008d->B:30:0x0095, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00af A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C7390si0 a(C5641li0 c5641li0, C4195fw1 c4195fw1, long j, ZoneId zoneId) {
        long j2;
        C5891mi0 c5891mi0;
        Iterator it;
        boolean hasNext;
        long j3;
        C5641li0 c5641li02 = C5641li0.b;
        long j4 = AS2.j(j, zoneId);
        if (c4195fw1 != null) {
            long j5 = c4195fw1.g;
            Long valueOf = Long.valueOf(j5);
            if (1 > j5 || j5 > j) {
                valueOf = null;
            }
            if (valueOf != null) {
                j2 = AS2.j(valueOf.longValue(), zoneId);
                Map map = c5641li0.a;
                Long l = (Long) SK.Z(map.keySet());
                long min = Math.min(Math.max(j2, l == null ? l.longValue() : j4), j4);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    long longValue = ((Number) entry.getKey()).longValue();
                    if (min <= longValue && longValue <= j4) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Collection values = linkedHashMap.values();
                c5891mi0 = new C5891mi0();
                it = values.iterator();
                while (true) {
                    hasNext = it.hasNext();
                    j3 = c5891mi0.c;
                    if (hasNext) {
                        return new C7390si0(c5891mi0.a, c5891mi0.b, min, j3 / 60000);
                    }
                    C5891mi0 c5891mi02 = (C5891mi0) it.next();
                    c5891mi0 = new C5891mi0(j3 + c5891mi02.c, c5891mi0.a + c5891mi02.a, c5891mi0.b + c5891mi02.b);
                }
            }
        }
        j2 = j4 - 6;
        Map map2 = c5641li0.a;
        Long l2 = (Long) SK.Z(map2.keySet());
        long min2 = Math.min(Math.max(j2, l2 == null ? l2.longValue() : j4), j4);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        while (r9.hasNext()) {
        }
        Collection values2 = linkedHashMap2.values();
        c5891mi0 = new C5891mi0();
        it = values2.iterator();
        while (true) {
            hasNext = it.hasNext();
            j3 = c5891mi0.c;
            if (hasNext) {
            }
            C5891mi0 c5891mi022 = (C5891mi0) it.next();
            c5891mi0 = new C5891mi0(j3 + c5891mi022.c, c5891mi0.a + c5891mi022.a, c5891mi0.b + c5891mi022.b);
        }
    }

    public static String b(long j, ZoneId zoneId) {
        String str;
        ZonedDateTime atZone = Instant.ofEpochMilli(j).atZone(zoneId);
        int hour = atZone.getHour();
        String str2 = (4 > hour || hour >= 12) ? (12 > hour || hour >= 16) ? (16 > hour || hour >= 20) ? "raat" : "shaam" : "dopahar" : "subah";
        int hour2 = atZone.getHour() % 12;
        int i = hour2 != 0 ? hour2 : 12;
        if (atZone.getMinute() == 0) {
            str = String.valueOf(i);
        } else {
            str = i + ":" + AbstractC1564Pa2.U(String.valueOf(atZone.getMinute()), 2, '0');
        }
        return AbstractC2628Zg2.l(str2, " ", str, " baje");
    }

    public static C7640ti0 c(C4195fw1 c4195fw1, long j, ZoneId zoneId) {
        int i;
        if (c4195fw1 != null && c4195fw1.f) {
            long j2 = c4195fw1.a;
            if (j2 <= j || c4195fw1.h > j2) {
                return null;
            }
            C5641li0 c5641li0 = C5641li0.b;
            long j3 = AS2.j(j2 - 14400000, zoneId) - AS2.j(j, zoneId);
            if (j3 <= 0) {
                i = 3;
            } else if (j3 == 1) {
                i = 2;
            } else if (j3 == 2) {
                i = 1;
            }
            return new C7640ti0(i, j2);
        }
        return null;
    }

    public static String d(C7390si0 c7390si0) {
        int i = c7390si0.c;
        if (i == 0) {
            return null;
        }
        String format = a.format(LocalDate.ofEpochDay(c7390si0.a));
        String f = i == 1 ? "1 baat ka jawab diya" : AbstractC8195vw.f(i, " baaton ka jawab diya");
        int i2 = c7390si0.b;
        String i3 = i2 > 0 ? AbstractC5894mj.i(", aur unme se ", i2, " kaam poore kiye") : "";
        long j = c7390si0.d;
        String f2 = j >= 1 ? AbstractC1815Rl1.f(j, " Kul ", " minute baatcheet hui.") : "";
        StringBuilder h = AbstractC8232w42.h(format, " se ab tak is phone pe maine tumhari ", f, i3, ".");
        h.append(f2);
        return h.toString();
    }
}
