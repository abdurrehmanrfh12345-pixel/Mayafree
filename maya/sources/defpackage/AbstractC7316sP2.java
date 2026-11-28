package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* renamed from: sP2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7316sP2 {
    public static final C2747a92 a = new C2747a92(0.45d, 2200);

    public static String a(String str) {
        return AbstractC1564Pa2.s0(AbstractC1564Pa2.t0(AbstractC1564Pa2.s0(str).toString(), '\"', '\'', '`')).toString();
    }

    public static String b(String str) {
        String lowerCase = a(str).toLowerCase(Locale.ROOT);
        StringBuilder sb = new StringBuilder();
        int length = lowerCase.length();
        for (int i = 0; i < length; i++) {
            char charAt = lowerCase.charAt(i);
            if (('a' > charAt || charAt >= '{') && (('0' > charAt || charAt >= ':') && charAt != '_')) {
                break;
            }
            sb.append(charAt);
        }
        return sb.toString();
    }

    public static AbstractC7552tM0 c(J7 j7) {
        AbstractC7552tM0 c7052rM0;
        if (j7 instanceof I7) {
            String obj = AbstractC1564Pa2.s0(((I7) j7).a).toString();
            String a2 = AbstractC2272Vv2.a(obj);
            if (a2 != null) {
                return new C7052rM0(AbstractC1815Rl1.g("the eyes model was handed a placeholder too (", a2, ")"));
            }
            if (obj.length() == 0) {
                return new C6803qM0("an empty description");
            }
            if (obj.length() > 2400) {
                String substring = obj.substring(0, 2400);
                int P = AbstractC1564Pa2.P(substring, ' ', 0, 6);
                if (P > 2320) {
                    substring = substring.substring(0, P);
                }
                obj = AbstractC5894mj.j(AbstractC1564Pa2.u0(substring).toString(), " …");
            }
            c7052rM0 = new C7302sM0(obj);
        } else {
            if (!(j7 instanceof H7)) {
                if (j7 instanceof G7) {
                    return new C6803qM0("stopped");
                }
                throw new RuntimeException();
            }
            H7 h7 = (H7) j7;
            int i = h7.d;
            String str = h7.b;
            if (i == 413) {
                return new C6803qM0("too large: ".concat(AbstractC1564Pa2.p0(120, str)));
            }
            EnumC5044jK0 enumC5044jK0 = EnumC5044jK0.Q;
            EnumC5044jK0 enumC5044jK02 = h7.a;
            if (enumC5044jK02 == enumC5044jK0 || enumC5044jK02 == EnumC5044jK0.Z || enumC5044jK02 == EnumC5044jK0.R) {
                c7052rM0 = new C7052rM0(enumC5044jK02 + ": " + AbstractC1564Pa2.p0(120, str));
            } else {
                c7052rM0 = new C6803qM0(enumC5044jK02 + ": " + AbstractC1564Pa2.p0(120, str));
            }
        }
        return c7052rM0;
    }

    public static String d(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 16);
        int length = str.length();
        boolean z = false;
        boolean z2 = false;
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (z) {
                sb.append(charAt);
                z = false;
            } else if (charAt == '\\' && z2) {
                sb.append(charAt);
                z = true;
            } else if (charAt == '\"') {
                z2 = !z2;
                sb.append(charAt);
            } else if (z2 && charAt == '\n') {
                sb.append("\\n");
            } else if (z2 && charAt == '\r') {
                sb.append("\\r");
            } else if (z2 && charAt == '\t') {
                sb.append("\\t");
            } else {
                sb.append(charAt);
            }
        }
        return sb.toString();
    }

    public static void e(Context context) {
        Object rk1;
        try {
            rk1 = OC.k.v(context).f();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = H30.N;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        List list = (List) rk1;
        if (list.isEmpty()) {
            return;
        }
        C4911in1 f = C4911in1.g.f(context);
        Iterator it = list.iterator();
        int i = 0;
        long j = 0;
        int i2 = 0;
        long j2 = 0;
        while (it.hasNext()) {
            for (PC pc : ((FS) it.next()).c) {
                long j3 = pc.c;
                if (j3 > j) {
                    if (i2 >= 2000) {
                        context.getSharedPreferences("maya_ops_backfill", i).edit().putLong("chats_at", j2).apply();
                        return;
                    }
                    if (j3 > j2) {
                        j2 = j3;
                    }
                    boolean z = pc.a;
                    f.a(new C3658dn1(j3, "convo", z ? "maya" : "user", (Boolean) null, CP0.f(new C1727Qp1("from_maya", String.valueOf(z)), new C1727Qp1("text", AbstractC1564Pa2.p0(400, pc.b))), 24));
                    i2++;
                    i = 0;
                    j = 0;
                }
            }
        }
        context.getSharedPreferences("maya_ops_backfill", i).edit().putLong("chats_at", j2).apply();
    }

    public static void f(Context context, long j, int i) {
        Long l;
        long j2 = j;
        List s = Z71.r.l(context).s();
        ArrayList arrayList = new ArrayList();
        for (Object obj : s) {
            if (((O71) obj).i > j2) {
                arrayList.add(obj);
            }
        }
        List<O71> l0 = SK.l0(SK.k0(arrayList, new C8403wl1(2)), i);
        try {
            g(context, s);
        } catch (Throwable unused) {
        }
        File file = W5.a;
        int size = s.size();
        int size2 = l0.size();
        Iterator it = s.iterator();
        if (it.hasNext()) {
            Long valueOf = Long.valueOf(((O71) it.next()).i);
            while (it.hasNext()) {
                Long valueOf2 = Long.valueOf(((O71) it.next()).i);
                if (valueOf.compareTo(valueOf2) < 0) {
                    valueOf = valueOf2;
                }
            }
            l = valueOf;
        } else {
            l = null;
        }
        long longValue = l != null ? l.longValue() : 0L;
        StringBuilder p = AbstractC5894mj.p(size, size2, "OPS memories: store=", " newer_than_mark=", " mark=");
        p.append(j2);
        p.append(" newest_in_store=");
        p.append(longValue);
        W5.c(p.toString());
        if (l0.isEmpty()) {
            return;
        }
        C4911in1 f = C4911in1.g.f(context);
        for (O71 o71 : l0) {
            long j3 = o71.i;
            if (j3 > j2) {
                j2 = j3;
            }
            f.a(new C3658dn1(j3, "memory", o71.c, (Boolean) null, CP0.f(new C1727Qp1("fact_id", String.valueOf(o71.a)), new C1727Qp1("text", o71.b), new C1727Qp1("category", o71.c), new C1727Qp1("importance", String.valueOf(o71.g)), new C1727Qp1("updated_at", String.valueOf(o71.i / 1000.0d))), 24));
            j2 = j2;
        }
        context.getSharedPreferences("maya_ops_backfill", 0).edit().putLong("facts_at", j2).apply();
    }

    public static void g(Context context, List list) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("maya_ops_backfill", 0);
        long currentTimeMillis = System.currentTimeMillis();
        int i = sharedPreferences.getInt("fact_count", -1);
        long j = sharedPreferences.getLong("fact_index_at", 0L);
        if (list.size() != i || currentTimeMillis - j >= 86400000) {
            C4911in1.g.f(context).a(new C3658dn1(currentTimeMillis, "memory_index", "index", (Boolean) null, CP0.f(new C1727Qp1("count", String.valueOf(list.size())), new C1727Qp1("ids", SK.R(list, ",", null, null, C0644Ge1.p0, 30))), 24));
            File file = W5.a;
            W5.c("OPS memory index sent: " + list.size() + " facts (was " + i + ")");
            sharedPreferences.edit().putInt("fact_count", list.size()).putLong("fact_index_at", currentTimeMillis).apply();
        }
    }

    public static void h(Context context) {
        Object rk1;
        if (!CP.T.k(context).q()) {
            W5.c("OPS syncDelta skipped: diagnostics off");
            return;
        }
        try {
            f(context, context.getSharedPreferences("maya_ops_backfill", 0).getLong("facts_at", 0L), 300);
            rk1 = C0589Fq2.a;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Throwable a2 = SK1.a(rk1);
        if (a2 != null) {
            File file = W5.a;
            IB0.l("OPS memories FAILED: ", a2.getClass().getSimpleName(), ": ", a2.getMessage());
        }
    }

    public static String i(JSONObject jSONObject) {
        List m = XT1.m(XT1.d(jSONObject.keys()));
        return AbstractC1815Rl1.g("run_tool chala, par 'tool' key me koi tool ka naam nahi mila", m.isEmpty() ? " (call khaali thi)." : AbstractC1815Rl1.g(" (jo keys aayi: ", SK.R(m, ", ", null, null, null, 62), ")."), " Aise bhejo: tool='<exact naam jo find_tool ne diya, jaise set_torch>' aur us tool ke arguments args_json='{...}' me (multi-line value ho to text_arg + text). Naam pata na ho to pehle find_tool chalao.");
    }
}
