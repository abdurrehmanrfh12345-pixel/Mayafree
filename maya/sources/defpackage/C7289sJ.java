package defpackage;

import java.time.Instant;
import java.time.ZoneId;
import java.util.Iterator;
import java.util.List;

/* renamed from: sJ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7289sJ {
    public static final C6534pH1 a = new C6534pH1("until ([0-9]{10,})");

    public static boolean a(int i) {
        return i == 1;
    }

    public static String b(int i, int i2, int i3, int i4, String str) {
        String f = f(i3, i4);
        int C = AbstractC8195vw.C(i);
        if (C == 0) {
            return str + " ek jawab ki had se badi ban rahi thi, aur " + i2 + " hisson me likhne ke baad bhi aage nahi badh rahi" + f + ". Baaki jo bana wo safe hai. Isse 2-3 chhoti files ya pages me baant kar banaun?";
        }
        if (C != 1) {
            throw new RuntimeException();
        }
        return str + " bahut badi ban rahi hai - " + i2 + " hisson ke baad bhi poori nahi hui" + f + ". Baaki jo bana wo safe hai. Website ko 2-3 chhote pages me baant kar banaun?";
    }

    public static String c(C7039rJ c7039rJ, int i, int i2) {
        String str;
        String str2;
        ZoneId of = ZoneId.of("Asia/Kolkata");
        String f = f(i, i2);
        int C = AbstractC8195vw.C(c7039rJ.a);
        if (C == 0) {
            str = "Ye kaam bada hai: ab tak ka hissa ban gaya";
            str2 = " aur jo bana wo safe hai. Ek kaam ki had poori hui, isliye poochh rahi hoon - aage banati rahun?";
        } else if (C == 1) {
            str = "Aaj ka Agentic limit poora ho gaya, isliye kaam yahin ruka";
            str2 = ". Jo bana wo safe hai. Raat 12 baje ke baad 'website aage banao' bolna, wahin se aage banaungi.";
        } else {
            if (C == 2) {
                long j = c7039rJ.b;
                return AT0.i("Is hafte ka Agentic limit poora ho gaya, isliye kaam yahin ruka", f, ". Jo bana wo safe hai. ", j > 0 ? AbstractC8195vw.f(Instant.ofEpochMilli(j).atZone(of).getDayOfMonth(), " tarikh ke baad") : "Limit khulne ke baad", " 'website aage banao' bolna, wahin se aage banaungi.");
            }
            if (C == 3) {
                str = "Agentic plan khatam ho gaya hai, isliye coding ruk gayi";
                str2 = ". Jo bana wo safe hai; plan lene ke baad 'website aage banao' bolna, wahin se aage banaungi.";
            } else if (C == 4) {
                str = "Coding wale model ne is kaam pe likhne se mana kar diya";
                str2 = ". Jo bana wo safe hai. Request thodi alag tarah bolo, ya Settings me doosra sub-agent provider daal do.";
            } else {
                if (C != 5) {
                    throw new RuntimeException();
                }
                str = "Coding brain se abhi jawab nahi aa raha";
                str2 = ". Jo bana wo safe hai - thodi der baad bolo, wahin se aage badhaungi.";
            }
        }
        return AbstractC1815Rl1.g(str, f, str2);
    }

    public static C7039rJ d(List list) {
        C7039rJ c7039rJ;
        String R = SK.R(list, "\n", null, null, null, 62);
        if (AbstractC1564Pa2.x(R, "task_budget", false)) {
            return new C7039rJ(1);
        }
        if (AbstractC1564Pa2.x(R, "budget_daily", false)) {
            c7039rJ = new C7039rJ(2, e("budget_daily", list));
        } else {
            if (!AbstractC1564Pa2.x(R, "budget_weekly", false)) {
                return (AbstractC1564Pa2.x(R, "plan_expired", false) || AbstractC1564Pa2.x(R, "plan_none", false)) ? new C7039rJ(4) : (AbstractC1564Pa2.x(R, "blocked", true) || AbstractC1564Pa2.x(R, "PROHIBITED", false) || AbstractC1564Pa2.x(R, "SAFETY", false)) ? new C7039rJ(5) : new C7039rJ(6);
            }
            c7039rJ = new C7039rJ(3, e("budget_weekly", list));
        }
        return c7039rJ;
    }

    public static final long e(String str, List list) {
        Long l;
        Object obj;
        String str2;
        Iterator it = list.iterator();
        while (true) {
            l = null;
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (AbstractC1564Pa2.x((String) obj, str, false)) {
                break;
            }
        }
        String str3 = (String) obj;
        if (str3 != null) {
            C3577dT0 b = C6534pH1.b(a, str3);
            if (b != null && (str2 = (String) ((C3076bT0) b.a()).get(1)) != null) {
                l = AbstractC2292Wa2.l(str2);
            }
            if (l != null) {
                return l.longValue();
            }
        }
        return 0L;
    }

    public static String f(int i, int i2) {
        return i2 > 0 ? AbstractC6454oy.e(i, i2, " (", "/", " step bane)") : "";
    }
}
