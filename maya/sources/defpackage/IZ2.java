package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class IZ2 {
    public static String a(int i, ArrayList arrayList, BD bd, C8765yD c8765yD, String str) {
        StringBuilder sb = new StringBuilder("[SYSTEM EVENT — chess, board ka haal] ");
        sb.append("Jab tak tum chup thi ya baat chal rahi thi, Boss ne board pe " + i + " chaalein chali aur app ne har ek pe tumhari jawabi chaal chal di. ");
        sb.append(i > arrayList.size() ? AbstractC5894mj.i("Aakhri ", arrayList.size(), " (purani se nayi): ") : "Purani se nayi: ");
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                TK.s();
                throw null;
            }
            C1727Qp1 c1727Qp1 = (C1727Qp1) next;
            sb.append(i3 + ") Boss: " + ((String) c1727Qp1.N) + "; tum: " + ((String) c1727Qp1.O) + ". ");
            i2 = i3;
        }
        AbstractC1815Rl1.k("Boss ", bd.k == 0 ? "safed" : "kaala", " se khel rahe hain. ", sb);
        sb.append(l(bd.i, bd.g, bd.h, bd.k, bd.j));
        sb.append(' ');
        sb.append(str);
        sb.append(' ');
        if (c8765yD != null) {
            sb.append(c(c8765yD));
            sb.append(' ');
        }
        C9015zD c9015zD = bd.m;
        if (c9015zD != null) {
            sb.append(j(c9015zD.d, c9015zD.e));
            sb.append(' ');
        }
        sb.append("Chaalein ek-ek karke mat ginao aur commentary mat karo. Jaise do log khelte hue baat karte hain: ek-do line me abhi ka haal bolo (kya khaas hua, kaun behtar khada hai), phir chup. Koi tool mat chalao. Board pe yahi hua hai: koi aur chaal mat bolna, position khud se mat banana.");
        return sb.toString();
    }

    public static String b(BD bd) {
        StringBuilder sb = new StringBuilder("[SYSTEM EVENT — chess, Boss ne board pe chala] ");
        C3778eH c3778eH = bd.d;
        if (c3778eH != null) {
            AbstractC1815Rl1.k("Boss: ", g(c3778eH), ". ", sb);
        }
        C8765yD c8765yD = bd.l;
        if (c8765yD != null) {
            sb.append(c(c8765yD));
            sb.append(' ');
        }
        C3778eH c3778eH2 = bd.f;
        if (c3778eH2 != null) {
            AbstractC1815Rl1.k("Tumhari jawabi chaal (engine ne chuni, board pe chal di): ", g(c3778eH2), ". ", sb);
        }
        sb.append(l(bd.i, bd.g, bd.h, bd.k, bd.j));
        sb.append(' ');
        C9015zD c9015zD = bd.m;
        if (c9015zD != null) {
            sb.append(j(c9015zD.d, c9015zD.e));
            sb.append(' ');
        }
        sb.append((c9015zD == null && c8765yD == null) ? "JAWAB BAHUT CHHOTA rakho: bas apni chaal, ek chhoti line, 8-10 shabd (jaise 'maine ghoda f6 pe rakha'). Boss ki chaal mat dohrao, salah, taareef, taana ya sawaal mat jodo: wo agli chaal bolne ka intezaar kar rahe hain. Sirf check, checkmate ya mohra kaatne pe ek baat aur bol sakti ho. Ye niyam sirf chaal ke jawab ka hai: Boss kuch poochhen, samjhane ko kahen ya baat karna chahen to khul ke poora jawab do. " : "Ek-do chhoti lines me bolo. ");
        sb.append("Koi tool mat chalao. Board pe yahi hua hai: koi aur chaal mat bolna, position khud se mat banana.");
        return sb.toString();
    }

    public static String c(C8765yD c8765yD) {
        int ordinal = c8765yD.b.ordinal();
        return AbstractC6454oy.g(AbstractC8195vw.o("COACH (engine ki raay, sach): Boss ki ye chaal ", ordinal != 2 ? ordinal != 3 ? ordinal != 4 ? "achhi chaal" : "badi galti (blunder)" : "galti (mistake)" : "thodi kamzor chaal", " thi, lagbhag ", String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(c8765yD.c / 100.0d)}, 1)), " pyade ka nuksaan. Behtar tha: "), c8765yD.d, ". Ek hi line me pyaar se batao, lecture mat do.");
    }

    public static String d(long j) {
        long f = BU2.f(j, 0L);
        if (f < 60000) {
            long j2 = (f + 50) / 100;
            if (j2 >= 600) {
                return "1m 00s";
            }
            long j3 = 10;
            return (j2 / j3) + "." + (j2 % j3) + "s";
        }
        if (f < 3600000) {
            long j4 = f / 1000;
            long j5 = 60;
            return (j4 / j5) + "m " + AbstractC1564Pa2.U(String.valueOf(j4 % j5), 2, '0') + "s";
        }
        long j6 = f / 60000;
        long j7 = 60;
        return (j6 / j7) + "h " + AbstractC1564Pa2.U(String.valueOf(j6 % j7), 2, '0') + "m";
    }

    public static String e(C4531hH c4531hH, String str, AbstractC6532pH abstractC6532pH) {
        String str2;
        String concat;
        C6282oH c6282oH = C6282oH.a;
        if (abstractC6532pH.equals(c6282oH)) {
            concat = "SAHI";
        } else {
            switch (AbstractC8195vw.C(((C6032nH) abstractC6532pH).a)) {
                case 0:
                    str2 = "ye chaal niyam se possible hi nahi.";
                    break;
                case 1:
                    str2 = "galat mohra chala.";
                    break;
                case 2:
                    str2 = "sahi mohra, par ye wo chaal nahi jo is step me chahiye.";
                    break;
                case 3:
                    str2 = "isse check nahi laga.";
                    break;
                case 4:
                    str2 = "check to hai ya chaal achhi hai, par raja abhi bhaag sakta hai: mate nahi hua.";
                    break;
                case 5:
                    str2 = "ye STALEMATE hai: raja ke paas chaal nahi par check bhi nahi, to game draw ho jaata. Mate chahiye.";
                    break;
                case 6:
                    str2 = "wahan bhi mohra kat sakta hai.";
                    break;
                case 7:
                    str2 = "ye ghar nahi.";
                    break;
                case 8:
                    str2 = "is step me ghar ka naam chahiye, chaal nahi (ya ulta).";
                    break;
                default:
                    throw new RuntimeException();
            }
            concat = "GALAT: ".concat(str2);
        }
        String str3 = abstractC6532pH.equals(c6282oH) ? "Tareef karo, ek line me kyun sahi tha; aage ke liye chess_lesson action=next." : "Hint do, jawab mat batao; board wapas aa jayega, dobara try karne bolo.";
        StringBuilder sb = new StringBuilder("[SYSTEM EVENT — chess lesson ");
        AbstractC3637di0.o(sb, c4531hH.a, "] Boss ne board pe kiya: ", str, ". App ne niyam se check kiya: ");
        return AbstractC5894mj.k(concat, ". ", str3, sb);
    }

    public static String f(int[] iArr) {
        int i = 0;
        int i2 = 0;
        for (int i3 : iArr) {
            if (i3 != 0) {
                int i4 = i3 >> 3;
                int[] iArr2 = AbstractC9062zO2.a;
                if (i4 == 0) {
                    i += iArr2[i3 & 7];
                } else {
                    i2 += iArr2[i3 & 7];
                }
            }
        }
        int i5 = (i - i2) / 100;
        return i5 > 0 ? AbstractC5894mj.i("Material: safed ", i5, " pyade aage.") : i5 < 0 ? AbstractC5894mj.i("Material: kaala ", -i5, " pyade aage.") : "Material barabar.";
    }

    public static String g(C3778eH c3778eH) {
        String str;
        int i = c3778eH.f;
        if (i == 1) {
            str = "castle, raja ki taraf (chhota)";
        } else if (i != 2) {
            String i2 = i(c3778eH.a);
            int i3 = c3778eH.b;
            StringBuilder sb = new StringBuilder();
            sb.append((char) ((i3 & 7) + 97));
            sb.append((char) ((i3 >> 3) + 49));
            String sb2 = sb.toString();
            int i4 = c3778eH.c;
            StringBuilder sb3 = new StringBuilder();
            sb3.append((char) ((i4 & 7) + 97));
            sb3.append((char) ((i4 >> 3) + 49));
            str = AbstractC3830eU.l(i2, " ", sb2, " se ", sb3.toString());
        } else {
            str = "castle, wazir ki taraf (lamba)";
        }
        int i5 = c3778eH.d;
        String g = i5 != 0 ? AbstractC1815Rl1.g(" — ", i(i5), " kaata") : "";
        int i6 = c3778eH.e;
        String g2 = i6 != 0 ? AbstractC1815Rl1.g(" — ", i(i6), " bana") : "";
        StringBuilder sb4 = new StringBuilder();
        sb4.append(str);
        sb4.append(g);
        sb4.append(g2);
        sb4.append(" (");
        return AbstractC6454oy.g(sb4, c3778eH.g, ")");
    }

    public static String h(int i, String str) {
        StringBuilder sb = new StringBuilder();
        String R = SK.R(AbstractC1564Pa2.d0(str, new char[]{'\n'}, 0, 6), "\n", null, null, new C6428or1(new Object(), 18), 30);
        int length = R.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = R.charAt(i2);
            if (charAt == '\n' || charAt == '\t' || charAt < ' ') {
                charAt = ' ';
            }
            sb.append(charAt);
        }
        String l = AbstractC1815Rl1.l(" {2,}", AbstractC4244g8.l(sb), " ");
        return l.length() <= i ? l : AbstractC1564Pa2.p0(i - 1, l).concat("…");
    }

    public static String i(int i) {
        switch (i) {
            case 1:
                return "pyada";
            case 2:
                return "ghoda";
            case 3:
                return "oont";
            case 4:
                return "haathi";
            case 5:
                return "wazir";
            case 6:
                return "raja";
            default:
                return "mohra";
        }
    }

    public static String j(int i, int i2) {
        int i3 = i2 - i;
        String str = i3 >= 0 ? "+" : "";
        StringBuilder p = AbstractC5894mj.p(i, i2, "Boss ki rating ", " se ", " (");
        p.append(str);
        p.append(i3);
        p.append(").");
        return p.toString();
    }

    public static String k(AbstractC6998r82 abstractC6998r82) {
        String sb;
        String str;
        if (abstractC6998r82 instanceof C5999n82) {
            return AbstractC1815Rl1.g("Ye chaal saaf nahi — kai ho sakti hain: ", SK.R(((C5999n82) abstractC6998r82).b, ", ", null, null, null, 62), ". Koi chaal NAHI chali. Boss se poochho kaunsi (jaise mohre ka naam ya kahan se).");
        }
        if (!(abstractC6998r82 instanceof C6249o82)) {
            if (abstractC6998r82.equals(C6499p82.a)) {
                return "Isme koi chess chaal samajh nahi aayi. Chaal NAHI chali. Boss se chaal poochho (jaise 'e2 se e4' ya 'ghoda f3').";
            }
            if (abstractC6998r82 instanceof C6749q82) {
                return "";
            }
            throw new RuntimeException();
        }
        C6249o82 c6249o82 = (C6249o82) abstractC6998r82;
        int C = AbstractC8195vw.C(c6249o82.a);
        String str2 = "wahan";
        int i = c6249o82.c;
        int i2 = c6249o82.d;
        switch (C) {
            case 0:
                StringBuilder sb2 = new StringBuilder();
                sb2.append((char) ((i & 7) + 97));
                sb2.append((char) ((i >> 3) + 49));
                sb = sb2.toString();
                str = " pe koi mohra hi nahi hai. Chaal NAHI chali; Boss se dobara poochho.";
                break;
            case 1:
                StringBuilder sb3 = new StringBuilder();
                sb3.append((char) ((i & 7) + 97));
                sb3.append((char) ((i >> 3) + 49));
                sb = sb3.toString();
                str = " pe Boss ka nahi, tumhara mohra hai. Chaal NAHI chali; Boss se dobara poochho.";
                break;
            case 2:
                int i3 = c6249o82.b;
                String concat = i3 != 0 ? i(i3).concat(" ") : "Wo mohra ";
                if (i2 >= 0) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append((char) ((i2 & 7) + 97));
                    sb4.append((char) ((i2 >> 3) + 49));
                    str2 = sb4.toString();
                }
                return AbstractC3830eU.j(concat, str2, " tak niyam se nahi ja sakta. Chaal NAHI chali; Boss ko bata ke dobara poochho.");
            case 3:
                return "Is chaal se Boss ka raja check me rahega/aa jayega, isliye allowed nahi. Chaal NAHI chali.";
            case 4:
                if (i2 >= 0) {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append((char) ((i2 & 7) + 97));
                    sb5.append((char) ((i2 >> 3) + 49));
                    str2 = sb5.toString();
                }
                return AbstractC1815Rl1.g("Boss ka koi mohra ", str2, " pe nahi ja sakta. Chaal NAHI chali; dobara poochho.");
            case 5:
                return "Abhi castle allowed nahi (raja/haathi chal chuke, beech me mohra, ya check). Chaal NAHI chali.";
            case 6:
                return "Game khatam ho chuka hai; nayi game ke liye chess_start.";
            default:
                throw new RuntimeException();
        }
        return AbstractC5894mj.j(sb, str);
    }

    public static String l(boolean z, int i, int i2, int i3, int i4) {
        String str;
        switch (AbstractC8195vw.C(i)) {
            case 0:
                if (z) {
                    str = AbstractC1815Rl1.g("CHECK hai — ", i4 == i3 ? "Boss ka raja" : "tumhara raja", " check me. ");
                } else {
                    str = "";
                }
                return AbstractC5894mj.j(str, i4 == i3 ? "Ab Boss ki baari." : "Ab tumhari baari.");
            case 1:
                return i2 == i3 ? "CHECKMATE — Boss jeet gaye." : "CHECKMATE — tum jeet gayi.";
            case 2:
                return "DRAW — stalemate (chal nahi sakte, par check bhi nahi).";
            case 3:
                return "DRAW — 50 chaal tak na koi kaat-peet hui na pyada chala.";
            case 4:
                return "DRAW — same position teen baar aa gayi.";
            case 5:
                return "DRAW — mate karne layak mohre hi nahi bache.";
            case 6:
                return i2 == i3 ? "Game khatam: tumne haar maan li." : "Game khatam: Boss ne resign kiya.";
            default:
                throw new RuntimeException();
        }
    }
}
