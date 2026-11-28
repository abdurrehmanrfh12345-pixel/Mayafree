package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Iterator;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: vP2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8066vP2 {
    public static final R50 a = new R50("NONE", 2);
    public static final R50 b = new R50("PENDING", 2);
    public static volatile boolean c;

    public static final void a(int i, TO to) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        Context context;
        C0767Hj0 c0767Hj0;
        TO to2;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        to.d0(1004400794);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            Context applicationContext = ((Context) to.l(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
            Object Q = to.Q();
            C0767Hj0 c0767Hj02 = OO.a;
            if (Q == c0767Hj02) {
                Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
            to.b0(-1065443426);
            Object Q2 = to.Q();
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q2 == c0767Hj02) {
                Q2 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(Q2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) Q2;
            Object k = AbstractC2628Zg2.k(-1065441020, to, false);
            if (k == c0767Hj02) {
                k = AbstractC5717m03.i(0);
                to.l0(k);
            }
            C2663Zp1 c2663Zp1 = (C2663Zp1) k;
            Object k2 = AbstractC2628Zg2.k(-1065439163, to, false);
            if (k2 == c0767Hj02) {
                k2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(-1065437555, to, false);
            if (k3 == c0767Hj02) {
                k3 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k3;
            to.r(false);
            AbstractC6793qJ2.e(to, new Q60(null, interfaceC1367Nd13, applicationContext), Integer.valueOf(c2663Zp1.h()));
            AS as = (AS) interfaceC7329sT;
            R03.b(null, false, 0.0f, 0.0f, null, AbstractC1416Np2.o(19748580, to, new C8475x3(interfaceC1367Nd13, interfaceC1367Nd15, as, applicationContext, c2663Zp1, interfaceC1367Nd14, 5)), to, 196608, 31);
            String str = (String) interfaceC1367Nd15.getValue();
            to.b0(-1065388027);
            if (str == null) {
                interfaceC1367Nd1 = interfaceC1367Nd14;
                context = applicationContext;
                c0767Hj0 = c0767Hj02;
                to2 = to;
            } else {
                C4109fb e = e(1080, to, str);
                to.b0(-1114085040);
                Object Q3 = to.Q();
                if (Q3 == c0767Hj02) {
                    Q3 = new XH(interfaceC1367Nd15, 14);
                    to.l0(Q3);
                }
                to.r(false);
                interfaceC1367Nd1 = interfaceC1367Nd14;
                context = applicationContext;
                c0767Hj0 = c0767Hj02;
                AbstractC7578tS2.a((InterfaceC0439Ef0) Q3, AbstractC1416Np2.o(-1250364572, to, new C7225s3(interfaceC1367Nd15, 14)), null, null, null, null, AbstractC1416Np2.o(-3972567, to, new K(e, 15)), null, 0L, 0L, 0L, 0L, 0.0f, null, to, 1572918, 0, 16316);
                to2 = to;
            }
            to2.r(false);
            if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                to2.b0(-1065369573);
                Object Q4 = to.Q();
                if (Q4 == c0767Hj0) {
                    interfaceC1367Nd12 = interfaceC1367Nd1;
                    Q4 = new XH(interfaceC1367Nd12, 16);
                    to2.l0(Q4);
                } else {
                    interfaceC1367Nd12 = interfaceC1367Nd1;
                }
                to2.r(false);
                AbstractC7578tS2.a((InterfaceC0439Ef0) Q4, AbstractC1416Np2.o(-1652200083, to2, new Q6(as, interfaceC1367Nd12, context, c2663Zp1, 6)), null, AbstractC1416Np2.o(1550132011, to2, new C7225s3(interfaceC1367Nd12, 15)), null, WM.f, WM.g, null, 0L, 0L, 0L, 0L, 0.0f, null, to, 1772598, 0, 16276);
            }
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7211s(i, 22);
        }
    }

    public static final M92 b(Object obj) {
        if (obj == null) {
            obj = VN2.a;
        }
        return new M92(obj);
    }

    public static final void c(C7958uz0 c7958uz0, InterfaceC0439Ef0 interfaceC0439Ef0, C6246o8 c6246o8, TO to, int i) {
        int i2;
        to.d0(944924044);
        if ((i & 14) == 0) {
            i2 = (to.g(c7958uz0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(c6246o8) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && to.F()) {
            to.V();
        } else {
            to.b0(1611727104);
            C4109fb e = AbstractC2396Xa2.p(c7958uz0.f) ^ true ? e(160, to, c7958uz0.f) : null;
            to.r(false);
            float f = 12;
            HR2.b(d.d(C9113zb1.b, 1.0f), interfaceC0439Ef0, null, 0L, null, 0.0f, new C9169zp1(f, f, f, f), AbstractC1416Np2.o(1175983068, to, new C8131vg(c6246o8, e, c7958uz0, 9)), to, (i2 & 112) | 14155782, 60);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new B1((Object) c7958uz0, interfaceC0439Ef0, (Object) c6246o8, i, 19);
        }
    }

    public static void d(Context context, String str, Throwable th) {
        Throwable cause;
        int i = 0;
        Throwable th2 = th;
        while (true) {
            int i2 = i + 1;
            if (i >= 12 || (cause = th2.getCause()) == null || cause == th2) {
                break;
            }
            th2 = cause;
            i = i2;
        }
        C4911in1 f = C4911in1.g.f(context);
        long currentTimeMillis = System.currentTimeMillis();
        String simpleName = th2.getClass().getSimpleName();
        Boolean bool = Boolean.FALSE;
        C1727Qp1 c1727Qp1 = new C1727Qp1("exc_class", th2.getClass().getName());
        String message = th2.getMessage();
        if (message == null) {
            message = "";
        }
        C1727Qp1 c1727Qp12 = new C1727Qp1("message", message);
        C1727Qp1 c1727Qp13 = new C1727Qp1("thread", str);
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        try {
            th.printStackTrace(printWriter);
            PZ2.s(printWriter, null);
            String stringWriter2 = stringWriter.toString();
            if (stringWriter2.length() > 16000) {
                stringWriter2 = AbstractC1564Pa2.p0(16000, stringWriter2).concat("\n…truncated");
            }
            C3658dn1 c3658dn1 = new C3658dn1(currentTimeMillis, "crash", simpleName, bool, CP0.f(c1727Qp1, c1727Qp12, c1727Qp13, new C1727Qp1("stack", stringWriter2)), 16);
            f.u(f.s(4000) + AbstractC8816yP2.a(c3658dn1) + "\n");
        } finally {
        }
    }

    public static final C4109fb e(int i, TO to, String str) {
        to.b0(-402304522);
        to.b0(-88521229);
        boolean g = to.g(str);
        Object Q = to.Q();
        if (g || Q == OO.a) {
            Q = new X60(i, null, str);
            to.l0(Q);
        }
        to.r(false);
        C4109fb c4109fb = (C4109fb) AbstractC6217o03.j(null, str, (InterfaceC0959Jf0) Q, to, 518).getValue();
        to.r(false);
        return c4109fb;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0035, code lost:
    
        if (r3.equals("TYPE_UNSPECIFIED") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x006d, code lost:
    
        r1 = "string";
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0055, code lost:
    
        if (r3.equals("") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x006a, code lost:
    
        if (r3.equals("STRING") == false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JSONObject f(JSONObject jSONObject) {
        String lowerCase;
        String optString = jSONObject.optString("type");
        Locale locale = Locale.ROOT;
        String upperCase = optString.toUpperCase(locale);
        String j0 = AbstractC1564Pa2.j0(upperCase, '.', upperCase);
        switch (j0.hashCode()) {
            case -1981034679:
                if (j0.equals("NUMBER")) {
                    lowerCase = "number";
                    break;
                }
                lowerCase = optString.toLowerCase(locale);
                break;
            case -1970038977:
                if (j0.equals("OBJECT")) {
                    lowerCase = "object";
                    break;
                }
                lowerCase = optString.toLowerCase(locale);
                break;
            case -1838656495:
                break;
            case -1618932450:
                if (j0.equals("INTEGER")) {
                    lowerCase = "integer";
                    break;
                }
                lowerCase = optString.toLowerCase(locale);
                break;
            case 0:
                break;
            case 2407815:
                if (j0.equals("NULL")) {
                    lowerCase = "null";
                    break;
                }
                lowerCase = optString.toLowerCase(locale);
                break;
            case 62552633:
                if (j0.equals("ARRAY")) {
                    lowerCase = "array";
                    break;
                }
                lowerCase = optString.toLowerCase(locale);
                break;
            case 437714322:
                break;
            case 782694408:
                if (j0.equals("BOOLEAN")) {
                    lowerCase = "boolean";
                    break;
                }
                lowerCase = optString.toLowerCase(locale);
                break;
            default:
                lowerCase = optString.toLowerCase(locale);
                break;
        }
        JSONObject q = AbstractC8195vw.q("type", lowerCase);
        String optString2 = jSONObject.optString("description");
        if (optString2.length() <= 0) {
            optString2 = null;
        }
        if (optString2 != null) {
            q.put("description", optString2);
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("enum");
        if (optJSONArray != null) {
            if (optJSONArray.length() <= 0) {
                optJSONArray = null;
            }
            if (optJSONArray != null) {
                q.put("enum", optJSONArray);
            }
        }
        String optString3 = jSONObject.optString("format");
        if (optString3.length() <= 0) {
            optString3 = null;
        }
        if (optString3 != null) {
            q.put("format", optString3);
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("properties");
        if (optJSONObject != null) {
            JSONObject jSONObject2 = new JSONObject();
            Iterator<String> keys = optJSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                JSONObject optJSONObject2 = optJSONObject.optJSONObject(next);
                if (optJSONObject2 != null) {
                    jSONObject2.put(next, f(optJSONObject2));
                }
            }
            q.put("properties", jSONObject2);
        } else if (lowerCase.equals("object")) {
            q.put("properties", new JSONObject());
        }
        JSONArray optJSONArray2 = jSONObject.optJSONArray("required");
        if (optJSONArray2 != null) {
            JSONArray jSONArray = optJSONArray2.length() > 0 ? optJSONArray2 : null;
            if (jSONArray != null) {
                q.put("required", jSONArray);
            }
        }
        JSONObject optJSONObject3 = jSONObject.optJSONObject("items");
        if (optJSONObject3 != null) {
            q.put("items", f(optJSONObject3));
        } else if (lowerCase.equals("array")) {
            q.put("items", new JSONObject().put("type", "string"));
        }
        return q;
    }

    public static JSONArray g(JSONArray jSONArray) {
        JSONArray jSONArray2 = new JSONArray();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i);
            if (optJSONObject != null) {
                String optString = optJSONObject.optString("name");
                if (optString.length() != 0) {
                    JSONObject optJSONObject2 = optJSONObject.optJSONObject("parameters");
                    JSONObject f = optJSONObject2 != null ? f(optJSONObject2) : null;
                    if (f == null || !TX2.b(f.optString("type"), "object")) {
                        f = AbstractC8195vw.q("type", "object").put("properties", new JSONObject());
                    }
                    String optString2 = optJSONObject.optString("description");
                    if (optString2.length() > 1024) {
                        optString2 = AbstractC1564Pa2.p0(1021, optString2).concat("...");
                    }
                    jSONArray2.put(AbstractC8195vw.q("type", "function").put("function", AbstractC8195vw.A("name", optString, "description", optString2).put("parameters", f)));
                }
            }
        }
        return jSONArray2;
    }
}
