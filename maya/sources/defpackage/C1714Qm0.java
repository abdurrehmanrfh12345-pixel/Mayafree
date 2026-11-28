package defpackage;

import java.util.List;
import java.util.ListIterator;

/* renamed from: Qm0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1714Qm0 {
    public static final C1714Qm0 a = new Object();
    public static final C3886ei b = new C3886ei();
    public static String c;
    public static String d;
    public static long e;

    public final synchronized String a() {
        C3886ei c3886ei = b;
        if (c3886ei.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (C1610Pm0 c1610Pm0 : SK.m0(5, SK.q0(c3886ei))) {
            String str = c1610Pm0.c ? "you replied, in " : "";
            String str2 = c1610Pm0.a;
            if (AbstractC2396Xa2.p(str2)) {
                str2 = "unknown";
            }
            String str3 = "- (" + str + ((Object) str2) + ") " + AbstractC1564Pa2.p0(260, AbstractC1564Pa2.s0(c1610Pm0.b.replace('\n', ' ')).toString());
            if (sb.length() + str3.length() > 1800) {
                break;
            }
            sb.append(str3);
            sb.append('\n');
        }
        return AbstractC1564Pa2.s0(sb.toString()).toString();
    }

    public final synchronized String b() {
        Object obj;
        String str;
        try {
            List q0 = SK.q0(b);
            ListIterator listIterator = q0.listIterator(q0.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    obj = null;
                    break;
                }
                obj = listIterator.previous();
                if (!((C1610Pm0) obj).c && (!AbstractC2396Xa2.p(r3.a))) {
                    break;
                }
            }
            C1610Pm0 c1610Pm0 = (C1610Pm0) obj;
            str = c1610Pm0 != null ? c1610Pm0.a : null;
            if (str == null) {
                str = "";
            }
        } catch (Throwable th) {
            throw th;
        }
        return str;
    }
}
