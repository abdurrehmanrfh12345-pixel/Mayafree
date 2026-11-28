package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/* renamed from: ij2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4896ij2 {
    public static final C4646hj2 a = new C4646hj2(1, "");
    public static final Set b = AbstractC7835uU1.h("/", "/data/data/com.termux/files/home", "/data/data/com.termux/files/usr", "/data/data/com.termux/files", "/data/data/com.termux", "/sdcard", "/storage/emulated/0", "/data/data/com.termux/files/home/storage");
    public static final C6534pH1 c = new C6534pH1("\\|\\s*(sudo\\s+)?(ba|z|)sh\\b");
    public static final C6534pH1 d = new C6534pH1("(^|[\\s|(])(sudo\\s+)?(ba|z|k|)sh\\b");
    public static final C6534pH1 e = new C6534pH1("https?://([^/?#\\s\"']+)");
    public static final Set f = AbstractC7835uU1.h("hermes-agent.nousresearch.com", "raw.githubusercontent.com", "github.com", "openclaw.ai", "get.openclaw.ai", "sh.rustup.rs", "deb.nodesource.com", "astral.sh", "getmaya.online");

    /* JADX WARN: Code restructure failed: missing block: B:264:0x010b, code lost:
    
        if (((defpackage.AbstractC2396Xa2.p(r3) ? 1 : 0) ^ r0) != 0) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0166 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0167  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C4646hj2 a(String str) {
        String str2;
        C4646hj2 c4646hj2;
        String str3;
        C4646hj2 c4646hj22;
        Iterator it;
        Iterator it2;
        boolean z;
        Iterator it3;
        String str4;
        C4646hj2 c4646hj23;
        boolean z2;
        int i;
        int i2;
        C4646hj2 c4646hj24;
        int i3 = 1;
        ?? r1 = 0;
        String obj = AbstractC1564Pa2.s0(str).toString();
        int length = obj.length();
        C4646hj2 c4646hj25 = a;
        if (length == 0) {
            return c4646hj25;
        }
        List e0 = AbstractC1564Pa2.e0(obj, new String[]{"&&", "||", ";", "\n"});
        int i4 = 10;
        ArrayList arrayList = new ArrayList(UK.t(e0, 10));
        Iterator it4 = e0.iterator();
        while (it4.hasNext()) {
            AbstractC8195vw.w((String) it4.next(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            Object next = it5.next();
            if (((String) next).length() > 0) {
                arrayList2.add(next);
            }
        }
        Iterator it6 = arrayList2.iterator();
        while (it6.hasNext()) {
            String str5 = (String) it6.next();
            String b2 = b(str5);
            if (b2.length() != 0) {
                int i5 = 2;
                C4646hj2 c4646hj26 = AbstractC1564Pa2.x(AbstractC2396Xa2.s(AbstractC2396Xa2.s(b2, " ", "", r1), "\t", "", r1), ":(){:|:&}", r1) ? new C4646hj2(2, "Ye fork bomb hai — phone hang ho jayega.") : null;
                if (c4646hj26 != null) {
                    return c4646hj26;
                }
                String lowerCase = str5.toLowerCase(Locale.ROOT);
                if (AbstractC1564Pa2.x(lowerCase, "curl ", r1) || AbstractC1564Pa2.x(lowerCase, "wget ", r1)) {
                    boolean a2 = c.a(lowerCase);
                    int i6 = ((AbstractC1564Pa2.x(lowerCase, "$(", r1) || AbstractC1564Pa2.x(lowerCase, "<(", r1)) && d.a(lowerCase)) ? i3 : r1;
                    if (a2 || i6 != 0) {
                        C3577dT0 b3 = C6534pH1.b(e, lowerCase);
                        if (b3 != null && (str3 = (String) ((C3076bT0) b3.a()).get(i3)) != null) {
                            String j0 = AbstractC1564Pa2.j0(str3, '@', str3);
                            str2 = AbstractC1564Pa2.l0(j0, ':', j0);
                        }
                        str2 = null;
                        if (str2 != null) {
                            Set<String> set = f;
                            if (!(set instanceof Collection) || !set.isEmpty()) {
                                for (String str6 : set) {
                                    if (!str2.equals(str6)) {
                                        if (AbstractC2396Xa2.m(str2, "." + str6, r1)) {
                                        }
                                    }
                                }
                            }
                        }
                        c4646hj2 = new C4646hj2(2, AbstractC1815Rl1.g("Ye internet se script download karke seedha chala degi", str2 != null ? AbstractC1815Rl1.g(" (", str2, " se)") : "", " — main URL bol ke sunati hoon, confirm kar lo."));
                        if (c4646hj2 == null) {
                            return c4646hj2;
                        }
                        char[] cArr = new char[i3];
                        cArr[r1] = '|';
                        List d0 = AbstractC1564Pa2.d0(b2, cArr, r1, 6);
                        ArrayList arrayList3 = new ArrayList(UK.t(d0, i4));
                        Iterator it7 = d0.iterator();
                        while (it7.hasNext()) {
                            AbstractC8195vw.w((String) it7.next(), arrayList3);
                        }
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it8 = arrayList3.iterator();
                        while (it8.hasNext()) {
                            Object next2 = it8.next();
                            if (((String) next2).length() > 0) {
                                arrayList4.add(next2);
                            }
                        }
                        Iterator it9 = arrayList4.iterator();
                        while (it9.hasNext()) {
                            String b4 = b((String) it9.next());
                            if (b4.length() != 0) {
                                if (AbstractC2396Xa2.u(b4, "termux-reset", r1)) {
                                    c4646hj22 = new C4646hj2(i5, "termux-reset poora Termux mita dega — saare packages, saari files, Ubuntu bhi. Dobara setup me ghanta lagega.");
                                } else if (AbstractC1564Pa2.x(b4, "proot-distro remove", r1) || AbstractC1564Pa2.x(b4, "proot-distro reset", r1)) {
                                    String obj2 = AbstractC1564Pa2.s0(AbstractC1564Pa2.i0(AbstractC1564Pa2.i0(b4, "remove", ""), "reset", "")).toString();
                                    c4646hj22 = new C4646hj2(i5, AbstractC1815Rl1.g("Ye Ubuntu", AbstractC2396Xa2.p(obj2) ^ true ? AbstractC1815Rl1.g(" (", obj2, ")") : "", " poora delete kar dega — uske andar ka saara setup aur data chala jayega, aur wapas download karne me 500 MB lagega."));
                                } else {
                                    c4646hj22 = (AbstractC2396Xa2.u(b4, "mkfs", r1) || AbstractC1564Pa2.x(b4, " mkfs.", r1)) ? new C4646hj2(i5, "Ye filesystem format karne wali command hai.") : null;
                                }
                                if (c4646hj22 != null) {
                                    return c4646hj22;
                                }
                                boolean u = AbstractC2396Xa2.u(b4, "rm ", r1);
                                Set set2 = b;
                                if (u || b4.equals("rm")) {
                                    List e02 = AbstractC1564Pa2.e0(AbstractC1564Pa2.s0(AbstractC1564Pa2.X("rm", b4)).toString(), new String[]{" "});
                                    ArrayList arrayList5 = new ArrayList();
                                    for (Object obj3 : e02) {
                                        if (!AbstractC2396Xa2.p((String) obj3)) {
                                            arrayList5.add(obj3);
                                        }
                                    }
                                    if (!arrayList5.isEmpty()) {
                                        Iterator it10 = arrayList5.iterator();
                                        while (it10.hasNext()) {
                                            String str7 = (String) it10.next();
                                            if (TX2.b(str7, "--recursive")) {
                                                it = it6;
                                                it2 = it9;
                                            } else {
                                                if (!AbstractC2396Xa2.u(str7, "-", false) || AbstractC2396Xa2.u(str7, "--", false)) {
                                                    it3 = it10;
                                                    it = it6;
                                                    it2 = it9;
                                                } else {
                                                    it3 = it10;
                                                    it = it6;
                                                    it2 = it9;
                                                    if (AbstractC1564Pa2.K(str7, 'r', 0, true, 2) >= 0) {
                                                    }
                                                }
                                                it10 = it3;
                                                it6 = it;
                                                it9 = it2;
                                            }
                                            z = true;
                                        }
                                    }
                                    it = it6;
                                    it2 = it9;
                                    z = false;
                                    ArrayList arrayList6 = new ArrayList();
                                    Iterator it11 = arrayList5.iterator();
                                    while (it11.hasNext()) {
                                        Object next3 = it11.next();
                                        if (!AbstractC2396Xa2.u((String) next3, "-", false)) {
                                            arrayList6.add(next3);
                                        }
                                    }
                                    if (!arrayList6.isEmpty()) {
                                        Iterator it12 = arrayList6.iterator();
                                        while (it12.hasNext()) {
                                            String str8 = (String) it12.next();
                                            String c2 = c(str8);
                                            if (AbstractC2396Xa2.m(c2, "/*", false)) {
                                                str4 = AbstractC1564Pa2.B(2, c2);
                                                if (str4.length() == 0) {
                                                    str4 = "/";
                                                }
                                            } else {
                                                str4 = "";
                                            }
                                            if (set2.contains(c2) || (str4.length() > 0 && set2.contains(str4))) {
                                                c4646hj23 = new C4646hj2(2, AbstractC1815Rl1.g("Ye '", str8, "' ko poora uda dega — wo tumhara pura Termux environment hai, koi backup nahi hai."));
                                                break;
                                            }
                                            if (z && (c2.equals(".") || c2.equals("*") || c2.equals("./*"))) {
                                                c4646hj23 = new C4646hj2(2, "Ye is waqt jis folder me ho uska sab kuch mita dega — aur mujhe pata nahi ki tum kaunse folder me ho.");
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    it = it6;
                                    it2 = it9;
                                }
                                c4646hj23 = null;
                                if (c4646hj23 != null) {
                                    return c4646hj23;
                                }
                                C4646hj2 c4646hj27 = (AbstractC2396Xa2.u(b4, "dd ", false) && AbstractC1564Pa2.x(b4, "of=/dev/", false)) ? new C4646hj2(2, "Ye seedha block device pe likhegi — phone brick ho sakta hai.") : Pattern.compile("[>]\\s*/dev/(block|mmcblk|sd[a-z])").matcher(b4).find() ? new C4646hj2(2, "Ye phone ke raw storage pe likh rahi hai.") : null;
                                if (c4646hj27 != null) {
                                    return c4646hj27;
                                }
                                if (AbstractC2396Xa2.u(b4, "chmod ", false) || AbstractC2396Xa2.u(b4, "chown ", false)) {
                                    List d02 = AbstractC1564Pa2.d0(AbstractC1564Pa2.s0(AbstractC1564Pa2.h0(b4, ' ', b4)).toString(), new char[]{' '}, 0, 6);
                                    ArrayList arrayList7 = new ArrayList();
                                    for (Object obj4 : d02) {
                                        if (!AbstractC2396Xa2.p((String) obj4)) {
                                            arrayList7.add(obj4);
                                        }
                                    }
                                    if (!arrayList7.isEmpty()) {
                                        Iterator it13 = arrayList7.iterator();
                                        while (it13.hasNext()) {
                                            String str9 = (String) it13.next();
                                            if (!TX2.b(str9, "--recursive")) {
                                                if (AbstractC2396Xa2.u(str9, "-", false) && !AbstractC2396Xa2.u(str9, "--", false)) {
                                                    if (AbstractC1564Pa2.K(str9, 'r', 0, true, 2) >= 0) {
                                                    }
                                                }
                                            }
                                            ArrayList arrayList8 = new ArrayList();
                                            Iterator it14 = arrayList7.iterator();
                                            while (it14.hasNext()) {
                                                Object next4 = it14.next();
                                                if (!AbstractC2396Xa2.u((String) next4, "-", false)) {
                                                    arrayList8.add(next4);
                                                }
                                            }
                                            z2 = false;
                                            i = 1;
                                            Iterator it15 = SK.F(arrayList8, 1).iterator();
                                            while (it15.hasNext()) {
                                                if (set2.contains(c((String) it15.next()))) {
                                                    i2 = 2;
                                                    c4646hj24 = new C4646hj2(2, "Poore Termux pe recursive permission change — iske baad aksar kuch chalta hi nahi, aur wapas theek karna mushkil hai.");
                                                    break;
                                                }
                                            }
                                            i2 = 2;
                                            c4646hj24 = null;
                                        }
                                    }
                                    i2 = 2;
                                    z2 = false;
                                    i = 1;
                                    c4646hj24 = null;
                                } else {
                                    c4646hj24 = null;
                                    i2 = 2;
                                    z2 = false;
                                    i = 1;
                                }
                                if (c4646hj24 != null) {
                                    return c4646hj24;
                                }
                                i5 = i2;
                                r1 = z2;
                                i3 = i;
                                it6 = it;
                                it9 = it2;
                                i4 = 10;
                            }
                        }
                    }
                }
                c4646hj2 = null;
                if (c4646hj2 == null) {
                }
            }
        }
        return c4646hj25;
    }

    public static String b(String str) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        while (true) {
            if (!AbstractC2396Xa2.u(obj, "sudo ", false) && !AbstractC2396Xa2.u(obj, "time ", false) && !AbstractC2396Xa2.u(obj, "nohup ", false)) {
                return AbstractC1564Pa2.s0(Pattern.compile("\\s+").matcher(AbstractC1815Rl1.l("(^|\\s)~(/|\\s|$)", AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(obj, "${HOME}", "/data/data/com.termux/files/home", false), "$HOME", "/data/data/com.termux/files/home", false), "${PREFIX}", "/data/data/com.termux/files/usr", false), "$PREFIX", "/data/data/com.termux/files/usr", false), "$1/data/data/com.termux/files/home$2")).replaceAll(" ")).toString();
            }
            obj = AbstractC1564Pa2.s0(AbstractC1564Pa2.h0(obj, ' ', obj)).toString();
        }
    }

    public static String c(String str) {
        String s = AbstractC2396Xa2.s(AbstractC2396Xa2.s(str, "\"", "", false), "'", "", false);
        if (s.length() == 0) {
            return s;
        }
        String v0 = AbstractC1564Pa2.v0(s, '/');
        if (v0.length() != 0) {
            return v0;
        }
        if (AbstractC2396Xa2.u(s, "/", false)) {
            s = "/";
        }
        return s;
    }
}
