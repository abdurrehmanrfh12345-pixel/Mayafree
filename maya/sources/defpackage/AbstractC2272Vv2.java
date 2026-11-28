package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: Vv2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2272Vv2 {
    public static final ArrayList a;

    static {
        List<C1727Qp1> m = TK.m(new C1727Qp1("unsupported_image", TK.m("image", "unsupported")), new C1727Qp1("image_not_supported", TK.m("image", "not", "supported")), new C1727Qp1("image_omitted", TK.m("image", "omitted")));
        ArrayList arrayList = new ArrayList(UK.t(m, 10));
        for (C1727Qp1 c1727Qp1 : m) {
            arrayList.add(new C1727Qp1((String) c1727Qp1.N, SK.j0((List) c1727Qp1.O)));
        }
        a = arrayList;
    }

    public static String a(String str) {
        Object obj;
        int K = AbstractC1564Pa2.K(str, '[', 0, false, 6);
        while (true) {
            String str2 = null;
            if (K < 0) {
                return null;
            }
            int min = Math.min(str.length(), K + 42);
            int i = K + 1;
            int i2 = i;
            while (true) {
                if (i2 >= min) {
                    i2 = -1;
                    break;
                }
                if (str.charAt(i2) == ']') {
                    break;
                }
                i2++;
            }
            if (i2 > K) {
                ArrayList arrayList = new ArrayList(4);
                StringBuilder sb = new StringBuilder();
                if (i <= i2) {
                    int i3 = i;
                    while (true) {
                        char charAt = i3 < i2 ? str.charAt(i3) : ' ';
                        if (!Character.isLetter(charAt)) {
                            if (sb.length() > 0) {
                                String sb2 = sb.toString();
                                if (sb2.equals("images")) {
                                    sb2 = "image";
                                }
                                arrayList.add(sb2);
                                sb.setLength(0);
                                if (arrayList.size() > 3) {
                                    break;
                                }
                            }
                        } else {
                            sb.append(Character.toLowerCase(charAt));
                        }
                        if (i3 == i2) {
                            break;
                        }
                        i3++;
                    }
                }
                if (arrayList.size() >= 2 && arrayList.size() <= 3) {
                    List j0 = SK.j0(arrayList);
                    Iterator it = a.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        if (TX2.b(((C1727Qp1) obj).O, j0)) {
                            break;
                        }
                    }
                    C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
                    if (c1727Qp1 != null) {
                        str2 = (String) c1727Qp1.N;
                    }
                }
                if (str2 != null) {
                    return str2;
                }
            }
            K = AbstractC1564Pa2.K(str, '[', i, false, 4);
        }
    }
}
