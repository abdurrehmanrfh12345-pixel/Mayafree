package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: nU2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6087nU2 {
    public static C1854Rv0 a;

    public static long a(int i, long j) {
        long j2 = i;
        AbstractC9082zT2.d("sampleRate must be greater than 0.", j2 > 0);
        return (TimeUnit.SECONDS.toNanos(1L) * j) / j2;
    }

    public static C0795Hq0 b(String str, String str2, Integer num, Boolean bool) {
        EnumC0587Fq0 enumC0587Fq0;
        EnumC0587Fq0 enumC0587Fq02;
        EnumC0587Fq0 enumC0587Fq03 = EnumC0587Fq0.RED;
        EnumC0587Fq0[] values = EnumC0587Fq0.values();
        int length = values.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            enumC0587Fq0 = null;
            if (i2 >= length) {
                enumC0587Fq02 = null;
                break;
            }
            enumC0587Fq02 = values[i2];
            if (TX2.b(enumC0587Fq02.N, str)) {
                break;
            }
            i2++;
        }
        if (enumC0587Fq02 != null) {
            enumC0587Fq03 = enumC0587Fq02;
        }
        EnumC0587Fq0 enumC0587Fq04 = EnumC0587Fq0.ORANGE;
        EnumC0587Fq0[] values2 = EnumC0587Fq0.values();
        int length2 = values2.length;
        while (true) {
            if (i >= length2) {
                break;
            }
            EnumC0587Fq0 enumC0587Fq05 = values2[i];
            if (TX2.b(enumC0587Fq05.N, str2)) {
                enumC0587Fq0 = enumC0587Fq05;
                break;
            }
            i++;
        }
        if (enumC0587Fq0 != null) {
            enumC0587Fq04 = enumC0587Fq0;
        }
        return new C0795Hq0(enumC0587Fq03, enumC0587Fq04, BU2.l(num.intValue(), 50, 150), bool.booleanValue());
    }

    public static long c(int i, long j) {
        long j2 = i;
        AbstractC9082zT2.d("bytesPerFrame must be greater than 0.", j2 > 0);
        return j / j2;
    }

    public static List d(String str, float f, InterfaceC0543Ff0 interfaceC0543Ff0) {
        if (f <= 0.0f) {
            return Collections.singletonList(str);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = AbstractC1564Pa2.e0(str, new String[]{"\n"}).iterator();
        while (it.hasNext()) {
            String obj = AbstractC1564Pa2.s0((String) it.next()).toString();
            if (obj.length() == 0) {
                arrayList.add("");
            } else {
                StringBuilder sb = new StringBuilder();
                for (String str2 : new C6534pH1("\\s+").h(0, obj)) {
                    String str3 = sb.length() == 0 ? str2 : ((Object) sb) + " " + str2;
                    if (((Number) interfaceC0543Ff0.l(str3)).floatValue() <= f) {
                        sb = new StringBuilder(str3);
                    } else {
                        if (sb.length() > 0) {
                            arrayList.add(sb.toString());
                        }
                        if (((Number) interfaceC0543Ff0.l(str2)).floatValue() <= f) {
                            sb = new StringBuilder(str2);
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            StringBuilder sb2 = new StringBuilder();
                            int length = str2.length();
                            for (int i = 0; i < length; i++) {
                                char charAt = str2.charAt(i);
                                String str4 = sb2.toString() + charAt;
                                if (sb2.length() <= 0 || ((Number) interfaceC0543Ff0.l(str4)).floatValue() <= f) {
                                    sb2 = new StringBuilder(str4);
                                } else {
                                    arrayList2.add(sb2.toString());
                                    sb2 = new StringBuilder();
                                    sb2.append(charAt);
                                }
                            }
                            arrayList2.add(sb2.toString());
                            YK.w(SK.G(arrayList2), arrayList);
                            sb = new StringBuilder((String) SK.S(arrayList2));
                        }
                    }
                }
                if (sb.length() > 0) {
                    arrayList.add(sb.toString());
                }
            }
        }
        return arrayList.isEmpty() ? Collections.singletonList("") : arrayList;
    }
}
