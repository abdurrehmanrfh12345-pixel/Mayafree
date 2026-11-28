package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* loaded from: classes.dex */
public abstract class OZ2 {
    public static C1854Rv0 a;

    public static String a(InterfaceC0543Ff0 interfaceC0543Ff0, String str) {
        int L;
        char charAt;
        StringBuilder sb = new StringBuilder(str.length() + MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
        int i = 0;
        while (i < str.length() && (L = AbstractC1564Pa2.L(str, "<<", i, false, 4)) >= 0) {
            int i2 = L + 2;
            int i3 = i2;
            while (i3 < str.length() && (('a' <= (charAt = str.charAt(i3)) && charAt < '{') || (('A' <= charAt && charAt < '[') || (('0' <= charAt && charAt < ':') || charAt == '_')))) {
                i3++;
            }
            if (i3 == i2 || !str.startsWith(">>", i3)) {
                sb.append((CharSequence) str, i, i2);
                i = i2;
            } else {
                sb.append((CharSequence) str, i, L);
                String str2 = (String) interfaceC0543Ff0.l(str.substring(i2, i3));
                if (str2 == null) {
                    str2 = str.substring(L, i3 + 2);
                }
                sb.append(str2);
                i = i3 + 2;
            }
        }
        sb.append((CharSequence) str, i, str.length());
        return sb.toString();
    }

    public static List b(String str) {
        String c;
        ArrayList arrayList;
        H30 h30 = H30.N;
        if (str == null || (c = c(str)) == null) {
            return h30;
        }
        int K = AbstractC1564Pa2.K(c, '[', 0, false, 6);
        int P = AbstractC1564Pa2.P(c, ']', 0, 6);
        if (K < 0) {
            return h30;
        }
        if (P > K) {
            try {
                JSONArray jSONArray = new JSONArray(c.substring(K, P + 1));
                C9204zy0 v = BU2.v(0, jSONArray.length());
                arrayList = new ArrayList(UK.t(v, 10));
                C8954yy0 it = v.iterator();
                while (it.P) {
                    arrayList.add(jSONArray.optString(it.a()));
                }
            } catch (Exception unused) {
                return h30;
            }
        }
        return arrayList;
    }

    public static String c(String str) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (AbstractC2396Xa2.u(obj, "```", false)) {
            obj = AbstractC1564Pa2.h0(obj, '\n', obj);
            if (AbstractC2396Xa2.m(obj, "```", false)) {
                obj = obj.substring(0, obj.length() - 3);
            }
        }
        return AbstractC1564Pa2.s0(obj).toString();
    }
}
