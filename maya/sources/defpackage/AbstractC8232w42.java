package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: w42 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC8232w42 {
    public static /* synthetic */ String a(int i) {
        switch (i) {
            case 1:
                return "price";
            case 2:
                return "payment";
            case 3:
                return "install";
            case 4:
                return "setup";
            case 5:
                return "problem";
            case 6:
                return "licence";
            case 7:
                return "refund";
            case 8:
                return "other";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String b(int i) {
        if (i == 1) {
            return "run";
        }
        if (i == 2) {
            return "job";
        }
        if (i == 3) {
            return "step";
        }
        if (i == 4) {
            return "file";
        }
        throw null;
    }

    public static /* synthetic */ String c(int i) {
        if (i == 1) {
            return "kind";
        }
        if (i == 2) {
            return "owner";
        }
        if (i == 3) {
            return "note";
        }
        if (i == 4) {
            return "reply";
        }
        throw null;
    }

    public static int d(List list, int i, int i2) {
        return (list.hashCode() + i) * i2;
    }

    public static C1676Qc2 e(ArrayList arrayList, C1676Qc2 c1676Qc2) {
        arrayList.add(c1676Qc2);
        return new C1676Qc2();
    }

    public static StringBuilder f(long j, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(j);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder g(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder h(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static void i(int i, int i2, int i3, ArrayList arrayList) {
        arrayList.add(new C0125Be2(i, i2, i3));
    }

    public static void j(int i, EnumC1780Rc2 enumC1780Rc2, long j, C1676Qc2 c1676Qc2) {
        c1676Qc2.a(new C1293Ml(i, enumC1780Rc2, j));
    }

    public static void k(TO to, boolean z, boolean z2, boolean z3) {
        to.r(z);
        to.r(z2);
        to.r(z3);
    }

    public static /* synthetic */ void l(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    public static void m(String str, int i, String str2, StringBuilder sb) {
        sb.append(str + i + str2);
    }

    public static /* synthetic */ String n(int i) {
        if (i == 1) {
            return "PENDING";
        }
        if (i == 2) {
            return "RUNNING";
        }
        if (i == 3) {
            return "DONE";
        }
        if (i == 4) {
            return "FAILED";
        }
        throw null;
    }

    public static /* synthetic */ String o(int i) {
        return i != 1 ? i != 2 ? "null" : "KALDI_FBANK" : "BY_SHAPE";
    }

    public static /* synthetic */ String p(int i) {
        switch (i) {
            case 1:
                return "PRICE";
            case 2:
                return "PAYMENT";
            case 3:
                return "INSTALL";
            case 4:
                return "SETUP";
            case 5:
                return "PROBLEM";
            case 6:
                return "LICENCE";
            case 7:
                return "REFUND";
            case 8:
                return "OTHER";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String q(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "null" : "TOPIC" : "SELF" : "ANYTHING";
    }

    public static /* synthetic */ String r(int i) {
        switch (i) {
            case 1:
                return "CONFIRMED";
            case 2:
                return "FORM_GONE";
            case 3:
                return "NEXT_STEP";
            case 4:
                return "ERROR_SHOWN";
            case 5:
                return "CHANGED_UNCLEAR";
            case 6:
                return "NO_CHANGE";
            case 7:
                return "UNREADABLE";
            default:
                return "null";
        }
    }
}
