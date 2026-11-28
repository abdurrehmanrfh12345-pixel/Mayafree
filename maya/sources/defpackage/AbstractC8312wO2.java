package defpackage;

import java.util.Iterator;
import java.util.List;

/* renamed from: wO2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8312wO2 {
    public static final C0692Gq1 a = new C0692Gq1(0.13f, 0.44f, 0.87f, 0.8f);

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static String b(C2573Yt c2573Yt) {
        StringBuilder sb = new StringBuilder(c2573Yt.size());
        for (int i = 0; i < c2573Yt.size(); i++) {
            byte d = c2573Yt.d(i);
            if (d == 34) {
                sb.append("\\\"");
            } else if (d == 39) {
                sb.append("\\'");
            } else if (d != 92) {
                switch (d) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case TYPE_UINT32_VALUE:
                        sb.append("\\r");
                        break;
                    default:
                        if (d < 32 || d > 126) {
                            sb.append('\\');
                            sb.append((char) (((d >>> 6) & 3) + 48));
                            sb.append((char) (((d >>> 3) & 7) + 48));
                            sb.append((char) ((d & 7) + 48));
                            break;
                        } else {
                            sb.append((char) d);
                            break;
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static String c(List list) {
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int intValue = ((Number) it.next()).intValue();
                boolean z = false;
                if (intValue >= 0 && intValue < 9) {
                    z = true;
                }
                if (!z) {
                    return "That pattern has a point outside the grid.";
                }
            }
        }
        if (list.size() != SK.t0(list).size()) {
            return "A dot can only be used once.";
        }
        if (list.size() < 4) {
            return "Use at least 4 dots — Android requires that too.";
        }
        if (list.size() > 9) {
            return "A pattern has at most 9 dots.";
        }
        return null;
    }
}
