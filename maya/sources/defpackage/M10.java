package defpackage;

import android.net.Uri;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class M10 implements IQ1 {
    public volatile String a;
    public final C0868Ii1 b;

    public M10() {
        C0764Hi1 c0764Hi1 = new C0764Hi1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c0764Hi1.b(10L, timeUnit);
        c0764Hi1.d(15L, timeUnit);
        c0764Hi1.h = true;
        this.b = new C0868Ii1(c0764Hi1);
    }

    @Override // defpackage.IQ1
    public final String a() {
        return this.a;
    }

    @Override // defpackage.IQ1
    public final boolean b() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v2, types: [H30] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v8, types: [RK1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x008a -> B:10:0x008f). Please report as a decompilation issue!!! */
    @Override // defpackage.IQ1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(int i, CS cs, String str) {
        L10 l10;
        int i2;
        Iterator it;
        M10 m10;
        int i3;
        ArrayList arrayList;
        L10 l102;
        Object obj;
        String rk1;
        C9204zy0 b;
        List list;
        int i4;
        if (cs instanceof L10) {
            l10 = (L10) cs;
            int i5 = l10.V;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                l10.V = i5 - Integer.MIN_VALUE;
                Object obj2 = l10.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = l10.V;
                CS cs2 = null;
                int i6 = 1;
                if (i2 != 0) {
                    LX2.c(obj2);
                    this.a = null;
                    it = TK.m(AbstractC5894mj.s("https://html.duckduckgo.com/html/?q=", Uri.encode(str)), AbstractC5894mj.s("https://lite.duckduckgo.com/lite/?q=", Uri.encode(str))).iterator();
                    m10 = this;
                    i3 = i;
                    if (it.hasNext()) {
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i7 = l10.S;
                    it = l10.R;
                    m10 = l10.Q;
                    LX2.c(obj2);
                    String str2 = (String) obj2;
                    if (str2 != null) {
                        l102 = l10;
                        i4 = i6;
                    } else {
                        C8612xb0 k = XT1.k(C6534pH1.c(AbstractC5588lV.a, str2), C6534pH1.c(AbstractC5588lV.b, str2));
                        IT it2 = new IT(3);
                        List n = XT1.n(k);
                        XK.v(n, it2);
                        Iterator it3 = ((ArrayList) n).iterator();
                        boolean hasNext = it3.hasNext();
                        ?? r11 = H30.N;
                        if (hasNext) {
                            Object next = it3.next();
                            if (it3.hasNext()) {
                                arrayList = new ArrayList();
                                arrayList.add(next);
                                while (it3.hasNext()) {
                                    arrayList.add(it3.next());
                                }
                            } else {
                                arrayList = Collections.singletonList(next);
                            }
                        } else {
                            arrayList = r11;
                        }
                        if (arrayList.isEmpty()) {
                            l102 = l10;
                            list = r11;
                        } else {
                            C0893Io2 c0893Io2 = new C0893Io2(XT1.k(C6534pH1.c(AbstractC5588lV.c, str2), C6534pH1.c(AbstractC5588lV.d, str2)), BR.X);
                            IT it4 = new IT(4);
                            List n2 = XT1.n(c0893Io2);
                            XK.v(n2, it4);
                            Iterator it5 = ((ArrayList) n2).iterator();
                            if (it5.hasNext()) {
                                Object next2 = it5.next();
                                if (it5.hasNext()) {
                                    r11 = new ArrayList();
                                    r11.add(next2);
                                    while (it5.hasNext()) {
                                        r11.add(it5.next());
                                    }
                                } else {
                                    r11 = Collections.singletonList(next2);
                                }
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            Iterator it6 = arrayList.iterator();
                            int i8 = 0;
                            while (true) {
                                if (!it6.hasNext()) {
                                    l102 = l10;
                                    break;
                                }
                                int i9 = i8 + 1;
                                C3577dT0 c3577dT0 = (C3577dT0) it6.next();
                                int i10 = c3577dT0.b().O;
                                C3577dT0 c3577dT02 = (C3577dT0) SK.N(i9, arrayList);
                                int length = (c3577dT02 == null || (b = c3577dT02.b()) == null) ? str2.length() : b.N;
                                Iterator it7 = r11.iterator();
                                while (true) {
                                    if (!it7.hasNext()) {
                                        obj = null;
                                        break;
                                    }
                                    obj = it7.next();
                                    int intValue = ((Number) ((C1727Qp1) obj).N).intValue();
                                    if (i10 <= intValue && intValue <= length) {
                                        break;
                                    }
                                }
                                C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
                                String str3 = c1727Qp1 != null ? (String) c1727Qp1.O : null;
                                if (str3 == null) {
                                    str3 = "";
                                }
                                String str4 = str3;
                                String s = AbstractC2396Xa2.s((String) ((C3076bT0) c3577dT0.a()).get(i6), "&amp;", "&", false);
                                int L = AbstractC1564Pa2.L(s, "uddg=", 0, false, 6);
                                l102 = l10;
                                if (L >= 0) {
                                    String substring = s.substring(L + 5);
                                    String l0 = AbstractC1564Pa2.l0(substring, '&', substring);
                                    try {
                                    } catch (Throwable th) {
                                        rk1 = new RK1(th);
                                    }
                                    rk1 = URLDecoder.decode(l0, "UTF-8");
                                    if (!(rk1 instanceof RK1)) {
                                        l0 = rk1;
                                    }
                                    String str5 = l0;
                                    s = AbstractC2396Xa2.u(str5, "//", false) ? "https:".concat(str5) : str5;
                                } else if (AbstractC2396Xa2.u(s, "//", false)) {
                                    s = "https:".concat(s);
                                }
                                String a = AbstractC5588lV.a((String) ((C3076bT0) c3577dT0.a()).get(2));
                                if (!AbstractC2396Xa2.p(s) && !AbstractC2396Xa2.p(a)) {
                                    linkedHashMap.putIfAbsent(s, new VQ1(a, s, str4));
                                    if (linkedHashMap.size() >= i7) {
                                        break;
                                    }
                                }
                                l10 = l102;
                                i8 = i9;
                                i6 = 1;
                            }
                            list = SK.q0(linkedHashMap.values());
                        }
                        i4 = 1;
                        if (!list.isEmpty()) {
                            return list;
                        }
                    }
                    l10 = l102;
                    i6 = i4;
                    i3 = i7;
                    cs2 = null;
                    if (it.hasNext()) {
                        String str6 = (String) it.next();
                        l10.Q = m10;
                        l10.R = it;
                        l10.S = i3;
                        l10.V = i6;
                        m10.getClass();
                        Object h = KX2.h(AbstractC7349sY.b, new J10(m10, str6, "Mozilla/5.0 (Linux; Android 13) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36", cs2), l10);
                        if (h == enumC7579tT) {
                            return enumC7579tT;
                        }
                        i7 = i3;
                        obj2 = h;
                        String str22 = (String) obj2;
                        if (str22 != null) {
                        }
                        l10 = l102;
                        i6 = i4;
                        i3 = i7;
                        cs2 = null;
                        if (it.hasNext()) {
                            if (m10.a != null) {
                                return null;
                            }
                            m10.a = "no results parsed";
                            return null;
                        }
                    }
                }
            }
        }
        l10 = new L10(this, cs);
        Object obj22 = l10.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = l10.V;
        CS cs22 = null;
        int i62 = 1;
        if (i2 != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x005a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r11v7, types: [H30] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(String str, CS cs) {
        K10 k10;
        int i;
        M10 m10;
        String str2;
        ?? arrayList;
        String optString;
        String obj;
        if (cs instanceof K10) {
            k10 = (K10) cs;
            int i2 = k10.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                k10.T = i2 - Integer.MIN_VALUE;
                Object obj2 = k10.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = k10.T;
                if (i != 0) {
                    LX2.c(obj2);
                    String g = AbstractC1815Rl1.g("https://api.duckduckgo.com/?q=", Uri.encode(str), "&format=json&no_html=1&skip_disambig=1&t=maya");
                    k10.Q = this;
                    k10.T = 1;
                    obj2 = KX2.h(AbstractC7349sY.b, new J10(this, g, "MayaAndroid/1.0", null), k10);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    m10 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    m10 = k10.Q;
                    LX2.c(obj2);
                }
                str2 = (String) obj2;
                if (str2 != null) {
                    return null;
                }
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    String obj3 = AbstractC1564Pa2.s0(jSONObject.optString("AbstractText")).toString();
                    if (!AbstractC2396Xa2.p(obj3)) {
                        String obj4 = AbstractC1564Pa2.s0(jSONObject.optString("Heading")).toString();
                        if (!(!AbstractC2396Xa2.p(obj4))) {
                            return obj3;
                        }
                        return obj4 + ": " + obj3;
                    }
                    String obj5 = AbstractC1564Pa2.s0(jSONObject.optString("Answer")).toString();
                    if (AbstractC2396Xa2.p(obj5)) {
                        obj5 = null;
                    }
                    if (obj5 == null) {
                        obj5 = AbstractC1564Pa2.s0(jSONObject.optString("Definition")).toString();
                        if (AbstractC2396Xa2.p(obj5)) {
                            obj5 = null;
                        }
                        if (obj5 == null) {
                            JSONArray optJSONArray = jSONObject.optJSONArray("RelatedTopics");
                            m10.getClass();
                            if (optJSONArray == null) {
                                arrayList = H30.N;
                            } else {
                                arrayList = new ArrayList();
                                for (int i3 = 0; i3 < optJSONArray.length() && arrayList.size() < 3; i3++) {
                                    JSONObject optJSONObject = optJSONArray.optJSONObject(i3);
                                    if (optJSONObject != null && (optString = optJSONObject.optString("Text")) != null && (obj = AbstractC1564Pa2.s0(optString).toString()) != null) {
                                        if (!(!AbstractC2396Xa2.p(obj))) {
                                            obj = null;
                                        }
                                        if (obj != null) {
                                            arrayList.add(obj);
                                        }
                                    }
                                }
                            }
                            Iterable iterable = arrayList.isEmpty() ^ true ? arrayList : null;
                            if (iterable != null) {
                                return SK.R(iterable, "\n• ", "• ", null, null, 60);
                            }
                            return null;
                        }
                    }
                    return obj5;
                } catch (Exception unused) {
                    return null;
                }
            }
        }
        k10 = new K10(this, cs);
        Object obj22 = k10.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = k10.T;
        if (i != 0) {
        }
        str2 = (String) obj22;
        if (str2 != null) {
        }
    }

    @Override // defpackage.IQ1
    public final String getName() {
        return "duckduckgo";
    }
}
