package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

/* renamed from: tJ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7539tJ {
    public static volatile String b = "idle";
    public static volatile String c = "";
    public static volatile String d = "";
    public static volatile String e = "";
    public static volatile String f = "";
    public static volatile boolean g;
    public static volatile int h;
    public static volatile int i;
    public static volatile long j;
    public static volatile CI k;
    public static volatile int l;
    public static final C7539tJ a = new Object();
    public static final LinkedHashSet m = new LinkedHashSet();
    public static final ArrayList n = new ArrayList();
    public static volatile String o = "";
    public static volatile String p = "";
    public static volatile String q = "";
    public static volatile String r = "";
    public static volatile String s = "";
    public static volatile String t = "";

    public static String b() {
        if (j <= 0) {
            return "";
        }
        long f2 = BU2.f((System.currentTimeMillis() - j) / 1000, 0L);
        if (f2 < 60) {
            return AbstractC5894mj.g(f2, " second");
        }
        long j2 = 60;
        return (f2 / j2) + " minute " + (f2 % j2) + " second";
    }

    public static boolean d() {
        return b.equals("running");
    }

    public static void f() {
        f = "maya";
    }

    public static void g(String str) {
        o = str;
    }

    public static void h(int i2) {
        h = i2;
    }

    public static String j() {
        CI ci = k;
        if (ci == null) {
            return "";
        }
        C4446gw1 d2 = ci.d();
        int size = d2 != null ? d2.a : ci.b.size();
        StringBuilder sb = new StringBuilder("Step ");
        sb.append(size);
        sb.append('/');
        sb.append(ci.b.size());
        if (l > 0) {
            sb.append(" (");
            sb.append(l);
            sb.append(" pehle hi ho chuke the)");
        }
        return sb.toString();
    }

    public final synchronized void a(FI fi, CI ci) {
        try {
            c = fi.a;
            d = fi.b;
            e = "Plan bana rahi hoon";
            f = "planner";
            g = false;
            h = 0;
            i = 40;
            j = System.currentTimeMillis();
            m.clear();
            n.clear();
            o = "";
            p = "";
            q = "";
            r = "";
            s = "";
            t = "";
            k = ci;
            l = ci != null ? ci.c() : 0;
            b = "running";
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(String str) {
        s = str;
        e = "";
        f = "";
        b = "failed";
    }

    public final synchronized void e(String str) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (AbstractC2396Xa2.p(obj)) {
            return;
        }
        ArrayList arrayList = n;
        if (TX2.b(SK.T(arrayList), obj)) {
            return;
        }
        arrayList.add(obj);
        while (true) {
            ArrayList arrayList2 = n;
            if (arrayList2.size() <= 40) {
                return;
            } else {
                arrayList2.remove(0);
            }
        }
    }

    public final synchronized String i() {
        String sb;
        try {
            String str = b;
            switch (str.hashCode()) {
                case -1281977283:
                    if (str.equals("failed")) {
                        StringBuilder sb2 = new StringBuilder("'");
                        sb2.append(d);
                        sb2.append("' poori nahi ho paayi. ");
                        sb2.append(s);
                        CI ci = k;
                        if (ci != null) {
                            sb2.append("\nPlan me ");
                            sb2.append(ci.c());
                            sb2.append('/');
                            sb2.append(ci.b.size());
                            sb2.append(" step ho chuke the:\n");
                            sb2.append(ci.h());
                        }
                        LinkedHashSet linkedHashSet = m;
                        if (!linkedHashSet.isEmpty()) {
                            sb2.append("\nJo ban gaya wo safe hai: ");
                            sb2.append(SK.R(linkedHashSet, ", ", null, null, null, 62));
                        }
                        sb2.append("\nDobara bologe to wahin se aage badhaungi, shuru se nahi.");
                        sb = sb2.toString();
                        break;
                    }
                    sb = "Abhi koi coding kaam nahi chal raha.";
                    break;
                case 3089282:
                    if (!str.equals("done")) {
                        sb = "Abhi koi coding kaam nahi chal raha.";
                        break;
                    } else {
                        StringBuilder sb3 = new StringBuilder("'");
                        sb3.append(d);
                        sb3.append("' ready hai (");
                        sb3.append(b());
                        sb3.append(" lage).\n");
                        sb3.append(s);
                        LinkedHashSet linkedHashSet2 = m;
                        if (!linkedHashSet2.isEmpty()) {
                            sb3.append("\nFiles: ");
                            sb3.append(SK.R(linkedHashSet2, ", ", null, null, null, 62));
                        }
                        if (!AbstractC2396Xa2.p(t)) {
                            sb3.append("\nGitHub: ");
                            sb3.append(t);
                        }
                        sb = sb3.toString();
                        break;
                    }
                case 93113560:
                    if (!str.equals("asked")) {
                        sb = "Abhi koi coding kaam nahi chal raha.";
                        break;
                    } else {
                        sb = "'" + d + "' beech me ruki hai - mujhe ek cheez poochhni hai: " + r + "\nJawab mil jaye to `update_website` se wahi jawab bhej do, kaam wahin se aage badhega.";
                        break;
                    }
                case 476588369:
                    if (!str.equals("cancelled")) {
                        sb = "Abhi koi coding kaam nahi chal raha.";
                        break;
                    } else {
                        StringBuilder sb4 = new StringBuilder("Pichhla coding kaam ('");
                        sb4.append(d);
                        sb4.append("') cancel kar diya tha");
                        CI ci2 = k;
                        if (ci2 != null) {
                            sb4.append(" - ");
                            sb4.append(ci2.c());
                            sb4.append('/');
                            sb4.append(ci2.b.size());
                            sb4.append(" step ho chuke the");
                        }
                        sb4.append(". Jo ban chuka tha wo safe hai, aur bologe to wahin se aage badhaungi.");
                        sb = sb4.toString();
                        break;
                    }
                case 1550783935:
                    if (!str.equals("running")) {
                        sb = "Abhi koi coding kaam nahi chal raha.";
                        break;
                    } else {
                        StringBuilder sb5 = new StringBuilder("'");
                        sb5.append(d);
                        sb5.append("' pe kaam chal raha hai");
                        if (!AbstractC2396Xa2.p(e)) {
                            sb5.append(" - ");
                            sb5.append(e);
                        }
                        sb5.append(".\n");
                        String j2 = j();
                        if (!(!AbstractC2396Xa2.p(j2))) {
                            j2 = null;
                        }
                        if (j2 != null) {
                            sb5.append(j2);
                            sb5.append(". ");
                        }
                        sb5.append("Turn ");
                        sb5.append(h);
                        sb5.append('/');
                        sb5.append(i);
                        sb5.append(", ");
                        sb5.append(b());
                        sb5.append(" ho gaye.");
                        if (!AbstractC2396Xa2.p(p)) {
                            sb5.append(" Model: ");
                            sb5.append(p);
                            sb5.append('.');
                        }
                        if (0 > System.currentTimeMillis()) {
                            sb5.append("\nAbhi rate limit ki wajah se ruki hui hai - ");
                            sb5.append((0 - System.currentTimeMillis()) / 1000);
                            sb5.append(" second me apne aap aage badhegi");
                            if (!AbstractC2396Xa2.p(q)) {
                                sb5.append(" (");
                                sb5.append(AbstractC1564Pa2.p0(90, q));
                                sb5.append(')');
                            }
                            sb5.append('.');
                        }
                        CI ci3 = k;
                        if (ci3 != null) {
                            sb5.append("\nPlan:\n");
                            sb5.append(ci3.h());
                        }
                        LinkedHashSet linkedHashSet3 = m;
                        if (!linkedHashSet3.isEmpty()) {
                            sb5.append("\nAb tak ye file ban/badal chuki hain: ");
                            sb5.append(SK.R(linkedHashSet3, ", ", null, null, null, 62));
                        }
                        if (!AbstractC2396Xa2.p(o)) {
                            sb5.append("\nBrain note: ");
                            sb5.append(o);
                        }
                        sb = sb5.toString();
                        break;
                    }
                default:
                    sb = "Abhi koi coding kaam nahi chal raha.";
                    break;
            }
        } finally {
        }
        return sb;
    }

    public final synchronized void k(List list) {
        m.addAll(list);
    }
}
