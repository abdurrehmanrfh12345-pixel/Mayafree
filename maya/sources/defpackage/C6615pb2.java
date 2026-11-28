package defpackage;

import android.content.Context;
import com.getmaya.android.MayaApplication;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: pb2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6615pb2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public O60 R;
    public String S;
    public ArrayList T;
    public Long U;
    public ArrayList V;
    public UG1 W;
    public Iterator X;
    public C4363gb2 Y;
    public int Z;
    public int a0;
    public int b0;
    public final /* synthetic */ String c0;
    public final /* synthetic */ String d0;
    public final /* synthetic */ C9114zb2 e0;
    public final /* synthetic */ int f0 = 0;
    public final /* synthetic */ InterfaceC1974Sz0 g0;
    public final /* synthetic */ C7562tO2 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6615pb2(String str, String str2, C9114zb2 c9114zb2, InterfaceC1974Sz0 interfaceC1974Sz0, C7562tO2 c7562tO2, CS cs) {
        super(2, cs);
        this.c0 = str;
        this.d0 = str2;
        this.e0 = c9114zb2;
        this.g0 = interfaceC1974Sz0;
        this.h0 = c7562tO2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6615pb2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6615pb2(this.c0, this.d0, this.e0, this.g0, this.h0, cs);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:300|301|(1:303)(1:331)|(1:305)|306|307|(1:309)|310|311|(3:317|318|319)(1:313)|314|315|(1:269)(1:255)|256|(1:258)(1:268)|259|(1:261)(2:264|(1:266)(1:267))|262|263) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:282|(2:284|(1:286)(1:287))|288|289|290|291|292|(3:294|295|296)(19:300|301|(1:303)(1:331)|(1:305)|306|307|(1:309)|310|311|(3:317|318|319)(1:313)|314|315|(1:269)(1:255)|256|(1:258)(1:268)|259|(1:261)(2:264|(1:266)(1:267))|262|263)) */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x0635, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0708  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x06ff  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x068f  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x070b  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x064b  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0658  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0660  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x064e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0719  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0720  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0734  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x079f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0939  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0141  */
    /* JADX WARN: Type inference failed for: r0v1, types: [O60, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v94, types: [O60] */
    /* JADX WARN: Type inference failed for: r11v1, types: [UG1] */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r14v12, types: [java.lang.Object, QG1] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r8v18, types: [java.lang.Object, QG1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x0118 -> B:6:0x0031). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        ?? obj2;
        Object obj3;
        ArrayList arrayList;
        String str;
        String str2;
        ArrayList arrayList2;
        Long l;
        O60 o60;
        int i;
        Iterator it;
        int i2;
        ?? r11;
        ArrayList arrayList3;
        int i3;
        int i4;
        O60 o602;
        String m;
        OJ1 oj1;
        ?? r1;
        String str3;
        JK1 f;
        Throwable th;
        Object rk1;
        boolean z;
        boolean z2;
        String a;
        String str4;
        ArrayList arrayList4;
        UG1 ug1;
        C4363gb2 c4363gb2;
        AbstractC6545pK0 k;
        C4363gb2 c4363gb22;
        String str5;
        AbstractC6545pK0 b;
        AbstractC6545pK0 abstractC6545pK0;
        C4363gb2 c4363gb23;
        QG1 qg1;
        String str6;
        String str7;
        AbstractC6545pK0 b2;
        AbstractC6545pK0 abstractC6545pK02;
        boolean z3;
        int i5;
        C6295oK0 c6295oK0;
        UG1 ug12;
        UG1 ug13;
        long j;
        String str8;
        UG1 ug14;
        long j2;
        Long l2;
        EnumC3257cC enumC3257cC;
        AbstractC6545pK0 c6045nK0;
        C6615pb2 c6615pb2 = this;
        int i6 = 2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i7 = c6615pb2.b0;
        String str9 = "";
        if (i7 == 0) {
            LX2.c(obj);
            String str10 = c6615pb2.c0;
            String str11 = c6615pb2.d0;
            obj2 = new Object();
            obj2.a = str10;
            obj2.b = str11;
            obj2.c = 32768;
            c6615pb2.R = obj2;
            c6615pb2.b0 = 1;
            C4697hw1 c4697hw1 = (C4697hw1) c6615pb2.O.P(C4697hw1.P);
            obj3 = c4697hw1 != null ? c4697hw1.O : null;
            if (obj3 == enumC7579tT) {
                return enumC7579tT;
            }
        } else if (i7 == 1) {
            obj2 = c6615pb2.R;
            LX2.c(obj);
            obj3 = obj;
        } else {
            if (i7 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i8 = c6615pb2.a0;
            int i9 = c6615pb2.Z;
            C4363gb2 c4363gb24 = c6615pb2.Y;
            Iterator it2 = c6615pb2.X;
            UG1 ug15 = c6615pb2.W;
            arrayList2 = c6615pb2.V;
            Long l3 = c6615pb2.U;
            ArrayList arrayList5 = c6615pb2.T;
            String str12 = c6615pb2.S;
            O60 o603 = c6615pb2.R;
            LX2.c(obj);
            int i10 = i8;
            O60 o604 = o603;
            Iterator it3 = it2;
            Long l4 = l3;
            ArrayList arrayList6 = arrayList5;
            String str13 = str12;
            int i11 = i9;
            C4363gb2 c4363gb25 = c4363gb24;
            UG1 ug16 = ug15;
            ArrayList arrayList7 = arrayList2;
            UG1 ug17 = ug16;
            String str14 = c4363gb25.b;
            long currentTimeMillis = System.currentTimeMillis();
            C9114zb2 c9114zb2 = c6615pb2.e0;
            C7562tO2 c7562tO2 = c6615pb2.h0;
            InterfaceC1974Sz0 interfaceC1974Sz0 = c6615pb2.g0;
            HashMap hashMap = C9114zb2.d;
            int i12 = i10;
            String h = c9114zb2.h(c4363gb25);
            EnumC7579tT enumC7579tT2 = enumC7579tT;
            String str15 = str9;
            if (c4363gb25.c()) {
                C3193bw1 c3193bw1 = new C3193bw1(5, str13, Integer.valueOf(o604.c), 56);
                String a2 = c3193bw1.a(o604.a, o604.b);
                if (a2 == null) {
                    String str16 = c3193bw1.g;
                    if (str16 == null) {
                        str16 = str15;
                    }
                    if (AbstractC1564Pa2.x(str16, "rate limit", false)) {
                        C6534pH1 c6534pH1 = FE1.a;
                        String str17 = c3193bw1.g;
                        if (str17 == null) {
                            str17 = str15;
                        }
                        EE1 a3 = FE1.a(null, str17);
                        String str18 = c3193bw1.g;
                        c6045nK0 = new C6295oK0(a3, str18 == null ? str15 : str18, null, null, null, 28);
                    } else {
                        String str19 = c3193bw1.g;
                        if (str19 == null) {
                            str19 = "plan: no answer";
                        }
                        String str20 = str19;
                        String str21 = c3193bw1.g;
                        if (str21 == null) {
                            str21 = str15;
                        }
                        c6045nK0 = new C6045nK0(str20, AbstractC1564Pa2.x(str21, "exception", false) || AbstractC1564Pa2.x(str21, "http 5", true), false, false, null, null, 60);
                    }
                } else {
                    c6045nK0 = new C5795mK0(a2, 0, c3193bw1.h);
                    c7562tO2.getClass();
                    C7562tO2.O(a2);
                }
                o602 = o604;
                k = c6045nK0;
                str4 = str14;
                arrayList4 = arrayList7;
                ug1 = ug17;
                arrayList3 = arrayList6;
                c4363gb2 = c4363gb25;
                i3 = i11;
                i4 = 2;
                str2 = str13;
            } else {
                String str22 = "application/json";
                String str23 = "messages";
                String str24 = "content";
                String str25 = str13;
                String str26 = "user";
                String str27 = "role";
                String str28 = "system";
                arrayList3 = arrayList6;
                String str29 = "stream";
                i3 = i11;
                String str30 = "max_tokens";
                String str31 = "model";
                String str32 = "POST";
                String str33 = "; charset=utf-8";
                if (c4363gb25.a()) {
                    C8544xK0 c8544xK0 = C8544xK0.a;
                    String str34 = c4363gb25.e;
                    IW1.g.getClass();
                    if (UU1.f(h)) {
                        if (AbstractC2396Xa2.p(str34)) {
                            str34 = "claude-haiku-4-5";
                        }
                        c4363gb23 = c4363gb25;
                        ?? obj4 = new Object();
                        InterfaceC1974Sz0 interfaceC1974Sz02 = interfaceC1974Sz0;
                        obj4.N = true;
                        QG1 qg12 = obj4;
                        while (true) {
                            JSONObject k2 = AT0.k(str31, str34);
                            String str35 = str31;
                            int i13 = o604.c;
                            k2.put(str30, i13);
                            String str36 = str30;
                            k2.put(str29, true);
                            String str37 = str29;
                            if (qg12.N) {
                                JSONObject q = AbstractC8195vw.q("type", "enabled");
                                i4 = 2;
                                int i14 = i13 / 2;
                                qg1 = qg12;
                                if (i14 < 1024) {
                                    i14 = 1024;
                                }
                                k2.put("thinking", q.put("budget_tokens", i14));
                            } else {
                                qg1 = qg12;
                                i4 = 2;
                            }
                            String str38 = o604.a;
                            if (!AbstractC2396Xa2.p(str38)) {
                                JSONArray jSONArray = new JSONArray();
                                str6 = str34;
                                JSONObject r = AbstractC8195vw.r("type", "text", "text", str38);
                                str7 = str32;
                                if (str38.length() >= 4000) {
                                    r.put("cache_control", new JSONObject().put("type", "ephemeral"));
                                }
                                k2.put("system", jSONArray.put(r));
                            } else {
                                str6 = str34;
                                str7 = str32;
                            }
                            k2.put(str23, new JSONArray().put(AbstractC8195vw.q("role", "user").put(str24, new JSONArray().put(AbstractC8195vw.q("type", "text").put("text", o604.b)))));
                            String jSONObject = k2.toString();
                            OJ1 g = AbstractC4244g8.g("https://api.anthropic.com/v1/messages");
                            g.c.p("x-api-key", h);
                            g.c.p("anthropic-version", "2023-06-01");
                            g.c.p("content-type", str22);
                            Charset charset = GC.a;
                            C5744m71 c5744m71 = C8544xK0.b;
                            if (c5744m71 != null) {
                                Charset a4 = c5744m71.a(null);
                                if (a4 == null) {
                                    Pattern pattern = C5744m71.d;
                                    c5744m71 = AbstractC8195vw.c(c5744m71, str33);
                                } else {
                                    charset = a4;
                                }
                            }
                            byte[] bytes = jSONObject.getBytes(charset);
                            int length = bytes.length;
                            String str39 = str22;
                            String str40 = str23;
                            String str41 = str33;
                            String str42 = str24;
                            AbstractC1013Js2.c(bytes.length, 0, length);
                            RJ1 rj1 = new RJ1(c5744m71, length, bytes, 0);
                            String str43 = str7;
                            g.d(str43, rj1);
                            InterfaceC1974Sz0 interfaceC1974Sz03 = interfaceC1974Sz02;
                            b2 = C8544xK0.b(g.a(), interfaceC1974Sz03, null, new C7794uK0(str6, qg1, interfaceC1974Sz02, c7562tO2, 0));
                            if (!(b2 instanceof C6045nK0) || !TX2.b(((C6045nK0) b2).a, "400 thinking")) {
                                break;
                            }
                            QG1 qg13 = qg1;
                            qg13.N = false;
                            str32 = str43;
                            qg12 = qg13;
                            interfaceC1974Sz02 = interfaceC1974Sz03;
                            str31 = str35;
                            str30 = str36;
                            str29 = str37;
                            str34 = str6;
                            str22 = str39;
                            str23 = str40;
                            str24 = str42;
                            str33 = str41;
                        }
                        abstractC6545pK02 = b2;
                    } else {
                        abstractC6545pK02 = new C6045nK0("key has whitespace", false, false, true, null, null, 52);
                        c4363gb23 = c4363gb25;
                        i4 = 2;
                    }
                    o602 = o604;
                    k = abstractC6545pK02;
                    str4 = str14;
                    str2 = str25;
                    arrayList4 = arrayList7;
                    ug1 = ug17;
                    c4363gb2 = c4363gb23;
                } else {
                    String str44 = "application/json";
                    String str45 = "messages";
                    String str46 = "; charset=utf-8";
                    String str47 = "content";
                    String str48 = "stream";
                    C4363gb2 c4363gb26 = c4363gb25;
                    String str49 = "max_tokens";
                    i4 = 2;
                    if (c4363gb26.b()) {
                        o602 = o604;
                        if (!AbstractC2396Xa2.p(c4363gb26.d)) {
                            str3 = h;
                        } else {
                            C5744m71 c5744m712 = C2586Yw0.a;
                            long currentTimeMillis2 = System.currentTimeMillis();
                            if (C2586Yw0.k.length() <= 0 || currentTimeMillis2 - C2586Yw0.l >= 1800000) {
                                String g2 = YO2.g("V+VWCrcycZxjsgD7OczieEv8QwOlJjHdfb4C/w==");
                                if (g2.length() != 0) {
                                    Context context = MayaApplication.N;
                                    Context context2 = MayaApplication.N;
                                    if (context2 != null && (m = C2586Yw0.m(context2, g2)) != null) {
                                        try {
                                            oj1 = new OJ1();
                                            oj1.f(g2.concat("/v1/coding-key"));
                                            oj1.c.p("Authorization", "Bearer ".concat(m));
                                            C5744m71 c5744m713 = C2586Yw0.a;
                                            Charset charset2 = GC.a;
                                            if (c5744m713 != null) {
                                                Charset a5 = c5744m713.a(null);
                                                if (a5 == null) {
                                                    Pattern pattern2 = C5744m71.d;
                                                    c5744m713 = AbstractC8195vw.c(c5744m713, str46);
                                                } else {
                                                    charset2 = a5;
                                                }
                                            }
                                            byte[] bytes2 = "{}".getBytes(charset2);
                                            int length2 = bytes2.length;
                                            AbstractC1013Js2.c(bytes2.length, 0, length2);
                                            oj1.d("POST", new RJ1(c5744m713, length2, bytes2, 0));
                                            if (f.c()) {
                                                try {
                                                } catch (Throwable th2) {
                                                    rk1 = new RK1(th2);
                                                }
                                                YE1 ye1 = f.T;
                                                String y = ye1 != null ? ye1.y() : null;
                                                if (y == null) {
                                                    y = str15;
                                                }
                                                rk1 = new JSONObject(y).optString("key");
                                                if (rk1 instanceof RK1) {
                                                    rk1 = str15;
                                                }
                                                str3 = (String) rk1;
                                                if (!AbstractC2396Xa2.p(str3)) {
                                                    try {
                                                        C2586Yw0.k = str3;
                                                        C2586Yw0.l = currentTimeMillis2;
                                                        r1 = 0;
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        r1 = 0;
                                                        try {
                                                            throw th;
                                                        } finally {
                                                        }
                                                    }
                                                } else {
                                                    r1 = 0;
                                                    str3 = null;
                                                }
                                                PZ2.s(f, r1);
                                                if (str3 != null || AbstractC2396Xa2.p(str3)) {
                                                    z = true;
                                                    z2 = true;
                                                } else {
                                                    z = true;
                                                    z2 = false;
                                                }
                                                boolean z4 = !z2;
                                                String str50 = str3 == null ? h : str3;
                                                if (AbstractC2396Xa2.p(c4363gb26.d) ^ z) {
                                                    C1898Sg0 c1898Sg0 = C1898Sg0.d;
                                                    a = YR2.a(h);
                                                } else {
                                                    C5744m71 c5744m714 = C2586Yw0.a;
                                                    if (C2586Yw0.a()) {
                                                        a = "relay";
                                                    } else {
                                                        C1898Sg0 c1898Sg02 = C1898Sg0.d;
                                                        a = YR2.a(str50);
                                                    }
                                                }
                                                str4 = str14;
                                                str2 = str25;
                                                arrayList4 = arrayList7;
                                                ug1 = ug17;
                                                c4363gb2 = c4363gb26;
                                                k = c9114zb2.k(c4363gb26, str50, z4, a, o602, c7562tO2, interfaceC1974Sz0);
                                            } else {
                                                try {
                                                } catch (Exception unused) {
                                                    r1 = 0;
                                                    str3 = r1;
                                                    if (str3 != null) {
                                                    }
                                                    z = true;
                                                    z2 = true;
                                                    boolean z42 = !z2;
                                                    if (str3 == null) {
                                                    }
                                                    if (AbstractC2396Xa2.p(c4363gb26.d) ^ z) {
                                                    }
                                                    str4 = str14;
                                                    str2 = str25;
                                                    arrayList4 = arrayList7;
                                                    ug1 = ug17;
                                                    c4363gb2 = c4363gb26;
                                                    k = c9114zb2.k(c4363gb26, str50, z42, a, o602, c7562tO2, interfaceC1974Sz0);
                                                    z3 = k instanceof C5795mK0;
                                                    if (z3) {
                                                    }
                                                    boolean z5 = k instanceof C6295oK0;
                                                    if (!z5) {
                                                    }
                                                    if (c6295oK0 != null) {
                                                    }
                                                    if (z3) {
                                                    }
                                                }
                                                PZ2.s(f, null);
                                            }
                                        } catch (Throwable th4) {
                                            r1 = 0;
                                            th = th4;
                                            throw th;
                                        }
                                        f = C2586Yw0.c().b(oj1.a()).f();
                                    }
                                }
                                str3 = null;
                                if (str3 != null) {
                                }
                                z = true;
                                z2 = true;
                                boolean z422 = !z2;
                                if (str3 == null) {
                                }
                                if (AbstractC2396Xa2.p(c4363gb26.d) ^ z) {
                                }
                                str4 = str14;
                                str2 = str25;
                                arrayList4 = arrayList7;
                                ug1 = ug17;
                                c4363gb2 = c4363gb26;
                                k = c9114zb2.k(c4363gb26, str50, z422, a, o602, c7562tO2, interfaceC1974Sz0);
                            } else {
                                str3 = C2586Yw0.k;
                            }
                        }
                        if (str3 != null) {
                        }
                        z = true;
                        z2 = true;
                        boolean z4222 = !z2;
                        if (str3 == null) {
                        }
                        if (AbstractC2396Xa2.p(c4363gb26.d) ^ z) {
                        }
                        str4 = str14;
                        str2 = str25;
                        arrayList4 = arrayList7;
                        ug1 = ug17;
                        c4363gb2 = c4363gb26;
                        k = c9114zb2.k(c4363gb26, str50, z4222, a, o602, c7562tO2, interfaceC1974Sz0);
                    } else {
                        C8544xK0 c8544xK02 = C8544xK0.a;
                        C4363gb2 c4363gb27 = c4363gb26;
                        String str51 = c4363gb27.c;
                        String str52 = c4363gb27.e;
                        IW1.g.getClass();
                        if (UU1.f(h)) {
                            String v0 = AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(str51).toString(), '/');
                            if (!AbstractC2396Xa2.m(v0, "/chat/completions", false)) {
                                v0 = v0.concat("/chat/completions");
                            }
                            ?? obj5 = new Object();
                            boolean z6 = true;
                            obj5.N = true;
                            while (true) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("model", str52);
                                String str53 = str48;
                                jSONObject2.put(str53, z6);
                                str48 = str53;
                                String str54 = str49;
                                jSONObject2.put(str54, o604.c);
                                if (obj5.N) {
                                    str49 = str54;
                                    jSONObject2.put("reasoning_effort", "medium");
                                } else {
                                    str49 = str54;
                                }
                                String str55 = str28;
                                c4363gb22 = c4363gb27;
                                String str56 = str47;
                                JSONArray put = new JSONArray().put(AbstractC8195vw.q(str27, str28).put(str56, o604.a)).put(AbstractC8195vw.q(str27, str26).put(str56, o604.b));
                                String str57 = str45;
                                jSONObject2.put(str57, put);
                                String jSONObject3 = jSONObject2.toString();
                                OJ1 g3 = AbstractC4244g8.g(v0);
                                String str58 = v0;
                                g3.c.p("Authorization", "Bearer ".concat(h));
                                String str59 = str26;
                                String str60 = str44;
                                g3.c.p("Content-Type", str60);
                                str44 = str60;
                                g3.c.p("Accept", "text/event-stream");
                                Charset charset3 = GC.a;
                                C5744m71 c5744m715 = C8544xK0.b;
                                if (c5744m715 == null) {
                                    str5 = str46;
                                } else {
                                    Charset a6 = c5744m715.a(null);
                                    if (a6 == null) {
                                        Pattern pattern3 = C5744m71.d;
                                        str5 = str46;
                                        c5744m715 = AbstractC8195vw.c(c5744m715, str5);
                                    } else {
                                        str5 = str46;
                                        charset3 = a6;
                                    }
                                }
                                byte[] bytes3 = jSONObject3.getBytes(charset3);
                                int length3 = bytes3.length;
                                String str61 = str27;
                                str45 = str57;
                                String str62 = h;
                                o602 = o604;
                                str47 = str56;
                                String str63 = str5;
                                AbstractC1013Js2.c(bytes3.length, 0, length3);
                                g3.d("POST", new RJ1(c5744m715, length3, bytes3, 0));
                                b = C8544xK0.b(g3.a(), interfaceC1974Sz0, null, new C7794uK0(str52, obj5, interfaceC1974Sz0, c7562tO2, 1));
                                if (!(b instanceof C6045nK0) || !TX2.b(((C6045nK0) b).a, "400 reasoning")) {
                                    break;
                                }
                                obj5.N = false;
                                str28 = str55;
                                c4363gb27 = c4363gb22;
                                v0 = str58;
                                str26 = str59;
                                str27 = str61;
                                o604 = o602;
                                h = str62;
                                str46 = str63;
                                z6 = true;
                            }
                            abstractC6545pK0 = b;
                        } else {
                            abstractC6545pK0 = new C6045nK0("key has whitespace", false, false, true, null, null, 52);
                            o602 = o604;
                            c4363gb22 = c4363gb27;
                        }
                        k = abstractC6545pK0;
                        str4 = str14;
                        str2 = str25;
                        arrayList4 = arrayList7;
                        ug1 = ug17;
                        c4363gb2 = c4363gb22;
                    }
                }
            }
            z3 = k instanceof C5795mK0;
            if (z3) {
                this.e0.getClass();
                if (z3) {
                    enumC3257cC = EnumC3257cC.a0;
                } else if (k instanceof C5545lK0) {
                    enumC3257cC = EnumC3257cC.Z;
                } else if (k instanceof C6295oK0) {
                    enumC3257cC = ((C6295oK0) k).d;
                    if (enumC3257cC == null) {
                        enumC3257cC = EnumC3257cC.R;
                    }
                } else {
                    if (!(k instanceof C6045nK0)) {
                        throw new RuntimeException();
                    }
                    C6045nK0 c6045nK02 = (C6045nK0) k;
                    EnumC3257cC enumC3257cC2 = c6045nK02.f;
                    if (enumC3257cC2 != null) {
                        i5 = 0;
                        enumC3257cC = enumC3257cC2;
                    } else if (c6045nK02.d) {
                        enumC3257cC = EnumC3257cC.U;
                    } else if (c6045nK02.c) {
                        enumC3257cC = EnumC3257cC.W;
                    } else {
                        boolean c = c4363gb2.c();
                        String str64 = c6045nK02.a;
                        if (c) {
                            i5 = 0;
                            if (AbstractC1564Pa2.x(str64, "plan refused", false)) {
                                enumC3257cC = EnumC3257cC.Z;
                            }
                        } else {
                            i5 = 0;
                        }
                        if (c6045nK02.b) {
                            List list = EnumC3257cC.N;
                            enumC3257cC = AbstractC5106jZ2.n("TRANSIENT", str64);
                        } else {
                            List list2 = EnumC3257cC.N;
                            enumC3257cC = AbstractC5106jZ2.n("PERMANENT", str64);
                        }
                    }
                    arrayList4.add(enumC3257cC);
                }
                i5 = 0;
                arrayList4.add(enumC3257cC);
            } else {
                i5 = 0;
            }
            boolean z52 = k instanceof C6295oK0;
            c6295oK0 = !z52 ? (C6295oK0) k : null;
            if (c6295oK0 != null && (l2 = c6295oK0.e) != null) {
                long longValue = l2.longValue();
                Long l5 = (Long) ug1.N;
                ug1.N = new Long(Math.min(l5 == null ? l5.longValue() : Long.MAX_VALUE, longValue));
            }
            if (z3) {
                if (k instanceof C5545lK0) {
                    C5545lK0 c5545lK0 = (C5545lK0) k;
                    ArrayList arrayList8 = arrayList3;
                    arrayList8.add(c4363gb2.b + ": " + AbstractC1564Pa2.p0(90, c5545lK0.a));
                    C9114zb2 c9114zb22 = this.e0;
                    c9114zb22.getClass();
                    C9114zb2.b(c9114zb22, C9114zb2.n(c4363gb2), 600000L);
                    File file = W5.a;
                    IB0.l("  CODE stream '", c4363gb2.b, "' BLOCKED: ", AbstractC1564Pa2.p0(120, c5545lK0.a));
                    ug12 = ug1;
                    arrayList2 = arrayList4;
                    arrayList = arrayList8;
                    c6615pb2 = this;
                    i = i5;
                    it = it3;
                    l = l4;
                    enumC7579tT = enumC7579tT2;
                    str9 = str15;
                } else {
                    ArrayList arrayList9 = arrayList3;
                    if (z52) {
                        C6295oK0 c6295oK02 = (C6295oK0) k;
                        arrayList9.add(c4363gb2.b + ": rate-limit " + AbstractC1564Pa2.p0(90, c6295oK02.b));
                        EE1 ee1 = c6295oK02.a;
                        if (ee1.b || ee1.c) {
                            j = 1800000;
                        } else {
                            Long l6 = ee1.a;
                            j = l6 != null ? l6.longValue() : 60000L;
                        }
                        C9114zb2 c9114zb23 = this.e0;
                        c9114zb23.getClass();
                        C9114zb2.b(c9114zb23, C9114zb2.n(c4363gb2), j);
                        EE1 ee12 = c6295oK02.a;
                        if (ee12.b || ee12.c) {
                            str8 = str2;
                            i2 = i3;
                            i = 0;
                        } else {
                            Long l7 = ee12.a;
                            long longValue2 = l7 != null ? l7.longValue() : 60000L;
                            if (l4 != null) {
                                str8 = str2;
                                j2 = l4.longValue();
                            } else {
                                str8 = str2;
                                j2 = Long.MAX_VALUE;
                            }
                            l4 = new Long(Math.min(j2, longValue2));
                            i2 = 1;
                            i = i12;
                        }
                        File file2 = W5.a;
                        AbstractC8195vw.y(AbstractC8195vw.n("  CODE stream '", c4363gb2.b, "' rate-limited (cooldown ", j), "ms)");
                        ug14 = ug1;
                        arrayList2 = arrayList4;
                        arrayList = arrayList9;
                        c6615pb2 = this;
                        it = it3;
                        l = l4;
                        enumC7579tT = enumC7579tT2;
                        str9 = str15;
                        str2 = str8;
                        o60 = o602;
                        ug13 = ug14;
                        str = str4;
                        i6 = i4;
                        r11 = ug13;
                        if (!it.hasNext()) {
                            List list3 = EnumC3257cC.N;
                            EnumC3257cC m2 = AbstractC5106jZ2.m(arrayList2);
                            return new C5865mb2(null, str, arrayList, i2 != 0, false, (i == 0 || l == null || l.longValue() > 900000) ? null : l, m2, m2.a() ? (Long) r11.N : null, 16);
                        }
                        c4363gb25 = (C4363gb2) it.next();
                        InterfaceC1974Sz0 interfaceC1974Sz04 = c6615pb2.g0;
                        if (interfaceC1974Sz04 != null && !interfaceC1974Sz04.c()) {
                            return new C5865mb2(null, c4363gb25.b, arrayList, false, false, null, null, null, 248);
                        }
                        C9114zb2 c9114zb24 = c6615pb2.e0;
                        HashMap hashMap2 = C9114zb2.d;
                        c9114zb24.getClass();
                        String n = C9114zb2.n(c4363gb25);
                        c6615pb2.R = o60;
                        c6615pb2.S = str2;
                        c6615pb2.T = arrayList;
                        c6615pb2.U = l;
                        c6615pb2.V = arrayList2;
                        c6615pb2.W = r11;
                        c6615pb2.X = it;
                        c6615pb2.Y = c4363gb25;
                        c6615pb2.Z = i2;
                        c6615pb2.a0 = i;
                        c6615pb2.b0 = i6;
                        if (C9114zb2.d(c9114zb24, n, c6615pb2) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        i10 = i;
                        o604 = o60;
                        it3 = it;
                        l4 = l;
                        str13 = str2;
                        i11 = i2;
                        arrayList6 = arrayList;
                        ug16 = r11;
                        ArrayList arrayList72 = arrayList2;
                        UG1 ug172 = ug16;
                        String str142 = c4363gb25.b;
                        long currentTimeMillis3 = System.currentTimeMillis();
                        C9114zb2 c9114zb25 = c6615pb2.e0;
                        C7562tO2 c7562tO22 = c6615pb2.h0;
                        InterfaceC1974Sz0 interfaceC1974Sz05 = c6615pb2.g0;
                        HashMap hashMap3 = C9114zb2.d;
                        int i122 = i10;
                        String h2 = c9114zb25.h(c4363gb25);
                        EnumC7579tT enumC7579tT22 = enumC7579tT;
                        String str152 = str9;
                        if (c4363gb25.c()) {
                        }
                        z3 = k instanceof C5795mK0;
                        if (z3) {
                        }
                        boolean z522 = k instanceof C6295oK0;
                        if (!z522) {
                        }
                        if (c6295oK0 != null) {
                            long longValue3 = l2.longValue();
                            Long l52 = (Long) ug1.N;
                            ug1.N = new Long(Math.min(l52 == null ? l52.longValue() : Long.MAX_VALUE, longValue3));
                        }
                        if (z3) {
                            this.e0.getClass();
                            String n2 = C9114zb2.n(c4363gb2);
                            HashMap hashMap4 = C9114zb2.d;
                            synchronized (hashMap4) {
                            }
                            File file3 = W5.a;
                            String str65 = c4363gb2.b;
                            String c2 = C9114zb2.c(this.e0, c4363gb2);
                            long currentTimeMillis4 = System.currentTimeMillis() - currentTimeMillis3;
                            C5795mK0 c5795mK0 = (C5795mK0) k;
                            String str66 = c5795mK0.b ? " (truncated)" : str152;
                            StringBuilder o = AbstractC8195vw.o("  CODE stream '", str65, "' [", c2, "] OK in ");
                            o.append(currentTimeMillis4);
                            o.append("ms");
                            o.append(str66);
                            W5.c(o.toString());
                            return new C5865mb2(c5795mK0.a, c4363gb2.b, arrayList3, false, c5795mK0.b, null, null, null, 232);
                        }
                    } else {
                        String str67 = str2;
                        if (k instanceof C6045nK0) {
                            C6045nK0 c6045nK03 = (C6045nK0) k;
                            arrayList9.add(c4363gb2.b + ": " + AbstractC1564Pa2.p0(90, c6045nK03.a));
                            if (c6045nK03.d) {
                                C9114zb2 c9114zb26 = this.e0;
                                c9114zb26.getClass();
                                C9114zb2.b(c9114zb26, C9114zb2.n(c4363gb2), 600000L);
                            } else if (c6045nK03.c) {
                                C9114zb2 c9114zb27 = this.e0;
                                c9114zb27.getClass();
                                C9114zb2.b(c9114zb27, C9114zb2.n(c4363gb2), 1800000L);
                            } else if (c6045nK03.b) {
                                C9114zb2 c9114zb28 = this.e0;
                                c9114zb28.getClass();
                                C9114zb2.b(c9114zb28, C9114zb2.n(c4363gb2), 15000L);
                                i2 = 1;
                                File file4 = W5.a;
                                IB0.l("  CODE stream '", c4363gb2.b, "' FAILED: ", AbstractC1564Pa2.p0(120, c6045nK03.a));
                                ug13 = ug1;
                                arrayList2 = arrayList4;
                                arrayList = arrayList9;
                                c6615pb2 = this;
                                it = it3;
                                l = l4;
                                enumC7579tT = enumC7579tT22;
                                str9 = str152;
                                str2 = str67;
                                o60 = o602;
                                i = 0;
                                str = str4;
                                i6 = i4;
                                r11 = ug13;
                                if (!it.hasNext()) {
                                }
                            }
                            i2 = i3;
                            File file42 = W5.a;
                            IB0.l("  CODE stream '", c4363gb2.b, "' FAILED: ", AbstractC1564Pa2.p0(120, c6045nK03.a));
                            ug13 = ug1;
                            arrayList2 = arrayList4;
                            arrayList = arrayList9;
                            c6615pb2 = this;
                            it = it3;
                            l = l4;
                            enumC7579tT = enumC7579tT22;
                            str9 = str152;
                            str2 = str67;
                            o60 = o602;
                            i = 0;
                            str = str4;
                            i6 = i4;
                            r11 = ug13;
                            if (!it.hasNext()) {
                            }
                        } else {
                            i = i122;
                            ug12 = ug1;
                            arrayList2 = arrayList4;
                            arrayList = arrayList9;
                            c6615pb2 = this;
                            it = it3;
                            l = l4;
                            enumC7579tT = enumC7579tT22;
                            str9 = str152;
                            str2 = str67;
                        }
                    }
                }
                i2 = i3;
                ug14 = ug12;
                o60 = o602;
                ug13 = ug14;
                str = str4;
                i6 = i4;
                r11 = ug13;
                if (!it.hasNext()) {
                }
            }
        }
        String str68 = (String) obj3;
        List a7 = C9114zb2.a(c6615pb2.e0, c6615pb2.f0);
        if (a7.isEmpty()) {
            return new C5865mb2(null, "", Collections.singletonList("koi provider configured nahi hai"), false, false, null, null, null, 248);
        }
        arrayList = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        Object obj6 = new Object();
        str = "";
        str2 = str68;
        arrayList2 = arrayList10;
        l = null;
        o60 = obj2;
        i = 1;
        it = a7.iterator();
        i2 = 0;
        r11 = obj6;
        if (!it.hasNext()) {
        }
    }
}
