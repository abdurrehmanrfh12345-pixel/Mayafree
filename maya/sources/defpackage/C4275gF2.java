package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Pair;
import android.util.Range;
import android.util.Size;
import android.util.SparseIntArray;
import android.view.Surface;
import android.widget.EditText;
import androidx.work.impl.WorkDatabase;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: gF2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4275gF2 implements S00, InterfaceC3888ei1, TD1, InterfaceC2310Wf0, InterfaceC7807uN1 {
    public final /* synthetic */ int N;
    public final Object O;
    public final Object P;

    public /* synthetic */ C4275gF2(int i, Object obj, Object obj2) {
        this.N = i;
        this.O = obj;
        this.P = obj2;
    }

    public static EnumC6267oD0 m(String str) {
        Object obj;
        C2980b50 c2980b50 = EnumC6267oD0.Q;
        C2957b0 j = AbstractC3637di0.j(c2980b50, c2980b50);
        while (true) {
            if (!j.hasNext()) {
                obj = null;
                break;
            }
            obj = j.next();
            if (TX2.b(((EnumC6267oD0) obj).name(), str)) {
                break;
            }
        }
        return (EnumC6267oD0) obj;
    }

    @Override // defpackage.S00
    public Object a(O00 o00, CS cs) {
        Object a = ((C6027nF2) this.P).a(EnumC2407Xd1.O, new C7999v9(this, o00, null), cs);
        return a == EnumC7579tT.N ? a : C0589Fq2.a;
    }

    @Override // defpackage.InterfaceC3888ei1
    public InterfaceFutureC8790yJ0 b() {
        return AbstractC4853iY2.b(new N2(this, 14));
    }

    @Override // defpackage.InterfaceC3888ei1
    public void c(Executor executor, InterfaceC3638di1 interfaceC3638di1) {
        synchronized (((HashMap) this.P)) {
            PJ0 pj0 = (PJ0) ((HashMap) this.P).get(interfaceC3638di1);
            if (pj0 != null) {
                pj0.N.set(false);
            }
            PJ0 pj02 = new PJ0(executor, interfaceC3638di1);
            ((HashMap) this.P).put(interfaceC3638di1, pj02);
            AbstractC7102rY2.n().execute(new RunnableC3221c3(this, pj0, pj02, 16));
        }
    }

    @Override // defpackage.InterfaceC3888ei1
    public void d(InterfaceC3638di1 interfaceC3638di1) {
        synchronized (((HashMap) this.P)) {
            try {
                PJ0 pj0 = (PJ0) ((HashMap) this.P).remove(interfaceC3638di1);
                if (pj0 != null) {
                    pj0.N.set(false);
                    AbstractC7102rY2.n().execute(new RunnableC4731i40(8, this, pj0));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.InterfaceC2310Wf0
    public void e(Object obj) {
        C5731m40 c5731m40;
        switch (this.N) {
            case TYPE_ENUM_VALUE:
                V30 v30 = (V30) obj;
                Objects.toString(v30);
                if (v30 == null) {
                    return;
                }
                EF1 ef1 = (EF1) this.P;
                ScheduledFuture scheduledFuture = ef1.T;
                if (scheduledFuture != null && scheduledFuture.cancel(false) && (c5731m40 = ef1.B) != null && c5731m40 == v30) {
                    EF1.q(c5731m40);
                }
                ef1.W = (C1017Jt2) this.O;
                ef1.y(null);
                ef1.t(ef1.n());
                return;
            default:
                ((PQ) this.O).a(new C1709Ql(0, (Surface) this.P));
                return;
        }
    }

    @Override // defpackage.InterfaceC7807uN1
    public Object f(C2802aN1 c2802aN1, Object obj) {
        return ((InterfaceC0959Jf0) this.O).j(c2802aN1, obj);
    }

    public void g(Object obj, String str) {
        ((ArrayList) this.O).add(AbstractC3830eU.j(str, "=", String.valueOf(obj)));
    }

    @Override // defpackage.TD1
    public Object get() {
        return new B91((Context) ((TD1) this.O).get(), (LT) ((TD1) this.P).get());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x006e -> B:10:0x0071). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object h(String str, String str2, CS cs) {
        C2472Xt2 c2472Xt2;
        int i;
        int i2;
        C4275gF2 c4275gF2;
        String str3;
        int i3;
        UG1 obj;
        String str4;
        Object rk1;
        if (cs instanceof C2472Xt2) {
            c2472Xt2 = (C2472Xt2) cs;
            int i4 = c2472Xt2.Y;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c2472Xt2.Y = i4 - Integer.MIN_VALUE;
                Object obj2 = c2472Xt2.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2472Xt2.Y;
                if (i != 0) {
                    LX2.c(obj2);
                    if (AbstractC2396Xa2.p(str)) {
                        return null;
                    }
                    i2 = 12;
                    c4275gF2 = this;
                    str3 = str;
                    i3 = 0;
                    obj = new Object();
                    str4 = str2;
                    if (i3 < i2) {
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i3 = c2472Xt2.V;
                    int i5 = c2472Xt2.U;
                    UG1 ug1 = c2472Xt2.T;
                    String str5 = c2472Xt2.S;
                    String str6 = c2472Xt2.R;
                    c4275gF2 = c2472Xt2.Q;
                    LX2.c(obj2);
                    str4 = str5;
                    UG1 ug12 = ug1;
                    i2 = i5;
                    str3 = str6;
                    String str7 = "https://api.vercel.com/v13/deployments/" + str3;
                    c4275gF2.getClass();
                    try {
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    String k = c4275gF2.k(str7, str4);
                    if (k == null) {
                        k = "";
                    }
                    rk1 = new JSONObject(k);
                    if (rk1 instanceof RK1) {
                        rk1 = null;
                    }
                    JSONObject jSONObject = (JSONObject) rk1;
                    if (jSONObject != null) {
                        String optString = jSONObject.optString("readyState");
                        if (AbstractC2396Xa2.p(optString)) {
                            optString = jSONObject.optString("state");
                        }
                        if (!AbstractC2396Xa2.p(optString)) {
                            ug12.N = optString;
                            if (LR2.f(optString) != 4) {
                                return optString;
                            }
                        }
                    }
                    i3++;
                    obj = ug12;
                    if (i3 < i2) {
                        c2472Xt2.Q = c4275gF2;
                        c2472Xt2.R = str3;
                        c2472Xt2.S = str4;
                        c2472Xt2.T = obj;
                        c2472Xt2.U = i2;
                        c2472Xt2.V = i3;
                        c2472Xt2.Y = 1;
                        ug12 = obj;
                        if (AbstractC4040fJ2.d(2500L, c2472Xt2) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        String str72 = "https://api.vercel.com/v13/deployments/" + str3;
                        c4275gF2.getClass();
                        String k2 = c4275gF2.k(str72, str4);
                        if (k2 == null) {
                        }
                        rk1 = new JSONObject(k2);
                        if (rk1 instanceof RK1) {
                        }
                        JSONObject jSONObject2 = (JSONObject) rk1;
                        if (jSONObject2 != null) {
                        }
                        i3++;
                        obj = ug12;
                        if (i3 < i2) {
                            return obj.N;
                        }
                    }
                }
            }
        }
        c2472Xt2 = new C2472Xt2(this, cs);
        Object obj22 = c2472Xt2.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2472Xt2.Y;
        if (i != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Type inference failed for: r0v10, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object i(String str, Map map, CS cs) {
        C2576Yt2 c2576Yt2;
        int i;
        String str2;
        String str3;
        C2576Yt2 c2576Yt22;
        Object rk1;
        C1727Qp1 c1727Qp1;
        Object rk12;
        String str4;
        Object rk13;
        String optString;
        int i2;
        Map map2;
        String str5;
        String str6;
        C4275gF2 c4275gF2;
        OJ1 oj1;
        C5744m71 c;
        byte[] bytes;
        int length;
        Throwable th;
        String y;
        int C;
        if (cs instanceof C2576Yt2) {
            c2576Yt2 = (C2576Yt2) cs;
            int i3 = c2576Yt2.Y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c2576Yt2.Y = i3 - Integer.MIN_VALUE;
                Object obj = c2576Yt2.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2576Yt2.Y;
                str2 = "";
                if (i != 0) {
                    LX2.c(obj);
                    String str7 = (String) this.O;
                    String obj2 = str7 != null ? AbstractC1564Pa2.s0(str7).toString() : null;
                    str3 = obj2 == null ? "" : obj2;
                    if (str3.length() == 0) {
                        return C2264Vt2.a;
                    }
                    if (map.isEmpty()) {
                        return new C2056Tt2("project khaali hai - deploy karne ko kuch nahi");
                    }
                    String g = BI.g(str);
                    if (g.length() == 0) {
                        g = "maya-site";
                    }
                    ?? r = AbstractC8195vw.r("name", g, "target", "production");
                    JSONObject jSONObject = new JSONObject();
                    Object obj3 = JSONObject.NULL;
                    jSONObject.put("framework", obj3);
                    jSONObject.put("buildCommand", obj3);
                    jSONObject.put("installCommand", obj3);
                    jSONObject.put("outputDirectory", obj3);
                    r.put("projectSettings", jSONObject);
                    JSONArray jSONArray = new JSONArray();
                    for (Map.Entry entry : map.entrySet()) {
                        JSONObject r2 = AbstractC8195vw.r("file", (String) entry.getKey(), "data", (String) entry.getValue());
                        r2.put("encoding", "utf-8");
                        jSONArray.put(r2);
                    }
                    r.put("files", jSONArray);
                    String jSONObject2 = r.toString();
                    try {
                        oj1 = new OJ1();
                        oj1.f("https://api.vercel.com/v13/deployments");
                        oj1.c.p("Authorization", "Bearer " + str3);
                        oj1.c.p("Content-Type", "application/json");
                        Pattern pattern = C5744m71.d;
                        c = AbstractC7583tU.c("application/json");
                        Charset charset = GC.a;
                        Charset a = c.a(null);
                        if (a == null) {
                            c = AbstractC7583tU.d(c + "; charset=utf-8");
                        } else {
                            charset = a;
                        }
                        bytes = jSONObject2.getBytes(charset);
                        length = bytes.length;
                        c2576Yt22 = c2576Yt2;
                    } catch (Throwable th2) {
                        th = th2;
                        c2576Yt22 = c2576Yt2;
                        c2576Yt2 = null;
                    }
                    try {
                        try {
                            AbstractC1013Js2.c(bytes.length, 0, length);
                            oj1.d("POST", new RJ1(c, length, bytes, 0));
                            JK1 f = ((C0868Ii1) ((C0021Ae2) this.P).getValue()).b(oj1.a()).f();
                            try {
                                Integer valueOf = Integer.valueOf(f.Q);
                                YE1 ye1 = f.T;
                                if (ye1 != null) {
                                    try {
                                        y = ye1.y();
                                    } catch (Throwable th3) {
                                        th = th3;
                                        c2576Yt2 = null;
                                        try {
                                            throw th;
                                        } catch (Throwable th4) {
                                            PZ2.s(f, th);
                                            throw th4;
                                        }
                                    }
                                } else {
                                    y = null;
                                }
                                if (y == null) {
                                    y = "";
                                }
                                rk1 = new C1727Qp1(valueOf, y);
                                c2576Yt2 = null;
                                PZ2.s(f, null);
                            } catch (Throwable th5) {
                                c2576Yt2 = null;
                                th = th5;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            rk1 = new RK1(th);
                            if (rk1 instanceof RK1) {
                            }
                            c1727Qp1 = (C1727Qp1) rk1;
                            if (c1727Qp1 == null) {
                            }
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        c2576Yt2 = null;
                        rk1 = new RK1(th);
                        if (rk1 instanceof RK1) {
                        }
                        c1727Qp1 = (C1727Qp1) rk1;
                        if (c1727Qp1 == null) {
                        }
                    }
                    if (rk1 instanceof RK1) {
                        rk1 = c2576Yt2;
                    }
                    c1727Qp1 = (C1727Qp1) rk1;
                    if (c1727Qp1 == null) {
                        return new C2056Tt2("Vercel tak pahunch nahi paayi - internet check karo");
                    }
                    Object obj4 = c1727Qp1.N;
                    Number number = (Number) obj4;
                    int intValue = number.intValue();
                    Object obj5 = c1727Qp1.O;
                    if (200 > intValue || intValue >= 300) {
                        String str8 = (String) obj5;
                        try {
                            JSONObject optJSONObject = new JSONObject(str8).optJSONObject("error");
                            rk12 = optJSONObject != null ? optJSONObject.optString("message") : c2576Yt2;
                        } catch (Throwable th8) {
                            rk12 = new RK1(th8);
                        }
                        if (rk12 instanceof RK1) {
                            rk12 = c2576Yt2;
                        }
                        String str9 = (String) rk12;
                        str2 = str9 != null ? str9 : "";
                        if (AbstractC2396Xa2.p(str2)) {
                            str2 = AbstractC1564Pa2.p0(200, str8);
                        }
                        File file = W5.a;
                        W5.c("  VERCEL deploy HTTP " + obj4 + ": " + AbstractC1564Pa2.p0(200, str8));
                        switch (number.intValue()) {
                            case 401:
                            case 403:
                                str4 = "Vercel token kaam nahi kar raha - Settings > Connectors me naya paste karo";
                                break;
                            case 402:
                                str4 = "Vercel ne plan limit bata di: ".concat(str2);
                                break;
                            default:
                                str4 = "Vercel ne mana kiya (HTTP " + obj4 + "): " + str2;
                                break;
                        }
                        return new C2056Tt2(str4);
                    }
                    try {
                        rk13 = new JSONObject((String) obj5);
                    } catch (Throwable th9) {
                        rk13 = new RK1(th9);
                    }
                    if (rk13 instanceof RK1) {
                        rk13 = c2576Yt2;
                    }
                    JSONObject jSONObject3 = (JSONObject) rk13;
                    if (jSONObject3 == null) {
                        return new C2056Tt2("Vercel ka jawab samajh nahi aaya");
                    }
                    optString = jSONObject3.optString("id");
                    ?? optString2 = jSONObject3.optString("url");
                    if (AbstractC2396Xa2.p(optString2)) {
                        JSONArray optJSONArray = jSONObject3.optJSONArray("alias");
                        i2 = 0;
                        optString2 = optJSONArray != null ? optJSONArray.optString(0) : c2576Yt2;
                        if (optString2 == 0) {
                            optString2 = "";
                        }
                    } else {
                        i2 = 0;
                    }
                    String optString3 = jSONObject3.optString("inspectorUrl");
                    if (AbstractC2396Xa2.p(optString2)) {
                        return new C2056Tt2("Vercel ne URL nahi diya");
                    }
                    File file2 = W5.a;
                    int size = map.size();
                    StringBuilder o = AbstractC8195vw.o("  VERCEL deploy accepted: ", optString2, " (id=", optString, ", ");
                    o.append(size);
                    o.append(" files)");
                    W5.c(o.toString());
                    c2576Yt22.Q = this;
                    map2 = map;
                    c2576Yt22.R = map2;
                    c2576Yt22.S = str3;
                    c2576Yt22.T = optString;
                    c2576Yt22.U = optString2;
                    c2576Yt22.V = optString3;
                    c2576Yt22.Y = 1;
                    Object h = h(optString, str3, c2576Yt22);
                    if (h == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str5 = optString3;
                    obj = h;
                    str6 = optString2;
                    c4275gF2 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str5 = c2576Yt2.V;
                    String str10 = c2576Yt2.U;
                    optString = c2576Yt2.T;
                    str3 = c2576Yt2.S;
                    Map map3 = c2576Yt2.R;
                    C4275gF2 c4275gF22 = c2576Yt2.Q;
                    LX2.c(obj);
                    c4275gF2 = c4275gF22;
                    c2576Yt2 = null;
                    map2 = map3;
                    str6 = str10;
                    i2 = 0;
                }
                String s = AbstractC5894mj.s("https://", str6);
                C = AbstractC8195vw.C(LR2.f((String) obj));
                if (C != 0) {
                    return new C2160Ut2(s, map2.size(), str5);
                }
                if (C != 1) {
                    if (C == 2) {
                        return new C2056Tt2("Vercel ne ye deploy cancel kar diya, site live nahi hui. Aisa aksar tab hota hai jab isi project ka naya deploy shuru ho gaya ho. Dobara `deploy_website` bolo.");
                    }
                    if (C == 3) {
                        return new C1848Rt2(s, map2.size(), "Vercel ne files le li hain par build 30 second me poori nahi hui.");
                    }
                    if (C == 4) {
                        return new C1848Rt2(s, map2.size(), "Files Vercel tak chali gayi hain, par main uska status padh nahi paayi.");
                    }
                    throw new RuntimeException();
                }
                c4275gF2.getClass();
                if (!AbstractC2396Xa2.p(optString)) {
                    String k = c4275gF2.k("https://api.vercel.com/v2/deployments/" + optString + "/events?limit=200", str3);
                    if (k != null) {
                        ArrayList arrayList = new ArrayList();
                        try {
                            JSONArray jSONArray2 = new JSONArray(k);
                            int length2 = jSONArray2.length();
                            while (i2 < length2) {
                                JSONObject optJSONObject2 = jSONArray2.optJSONObject(i2);
                                if (optJSONObject2 != null) {
                                    JSONObject optJSONObject3 = optJSONObject2.optJSONObject("payload");
                                    ?? optString4 = optJSONObject3 != null ? optJSONObject3.optString("text") : c2576Yt2;
                                    if (optString4 == 0) {
                                        optString4 = "";
                                    }
                                    if (!AbstractC2396Xa2.p(optString4)) {
                                        arrayList.add(AbstractC1564Pa2.s0(optString4).toString());
                                    }
                                }
                                i2++;
                            }
                        } catch (Throwable unused) {
                        }
                        str2 = SK.R(SK.m0(40, arrayList), "\n", null, null, null, 62);
                    }
                }
                return new C1952St2(s, str2);
            }
        }
        c2576Yt2 = new C2576Yt2(this, cs);
        Object obj6 = c2576Yt2.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2576Yt2.Y;
        str2 = "";
        if (i != 0) {
        }
        String s2 = AbstractC5894mj.s("https://", str6);
        C = AbstractC8195vw.C(LR2.f((String) obj6));
        if (C != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.List] */
    public ArrayList j() {
        ?? arrayList;
        ArrayList arrayList2 = new ArrayList();
        CP cp = (CP) this.P;
        cp.getClass();
        Context context = (Context) this.O;
        Class cls = (Class) cp.O;
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) cls), 128);
                if (serviceInfo == null) {
                    Objects.toString(cls);
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (bundle == null) {
            arrayList = Collections.emptyList();
        } else {
            arrayList = new ArrayList();
            for (String str : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str)) && str.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str.substring(31));
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new PV2((String) it.next(), 4));
        }
        return arrayList2;
    }

    public String k(String str, String str2) {
        Object rk1;
        try {
            OJ1 oj1 = new OJ1();
            oj1.f(str);
            oj1.c.p("Authorization", "Bearer " + str2);
            oj1.b();
            JK1 f = ((C0868Ii1) ((C0021Ae2) this.P).getValue()).b(oj1.a()).f();
            try {
                YE1 ye1 = f.T;
                rk1 = ye1 != null ? ye1.y() : null;
                PZ2.s(f, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    PZ2.s(f, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            rk1 = new RK1(th3);
        }
        return (String) (rk1 instanceof RK1 ? null : rk1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:346:0x07d8, code lost:
    
        if (r5 != null) goto L301;
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x07da, code lost:
    
        if (r12 == false) goto L302;
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x0808, code lost:
    
        throw new java.lang.IllegalArgumentException(r30 + r13.g + ".  May be attempting to bind too many use cases. Existing surfaces: " + r41 + " New configs: " + r27);
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x07dc, code lost:
    
        r14 = r27;
        r9 = r30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x0809, code lost:
    
        r8 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:413:0x09d7, code lost:
    
        if (r12 >= r0) goto L383;
     */
    /* JADX WARN: Code restructure failed: missing block: B:427:0x0a7e, code lost:
    
        if (defpackage.C1572Pc2.f(r11) < defpackage.C1572Pc2.f(r2)) goto L404;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01f9, code lost:
    
        if (r5.contains(r8) != false) goto L63;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0a4a  */
    /* JADX WARN: Removed duplicated region for block: B:574:0x0c61  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x0ca8  */
    /* JADX WARN: Type inference failed for: r11v24, types: [android.util.Range] */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r2v102 */
    /* JADX WARN: Type inference failed for: r2v103 */
    /* JADX WARN: Type inference failed for: r2v104 */
    /* JADX WARN: Type inference failed for: r2v105 */
    /* JADX WARN: Type inference failed for: r2v106 */
    /* JADX WARN: Type inference failed for: r2v107 */
    /* JADX WARN: Type inference failed for: r2v108 */
    /* JADX WARN: Type inference failed for: r2v109 */
    /* JADX WARN: Type inference failed for: r2v34, types: [android.util.Range, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v37, types: [android.util.Range] */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39, types: [android.util.Range] */
    /* JADX WARN: Type inference failed for: r2v41, types: [android.util.Range] */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45, types: [android.util.Range] */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r3v125 */
    /* JADX WARN: Type inference failed for: r3v126 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23, types: [android.util.Range] */
    /* JADX WARN: Type inference failed for: r3v30, types: [android.util.Range] */
    /* JADX WARN: Type inference failed for: r3v31, types: [android.util.Range] */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r6v30, types: [android.util.Range[]] */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Pair l(int i, String str, ArrayList arrayList, HashMap hashMap) {
        V10 v10;
        int i2;
        int i3;
        boolean z;
        int i4;
        ArrayList arrayList2;
        HashMap hashMap2;
        HashMap hashMap3;
        ArrayList arrayList3;
        HashMap hashMap4;
        HashMap hashMap5;
        HashMap hashMap6;
        String str2;
        Range range;
        List list;
        String str3;
        List list2;
        HashMap hashMap7;
        List list3;
        String str4;
        ?? r3;
        HashMap hashMap8;
        List list4;
        int i5;
        List list5;
        List list6;
        List list7;
        int i6;
        int i7;
        String str5;
        List list8;
        C1572Pc2 c1572Pc2;
        List list9;
        HashMap hashMap9;
        CameraCharacteristics.Key key;
        boolean z2;
        boolean z3;
        Iterator it;
        HashMap hashMap10;
        long j;
        HashMap hashMap11;
        List list10;
        ?? r6;
        List list11;
        List list12;
        int i8;
        int i9;
        Object obj;
        String str6;
        List list13;
        C1572Pc2 c1572Pc22;
        Object obj2;
        int i10;
        int i11;
        String str7;
        ArrayList arrayList4;
        List list14;
        CameraCharacteristics.Key key2;
        int i12;
        Size c;
        Range range2;
        int i13;
        Iterator it2;
        V10 v102;
        ArrayList arrayList5;
        V10 n;
        C4862ib c4862ib;
        V10 v103;
        ArrayList arrayList6;
        HashMap hashMap12 = hashMap;
        AbstractC9082zT2.d("No new use cases to be bound.", !hashMap.isEmpty());
        C1572Pc2 c1572Pc23 = (C1572Pc2) ((HashMap) this.O).get(str);
        if (c1572Pc23 == null) {
            throw new IllegalArgumentException(AbstractC5894mj.s("No such camera id in supported combination list: ", str));
        }
        C8349wY c8349wY = c1572Pc23.s;
        c8349wY.b = c8349wY.a();
        if (c1572Pc23.q == null) {
            c1572Pc23.b();
        } else {
            Size e = c1572Pc23.s.e();
            C1917Sl c1917Sl = c1572Pc23.q;
            c1572Pc23.q = new C1917Sl(c1917Sl.a, c1917Sl.b, e, c1917Sl.d, c1917Sl.e, c1917Sl.f, c1917Sl.g);
        }
        ArrayList arrayList7 = new ArrayList(hashMap.keySet());
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        Iterator it3 = arrayList7.iterator();
        while (it3.hasNext()) {
            Integer num = (Integer) ((InterfaceC6683ps2) it3.next()).d(InterfaceC6683ps2.G, 0);
            num.getClass();
            if (!arrayList9.contains(num)) {
                arrayList9.add(num);
            }
        }
        Collections.sort(arrayList9);
        Collections.reverse(arrayList9);
        Iterator it4 = arrayList9.iterator();
        while (it4.hasNext()) {
            int intValue = ((Integer) it4.next()).intValue();
            Iterator it5 = arrayList7.iterator();
            while (it5.hasNext()) {
                InterfaceC6683ps2 interfaceC6683ps2 = (InterfaceC6683ps2) it5.next();
                if (intValue == ((Integer) interfaceC6683ps2.d(InterfaceC6683ps2.G, 0)).intValue()) {
                    arrayList8.add(Integer.valueOf(arrayList7.indexOf(interfaceC6683ps2)));
                }
            }
        }
        C4862ib c4862ib2 = c1572Pc23.v;
        c4862ib2.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it6 = arrayList.iterator();
        while (it6.hasNext()) {
            linkedHashSet.add(((C1082Kk) it6.next()).d);
        }
        C4804iM1 c4804iM1 = (C4804iM1) c4862ib2.Q;
        Set a = ((Z10) c4804iM1.O).a();
        HashSet hashSet = new HashSet(a);
        Iterator it7 = linkedHashSet.iterator();
        while (it7.hasNext()) {
            C4862ib.w(hashSet, (V10) it7.next(), c4804iM1);
        }
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        Iterator it8 = arrayList8.iterator();
        while (true) {
            boolean hasNext = it8.hasNext();
            v10 = V10.c;
            if (!hasNext) {
                break;
            }
            InterfaceC6683ps2 interfaceC6683ps22 = (InterfaceC6683ps2) arrayList7.get(((Integer) it8.next()).intValue());
            V10 v104 = (V10) interfaceC6683ps22.d(InterfaceC3684du0.k, v10);
            v104.getClass();
            if (v104.equals(v10)) {
                arrayList12.add(interfaceC6683ps22);
                arrayList6 = arrayList7;
            } else {
                int i14 = v104.a;
                arrayList6 = arrayList7;
                if (i14 != 2) {
                    int i15 = v104.b;
                    if ((i14 == 0 || i15 != 0) && (i14 != 0 || i15 == 0)) {
                        arrayList10.add(interfaceC6683ps22);
                    }
                }
                arrayList11.add(interfaceC6683ps22);
            }
            arrayList7 = arrayList6;
        }
        ArrayList arrayList13 = arrayList7;
        HashMap hashMap13 = new HashMap();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        ArrayList arrayList14 = new ArrayList();
        arrayList14.addAll(arrayList10);
        arrayList14.addAll(arrayList11);
        arrayList14.addAll(arrayList12);
        Iterator it9 = arrayList14.iterator();
        while (it9.hasNext()) {
            InterfaceC6683ps2 interfaceC6683ps23 = (InterfaceC6683ps2) it9.next();
            V10 v105 = (V10) interfaceC6683ps23.d(InterfaceC3684du0.k, v10);
            v105.getClass();
            if (!v105.b()) {
                V10 v106 = V10.d;
                it2 = it9;
                int i16 = v105.a;
                v102 = v10;
                int i17 = v105.b;
                arrayList5 = arrayList8;
                if (i16 != 1 || i17 != 0) {
                    n = C4862ib.n(v105, linkedHashSet, hashSet);
                    if (n != null) {
                        v105.toString();
                        n.toString();
                    } else {
                        n = C4862ib.n(v105, linkedHashSet2, hashSet);
                        if (n != null) {
                            v105.toString();
                            n.toString();
                        } else if (C4862ib.j(v105, v106, hashSet)) {
                            v105.toString();
                            v106.toString();
                            c4862ib = c4862ib2;
                            n = v106;
                        } else {
                            if (i16 == 2 && (i17 == 10 || i17 == 0)) {
                                LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                                if (Build.VERSION.SDK_INT >= 33) {
                                    v103 = X10.a((C7199rx) c4862ib2.P);
                                    if (v103 != null) {
                                        linkedHashSet3.add(v103);
                                    }
                                } else {
                                    v103 = null;
                                }
                                linkedHashSet3.add(V10.e);
                                V10 n2 = C4862ib.n(v105, linkedHashSet3, hashSet);
                                if (n2 != null) {
                                    n2.equals(v103);
                                    v105.toString();
                                    n2.toString();
                                    c4862ib = c4862ib2;
                                    n = n2;
                                }
                            }
                            Iterator it10 = hashSet.iterator();
                            while (it10.hasNext()) {
                                V10 v107 = (V10) it10.next();
                                c4862ib = c4862ib2;
                                AbstractC9082zT2.h("Candidate dynamic range must be fully specified.", v107.b());
                                if (!v107.equals(v106) && C4862ib.i(v105, v107)) {
                                    v105.toString();
                                    v107.toString();
                                    n = v107;
                                    break;
                                }
                                c4862ib2 = c4862ib;
                            }
                            c4862ib = c4862ib2;
                            n = null;
                        }
                    }
                    c4862ib = c4862ib2;
                }
            } else if (hashSet.contains(v105)) {
                c4862ib = c4862ib2;
                it2 = it9;
                v102 = v10;
                arrayList5 = arrayList8;
                n = v105;
            } else {
                c4862ib = c4862ib2;
                it2 = it9;
                v102 = v10;
                arrayList5 = arrayList8;
                n = null;
            }
            if (n == null) {
                String str8 = (String) interfaceC6683ps23.h(InterfaceC5134jg2.z);
                String join = TextUtils.join("\n  ", a);
                String join2 = TextUtils.join("\n  ", hashSet);
                StringBuilder sb = new StringBuilder("Unable to resolve supported dynamic range. The dynamic range may not be supported on the device or may not be allowed concurrently with other attached use cases.\nUse case:\n  ");
                sb.append(str8);
                sb.append("\nRequested dynamic range:\n  ");
                sb.append(v105);
                sb.append("\nSupported dynamic ranges:\n  ");
                throw new IllegalArgumentException(AbstractC5894mj.k(join, "\nConstrained set of concurrent dynamic ranges:\n  ", join2, sb));
            }
            C4862ib.w(hashSet, n, c4804iM1);
            hashMap13.put(interfaceC6683ps23, n);
            if (!linkedHashSet.contains(n)) {
                linkedHashSet2.add(n);
            }
            c4862ib2 = c4862ib;
            it9 = it2;
            v10 = v102;
            arrayList8 = arrayList5;
        }
        ArrayList arrayList15 = arrayList8;
        Iterator it11 = hashMap13.values().iterator();
        while (true) {
            if (!it11.hasNext()) {
                i2 = 10;
                i3 = 8;
                break;
            }
            i2 = 10;
            if (((V10) it11.next()).b == 10) {
                i3 = 10;
                break;
            }
        }
        if (i != 0 && i3 == i2) {
            throw new IllegalArgumentException(AbstractC5894mj.n(new StringBuilder("Camera device id is "), c1572Pc23.g, ". 10 bit dynamic range is not currently supported in ", i != 1 ? i != 2 ? "DEFAULT" : "ULTRA_HIGH_RESOLUTION_CAMERA" : "CONCURRENT_CAMERA", " camera mode."));
        }
        C1190Ll c1190Ll = new C1190Ll(i, i3);
        ArrayList arrayList16 = new ArrayList();
        Iterator it12 = arrayList.iterator();
        while (it12.hasNext()) {
            arrayList16.add(((C1082Kk) it12.next()).a);
        }
        JL jl = new JL(false);
        for (InterfaceC6683ps2 interfaceC6683ps24 : hashMap.keySet()) {
            List list15 = (List) hashMap12.get(interfaceC6683ps24);
            AbstractC9082zT2.d("No available output size is found for " + interfaceC6683ps24 + ".", (list15 == null || list15.isEmpty()) ? false : true);
            Size size = (Size) Collections.min(list15, jl);
            int n3 = interfaceC6683ps24.n();
            arrayList16.add(C1293Ml.a(c1190Ll.a, n3, size, c1572Pc23.h(n3)));
        }
        boolean a2 = c1572Pc23.a(c1190Ll, arrayList16);
        String str9 = " New configs: ";
        String str10 = "No supported surface combination is found for camera device - Id : ";
        if (!a2) {
            throw new IllegalArgumentException("No supported surface combination is found for camera device - Id : " + c1572Pc23.g + ".  May be attempting to bind too many use cases. Existing surfaces: " + arrayList + " New configs: " + arrayList13);
        }
        Iterator it13 = arrayList.iterator();
        Range range3 = null;
        while (it13.hasNext()) {
            Range range4 = ((C1082Kk) it13.next()).g;
            if (range3 == null) {
                range3 = range4;
            } else if (range4 != null) {
                try {
                    range3 = range3.intersect(range4);
                } catch (IllegalArgumentException unused) {
                }
            }
        }
        Iterator it14 = arrayList15.iterator();
        Range range5 = range3;
        while (it14.hasNext()) {
            ArrayList arrayList17 = arrayList13;
            Range range6 = (Range) ((InterfaceC6683ps2) arrayList17.get(((Integer) it14.next()).intValue())).d(InterfaceC6683ps2.I, null);
            if (range5 != null) {
                if (range6 != null) {
                    try {
                        range6 = range5.intersect(range6);
                    } catch (IllegalArgumentException unused2) {
                    }
                }
                arrayList13 = arrayList17;
            }
            range5 = range6;
            arrayList13 = arrayList17;
        }
        ArrayList arrayList18 = arrayList13;
        HashMap hashMap14 = new HashMap();
        Iterator it15 = hashMap.keySet().iterator();
        while (it15.hasNext()) {
            InterfaceC6683ps2 interfaceC6683ps25 = (InterfaceC6683ps2) it15.next();
            ArrayList arrayList19 = new ArrayList();
            HashMap hashMap15 = new HashMap();
            for (Size size2 : (List) hashMap12.get(interfaceC6683ps25)) {
                int n4 = interfaceC6683ps25.n();
                Iterator it16 = it15;
                String str11 = str10;
                C1293Ml a3 = C1293Ml.a(c1190Ll.a, n4, size2, c1572Pc23.h(n4));
                if (range5 != null) {
                    range2 = range5;
                    try {
                        i13 = (int) (1.0E9d / ((StreamConfigurationMap) c1572Pc23.i.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputMinFrameDuration(n4, size2));
                    } catch (Exception unused3) {
                        i13 = 0;
                    }
                } else {
                    range2 = range5;
                    i13 = Reader.READ_DONE;
                }
                EnumC1780Rc2 enumC1780Rc2 = a3.b;
                Set set = (Set) hashMap15.get(enumC1780Rc2);
                if (set == null) {
                    set = new HashSet();
                    hashMap15.put(enumC1780Rc2, set);
                }
                if (!set.contains(Integer.valueOf(i13))) {
                    arrayList19.add(size2);
                    set.add(Integer.valueOf(i13));
                }
                it15 = it16;
                str10 = str11;
                range5 = range2;
            }
            hashMap14.put(interfaceC6683ps25, arrayList19);
            hashMap12 = hashMap;
        }
        Range range7 = range5;
        String str12 = str10;
        ArrayList arrayList20 = new ArrayList();
        Iterator it17 = arrayList15.iterator();
        while (it17.hasNext()) {
            InterfaceC6683ps2 interfaceC6683ps26 = (InterfaceC6683ps2) arrayList18.get(((Integer) it17.next()).intValue());
            List<Size> list16 = (List) hashMap14.get(interfaceC6683ps26);
            int n5 = interfaceC6683ps26.n();
            c1572Pc23.t.getClass();
            int i18 = n5 == 35 ? 2 : n5 == 256 ? 3 : n5 == 32 ? 4 : 1;
            if (((I60) c1572Pc23.u.O) != null && (c = I60.c(i18)) != null) {
                ArrayList arrayList21 = new ArrayList();
                arrayList21.add(c);
                for (Size size3 : list16) {
                    if (!size3.equals(c)) {
                        arrayList21.add(size3);
                    }
                }
                list16 = arrayList21;
            }
            arrayList20.add(list16);
        }
        Iterator it18 = arrayList20.iterator();
        int i19 = 1;
        while (it18.hasNext()) {
            i19 *= ((List) it18.next()).size();
        }
        if (i19 == 0) {
            throw new IllegalArgumentException("Failed to find supported resolutions.");
        }
        ArrayList arrayList22 = new ArrayList();
        for (int i20 = 0; i20 < i19; i20++) {
            arrayList22.add(new ArrayList());
        }
        int size4 = i19 / ((List) arrayList20.get(0)).size();
        int i21 = i19;
        int i22 = 0;
        while (i22 < arrayList20.size()) {
            List list17 = (List) arrayList20.get(i22);
            int i23 = 0;
            while (i23 < i19) {
                ((List) arrayList22.get(i23)).add((Size) list17.get((i23 % i21) / size4));
                i23++;
                i19 = i19;
            }
            int i24 = i19;
            if (i22 < arrayList20.size() - 1) {
                i21 = size4;
                size4 /= ((List) arrayList20.get(i22 + 1)).size();
            }
            i22++;
            i19 = i24;
        }
        HashMap hashMap16 = new HashMap();
        HashMap hashMap17 = new HashMap();
        HashMap hashMap18 = new HashMap();
        HashMap hashMap19 = new HashMap();
        C2641Zk c2641Zk = AbstractC1356Na2.a;
        Iterator it19 = arrayList.iterator();
        while (true) {
            if (it19.hasNext()) {
                C1082Kk c1082Kk = (C1082Kk) it19.next();
                if (AbstractC1356Na2.c(c1082Kk.f, (EnumC7182rs2) c1082Kk.e.get(0))) {
                    break;
                }
            } else {
                Iterator it20 = arrayList18.iterator();
                while (it20.hasNext()) {
                    InterfaceC6683ps2 interfaceC6683ps27 = (InterfaceC6683ps2) it20.next();
                    if (AbstractC1356Na2.c(interfaceC6683ps27, interfaceC6683ps27.l())) {
                    }
                }
                z = false;
            }
        }
        z = true;
        Iterator it21 = arrayList.iterator();
        int i25 = Reader.READ_DONE;
        while (it21.hasNext()) {
            C1082Kk c1082Kk2 = (C1082Kk) it21.next();
            Iterator it22 = it21;
            HashMap hashMap20 = hashMap19;
            HashMap hashMap21 = hashMap18;
            try {
                i12 = (int) (1.0E9d / ((StreamConfigurationMap) c1572Pc23.i.a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getOutputMinFrameDuration(c1082Kk2.b, c1082Kk2.c));
            } catch (Exception unused4) {
                i12 = 0;
            }
            i25 = Math.min(i25, i12);
            it21 = it22;
            hashMap19 = hashMap20;
            hashMap18 = hashMap21;
        }
        HashMap hashMap22 = hashMap19;
        HashMap hashMap23 = hashMap18;
        String str13 = "SurfaceConfig does not map to any use case";
        if (c1572Pc23.o && !z) {
            Iterator it23 = arrayList22.iterator();
            List list18 = null;
            loop23: while (true) {
                if (!it23.hasNext()) {
                    i4 = i25;
                    hashMap2 = hashMap17;
                    hashMap3 = hashMap16;
                    arrayList3 = arrayList22;
                    hashMap4 = hashMap13;
                    hashMap6 = hashMap23;
                    str7 = str12;
                    range = range7;
                    str3 = str13;
                    arrayList4 = arrayList18;
                    hashMap5 = hashMap22;
                    list = null;
                    list14 = list18;
                    break;
                }
                i4 = i25;
                HashMap hashMap24 = hashMap22;
                hashMap4 = hashMap13;
                list = null;
                str3 = str13;
                arrayList3 = arrayList22;
                hashMap2 = hashMap17;
                range = range7;
                hashMap3 = hashMap16;
                arrayList4 = arrayList18;
                int i26 = 0;
                str7 = str12;
                list14 = c1572Pc23.d(c1190Ll, (List) c1572Pc23.g(i, arrayList, (List) it23.next(), arrayList18, arrayList15, i4, hashMap23, hashMap24).first);
                if (list14 != null) {
                    int i27 = 0;
                    while (i27 < list14.size()) {
                        long j2 = ((C1293Ml) list14.get(i27)).c;
                        hashMap6 = hashMap23;
                        boolean containsKey = hashMap6.containsKey(Integer.valueOf(i27));
                        EnumC7182rs2 enumC7182rs2 = EnumC7182rs2.R;
                        if (containsKey) {
                            C1082Kk c1082Kk3 = (C1082Kk) hashMap6.get(Integer.valueOf(i27));
                            int size5 = c1082Kk3.e.size();
                            List list19 = c1082Kk3.e;
                            if (size5 == 1) {
                                enumC7182rs2 = (EnumC7182rs2) list19.get(i26);
                            }
                            if (!AbstractC1356Na2.b(enumC7182rs2, j2, list19)) {
                                hashMap5 = hashMap24;
                                list14 = null;
                                break;
                            }
                            hashMap5 = hashMap24;
                            i27++;
                            hashMap24 = hashMap5;
                            hashMap23 = hashMap6;
                            i26 = 0;
                        } else {
                            hashMap5 = hashMap24;
                            if (!hashMap5.containsKey(Integer.valueOf(i27))) {
                                throw new AssertionError(str3);
                            }
                            InterfaceC6683ps2 interfaceC6683ps28 = (InterfaceC6683ps2) hashMap5.get(Integer.valueOf(i27));
                            if (!AbstractC1356Na2.b(interfaceC6683ps28.l(), j2, interfaceC6683ps28.l() == enumC7182rs2 ? (List) ((C1149La2) interfaceC6683ps28).h(C1149La2.O) : Collections.emptyList())) {
                                list14 = null;
                                break;
                            }
                            i27++;
                            hashMap24 = hashMap5;
                            hashMap23 = hashMap6;
                            i26 = 0;
                        }
                    }
                }
                hashMap5 = hashMap24;
                hashMap6 = hashMap23;
                if (list14 != null) {
                    C7199rx c7199rx = c1572Pc23.i;
                    if (Build.VERSION.SDK_INT >= 33) {
                        key2 = CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES;
                        long[] jArr = (long[]) c7199rx.a(key2);
                        if (jArr != null && jArr.length != 0) {
                            HashSet hashSet2 = new HashSet();
                            for (long j3 : jArr) {
                                hashSet2.add(Long.valueOf(j3));
                            }
                            Iterator it24 = list14.iterator();
                            while (it24.hasNext()) {
                                if (!hashSet2.contains(Long.valueOf(((C1293Ml) it24.next()).c))) {
                                }
                            }
                            break loop23;
                        }
                    }
                    list18 = null;
                } else {
                    list18 = list14;
                }
                hashMap6.clear();
                hashMap5.clear();
                i25 = i4;
                hashMap22 = hashMap5;
                hashMap23 = hashMap6;
                str13 = str3;
                hashMap13 = hashMap4;
                arrayList22 = arrayList3;
                arrayList18 = arrayList4;
                range7 = range;
                hashMap17 = hashMap2;
                str12 = str7;
                hashMap16 = hashMap3;
            }
        } else {
            i4 = i25;
            arrayList2 = arrayList18;
            hashMap2 = hashMap17;
            hashMap3 = hashMap16;
            arrayList3 = arrayList22;
            hashMap4 = hashMap13;
            hashMap5 = hashMap22;
            hashMap6 = hashMap23;
            str2 = str12;
            range = range7;
            list = null;
            str3 = "SurfaceConfig does not map to any use case";
            list2 = null;
        }
        Iterator it25 = arrayList3.iterator();
        List list20 = list;
        List list21 = list20;
        int i28 = Reader.READ_DONE;
        int i29 = Reader.READ_DONE;
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            if (!it25.hasNext()) {
                hashMap7 = hashMap5;
                list3 = list2;
                str4 = str9;
                r3 = range;
                hashMap8 = hashMap6;
                list4 = list20;
                i5 = i28;
                list5 = list21;
                break;
            }
            List list22 = (List) it25.next();
            int i30 = i28;
            int i31 = i29;
            hashMap7 = hashMap5;
            str4 = str9;
            hashMap8 = hashMap6;
            list3 = list2;
            Pair g = c1572Pc23.g(i, arrayList, list22, arrayList2, arrayList15, i4, null, null);
            List list23 = (List) g.first;
            i29 = ((Integer) g.second).intValue();
            Range range8 = range;
            int i32 = i4;
            boolean z6 = range8 == null || i32 <= i29 || i29 >= ((Integer) range8.getLower()).intValue();
            if (z4 || !c1572Pc23.a(c1190Ll, list23)) {
                i10 = i31;
            } else {
                i10 = i31;
                if (i10 == Integer.MAX_VALUE || i10 < i29) {
                    i10 = i29;
                    list20 = list22;
                }
                if (z6) {
                    if (z5) {
                        list5 = list21;
                        list4 = list22;
                        i5 = i30;
                        r3 = range8;
                        break;
                    }
                    i10 = i29;
                    list20 = list22;
                    z4 = true;
                }
            }
            if (list3 == null || z5 || c1572Pc23.d(c1190Ll, list23) == null) {
                i11 = i30;
            } else {
                i11 = i30;
                if (i11 == Integer.MAX_VALUE || i11 < i29) {
                    i11 = i29;
                    list21 = list22;
                }
                if (!z6) {
                    continue;
                } else {
                    if (z4) {
                        list4 = list20;
                        list5 = list22;
                        i29 = i10;
                        i5 = i29;
                        r3 = range8;
                        break;
                    }
                    i11 = i29;
                    list21 = list22;
                    z5 = true;
                }
            }
            i4 = i32;
            range = range8;
            i29 = i10;
            list2 = list3;
            hashMap6 = hashMap8;
            hashMap5 = hashMap7;
            str9 = str4;
            i28 = i11;
        }
        if (list4 == null) {
            throw new IllegalArgumentException(str2 + c1572Pc23.g + " and Hardware level: " + c1572Pc23.k + ". May be the specified resolution is too large and not supported. Existing surfaces: " + arrayList + str4 + arrayList2);
        }
        if (r3 != 0) {
            ?? r2 = C1086Kl.e;
            if (!r3.equals(r2) && (r6 = (Range[]) c1572Pc23.i.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES)) != null) {
                Range range9 = new Range(Integer.valueOf(Math.min(((Integer) r3.getLower()).intValue(), i29)), Integer.valueOf(Math.min(((Integer) r3.getUpper()).intValue(), i29)));
                int length = r6.length;
                int i33 = 0;
                int i34 = 0;
                r2 = r2;
                while (i33 < length) {
                    ?? r11 = r6[i33];
                    int i35 = length;
                    if (i29 >= ((Integer) r11.getLower()).intValue()) {
                        boolean equals = r2.equals(C1086Kl.e);
                        r2 = r2;
                        if (equals) {
                            r2 = r11;
                        }
                        if (r11.equals(range9)) {
                            list6 = list4;
                            list7 = list5;
                            i6 = i5;
                            i7 = i29;
                            str5 = str3;
                            list10 = r11;
                            break;
                        }
                        try {
                            int f = C1572Pc2.f(r11.intersect(range9));
                            if (i34 == 0) {
                                list11 = list4;
                                list12 = list5;
                                i34 = f;
                                i8 = i5;
                                i9 = i29;
                                obj = r6;
                                str6 = str3;
                                list13 = list3;
                                c1572Pc22 = c1572Pc23;
                            } else {
                                if (f >= i34) {
                                    i8 = i5;
                                    double f2 = C1572Pc2.f(r2.intersect(range9));
                                    try {
                                        obj = r6;
                                    } catch (IllegalArgumentException unused5) {
                                        list11 = list4;
                                        list12 = list5;
                                        i9 = i29;
                                        obj = r6;
                                        str6 = str3;
                                        list13 = list3;
                                        c1572Pc22 = c1572Pc23;
                                        if (i34 == 0) {
                                        }
                                        i33++;
                                        r6 = obj;
                                        list3 = list13;
                                        i5 = i8;
                                        length = i35;
                                        i29 = i9;
                                        str3 = str6;
                                        c1572Pc23 = c1572Pc22;
                                        list4 = list11;
                                        list5 = list12;
                                        r2 = r2;
                                    }
                                    try {
                                        i9 = i29;
                                        double f3 = C1572Pc2.f(r11.intersect(range9));
                                        str6 = str3;
                                        try {
                                            list13 = list3;
                                            c1572Pc22 = c1572Pc23;
                                            double f4 = f3 / C1572Pc2.f(r11);
                                            try {
                                                list11 = list4;
                                                list12 = list5;
                                                double f5 = f2 / C1572Pc2.f(r2);
                                                if (f3 > f2) {
                                                    if (f4 < 0.5d) {
                                                        r2 = r2;
                                                    }
                                                    r2 = r11;
                                                    try {
                                                        i34 = C1572Pc2.f(range9.intersect(r2));
                                                        obj2 = r2;
                                                    } catch (IllegalArgumentException unused6) {
                                                        if (i34 == 0) {
                                                        }
                                                        i33++;
                                                        r6 = obj;
                                                        list3 = list13;
                                                        i5 = i8;
                                                        length = i35;
                                                        i29 = i9;
                                                        str3 = str6;
                                                        c1572Pc23 = c1572Pc22;
                                                        list4 = list11;
                                                        list5 = list12;
                                                        r2 = r2;
                                                    }
                                                } else if (f3 == f2) {
                                                    r2 = r2;
                                                    if (f4 <= f5) {
                                                        if (f4 == f5) {
                                                            int intValue2 = ((Integer) r11.getLower()).intValue();
                                                            int intValue3 = ((Integer) r2.getLower()).intValue();
                                                            r2 = r2;
                                                            if (intValue2 > intValue3) {
                                                            }
                                                        }
                                                        i34 = C1572Pc2.f(range9.intersect(r2));
                                                        obj2 = r2;
                                                    }
                                                    r2 = r11;
                                                    i34 = C1572Pc2.f(range9.intersect(r2));
                                                    obj2 = r2;
                                                } else {
                                                    r2 = r2;
                                                    if (f5 < 0.5d) {
                                                        r2 = r2;
                                                        if (f4 > f5) {
                                                            r2 = r11;
                                                        }
                                                    }
                                                    i34 = C1572Pc2.f(range9.intersect(r2));
                                                    obj2 = r2;
                                                }
                                            } catch (IllegalArgumentException unused7) {
                                                list11 = list4;
                                                list12 = list5;
                                            }
                                        } catch (IllegalArgumentException unused8) {
                                            list11 = list4;
                                            list12 = list5;
                                            list13 = list3;
                                            c1572Pc22 = c1572Pc23;
                                            if (i34 == 0) {
                                                if (C1572Pc2.e(r11, range9) < C1572Pc2.e(r2, range9)) {
                                                    if (C1572Pc2.e(r11, range9) == C1572Pc2.e(r2, range9)) {
                                                        if (((Integer) r11.getLower()).intValue() > ((Integer) r2.getUpper()).intValue()) {
                                                        }
                                                    }
                                                }
                                                r2 = r11;
                                            }
                                            i33++;
                                            r6 = obj;
                                            list3 = list13;
                                            i5 = i8;
                                            length = i35;
                                            i29 = i9;
                                            str3 = str6;
                                            c1572Pc23 = c1572Pc22;
                                            list4 = list11;
                                            list5 = list12;
                                            r2 = r2;
                                        }
                                    } catch (IllegalArgumentException unused9) {
                                        list11 = list4;
                                        list12 = list5;
                                        i9 = i29;
                                        str6 = str3;
                                        list13 = list3;
                                        c1572Pc22 = c1572Pc23;
                                        if (i34 == 0) {
                                        }
                                        i33++;
                                        r6 = obj;
                                        list3 = list13;
                                        i5 = i8;
                                        length = i35;
                                        i29 = i9;
                                        str3 = str6;
                                        c1572Pc23 = c1572Pc22;
                                        list4 = list11;
                                        list5 = list12;
                                        r2 = r2;
                                    }
                                } else {
                                    list11 = list4;
                                    list12 = list5;
                                    i8 = i5;
                                    i9 = i29;
                                    obj = r6;
                                    str6 = str3;
                                    list13 = list3;
                                    c1572Pc22 = c1572Pc23;
                                    obj2 = r2;
                                }
                                r11 = obj2;
                            }
                        } catch (IllegalArgumentException unused10) {
                            list11 = list4;
                            list12 = list5;
                            i8 = i5;
                        }
                        r2 = r11;
                    } else {
                        list11 = list4;
                        list12 = list5;
                        i8 = i5;
                        i9 = i29;
                        obj = r6;
                        str6 = str3;
                        list13 = list3;
                        c1572Pc22 = c1572Pc23;
                    }
                    i33++;
                    r6 = obj;
                    list3 = list13;
                    i5 = i8;
                    length = i35;
                    i29 = i9;
                    str3 = str6;
                    c1572Pc23 = c1572Pc22;
                    list4 = list11;
                    list5 = list12;
                    r2 = r2;
                }
            }
            list6 = list4;
            list7 = list5;
            i6 = i5;
            i7 = i29;
            str5 = str3;
            list10 = r2;
            list8 = list3;
            c1572Pc2 = c1572Pc23;
            list9 = list10;
        } else {
            list6 = list4;
            list7 = list5;
            i6 = i5;
            i7 = i29;
            str5 = str3;
            list8 = list3;
            c1572Pc2 = c1572Pc23;
            list9 = list;
        }
        Iterator it26 = arrayList2.iterator();
        while (it26.hasNext()) {
            InterfaceC6683ps2 interfaceC6683ps29 = (InterfaceC6683ps2) it26.next();
            ArrayList arrayList23 = arrayList15;
            List list24 = list6;
            Size size6 = (Size) list24.get(arrayList23.indexOf(Integer.valueOf(arrayList2.indexOf(interfaceC6683ps29))));
            Range range10 = C1086Kl.e;
            if (size6 == null) {
                throw new NullPointerException("Null resolution");
            }
            ?? r32 = C1086Kl.e;
            if (r32 == null) {
                throw new NullPointerException("Null expectedFrameRateRange");
            }
            HashMap hashMap25 = hashMap4;
            V10 v108 = (V10) hashMap25.get(interfaceC6683ps29);
            v108.getClass();
            C0120Bd1 g2 = C0120Bd1.g();
            C2641Zk c2641Zk2 = C2377Ww.W;
            if (interfaceC6683ps29.a(c2641Zk2)) {
                g2.p(c2641Zk2, (Long) interfaceC6683ps29.h(c2641Zk2));
            }
            C2641Zk c2641Zk3 = InterfaceC6683ps2.J;
            if (interfaceC6683ps29.a(c2641Zk3)) {
                g2.p(c2641Zk3, (Boolean) interfaceC6683ps29.h(c2641Zk3));
            }
            C2641Zk c2641Zk4 = C3931et0.O;
            if (interfaceC6683ps29.a(c2641Zk4)) {
                g2.p(c2641Zk4, (Integer) interfaceC6683ps29.h(c2641Zk4));
            }
            C2641Zk c2641Zk5 = InterfaceC3684du0.j;
            if (interfaceC6683ps29.a(c2641Zk5)) {
                g2.p(c2641Zk5, (Integer) interfaceC6683ps29.h(c2641Zk5));
            }
            C4804iM1 c4804iM12 = new C4804iM1(g2, 17);
            if (list9 != null) {
                r32 = list9;
            }
            C1086Kl c1086Kl = new C1086Kl(size6, v108, r32, c4804iM12);
            HashMap hashMap26 = hashMap2;
            hashMap26.put(interfaceC6683ps29, c1086Kl);
            hashMap2 = hashMap26;
            arrayList15 = arrayList23;
            list6 = list24;
            hashMap4 = hashMap25;
        }
        List list25 = list6;
        HashMap hashMap27 = hashMap2;
        if (list8 != null && i7 == i6 && list25.size() == list7.size()) {
            int i36 = 0;
            while (i36 < list25.size()) {
                List list26 = list7;
                if (((Size) list25.get(i36)).equals(list26.get(i36))) {
                    i36++;
                    list7 = list26;
                }
            }
            C7199rx c7199rx2 = c1572Pc2.i;
            if (Build.VERSION.SDK_INT >= 33) {
                ArrayList arrayList24 = new ArrayList(hashMap27.keySet());
                Iterator it27 = arrayList.iterator();
                while (it27.hasNext()) {
                    ((C1082Kk) it27.next()).f.getClass();
                }
                Iterator it28 = arrayList24.iterator();
                while (it28.hasNext()) {
                    C1086Kl c1086Kl2 = (C1086Kl) hashMap27.get((InterfaceC6683ps2) it28.next());
                    c1086Kl2.getClass();
                    c1086Kl2.d.getClass();
                }
                key = CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES;
                long[] jArr2 = (long[]) c7199rx2.a(key);
                if (jArr2 != null && jArr2.length != 0) {
                    HashSet hashSet3 = new HashSet();
                    for (long j4 : jArr2) {
                        hashSet3.add(Long.valueOf(j4));
                    }
                    HashSet hashSet4 = new HashSet();
                    Iterator it29 = arrayList.iterator();
                    if (it29.hasNext()) {
                        C1082Kk c1082Kk4 = (C1082Kk) it29.next();
                        InterfaceC5814mP interfaceC5814mP = c1082Kk4.f;
                        C2641Zk c2641Zk6 = C2377Ww.W;
                        if (interfaceC5814mP.a(c2641Zk6) && ((Long) c1082Kk4.f.h(c2641Zk6)).longValue() != 0) {
                            z2 = false;
                            z3 = true;
                            it = arrayList24.iterator();
                            while (it.hasNext()) {
                                InterfaceC6683ps2 interfaceC6683ps210 = (InterfaceC6683ps2) it.next();
                                C2641Zk c2641Zk7 = C2377Ww.W;
                                if (interfaceC6683ps210.a(c2641Zk7)) {
                                    Long l = (Long) interfaceC6683ps210.h(c2641Zk7);
                                    j = 0;
                                    if (l.longValue() == 0) {
                                        if (z3) {
                                            throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
                                        }
                                        z2 = true;
                                    } else {
                                        if (z2) {
                                            throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
                                        }
                                        hashSet4.add(l);
                                        z3 = true;
                                    }
                                } else {
                                    if (z3) {
                                        throw new IllegalArgumentException("Either all use cases must have non-default stream use case assigned or none should have it");
                                    }
                                    z2 = true;
                                    j = 0;
                                }
                            }
                            if (!z2) {
                                Iterator it30 = hashSet4.iterator();
                                while (it30.hasNext()) {
                                    if (!hashSet3.contains((Long) it30.next())) {
                                    }
                                }
                                Iterator it31 = arrayList.iterator();
                                while (it31.hasNext()) {
                                    C1082Kk c1082Kk5 = (C1082Kk) it31.next();
                                    InterfaceC5814mP interfaceC5814mP2 = c1082Kk5.f;
                                    C2377Ww a4 = AbstractC1356Na2.a(interfaceC5814mP2, ((Long) interfaceC5814mP2.h(C2377Ww.W)).longValue());
                                    if (a4 != null) {
                                        Range range11 = C1086Kl.e;
                                        Size size7 = c1082Kk5.c;
                                        if (size7 == null) {
                                            throw new NullPointerException("Null resolution");
                                        }
                                        Range range12 = C1086Kl.e;
                                        if (range12 == null) {
                                            throw new NullPointerException("Null expectedFrameRateRange");
                                        }
                                        V10 v109 = c1082Kk5.d;
                                        if (v109 == null) {
                                            throw new NullPointerException("Null dynamicRange");
                                        }
                                        Range range13 = c1082Kk5.g;
                                        if (range13 != null) {
                                            range12 = range13;
                                        }
                                        C1086Kl c1086Kl3 = new C1086Kl(size7, v109, range12, a4);
                                        hashMap10 = hashMap3;
                                        hashMap10.put(c1082Kk5, c1086Kl3);
                                    } else {
                                        hashMap10 = hashMap3;
                                    }
                                    hashMap3 = hashMap10;
                                }
                                hashMap9 = hashMap3;
                                Iterator it32 = arrayList24.iterator();
                                while (it32.hasNext()) {
                                    InterfaceC6683ps2 interfaceC6683ps211 = (InterfaceC6683ps2) it32.next();
                                    C1086Kl c1086Kl4 = (C1086Kl) hashMap27.get(interfaceC6683ps211);
                                    InterfaceC5814mP interfaceC5814mP3 = c1086Kl4.d;
                                    C2377Ww a5 = AbstractC1356Na2.a(interfaceC5814mP3, ((Long) interfaceC5814mP3.h(C2377Ww.W)).longValue());
                                    if (a5 != null) {
                                        C1476Oe2 a6 = c1086Kl4.a();
                                        a6.R = a5;
                                        hashMap27.put(interfaceC6683ps211, a6.g());
                                    }
                                }
                                return new Pair(hashMap27, hashMap9);
                            }
                        } else {
                            z2 = true;
                        }
                    } else {
                        z2 = false;
                    }
                    z3 = false;
                    it = arrayList24.iterator();
                    while (it.hasNext()) {
                    }
                    if (!z2) {
                    }
                }
            }
            hashMap9 = hashMap3;
            int i37 = 0;
            while (i37 < list8.size()) {
                List list27 = list8;
                long j5 = ((C1293Ml) list27.get(i37)).c;
                if (hashMap8.containsKey(Integer.valueOf(i37))) {
                    C1082Kk c1082Kk6 = (C1082Kk) hashMap8.get(Integer.valueOf(i37));
                    C2377Ww a7 = AbstractC1356Na2.a(c1082Kk6.f, j5);
                    if (a7 != null) {
                        Range range14 = C1086Kl.e;
                        Size size8 = c1082Kk6.c;
                        if (size8 == null) {
                            throw new NullPointerException("Null resolution");
                        }
                        Range range15 = C1086Kl.e;
                        if (range15 == null) {
                            throw new NullPointerException("Null expectedFrameRateRange");
                        }
                        V10 v1010 = c1082Kk6.d;
                        if (v1010 == null) {
                            throw new NullPointerException("Null dynamicRange");
                        }
                        Range range16 = c1082Kk6.g;
                        if (range16 != null) {
                            range15 = range16;
                        }
                        hashMap9.put(c1082Kk6, new C1086Kl(size8, v1010, range15, a7));
                    }
                    hashMap11 = hashMap7;
                } else {
                    hashMap11 = hashMap7;
                    if (!hashMap11.containsKey(Integer.valueOf(i37))) {
                        throw new AssertionError(str5);
                    }
                    InterfaceC6683ps2 interfaceC6683ps212 = (InterfaceC6683ps2) hashMap11.get(Integer.valueOf(i37));
                    C1086Kl c1086Kl5 = (C1086Kl) hashMap27.get(interfaceC6683ps212);
                    C2377Ww a8 = AbstractC1356Na2.a(c1086Kl5.d, j5);
                    if (a8 != null) {
                        C1476Oe2 a9 = c1086Kl5.a();
                        a9.R = a8;
                        hashMap27.put(interfaceC6683ps212, a9.g());
                    }
                }
                i37++;
                list8 = list27;
                hashMap7 = hashMap11;
            }
            return new Pair(hashMap27, hashMap9);
        }
        hashMap9 = hashMap3;
        return new Pair(hashMap27, hashMap9);
    }

    public void n(C92 c92, WW ww) {
        ((C3773eF2) this.P).a(new DQ((PC1) this.O, c92, ww, 2));
    }

    @Override // defpackage.InterfaceC2310Wf0
    public void o(Throwable th) {
        switch (this.N) {
            case TYPE_ENUM_VALUE:
                Objects.toString(th);
                return;
            default:
                AbstractC9082zT2.h("Camera surface session should only fail with request cancellation. Instead failed due to:\n" + th, th instanceof C4873id2);
                ((PQ) this.O).a(new C1709Ql(1, (Surface) this.P));
                return;
        }
    }

    public void p(C92 c92, int i) {
        ((C3773eF2) this.P).a(new RunnableC5861ma2((PC1) this.O, c92, false, i));
    }

    public void q(String str) {
        String str2 = (String) this.P;
        if (str2 == null) {
            return;
        }
        str2.concat(str);
    }

    public String toString() {
        switch (this.N) {
            case 12:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.P.getClass().getSimpleName());
                sb.append('{');
                ArrayList arrayList = (ArrayList) this.O;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    sb.append((String) arrayList.get(i));
                    if (i < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [android.text.Editable$Factory, n30] */
    public C4275gF2(EditText editText) {
        this.N = 6;
        this.O = editText;
        C8976z30 c8976z30 = new C8976z30(editText);
        this.P = c8976z30;
        editText.addTextChangedListener(c8976z30);
        if (C5977n30.b == null) {
            synchronized (C5977n30.a) {
                try {
                    if (C5977n30.b == null) {
                        ?? factory = new Editable.Factory();
                        try {
                            C5977n30.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, C5977n30.class.getClassLoader());
                        } catch (Throwable unused) {
                        }
                        C5977n30.b = factory;
                    }
                } finally {
                }
            }
        }
        editText.setEditableFactory(C5977n30.b);
    }

    public /* synthetic */ C4275gF2(Object obj) {
        this.N = 12;
        AbstractC8082vT2.k(obj);
        this.P = obj;
        this.O = new ArrayList();
    }

    public C4275gF2(String str, String str2) {
        this.N = 8;
        Object[] objArr = {str, 23};
        if (str.length() <= 23) {
            this.O = str;
            this.P = (str2 == null || str2.length() <= 0) ? null : str2;
            return;
        }
        throw new IllegalArgumentException(String.format("tag \"%s\" is longer than the %d character maximum", objArr));
    }

    public C4275gF2(Context context, EnumC6267oD0 enumC6267oD0) {
        this.N = 9;
        this.O = enumC6267oD0;
        this.P = context.getSharedPreferences("hunter_stt_language", 0);
    }

    public C4275gF2(WorkDatabase workDatabase) {
        this.N = 0;
        this.O = workDatabase;
        this.P = new VW(workDatabase, 3);
    }

    public C4275gF2(String str) {
        this.N = 18;
        this.O = str;
        this.P = new C0021Ae2(C5253k92.r0);
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [sd1, OJ0, java.lang.Object] */
    public C4275gF2(C7203ry c7203ry) {
        this.N = 4;
        this.O = c7203ry;
        ?? oj0 = new OJ0();
        this.P = oj0;
        oj0.i(new C2017Tk(5, null));
    }

    public C4275gF2(int i) {
        this.N = i;
        switch (i) {
            case 20:
                C0143Bj0 c0143Bj0 = C0143Bj0.d;
                this.O = new SparseIntArray();
                this.P = c0143Bj0;
                return;
            default:
                this.O = new OJ0();
                this.P = new HashMap();
                return;
        }
    }

    public C4275gF2(Context context, Object obj, LinkedHashSet linkedHashSet) {
        C4452gy a;
        this.N = 3;
        C8356wZ2 c8356wZ2 = new C8356wZ2(21);
        this.O = new HashMap();
        this.P = c8356wZ2;
        if (obj instanceof C4452gy) {
            a = (C4452gy) obj;
        } else {
            a = C4452gy.a(context, AbstractC5565lP0.b());
        }
        context.getClass();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            ((HashMap) this.O).put(str, new C1572Pc2(context, str, a, (C8356wZ2) this.P));
        }
    }

    public C4275gF2(C6027nF2 c6027nF2) {
        this.N = 1;
        this.P = c6027nF2;
        this.O = new C8249w9(c6027nF2, 0);
    }

    public C4275gF2(EF1 ef1, C1017Jt2 c1017Jt2) {
        this.N = 14;
        this.P = ef1;
        this.O = c1017Jt2;
    }
}
