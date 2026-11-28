package defpackage;

import android.content.Context;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* renamed from: gs2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4431gs2 {
    public final Context a;
    public final B91 b;
    public final D50 c;
    public final C2598Yz0 d;
    public final Executor e;
    public final InterfaceC7626te2 f;
    public final C5182js2 g;

    public C4431gs2(Context context, B91 b91, D50 d50, C2598Yz0 c2598Yz0, Executor executor, InterfaceC7626te2 interfaceC7626te2, C5182js2 c5182js2) {
        this.a = context;
        this.b = b91;
        this.c = d50;
        this.d = c2598Yz0;
        this.e = executor;
        this.f = interfaceC7626te2;
        this.g = c5182js2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x031e, code lost:
    
        r10 = new defpackage.JA0(r14, r13.N, r13.O, r13.P, r13.Q);
        r10.e(r15);
        r10.g();
        r10.b.flush();
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x033c, code lost:
    
        r7.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x033f, code lost:
    
        if (r3 == null) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x034a, code lost:
    
        r2 = r0.getResponseCode();
        r0.getHeaderField("Content-Type");
        r0.getHeaderField("Content-Encoding");
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0356, code lost:
    
        if (r2 == 302) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x035a, code lost:
    
        if (r2 == 301) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x035e, code lost:
    
        if (r2 != 307) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0363, code lost:
    
        if (r2 == 200) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0365, code lost:
    
        r0 = new defpackage.XB(r2, (java.net.URL) null, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x036d, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0413, code lost:
    
        r2 = (java.net.URL) r0.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0417, code lost:
    
        if (r2 == null) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0419, code lost:
    
        r7 = new java.lang.StringBuilder();
        r7.append("Following redirect to: ");
        r7.append(r2);
        r8 = new defpackage.C4526hF2(r2, (defpackage.C1809Rk) ((defpackage.AbstractC1098Ko) r8.P), (java.lang.String) r8.Q, 13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x043c, code lost:
    
        if (r8 == null) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x043e, code lost:
    
        r6 = r6 - 1;
        r2 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0441, code lost:
    
        if (r6 < 1) goto L233;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0444, code lost:
    
        r10 = r23;
        r5 = r24;
        r4 = r25;
        r14 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0450, code lost:
    
        r3 = r0.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0454, code lost:
    
        if (r3 != 200) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0456, code lost:
    
        r0 = new defpackage.C1705Qk(r2, r0.b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0460, code lost:
    
        if (r3 >= 500) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x046e, code lost:
    
        r0 = new defpackage.C1705Qk(3, -1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0480, code lost:
    
        r0 = new defpackage.C1705Qk(2, -1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0475, code lost:
    
        r0 = new defpackage.C1705Qk(2, -1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x044f, code lost:
    
        r2 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0439, code lost:
    
        r8 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0372, code lost:
    
        r3 = r0.getInputStream();
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x037e, code lost:
    
        if ("gzip".equals(r0.getHeaderField("Content-Encoding")) == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0385, code lost:
    
        r4 = new java.util.zip.GZIPInputStream(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0388, code lost:
    
        r0 = new defpackage.XB(r2, (java.net.URL) null, defpackage.C7151rl.a(new java.io.BufferedReader(new java.io.InputStreamReader(r4))).a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x039e, code lost:
    
        if (r4 == null) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x03a0, code lost:
    
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x03a6, code lost:
    
        if (r3 == null) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x03a8, code lost:
    
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x03ac, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x03ad, code lost:
    
        if (r4 != null) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x03b2, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x03af, code lost:
    
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0387, code lost:
    
        r4 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x03a4, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x03b3, code lost:
    
        if (r3 != null) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x03b8, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x03b5, code lost:
    
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x03cb, code lost:
    
        r0 = new defpackage.XB(r2, new java.net.URL(r0.getHeaderField("Location")), 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0341, code lost:
    
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0345, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x040c, code lost:
    
        r0 = new defpackage.XB(500, (java.net.URL) null, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x03f9, code lost:
    
        r5 = null;
        r0 = new defpackage.XB(400, (java.net.URL) null, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x03cd, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x03ed, code lost:
    
        if (r3 != null) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x03f2, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x03ef, code lost:
    
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x03cf, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x03e2, code lost:
    
        r7.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x03e5, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x03d1, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x03d2, code lost:
    
        r25 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x03d5, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x03d6, code lost:
    
        r25 = r4;
        r24 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x03db, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x03dc, code lost:
    
        r25 = r4;
        r24 = r5;
        r23 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x03e6, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x03e7, code lost:
    
        r25 = r4;
        r24 = r5;
        r23 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x0404, code lost:
    
        r25 = r4;
        r24 = r5;
        r23 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x03f3, code lost:
    
        r25 = r4;
        r24 = r5;
        r23 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x047c, code lost:
    
        r25 = r4;
        r24 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0282, code lost:
    
        r3 = defpackage.C2932au.a(r3);
        r7 = r3.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x0288, code lost:
    
        if (r7 == null) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x028c, code lost:
    
        r3 = r3.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x028e, code lost:
    
        if (r3 == null) goto L214;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0290, code lost:
    
        r6 = defpackage.YB.b(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x028b, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0295, code lost:
    
        r0 = new defpackage.C1705Qk(3, -1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0277, code lost:
    
        r0 = new defpackage.C1809Rk(r9);
        r3 = r41.b;
        r6 = r10.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0280, code lost:
    
        if (r3 == null) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x029f, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x02a0, code lost:
    
        r8 = new defpackage.C4526hF2(r6, r0, r7, 13);
        r6 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x02a9, code lost:
    
        java.util.Objects.toString((java.net.URL) r8.O);
        r0 = (java.net.HttpURLConnection) ((java.net.URL) r8.O).openConnection();
        r0.setConnectTimeout(30000);
        r0.setReadTimeout(r10.g);
        r0.setDoOutput(true);
        r0.setInstanceFollowRedirects(r14);
        r0.setRequestMethod("POST");
        r0.setRequestProperty("User-Agent", "datatransport/2.3.3 android/");
        r0.setRequestProperty("Content-Encoding", "gzip");
        r0.setRequestProperty("Content-Type", "application/json");
        r0.setRequestProperty("Accept-Encoding", "gzip");
        r13 = (java.lang.String) r8.Q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x02ee, code lost:
    
        if (r13 == null) goto L218;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x02f0, code lost:
    
        r0.setRequestProperty("X-Goog-Api-Key", r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x02f5, code lost:
    
        r3 = r0.getOutputStream();
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x02f9, code lost:
    
        r7 = new java.util.zip.GZIPOutputStream(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x02fe, code lost:
    
        r13 = r10.a;
        r15 = (defpackage.AbstractC1098Ko) r8.P;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0306, code lost:
    
        r23 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0308, code lost:
    
        r14 = new java.io.BufferedWriter(new java.io.OutputStreamWriter(r7));
        r13 = (defpackage.C8254wA0) r13.O;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0316, code lost:
    
        r24 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x031c, code lost:
    
        r25 = r4;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0419 A[Catch: IOException -> 0x0480, TryCatch #17 {IOException -> 0x0480, blocks: (B:105:0x034a, B:114:0x0365, B:116:0x0413, B:118:0x0419, B:120:0x043e, B:125:0x0450, B:127:0x0456, B:135:0x046e, B:140:0x0475, B:144:0x0372, B:155:0x03a8, B:168:0x03b8, B:173:0x03b9, B:180:0x040c, B:182:0x03f9, B:146:0x0376, B:148:0x0380, B:153:0x03a0, B:159:0x03b2, B:151:0x0388), top: B:104:0x034a, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x043e A[Catch: IOException -> 0x0480, TryCatch #17 {IOException -> 0x0480, blocks: (B:105:0x034a, B:114:0x0365, B:116:0x0413, B:118:0x0419, B:120:0x043e, B:125:0x0450, B:127:0x0456, B:135:0x046e, B:140:0x0475, B:144:0x0372, B:155:0x03a8, B:168:0x03b8, B:173:0x03b9, B:180:0x040c, B:182:0x03f9, B:146:0x0376, B:148:0x0380, B:153:0x03a0, B:159:0x03b2, B:151:0x0388), top: B:104:0x034a, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0456 A[Catch: IOException -> 0x0480, TRY_LEAVE, TryCatch #17 {IOException -> 0x0480, blocks: (B:105:0x034a, B:114:0x0365, B:116:0x0413, B:118:0x0419, B:120:0x043e, B:125:0x0450, B:127:0x0456, B:135:0x046e, B:140:0x0475, B:144:0x0372, B:155:0x03a8, B:168:0x03b8, B:173:0x03b9, B:180:0x040c, B:182:0x03f9, B:146:0x0376, B:148:0x0380, B:153:0x03a0, B:159:0x03b2, B:151:0x0388), top: B:104:0x034a, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x044f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0439  */
    /* JADX WARN: Type inference failed for: r2v18, types: [se2, yb, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v28, types: [java.lang.Object, ol] */
    /* JADX WARN: Type inference failed for: r6v17, types: [java.lang.Object, ol] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(C2125Ul c2125Ul, int i) {
        C1705Qk c1705Qk;
        String str;
        Integer num;
        C6402ol c6402ol;
        InterfaceC2348Wo2 a = this.b.a(c2125Ul.a);
        C6510pB1 c6510pB1 = new C6510pB1(18, this, c2125Ul);
        IM1 im1 = (IM1) this.f;
        Iterable iterable = (Iterable) im1.m(c6510pB1);
        if (iterable.iterator().hasNext()) {
            if (a != null) {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C8901yl) it.next()).c);
                }
                YB yb = (YB) a;
                HashMap hashMap = new HashMap();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C4400gl c4400gl = (C4400gl) it2.next();
                    String str2 = c4400gl.a;
                    if (hashMap.containsKey(str2)) {
                        ((List) hashMap.get(str2)).add(c4400gl);
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(c4400gl);
                        hashMap.put(str2, arrayList2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it3 = hashMap.entrySet().iterator();
                while (true) {
                    boolean z = false;
                    if (!it3.hasNext()) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it3.next();
                    C4400gl c4400gl2 = (C4400gl) ((List) entry.getValue()).get(0);
                    EnumC2766aE1 enumC2766aE1 = EnumC2766aE1.N;
                    long a2 = yb.f.a();
                    long a3 = yb.e.a();
                    C2537Yk c2537Yk = new C2537Yk(new C0978Jk(Integer.valueOf(c4400gl2.b("sdk-version")), c4400gl2.a("model"), c4400gl2.a("hardware"), c4400gl2.a("device"), c4400gl2.a("product"), c4400gl2.a("os-uild"), c4400gl2.a("manufacturer"), c4400gl2.a("fingerprint"), c4400gl2.a("locale"), c4400gl2.a("country"), c4400gl2.a("mcc_mnc"), c4400gl2.a("application_build")));
                    try {
                        num = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                        str = null;
                    } catch (NumberFormatException unused) {
                        str = (String) entry.getKey();
                        num = null;
                    }
                    ArrayList arrayList4 = new ArrayList();
                    for (C4400gl c4400gl3 : (List) entry.getValue()) {
                        R30 r30 = c4400gl3.c;
                        C7230s40 c7230s40 = r30.a;
                        boolean equals = c7230s40.equals(new C7230s40("proto"));
                        byte[] bArr = r30.b;
                        if (equals) {
                            ?? obj = new Object();
                            obj.R = bArr;
                            c6402ol = obj;
                        } else if (c7230s40.equals(new C7230s40("json"))) {
                            String str3 = new String(bArr, Charset.forName("UTF-8"));
                            ?? obj2 = new Object();
                            obj2.S = str3;
                            c6402ol = obj2;
                        } else {
                            c7230s40.toString();
                        }
                        c6402ol.N = Long.valueOf(c4400gl3.d);
                        c6402ol.O = Long.valueOf(c4400gl3.e);
                        String str4 = (String) c4400gl3.f.get("tz-offset");
                        c6402ol.P = Long.valueOf(str4 == null ? 0L : Long.valueOf(str4).longValue());
                        c6402ol.T = new C7901ul((EnumC3630dg1) EnumC3630dg1.N.get(c4400gl3.b("net-type")), (EnumC3379cg1) EnumC3379cg1.N.get(c4400gl3.b("mobile-subtype")));
                        Integer num2 = c4400gl3.b;
                        if (num2 != null) {
                            c6402ol.Q = num2;
                        }
                        String str5 = ((Long) c6402ol.N) == null ? " eventTimeMs" : "";
                        if (((Long) c6402ol.O) == null) {
                            str5 = str5.concat(" eventUptimeMs");
                        }
                        if (((Long) c6402ol.P) == null) {
                            str5 = AbstractC5894mj.j(str5, " timezoneOffsetSeconds");
                        }
                        if (!str5.isEmpty()) {
                            throw new IllegalStateException("Missing required properties:".concat(str5));
                        }
                        arrayList4.add(new C6652pl(((Long) c6402ol.N).longValue(), (Integer) c6402ol.Q, ((Long) c6402ol.O).longValue(), (byte[]) c6402ol.R, (String) c6402ol.S, ((Long) c6402ol.P).longValue(), (C7901ul) ((AbstractC3880eg1) c6402ol.T)));
                    }
                    arrayList3.add(new C6902ql(a2, a3, c2537Yk, num, str, arrayList4));
                }
                ?? obj3 = new Object();
                obj3.O = this;
                obj3.P = c1705Qk;
                obj3.Q = r25;
                obj3.R = c2125Ul;
                obj3.N = i;
                r24.m(obj3);
            }
            new StringBuilder("Unknown backend for ").append(c2125Ul);
            c1705Qk = new C1705Qk(3, -1L);
            Iterable iterable2 = iterable;
            IM1 im12 = im1;
            ?? obj32 = new Object();
            obj32.O = this;
            obj32.P = c1705Qk;
            obj32.Q = iterable2;
            obj32.R = c2125Ul;
            obj32.N = i;
            im12.m(obj32);
        }
    }
}
