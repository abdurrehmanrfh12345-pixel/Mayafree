package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.getmaya.android.R;
import com.getmaya.android.ui.browser.BrowserActivity;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.InputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* loaded from: classes.dex */
public final class P2 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P2(YA1 ya1, InterfaceC0439Ef0 interfaceC0439Ef0, C3005bB1 c3005bB1, String str, HD0 hd0) {
        super(1);
        this.O = 3;
        this.P = ya1;
        this.Q = interfaceC0439Ef0;
        this.S = c3005bB1;
        this.R = str;
        this.T = hd0;
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x02e0 A[Catch: all -> 0x02e6, TRY_ENTER, TryCatch #0 {all -> 0x02e6, blocks: (B:77:0x02a7, B:79:0x02ad, B:82:0x02cb, B:85:0x02d5, B:88:0x02e0, B:89:0x02e9, B:91:0x02f4, B:94:0x0301, B:95:0x0307, B:97:0x0312, B:98:0x0315, B:100:0x032d, B:101:0x0334, B:104:0x02bf), top: B:76:0x02a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02e9 A[Catch: all -> 0x02e6, TryCatch #0 {all -> 0x02e6, blocks: (B:77:0x02a7, B:79:0x02ad, B:82:0x02cb, B:85:0x02d5, B:88:0x02e0, B:89:0x02e9, B:91:0x02f4, B:94:0x0301, B:95:0x0307, B:97:0x0312, B:98:0x0315, B:100:0x032d, B:101:0x0334, B:104:0x02bf), top: B:76:0x02a7 }] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v3, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r7v4 */
    @Override // defpackage.InterfaceC0543Ff0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj) {
        InterfaceC1974Sz0 interfaceC1974Sz0;
        String substring;
        C0589Fq2 c0589Fq2;
        List list;
        Object obj2;
        String str;
        Map map;
        C2332Wk2 c2332Wk2;
        long j = 0;
        float f = 0.0f;
        int i = 1;
        int i2 = 3;
        Throwable th = null;
        ?? r7 = 0;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        Object obj3 = this.T;
        Object obj4 = this.S;
        Object obj5 = this.Q;
        Object obj6 = this.R;
        Object obj7 = this.P;
        switch (this.O) {
            case 0:
                N2 n2 = new N2((InterfaceC1367Nd1) ((J92) obj3), 0);
                C3297cM c3297cM = (C3297cM) obj5;
                String str2 = (String) obj6;
                c3297cM.c(str2);
                H2 h2 = (H2) obj4;
                c3297cM.e.put(str2, new K2(h2, n2));
                LinkedHashMap linkedHashMap = c3297cM.f;
                if (linkedHashMap.containsKey(str2)) {
                    Object obj8 = linkedHashMap.get(str2);
                    linkedHashMap.remove(str2);
                    n2.f(obj8);
                }
                Bundle bundle = c3297cM.g;
                G2 g2 = (G2) LX2.b(str2, bundle);
                if (g2 != null) {
                    bundle.remove(str2);
                    n2.f(h2.h(g2.O, g2.N));
                }
                I2 i22 = (I2) obj7;
                i22.a = new M2(c3297cM, str2, h2, i);
                return new O2(i22, 0);
            case 1:
                String str3 = (String) obj;
                TG1 tg1 = (TG1) obj7;
                if (tg1.N == 0) {
                    tg1.N = System.currentTimeMillis();
                }
                QG1 qg1 = (QG1) obj5;
                if (!qg1.N && (((interfaceC1974Sz0 = (InterfaceC1974Sz0) obj6) == null || interfaceC1974Sz0.c()) && !((Boolean) ((InterfaceC0543Ff0) obj4).l(str3)).booleanValue())) {
                    qg1.N = true;
                    ((TE1) obj3).d();
                }
                return c0589Fq22;
            case 2:
                C7282sH0 c7282sH0 = (C7282sH0) obj;
                C5783mH0 c5783mH0 = ((C7111rb) obj5).a;
                c7282sH0.h = (C0669Gk2) obj7;
                c7282sH0.i = (C2478Xv0) obj6;
                c7282sH0.c = (InterfaceC0543Ff0) obj4;
                c7282sH0.d = (InterfaceC0543Ff0) obj3;
                c7282sH0.e = c5783mH0 != null ? c5783mH0.b0 : null;
                c7282sH0.f = c5783mH0 != null ? c5783mH0.c0 : null;
                c7282sH0.g = c5783mH0 != null ? (InterfaceC5194jv2) AbstractC8216w03.b(c5783mH0, AbstractC3560dP.q) : null;
                return c0589Fq22;
            case 3:
                YA1 ya1 = (YA1) obj7;
                ya1.d0.addView(ya1, ya1.e0);
                ya1.k((InterfaceC0439Ef0) obj5, (C3005bB1) obj4, (String) obj6, (HD0) obj3);
                return new O2(ya1, i2);
            case 4:
                Uri uri = (Uri) obj;
                if (uri != null) {
                    InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) obj5;
                    if (((Integer) interfaceC1367Nd1.getValue()) == null) {
                        interfaceC1367Nd1.setValue(Integer.valueOf(R.string.settings_safety_backup_exporting));
                        KX2.d((InterfaceC7329sT) obj7, null, 0, new C2133Un((Context) obj6, uri, (InterfaceC1367Nd1) obj5, (InterfaceC1367Nd1) obj4, (InterfaceC1367Nd1) obj3, null), 3);
                    }
                }
                return c0589Fq22;
            case 5:
                Set set = BrowserActivity.p0;
                Set set2 = AbstractC4510hB2.a;
                AbstractC5833mT2 e = AbstractC4510hB2.e((String) ((InterfaceC1367Nd1) obj6).getValue());
                if (e instanceof C4259gB2) {
                    BrowserActivity browserActivity = (BrowserActivity) obj7;
                    C8679xs u = browserActivity.u();
                    if (u != null) {
                        browserActivity.t(u).loadUrl(((C4259gB2) e).a);
                    }
                    ((InterfaceC1367Nd1) obj4).setValue(Boolean.FALSE);
                    I62 i62 = (I62) obj5;
                    if (i62 != null) {
                        ((BW) i62).a();
                    }
                } else if (e instanceof C4008fB2) {
                    ((InterfaceC1367Nd1) obj3).setValue(Boolean.TRUE);
                }
                return c0589Fq22;
            case 6:
                List list2 = (List) obj;
                if (!list2.isEmpty()) {
                    KX2.d((InterfaceC7329sT) obj7, null, 0, new YH(list2, (Context) obj5, (OH) obj6, (InterfaceC1367Nd1) obj4, (InterfaceC1367Nd1) obj3, null), 3);
                }
                return c0589Fq22;
            case 7:
                InputStream inputStream = (InputStream) obj;
                ZipInputStream zipInputStream = new ZipInputStream(inputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStream : new BufferedInputStream(inputStream, 8192));
                C3891ej0 c3891ej0 = (C3891ej0) obj7;
                File file = (File) obj6;
                SG1 sg1 = (SG1) obj4;
                HashMap hashMap = (HashMap) obj3;
                try {
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    while (nextEntry != null) {
                        String name = nextEntry.getName();
                        c3891ej0.getClass();
                        int K = AbstractC1564Pa2.K(name, '/', r7, r7, 6);
                        if (K >= 0) {
                            substring = name.substring(K + 1);
                            if (AbstractC2396Xa2.p(substring)) {
                            }
                            if (!nextEntry.isDirectory() && substring != null) {
                                SG1 sg12 = (SG1) obj5;
                                if (!AbstractC1564Pa2.x(substring, "..", r7)) {
                                    sg12.N++;
                                } else if (nextEntry.getSize() > 2097152) {
                                    sg12.N++;
                                } else if (j > 83886080) {
                                    sg12.N++;
                                } else {
                                    File file2 = new File(file, substring);
                                    File parentFile = file2.getParentFile();
                                    if (parentFile != null) {
                                        parentFile.mkdirs();
                                    }
                                    byte[] g = TX2.g(zipInputStream);
                                    AbstractC1250Ma0.n(file2, g);
                                    c0589Fq2 = c0589Fq22;
                                    j += g.length;
                                    sg1.N++;
                                    Set set3 = C3891ej0.b;
                                    if (FS2.b(g)) {
                                        hashMap.put(substring, FS2.c(g));
                                    }
                                    zipInputStream.closeEntry();
                                    nextEntry = zipInputStream.getNextEntry();
                                    c0589Fq22 = c0589Fq2;
                                    th = null;
                                    r7 = 0;
                                }
                            }
                            c0589Fq2 = c0589Fq22;
                            zipInputStream.closeEntry();
                            nextEntry = zipInputStream.getNextEntry();
                            c0589Fq22 = c0589Fq2;
                            th = null;
                            r7 = 0;
                        }
                        substring = null;
                        if (!nextEntry.isDirectory()) {
                            SG1 sg122 = (SG1) obj5;
                            if (!AbstractC1564Pa2.x(substring, "..", r7)) {
                            }
                        }
                        c0589Fq2 = c0589Fq22;
                        zipInputStream.closeEntry();
                        nextEntry = zipInputStream.getNextEntry();
                        c0589Fq22 = c0589Fq2;
                        th = null;
                        r7 = 0;
                    }
                    C0589Fq2 c0589Fq23 = c0589Fq22;
                    PZ2.s(zipInputStream, th);
                    return c0589Fq23;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        PZ2.s(zipInputStream, th2);
                        throw th3;
                    }
                }
            case 8:
                ((InterfaceC1367Nd1) obj5).setValue(Boolean.FALSE);
                KX2.d((InterfaceC7329sT) obj7, null, 0, new NG0((C6029nG0) obj6, (VF0) obj, (C8683xt) obj4, (Context) obj3, null), 3);
                return c0589Fq22;
            case 9:
                ((InterfaceC1367Nd1) obj5).setValue(Boolean.FALSE);
                KX2.d((InterfaceC7329sT) obj7, null, 0, new ER0((C1221Lt) obj6, (String) obj, (Context) obj4, (InterfaceC1367Nd1) obj3, null), 3);
                return c0589Fq22;
            case 10:
                C1995Te1 c1995Te1 = (C1995Te1) obj;
                ((QG1) obj7).N = true;
                List list3 = (List) obj5;
                int indexOf = list3.indexOf(c1995Te1);
                if (indexOf != -1) {
                    SG1 sg13 = (SG1) obj6;
                    int i3 = indexOf + 1;
                    list = list3.subList(sg13.N, i3);
                    sg13.N = i3;
                } else {
                    list = H30.N;
                }
                ((C5129jf1) obj4).a(c1995Te1.O, (Bundle) obj3, c1995Te1, list);
                return c0589Fq22;
            case 11:
                C3115bd c3115bd = (C3115bd) obj;
                if (!((List) ((J92) obj3).getValue()).contains(c3115bd.a())) {
                    return new C3822eS(W40.b, C6489p60.b, 0.0f, 12);
                }
                Map map2 = (Map) obj7;
                Float f2 = (Float) map2.get(((C1995Te1) c3115bd.a()).S);
                if (f2 != null) {
                    f = f2.floatValue();
                } else {
                    map2.put(((C1995Te1) c3115bd.a()).S, Float.valueOf(0.0f));
                }
                if (!TX2.b(((C1995Te1) c3115bd.c()).S, ((C1995Te1) c3115bd.a()).S)) {
                    f = ((Boolean) ((AO) obj5).c.getValue()).booleanValue() ? f - 1.0f : f + 1.0f;
                }
                map2.put(((C1995Te1) c3115bd.c()).S, Float.valueOf(f));
                return new C3822eS((W40) ((InterfaceC0543Ff0) obj6).l(c3115bd), (C6489p60) ((InterfaceC0543Ff0) obj4).l(c3115bd), f, 8);
            case 12:
                String str4 = (String) obj;
                Iterator it = ((List) obj7).iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj2 = it.next();
                        if (TX2.b(((C1727Qp1) obj2).O, str4)) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                C1727Qp1 c1727Qp1 = (C1727Qp1) obj2;
                if (c1727Qp1 != null && (str = (String) c1727Qp1.N) != null) {
                    KX2.d((InterfaceC7329sT) obj5, null, 0, new C4709hz1((C0204By1) obj6, (C3299cM1) obj4, str, (InterfaceC1367Nd1) obj3, null), 3);
                }
                return c0589Fq22;
            case TYPE_UINT32_VALUE:
                J2 j2 = new J2((AS) ((InterfaceC7329sT) obj5), (Context) obj6, (InterfaceC1367Nd1) obj4, (InterfaceC1367Nd1) obj3, 1);
                InterfaceC9036zI0 interfaceC9036zI0 = (InterfaceC9036zI0) obj7;
                interfaceC9036zI0.f().a(j2);
                return new C4215g1(interfaceC9036zI0, j2, 9);
            case TYPE_ENUM_VALUE:
                AS as = (AS) ((InterfaceC7329sT) obj5);
                String str5 = (String) ((InterfaceC1367Nd1) obj6).getValue();
                if (!AbstractC2396Xa2.p(str5)) {
                    KX2.d(as, null, 0, new YW1((Context) obj4, str5, (InterfaceC1367Nd1) obj3, null), 3);
                }
                I62 i622 = (I62) obj7;
                if (i622 != null) {
                    ((BW) i622).a();
                }
                return c0589Fq22;
            case 15:
                Boolean bool = (Boolean) obj;
                boolean booleanValue = bool.booleanValue();
                EnumC4949ix0 enumC4949ix0 = (EnumC4949ix0) obj7;
                if (enumC4949ix0 != null) {
                    float f3 = AbstractC2842aX1.a;
                    InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) obj6;
                    Map map3 = (Map) interfaceC1367Nd12.getValue();
                    if (map3.isEmpty()) {
                        map = Collections.singletonMap(enumC4949ix0, bool);
                    } else {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(map3);
                        linkedHashMap2.put(enumC4949ix0, bool);
                        map = linkedHashMap2;
                    }
                    interfaceC1367Nd12.setValue(map);
                    KX2.d((InterfaceC7329sT) obj5, null, 0, new VW1((Context) obj4, (EnumC4949ix0) obj7, booleanValue, (InterfaceC1367Nd1) obj6, (InterfaceC1367Nd1) obj3, null), 3);
                }
                return c0589Fq22;
            default:
                WD0 wd0 = (WD0) obj;
                wd0.b();
                float h = ((C6834qU) obj7).b.h();
                if (h != 0.0f) {
                    long j3 = ((C0669Gk2) obj6).b;
                    int i4 = C4904il2.c;
                    int g3 = ((InterfaceC8641xi1) obj5).g((int) (j3 >> 32));
                    C2436Xk2 d = ((C7032rH0) obj4).d();
                    WF1 wf1 = (d == null || (c2332Wk2 = d.a) == null) ? new WF1(0.0f, 0.0f, 0.0f, 0.0f) : c2332Wk2.c(g3);
                    float B = wd0.B(AbstractC3396ck2.a);
                    float f4 = B / 2;
                    float e2 = BU2.e(BU2.h(wf1.a + f4, C5716m02.d(wd0.N.d()) - f4), f4);
                    wd0.e((AbstractC1321Ms) obj3, HO2.a(e2, wf1.b), HO2.a(e2, wf1.d), B, 0, null, h, null, 3);
                }
                return c0589Fq22;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ P2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        super(1);
        this.O = i;
        this.P = obj;
        this.Q = obj2;
        this.R = obj3;
        this.S = obj4;
        this.T = obj5;
    }
}
