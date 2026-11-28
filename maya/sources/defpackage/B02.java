package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class B02 {
    public static final C0779Hm0 g = new Object();
    public static final List h = Collections.singletonList(new Object());
    public static volatile B02 i;
    public final File a;
    public final File b;
    public final File c;
    public final File d;
    public final Object e;
    public List f;

    public B02(Context context) {
        context.getApplicationContext();
        File file = new File(context.getFilesDir(), "skills");
        file.mkdirs();
        this.a = file;
        this.b = new File(context.getFilesDir(), "skills_meta.json");
        this.c = new File(context.getFilesDir(), "skills_catalog.json");
        this.d = new File(context.getFilesDir(), "skills_seeded");
        this.e = new Object();
        C0764Hi1 c0764Hi1 = new C0764Hi1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0764Hi1.b(10L, timeUnit);
        c0764Hi1.d(20L, timeUnit);
        new C0868Ii1(c0764Hi1);
    }

    public static String b(TB tb) {
        String str = AbstractC7215s02.a;
        String str2 = tb.c;
        return (String) AbstractC7215s02.b.get(AbstractC1564Pa2.j0(str2, '/', str2));
    }

    public static List c() {
        String str = AbstractC7215s02.a;
        String str2 = AbstractC7215s02.a;
        int length = str2.length();
        H30 h30 = H30.N;
        if (length == 0) {
            return h30;
        }
        try {
            return h(str2);
        } catch (Exception e) {
            e.getMessage();
            return h30;
        }
    }

    public static C6965r02 d(String str) {
        Object obj;
        String b;
        C7420sp2 i2;
        String obj2 = AbstractC1564Pa2.s0(str).toString();
        if (obj2.length() == 0) {
            return null;
        }
        Iterator it = c().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (AbstractC2396Xa2.o(((TB) obj).a, obj2)) {
                break;
            }
        }
        TB tb = (TB) obj;
        if (tb == null || (b = b(tb)) == null || (i2 = i(b)) == null) {
            return null;
        }
        return new C6965r02((String) i2.N, (String) i2.O, (String) i2.P, "store", tb.d, true);
    }

    public static List h(String str) {
        try {
            JSONArray optJSONArray = new JSONObject(str).optJSONArray("skills");
            if (optJSONArray == null) {
                optJSONArray = new JSONArray();
            }
            C9204zy0 v = BU2.v(0, optJSONArray.length());
            ArrayList arrayList = new ArrayList();
            Iterator it = v.iterator();
            while (((C8954yy0) it).P) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(((AbstractC7704ty0) it).a());
                TB tb = null;
                if (optJSONObject != null) {
                    String obj = AbstractC1564Pa2.s0(optJSONObject.optString("name")).toString();
                    if (obj.length() != 0) {
                        tb = new TB(obj, optJSONObject.optString("description"), optJSONObject.optString("file", "skills/" + obj + ".md"), optJSONObject.optString("updated"), optJSONObject.optBoolean("seed", false));
                    }
                }
                if (tb != null) {
                    arrayList.add(tb);
                }
            }
            return arrayList;
        } catch (Exception e) {
            e.getMessage();
            return H30.N;
        }
    }

    public static C7420sp2 i(String str) {
        int L;
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (!AbstractC2396Xa2.u(obj, "---", false) || (L = AbstractC1564Pa2.L(obj, "\n---", 3, false, 4)) < 0) {
            return null;
        }
        String substring = obj.substring(3, L);
        String obj2 = AbstractC1564Pa2.s0(obj.substring(L + 4)).toString();
        String str2 = "";
        String str3 = "";
        for (String str4 : AbstractC1564Pa2.S(substring)) {
            int K = AbstractC1564Pa2.K(str4, ':', 0, false, 6);
            if (K > 0) {
                String obj3 = AbstractC1564Pa2.s0(str4.substring(0, K)).toString();
                Locale locale = Locale.ROOT;
                String lowerCase = obj3.toLowerCase(locale);
                String obj4 = AbstractC1564Pa2.s0(str4.substring(K + 1)).toString();
                if (lowerCase.equals("name")) {
                    str2 = AbstractC1564Pa2.t0(AbstractC1815Rl1.l("[^a-z0-9._-]+", obj4.toLowerCase(locale), "-"), '-');
                } else if (lowerCase.equals("description")) {
                    str3 = obj4;
                }
            }
        }
        if (str2.length() == 0 || str3.length() == 0 || obj2.length() == 0) {
            return null;
        }
        return new C7420sp2(str2, str3, obj2);
    }

    public final List a() {
        List q0;
        synchronized (this.e) {
            q0 = SK.q0(g());
        }
        return q0;
    }

    public final C6965r02 e(String str) {
        Object obj;
        Object obj2;
        C6965r02 c6965r02;
        synchronized (this.e) {
            try {
                String obj3 = AbstractC1564Pa2.s0(str).toString();
                Iterator it = g().iterator();
                while (true) {
                    obj = null;
                    if (!it.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it.next();
                    if (AbstractC2396Xa2.o(((C6965r02) obj2).a, obj3)) {
                        break;
                    }
                }
                c6965r02 = (C6965r02) obj2;
                if (c6965r02 == null) {
                    Iterator it2 = g().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next = it2.next();
                        if (AbstractC1564Pa2.x(((C6965r02) next).a, obj3, true) && obj3.length() >= 3) {
                            obj = next;
                            break;
                        }
                    }
                    c6965r02 = (C6965r02) obj;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c6965r02;
    }

    public final String f(String str, String str2, String str3) {
        Object obj;
        synchronized (this.e) {
            C7420sp2 i2 = i(str);
            if (i2 == null) {
                return "SKILL.md ka format galat hai (frontmatter me name/description chahiye).";
            }
            String str4 = (String) i2.N;
            String str5 = (String) i2.O;
            String str6 = (String) i2.P;
            List g2 = g();
            Iterator it = g2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (AbstractC2396Xa2.o(((C6965r02) obj).a, str4)) {
                    break;
                }
            }
            C6965r02 c6965r02 = (C6965r02) obj;
            if (c6965r02 == null && g2.size() >= 25) {
                return "Skill limit (25) full hai — pehle koi skill uninstall karo.";
            }
            C6965r02 c6965r022 = new C6965r02(str4, AbstractC1564Pa2.p0(140, str5), AbstractC1564Pa2.p0(12000, str6), str2, str3, c6965r02 != null ? c6965r02.f : true);
            YK.y(g2, new C3334cV0(str4, 27));
            g2.add(c6965r022);
            j(g2);
            return null;
        }
    }

    public final List g() {
        List list = this.f;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        File file = this.b;
        try {
            if (file.exists()) {
                JSONArray jSONArray = new JSONArray(AbstractC1250Ma0.k(file));
                int length = jSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    String optString = jSONObject.optString("name");
                    File file2 = new File(this.a, optString + ".md");
                    if (file2.exists()) {
                        arrayList.add(new C6965r02(optString, jSONObject.optString("description"), AbstractC1250Ma0.k(file2), jSONObject.optString("source", "custom"), jSONObject.optString("updated"), jSONObject.optBoolean("enabled", true)));
                    }
                }
            }
        } catch (Exception unused) {
        }
        this.f = arrayList;
        return arrayList;
    }

    public final void j(List list) {
        this.f = list;
        try {
            ArrayList arrayList = new ArrayList(UK.t(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C6965r02) it.next()).a + ".md");
            }
            Set t0 = SK.t0(arrayList);
            File file = this.a;
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    if (!t0.contains(file2.getName())) {
                        file2.delete();
                    }
                }
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                C6965r02 c6965r02 = (C6965r02) it2.next();
                AbstractC1250Ma0.o(new File(file, c6965r02.a + ".md"), c6965r02.c);
            }
            JSONArray jSONArray = new JSONArray();
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                C6965r02 c6965r022 = (C6965r02) it3.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", c6965r022.a);
                jSONObject.put("description", c6965r022.b);
                jSONObject.put("source", c6965r022.d);
                jSONObject.put("updated", c6965r022.e);
                jSONObject.put("enabled", c6965r022.f);
                jSONArray.put(jSONObject);
            }
            AbstractC1250Ma0.o(this.b, jSONArray.toString());
        } catch (Exception unused) {
        }
    }

    public final String k() {
        String R;
        synchronized (this.e) {
            try {
                List g2 = g();
                ArrayList arrayList = new ArrayList();
                for (Object obj : g2) {
                    if (((C6965r02) obj).f) {
                        arrayList.add(obj);
                    }
                }
                R = SK.R(SK.l0(arrayList, 15), "\n", null, null, RU1.U, 30);
            } catch (Throwable th) {
                throw th;
            }
        }
        return R;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:1|(2:3|(9:5|6|7|(1:(1:(4:11|12|13|14)(2:17|18))(2:19|20))(3:24|25|(1:27)(1:28))|21|(1:23)|12|13|14))|31|6|7|(0)(0)|21|(0)|12|13|14) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x002b, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006f, code lost:
    
        r7.getMessage();
        r7 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0067 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(CS cs) {
        C8715y02 c8715y02;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i2;
        B02 b02;
        if (cs instanceof C8715y02) {
            c8715y02 = (C8715y02) cs;
            int i3 = c8715y02.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c8715y02.T = i3 - Integer.MIN_VALUE;
                obj = c8715y02.R;
                enumC7579tT = EnumC7579tT.N;
                i2 = c8715y02.T;
                if (i2 != 0) {
                    LX2.c(obj);
                    LV lv = AbstractC7349sY.b;
                    C8965z02 c8965z02 = new C8965z02(this, null);
                    c8715y02.Q = this;
                    c8715y02.T = 1;
                    obj = KX2.h(lv, c8965z02, c8715y02);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    b02 = this;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        int i4 = ((Number) obj).intValue();
                        return new Integer(i4);
                    }
                    b02 = c8715y02.Q;
                    LX2.c(obj);
                }
                c8715y02.Q = null;
                c8715y02.T = 2;
                b02.getClass();
                obj = KX2.h(AbstractC7349sY.b, new C8465x02(b02, (List) obj, null), c8715y02);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                int i42 = ((Number) obj).intValue();
                return new Integer(i42);
            }
        }
        c8715y02 = new C8715y02(this, cs);
        obj = c8715y02.R;
        enumC7579tT = EnumC7579tT.N;
        i2 = c8715y02.T;
        if (i2 != 0) {
        }
        c8715y02.Q = null;
        c8715y02.T = 2;
        b02.getClass();
        obj = KX2.h(AbstractC7349sY.b, new C8465x02(b02, (List) obj, null), c8715y02);
        if (obj == enumC7579tT) {
        }
        int i422 = ((Number) obj).intValue();
        return new Integer(i422);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:1|(2:3|(16:5|6|7|(1:(1:(1:(7:12|13|14|15|16|17|18)(2:21|22))(12:23|24|(1:26)|27|(3:30|(6:38|39|(1:41)|(0)|27|(1:28))|43)|48|49|50|(4:52|(1:54)|14|15)|16|17|18))(2:55|56))(3:63|64|(1:66)(1:67))|57|(6:61|50|(0)|16|17|18)|62|27|(1:28)|48|49|50|(0)|16|17|18))|70|6|7|(0)(0)|57|(6:61|50|(0)|16|17|18)|62|27|(1:28)|48|49|50|(0)|16|17|18) */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0032, code lost:
    
        r15 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00f0, code lost:
    
        r15.getMessage();
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00bf A[Catch: Exception -> 0x0032, TryCatch #0 {Exception -> 0x0032, blocks: (B:13:0x002d, B:14:0x00e7, B:24:0x0045, B:28:0x007c, B:30:0x0082, B:33:0x0091, B:36:0x009b, B:39:0x00a5, B:50:0x00c6, B:52:0x00ca, B:26:0x00bf, B:56:0x004c, B:57:0x0066, B:62:0x0073, B:64:0x0053), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0082 A[Catch: Exception -> 0x0032, TryCatch #0 {Exception -> 0x0032, blocks: (B:13:0x002d, B:14:0x00e7, B:24:0x0045, B:28:0x007c, B:30:0x0082, B:33:0x0091, B:36:0x009b, B:39:0x00a5, B:50:0x00c6, B:52:0x00ca, B:26:0x00bf, B:56:0x004c, B:57:0x0066, B:62:0x0073, B:64:0x0053), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ca A[Catch: Exception -> 0x0032, TryCatch #0 {Exception -> 0x0032, blocks: (B:13:0x002d, B:14:0x00e7, B:24:0x0045, B:28:0x007c, B:30:0x0082, B:33:0x0091, B:36:0x009b, B:39:0x00a5, B:50:0x00c6, B:52:0x00ca, B:26:0x00bf, B:56:0x004c, B:57:0x0066, B:62:0x0073, B:64:0x0053), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00ba -> B:25:0x00bd). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(CS cs) {
        A02 a02;
        int i2;
        B02 b02;
        SB sb;
        int i3;
        Iterator it;
        SB sb2;
        B02 b022;
        int i4;
        A02 a022;
        int i5;
        if (cs instanceof A02) {
            a02 = (A02) cs;
            int i6 = a02.W;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                a02.W = i6 - Integer.MIN_VALUE;
                Object obj = a02.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = a02.W;
                int i7 = 0;
                if (i2 != 0) {
                    LX2.c(obj);
                    a02.Q = this;
                    a02.W = 1;
                    obj = KX2.h(AbstractC7349sY.b, new C8215w02(false, this, null), a02);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    b02 = this;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            i5 = a02.T;
                            LX2.c(obj);
                            i5 += ((Number) obj).intValue();
                            i7 = i5;
                            return new Integer(i7);
                        }
                        i4 = a02.T;
                        it = a02.S;
                        sb2 = a02.R;
                        b022 = a02.Q;
                        LX2.c(obj);
                        if (obj == null) {
                            i4++;
                        }
                        while (it.hasNext()) {
                            TB tb = (TB) it.next();
                            C6965r02 e = b022.e(tb.a);
                            if (e != null && TX2.b(e.d, "store") && !TX2.b(e.e, tb.d)) {
                                a02.Q = b022;
                                a02.R = sb2;
                                a02.S = it;
                                a02.T = i4;
                                a02.W = 2;
                                obj = KX2.h(AbstractC7349sY.b, new C7965v02(b022, tb, null), a02);
                                if (obj == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                if (obj == null) {
                                }
                                while (it.hasNext()) {
                                }
                            }
                        }
                        sb = sb2;
                        int i8 = i4;
                        a022 = a02;
                        i5 = i8;
                        if (sb.b != 3) {
                            List list = sb.a;
                            a022.Q = null;
                            a022.R = null;
                            a022.S = null;
                            a022.T = i5;
                            a022.W = 3;
                            b022.getClass();
                            obj = KX2.h(AbstractC7349sY.b, new C8465x02(b022, list, null), a022);
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            i5 += ((Number) obj).intValue();
                        }
                        i7 = i5;
                        return new Integer(i7);
                    }
                    b02 = a02.Q;
                    LX2.c(obj);
                }
                sb = (SB) obj;
                i3 = sb.b;
                if (i3 != 1 && i3 != 3) {
                    b022 = b02;
                    a022 = a02;
                    i5 = 0;
                    if (sb.b != 3) {
                    }
                    i7 = i5;
                    return new Integer(i7);
                }
                it = sb.a.iterator();
                sb2 = sb;
                b022 = b02;
                i4 = 0;
                while (it.hasNext()) {
                }
                sb = sb2;
                int i82 = i4;
                a022 = a02;
                i5 = i82;
                if (sb.b != 3) {
                }
                i7 = i5;
                return new Integer(i7);
            }
        }
        a02 = new A02(this, cs);
        Object obj2 = a02.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = a02.W;
        int i72 = 0;
        if (i2 != 0) {
        }
        sb = (SB) obj2;
        i3 = sb.b;
        if (i3 != 1) {
            b022 = b02;
            a022 = a02;
            i5 = 0;
            if (sb.b != 3) {
            }
            i72 = i5;
            return new Integer(i72);
        }
        it = sb.a.iterator();
        sb2 = sb;
        b022 = b02;
        i4 = 0;
        while (it.hasNext()) {
        }
        sb = sb2;
        int i822 = i4;
        a022 = a02;
        i5 = i822;
        if (sb.b != 3) {
        }
        i72 = i5;
        return new Integer(i72);
    }

    public final int n() {
        String b;
        File file = this.d;
        int i2 = 0;
        if (file.exists()) {
            return 0;
        }
        String str = AbstractC7215s02.a;
        if (AbstractC7215s02.a.length() > 0 && (!AbstractC7215s02.b.isEmpty())) {
            try {
                List c = c();
                ArrayList arrayList = new ArrayList();
                for (Object obj : c) {
                    if (((TB) obj).e) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    TB tb = (TB) it.next();
                    if (e(tb.a) == null && (b = b(tb)) != null && f(b, "store", tb.d) == null) {
                        i2++;
                    }
                }
            } catch (Exception e) {
                e.getMessage();
            }
            try {
                AbstractC1250Ma0.o(file, String.valueOf(System.currentTimeMillis()));
            } catch (Throwable unused) {
            }
        }
        return i2;
    }

    public final boolean o(String str) {
        boolean z;
        synchronized (this.e) {
            try {
                List g2 = g();
                int size = g2.size();
                YK.y(g2, new C3334cV0(str, 28));
                if (g2.size() != size) {
                    j(g2);
                }
                z = g2.size() != size;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }
}
