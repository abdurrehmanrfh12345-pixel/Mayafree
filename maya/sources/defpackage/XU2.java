package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class XU2 {
    public static final WF1 a(long j, long j2) {
        return new WF1(C7891ui1.e(j), C7891ui1.f(j), C5716m02.d(j2) + C7891ui1.e(j), C5716m02.b(j2) + C7891ui1.f(j));
    }

    public static String b(C7413so c7413so, String str) {
        int i = c7413so.a;
        int i2 = c7413so.b;
        int i3 = c7413so.c;
        int i4 = c7413so.d;
        int i5 = c7413so.e;
        int i6 = c7413so.g;
        String f = f(c7413so.h);
        int i7 = c7413so.j;
        int i8 = c7413so.i;
        int i9 = c7413so.k;
        int i10 = c7413so.l;
        int i11 = c7413so.m;
        StringBuilder p = AbstractC5894mj.p(i, i2, "BARGE aec3 turn frames=", " ref_frames=", " would_pause=");
        AbstractC8195vw.x(p, i3, " would_commit=", i4, " would_resume=");
        AbstractC8195vw.x(p, i5, " max_bands=", i6, " max_excess=");
        AbstractC6454oy.h(i7, f, " lines_dropped=", " calibrating=", p);
        AbstractC8195vw.x(p, i8, " no_ref=", i9, " grace=");
        p.append(i10);
        p.append(" far=");
        p.append(i11);
        p.append(str);
        return p.toString();
    }

    public static String c(int i, C3159bo c3159bo, float f, float f2) {
        String t = AbstractC5894mj.t(i);
        String f3 = f(c3159bo.c);
        String j = j(f);
        String f4 = Float.isNaN(f2) ? "-" : f(f2);
        StringBuilder g = AbstractC8232w42.g("BARGE aec3 would=", t, " bands=");
        AbstractC8195vw.t(c3159bo.b, " excess=", f3, " prob=", g);
        g.append(j);
        g.append(" ref=");
        g.append(c3159bo.d ? 1 : 0);
        g.append(" est_db=");
        g.append(f4);
        return g.toString();
    }

    public static String d(String str, float f, float f2, float f3, String str2, Float f4, Float f5, String str3) {
        String f6 = f(f);
        String f7 = f(f2);
        String f8 = f(f3);
        String f9 = f(-22.0f);
        String concat = str2.length() == 0 ? "" : " by=".concat(str2);
        String concat2 = f4 == null ? "" : " broad_db=".concat(f(f4.floatValue()));
        String concat3 = f5 == null ? "" : " gate_db=".concat(f(f5.floatValue()));
        String concat4 = str3 != null ? " front=".concat(str3) : "";
        StringBuilder o = AbstractC8195vw.o("BARGE far at=", str, " est_db=", f6, " mic_db=");
        AbstractC3637di0.o(o, f7, " her_db=", f8, " near_db=");
        AbstractC3637di0.o(o, f9, concat, concat2, concat3);
        o.append(concat4);
        return o.toString();
    }

    public static String e(C1523Oq1 c1523Oq1, boolean z) {
        String str;
        float f = c1523Oq1.b;
        String f2 = Float.isNaN(f) ? "-" : f(f);
        float f3 = c1523Oq1.c;
        String f4 = Float.isNaN(f3) ? "-" : f(f3);
        String f5 = f(c1523Oq1.f);
        if (z) {
            str = " need_ms=" + c1523Oq1.g;
        } else {
            str = "";
        }
        StringBuilder o = AbstractC8195vw.o(" est_db=", f2, " her_db=", f4, " run_ms=");
        o.append(c1523Oq1.d);
        o.append(" loud=");
        AbstractC3637di0.o(o, c1523Oq1.e, " gate_db=", f5, str);
        o.append(" front=");
        o.append(c1523Oq1.h);
        return o.toString();
    }

    public static String f(float f) {
        return String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
    }

    public static String g(String str) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (obj.length() == 0) {
            return "";
        }
        List d0 = AbstractC1564Pa2.d0(obj, new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : d0) {
            if (((String) obj2).length() > 0) {
                arrayList.add(obj2);
            }
        }
        return " reason=".concat(SK.R(arrayList, ",", null, null, null, 62));
    }

    public static String h(long j, long j2, String str, String str2) {
        String g = g(str2);
        StringBuilder n = AbstractC8195vw.n("BARGE resume why=", str, " pause_ms=", j);
        n.append(" refeed_ms=");
        n.append(j2);
        n.append(g);
        return n.toString();
    }

    public static String i(String str) {
        StringBuilder sb = new StringBuilder();
        String obj = AbstractC1564Pa2.s0(str).toString();
        int length = obj.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char charAt = obj.charAt(i);
            if (AbstractC5857mZ2.c(charAt)) {
                z = true;
            } else {
                if (z && sb.length() > 0) {
                    sb.append(',');
                }
                if (charAt == '=') {
                    charAt = ':';
                }
                sb.append(charAt);
                z = false;
            }
        }
        return sb.length() == 0 ? "-" : sb.toString();
    }

    public static String j(float f) {
        return String.format(Locale.ROOT, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
    }

    public static int k(Object obj) {
        return (int) (Integer.rotateLeft((int) ((obj == null ? 0 : obj.hashCode()) * (-862048943)), 15) * 461845907);
    }
}
