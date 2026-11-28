package defpackage;

import android.content.Context;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: th0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7636th0 implements HK1 {
    public static final List d = TK.m("gemini-3.5-flash-lite", "gemini-3.1-flash-lite", "gemini-flash-latest");
    public final Context a;
    public final C0021Ae2 b = new C0021Ae2(C1378Ng0.S);
    public final AS c = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));

    public C7636th0(Context context) {
        this.a = context.getApplicationContext();
    }

    /* JADX WARN: Code restructure failed: missing block: B:137:0x02b2, code lost:
    
        if (defpackage.AbstractC4251g92.f(r2) == false) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0161, code lost:
    
        if ((!defpackage.AbstractC2396Xa2.p(r2)) != false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00b9, code lost:
    
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00bc A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String a(C7636th0 c7636th0, String str, boolean z, List list, String str2, long j, boolean z2) {
        AbstractC6829qS2 abstractC6829qS2;
        AbstractC6829qS2 abstractC6829qS22;
        String str3;
        boolean z3;
        Object ek1;
        String g;
        String str4;
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        c7636th0.getClass();
        String str5 = z2 ? " hedge=1" : "";
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                File file = W5.a;
                W5.c("TTS respell: no model answered after " + (System.currentTimeMillis() - j) + "ms" + str5);
                break;
            }
            String str6 = (String) it.next();
            String X = AbstractC1564Pa2.X("models/", str6);
            int i = AbstractC2396Xa2.u(X, "gemini-2.5", false) ? 2 : AbstractC2396Xa2.u(X, "gemini-", false) ? 1 : 3;
            C9136zh0 c9136zh0 = C9136zh0.a;
            String e = KX2.e(str, i, z);
            C0021Ae2 c0021Ae2 = c7636th0.b;
            AbstractC6829qS2 b = c9136zh0.b(str6, e, str2, (C0868Ii1) c0021Ae2.getValue());
            if (i == 3 || !(b instanceof C8886yh0)) {
                abstractC6829qS2 = b;
            } else {
                C8886yh0 c8886yh0 = (C8886yh0) b;
                abstractC6829qS2 = b;
                if (c8886yh0.a == 400 && AbstractC1564Pa2.x(c8886yh0.b, "thinking", true)) {
                    abstractC6829qS22 = c9136zh0.b(str6, KX2.e(str, 3, z), str2, (C0868Ii1) c0021Ae2.getValue());
                    if (!(abstractC6829qS22 instanceof C8386wh0)) {
                        C8386wh0 c8386wh0 = (C8386wh0) abstractC6829qS22;
                        if (!TX2.b(c8386wh0.a, "model_denied")) {
                            File file2 = W5.a;
                            W5.c("TTS respell refused by the relay (" + c8386wh0.a + ")" + str5);
                            break;
                        }
                    } else {
                        if (TX2.b(abstractC6829qS22, C8636xh0.a)) {
                            File file3 = W5.a;
                            W5.c("TTS respell: nothing answered after " + (System.currentTimeMillis() - j) + "ms" + str5);
                            break;
                        }
                        if (!(abstractC6829qS22 instanceof C8886yh0)) {
                            throw new RuntimeException();
                        }
                        C8886yh0 c8886yh02 = (C8886yh0) abstractC6829qS22;
                        int i2 = c8886yh02.a;
                        String str7 = c8886yh02.b;
                        if (200 <= i2 && i2 < 300) {
                            try {
                                JSONArray optJSONArray = new JSONObject(str7).optJSONArray("candidates");
                                JSONObject optJSONObject3 = optJSONArray != null ? optJSONArray.optJSONObject(0) : null;
                                String optString = optJSONObject3 != null ? optJSONObject3.optString("finishReason") : null;
                                if (optString == null) {
                                    optString = "";
                                }
                                if (optString.length() <= 0 || optString.equals("STOP")) {
                                    JSONArray optJSONArray2 = (optJSONObject3 == null || (optJSONObject2 = optJSONObject3.optJSONObject("content")) == null) ? null : optJSONObject2.optJSONArray("parts");
                                    StringBuilder sb = new StringBuilder();
                                    if (optJSONArray2 != null) {
                                        int length = optJSONArray2.length();
                                        for (int i3 = 0; i3 < length; i3++) {
                                            JSONObject optJSONObject4 = optJSONArray2.optJSONObject(i3);
                                            String optString2 = optJSONObject4 != null ? optJSONObject4.optString("text") : null;
                                            if (optString2 == null) {
                                                optString2 = "";
                                            }
                                            sb.append(optString2);
                                        }
                                    }
                                    str3 = sb.toString();
                                }
                            } catch (Exception unused) {
                            }
                            str3 = null;
                            if (str3 == null) {
                                try {
                                    JSONArray optJSONArray3 = new JSONObject(str7).optJSONArray("candidates");
                                    String optString3 = (optJSONArray3 == null || (optJSONObject = optJSONArray3.optJSONObject(0)) == null) ? null : optJSONObject.optString("finishReason");
                                    if (optString3 == null) {
                                        optString3 = "";
                                    }
                                    str4 = (optString3.length() <= 0 || optString3.equals("STOP")) ? "no_text" : "cut_off:".concat(AbstractC1564Pa2.p0(20, optString3.toLowerCase(Locale.ROOT)));
                                } catch (Exception unused2) {
                                    str4 = "unreadable";
                                }
                                ek1 = new EK1(str4);
                            } else {
                                String a = KX2.a(AbstractC1564Pa2.t0(AbstractC4251g92.b(AbstractC2396Xa2.s(AbstractC2396Xa2.s(AbstractC2396Xa2.s(str3, "```", " ", false), "<<<", " ", false), ">>>", " ", false).replace('\n', ' ').replace('\r', ' ').replace('\t', ' ')), '\"', '\'', '`', ' '));
                                if (a.length() == 0) {
                                    ek1 = new EK1("empty");
                                } else if (!KX2.c(a).equals(KX2.c(KX2.a(str)))) {
                                    ek1 = new EK1("digits");
                                } else if (a.length() > (str.length() * 4) + 8) {
                                    ek1 = new EK1("too_long");
                                } else if (a.length() * 4 < str.length()) {
                                    ek1 = new EK1("too_short");
                                } else {
                                    String d2 = YV2.d(a);
                                    if (d2 == null) {
                                        ek1 = new EK1("other_script");
                                    } else {
                                        int i4 = 0;
                                        int i5 = 0;
                                        int i6 = 0;
                                        while (i4 < d2.length()) {
                                            int codePointAt = Character.codePointAt(d2, i4);
                                            i4 += Character.charCount(codePointAt);
                                            if (Character.isLetter(codePointAt)) {
                                                if (2304 <= codePointAt && codePointAt < 2432) {
                                                    i6++;
                                                } else {
                                                    if ((97 > codePointAt || codePointAt >= 123) && (65 > codePointAt || codePointAt >= 91)) {
                                                        ek1 = new EK1("other_script");
                                                        break;
                                                    }
                                                    i5++;
                                                }
                                            }
                                        }
                                        if (i5 <= 0) {
                                            z3 = false;
                                        } else if (z) {
                                            ek1 = new EK1("roman_left:name");
                                        } else {
                                            LL1 ll1 = KL1.a;
                                            C3874ef e2 = KL1.e(d2, true);
                                            List list2 = (List) e2.Q;
                                            if (list2.isEmpty()) {
                                                Map map = AbstractC4251g92.a;
                                                d2 = (String) e2.P;
                                            }
                                            d2 = null;
                                            if (d2 == null) {
                                                ek1 = new EK1(AbstractC4244g8.j("roman_left:", Math.max(list2.size(), 1)));
                                            } else {
                                                z3 = true;
                                            }
                                        }
                                        ek1 = (i6 != 0 || z3) ? AbstractC4251g92.a(d2) ? new EK1("wake_word") : new DK1(d2, z3) : new EK1("no_devanagari");
                                    }
                                }
                            }
                            long currentTimeMillis = System.currentTimeMillis() - j;
                            File file4 = W5.a;
                            boolean z4 = ek1 instanceof DK1;
                            if (z4) {
                                int length2 = str.length();
                                String str8 = ((DK1) ek1).b ? " table=1" : "";
                                StringBuilder n = AbstractC8195vw.n("TTS respell via ", str6, " in ", currentTimeMillis);
                                n.append("ms chars=");
                                n.append(length2);
                                n.append(" accepted=true");
                                n.append(str8);
                                n.append(str5);
                                g = n.toString();
                            } else {
                                if (!(ek1 instanceof EK1)) {
                                    throw new RuntimeException();
                                }
                                int length3 = str.length();
                                StringBuilder sb2 = new StringBuilder("TTS respell rejected why=");
                                AbstractC3637di0.o(sb2, ((EK1) ek1).a, " via ", str6, " in ");
                                sb2.append(currentTimeMillis);
                                sb2.append("ms chars=");
                                sb2.append(length3);
                                g = AbstractC6454oy.g(sb2, " accepted=false", str5);
                            }
                            W5.c(g);
                            DK1 dk1 = z4 ? (DK1) ek1 : null;
                            if (dk1 != null) {
                                return dk1.a;
                            }
                        }
                    }
                }
            }
            abstractC6829qS22 = abstractC6829qS2;
            if (!(abstractC6829qS22 instanceof C8386wh0)) {
            }
        }
    }

    public final Object b(CS cs, String str, boolean z) {
        return KX2.h(AbstractC7349sY.b, new C7386sh0(this, str, z, null), cs);
    }
}
