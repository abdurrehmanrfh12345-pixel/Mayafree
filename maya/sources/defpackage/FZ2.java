package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class FZ2 {
    public static C1854Rv0 a;

    public static String a(String str, String str2, ArrayList arrayList) {
        StringBuilder sb = new StringBuilder("[SYSTEM EVENT - dost ke saath chess, board ka haal] ");
        sb.append("Jab tum baat kar rahi thi, " + arrayList.size() + " chaalein chali gayi (purani se nayi): ");
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                TK.s();
                throw null;
            }
            sb.append(i2 + ") " + ((String) next) + ". ");
            i = i2;
        }
        sb.append(str);
        sb.append(' ');
        sb.append(str2);
        sb.append(" Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. Ek-ek chaal mat ginao: chaho to ek line me abhi ka haal, phir chup. Koi tool mat chalao. Board pe yahi hua hai: koi aur chaal mat bolna, position khud se mat banana.");
        return sb.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0047, code lost:
    
        if (r0.equals("checkmate") == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0015, code lost:
    
        if (r0.equals("stalemate") == false) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String b(OE oe, String str) {
        String str2;
        String str3;
        String d = d(str);
        String str4 = oe.b;
        switch (str4.hashCode()) {
            case -1233453421:
                if (str4.equals("draw_agreed")) {
                    str2 = "dono ne draw maana";
                    break;
                }
                if (str4.length() == 0) {
                    str4 = "-";
                }
                str2 = str4;
                break;
            case -1094184492:
                if (str4.equals("abandoned")) {
                    str2 = "ek khiladi lautke nahi aaya";
                    break;
                }
                if (str4.length() == 0) {
                }
                str2 = str4;
                break;
            case -1012528669:
                if (str4.equals("insufficient_material")) {
                    str2 = "mate karne layak mohre nahi bache";
                    break;
                }
                if (str4.length() == 0) {
                }
                str2 = str4;
                break;
            case -934438288:
                if (str4.equals("resign")) {
                    str2 = "resign kiya";
                    break;
                }
                if (str4.length() == 0) {
                }
                str2 = str4;
                break;
            case 3178655:
                if (str4.equals("gone")) {
                    str2 = "server pe game nahi mila";
                    break;
                }
                if (str4.length() == 0) {
                }
                str2 = str4;
                break;
            case 3227604:
                if (str4.equals("idle")) {
                    str2 = "15 minute koi chaal nahi";
                    break;
                }
                if (str4.length() == 0) {
                }
                str2 = str4;
                break;
            case 399321101:
                str2 = "checkmate";
                break;
            case 1403900299:
                if (str4.equals("fifty_moves")) {
                    str2 = "50 chaal ka niyam";
                    break;
                }
                if (str4.length() == 0) {
                }
                str2 = str4;
                break;
            case 1671773380:
                if (str4.equals("dispute")) {
                    str2 = "dono phone ek chaal pe sehmat nahi the";
                    break;
                }
                if (str4.length() == 0) {
                }
                str2 = str4;
                break;
            case 1694321777:
                if (str4.equals("repetition")) {
                    str2 = "same position teen baar";
                    break;
                }
                if (str4.length() == 0) {
                }
                str2 = str4;
                break;
            case 1980782110:
                str2 = "stalemate";
                break;
            default:
                if (str4.length() == 0) {
                }
                str2 = str4;
                break;
        }
        int C = AbstractC8195vw.C(oe.a);
        if (C == 0) {
            str3 = "GAME KHATAM: Boss jeet gaye (";
        } else {
            if (C == 1) {
                return AT0.i("GAME KHATAM: ", d, " jeet gaye (", str2, ").");
            }
            if (C != 2) {
                if (C == 3) {
                    return AbstractC1815Rl1.g("Game beech me band ho gaya (", str2, "): koi jeeta ya haara nahi.");
                }
                if (C == 4) {
                    return "Game khatam ho gaya.";
                }
                throw new RuntimeException();
            }
            str3 = "GAME KHATAM: draw (";
        }
        return AbstractC1815Rl1.g(str3, str2, ").");
    }

    public static String c(List list, String str, C3071bS c3071bS, int i) {
        if ((i & 1) != 0) {
            str = ", ";
        }
        if ((i & 32) != 0) {
            c3071bS = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            i2++;
            if (i2 > 1) {
                sb.append((CharSequence) str);
            }
            if (c3071bS != null) {
                sb.append((CharSequence) c3071bS.l(obj));
            } else if (obj != null ? obj instanceof CharSequence : true) {
                sb.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb.append(((Character) obj).charValue());
            } else {
                sb.append((CharSequence) String.valueOf(obj));
            }
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static String d(String str) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (obj.length() == 0) {
            return "dost";
        }
        List d0 = AbstractC1564Pa2.d0(obj.toLowerCase(Locale.ROOT), new char[]{' ', '-', '_', '.', ','}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : d0) {
            if (((String) obj2).length() > 0) {
                arrayList.add(obj2);
            }
        }
        if (arrayList.isEmpty()) {
            return obj;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (TX2.b(str2, "maya") || TX2.b(str2, "maaya")) {
                return "dost";
            }
        }
        return obj;
    }

    public static String e(int i, boolean z, boolean z2, String str, OE oe) {
        String d = d(str);
        if (oe != null) {
            return b(oe, d);
        }
        if (!AbstractC3830eU.b(i)) {
            return AbstractC5894mj.j(z2 ? z ? "CHECK hai: Boss ka raja check me. " : AbstractC1815Rl1.g("CHECK hai: ", d, " ka raja check me. ") : "", z ? "Ab Boss ki baari." : AbstractC1815Rl1.g("Ab ", d, " ki baari (wo apne phone pe chalenge)."));
        }
        return "Board ke niyam se game khatam (" + AbstractC3830eU.e(i) + ").";
    }

    public static String f(int i, String str) {
        switch (AbstractC8195vw.C(i)) {
            case 0:
                return "Abhi kisi dost ke saath chess game nahi chal rahi.";
            case 1:
                return "Is game me Boss khiladi nahi hain.";
            case 2:
                return "Ye game khatam ho chuki hai.";
            case 3:
                return AbstractC1815Rl1.g("Abhi ", d(str), " ki baari hai, Boss ki nahi. Kuch nahi chala.");
            case 4:
                return "Ye chaal niyam se possible nahi. Kuch nahi chala.";
            case 5:
                return "Is game ki chaalein app padh nahi paya, isliye koi chaal nahi bheji.";
            case 6:
                return "Ye rated game hai: isme tum Boss ki jagah chaal nahi chal sakti. Boss khud chalein.";
            default:
                throw new RuntimeException();
        }
    }
}
