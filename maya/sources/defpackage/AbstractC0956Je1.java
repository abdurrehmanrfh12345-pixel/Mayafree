package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: Je1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0956Je1 {
    public static final List a = TK.m(new C1727Qp1("chh", Collections.singletonList("छ")), new C1727Qp1("ksh", Collections.singletonList("क्ष")), new C1727Qp1("tt", TK.m("ट्ट", "त्त")), new C1727Qp1("dd", TK.m("ड्ड", "द्द")), new C1727Qp1("kh", Collections.singletonList("ख")), new C1727Qp1("gh", Collections.singletonList("घ")), new C1727Qp1("ch", Collections.singletonList("च")), new C1727Qp1("jh", Collections.singletonList("झ")), new C1727Qp1("th", TK.m("थ", "ठ")), new C1727Qp1("dh", TK.m("ध", "ढ")), new C1727Qp1("ph", Collections.singletonList("फ")), new C1727Qp1("bh", Collections.singletonList("भ")), new C1727Qp1("sh", TK.m("श", "ष")), new C1727Qp1("ck", Collections.singletonList("क")), new C1727Qp1("k", Collections.singletonList("क")), new C1727Qp1("g", Collections.singletonList("ग")), new C1727Qp1("j", Collections.singletonList("ज")), new C1727Qp1("t", TK.m("त", "ट")), new C1727Qp1("d", TK.m("द", "ड")), new C1727Qp1("n", TK.m("न", "ण")), new C1727Qp1("p", Collections.singletonList("प")), new C1727Qp1("f", Collections.singletonList("फ")), new C1727Qp1("b", Collections.singletonList("ब")), new C1727Qp1("m", Collections.singletonList("म")), new C1727Qp1("y", Collections.singletonList("य")), new C1727Qp1("r", Collections.singletonList("र")), new C1727Qp1("l", Collections.singletonList("ल")), new C1727Qp1("v", Collections.singletonList("व")), new C1727Qp1("w", Collections.singletonList("व")), new C1727Qp1("s", Collections.singletonList("स")), new C1727Qp1("h", Collections.singletonList("ह")), new C1727Qp1("z", Collections.singletonList("ज")), new C1727Qp1("q", Collections.singletonList("क")), new C1727Qp1("x", Collections.singletonList("क्स")));
    public static final Set b = AbstractC7835uU1.h("k", "kh", "g", "gh", "ch", "chh", "j", "jh", "t", "th", "d", "dh", "s", "sh", "tt", "dd", "ksh", "ck", "q", "x", "z");
    public static final Set c = AbstractC7835uU1.h("p", "ph", "b", "bh", "f");
    public static final Set d = AbstractC7835uU1.h("pt", "kt", "kl", "dm", "tm", "bd", "gn", "nh", "lh", "hm", "shm", "shn", "shv", "shw", "sht", "tn", "sn", "sm", "st", "sk", "sp", "sth", "gd", "bj");
    public static final List e = TK.m(new C7420sp2("aa", "ा", "आ"), new C7420sp2("ee", "ी", "ई"), new C7420sp2("ii", "ी", "ई"), new C7420sp2("oo", "ू", "ऊ"), new C7420sp2("uu", "ू", "ऊ"), new C7420sp2("au", "ौ", "औ"), new C7420sp2("ou", "ौ", "औ"), new C7420sp2("ei", "े", "ए"));
    public static final Map f = CP0.f(new C1727Qp1("singh", "सिंह"), new C1727Qp1("krishna", "कृष्ण"), new C1727Qp1("mohammad", "मोहम्मद"), new C1727Qp1("mohammed", "मोहम्मद"), new C1727Qp1("muhammad", "मोहम्मद"), new C1727Qp1("srivastava", "श्रीवास्तव"), new C1727Qp1("shrivastava", "श्रीवास्तव"), new C1727Qp1("agarwal", "अग्रवाल"), new C1727Qp1("aggarwal", "अग्रवाल"), new C1727Qp1("agrawal", "अग्रवाल"), new C1727Qp1("iyer", "अय्यर"), new C1727Qp1("rao", "राव"), new C1727Qp1("nair", "नायर"), new C1727Qp1("narayan", "नारायण"), new C1727Qp1("lakshmi", "लक्ष्मी"), new C1727Qp1("laxmi", "लक्ष्मी"), new C1727Qp1("vishnu", "विष्णु"), new C1727Qp1("verma", "वर्मा"));

    public static final String a(ArrayList arrayList, int[] iArr) {
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            sb.append((String) ((C0852Ie1) arrayList.get(i)).a.get(iArr[i]));
        }
        return sb.toString();
    }

    public static void b(ArrayList arrayList, int i, String str, String str2, boolean z) {
        boolean z2 = true;
        if (i != 1) {
            return;
        }
        if (!z && !TX2.b(str2, str) && !TX2.b(str2, "r") && !TX2.b(str2, "y") && !TX2.b(str2, "v") && !TX2.b(str2, "w") && !str.equals("r")) {
            if (!d.contains(AbstractC5894mj.j(str, str2))) {
                z2 = false;
            }
        }
        arrayList.add(new C0852Ie1(3, z2 ? TK.m("्", "") : TK.m("", "्")));
    }

    public static final void c(String str, ArrayList arrayList) {
        arrayList.add(new C0852Ie1(0, Collections.singletonList(str)));
    }
}
