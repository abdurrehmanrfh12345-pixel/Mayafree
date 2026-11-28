package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Al1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0048Al1 {
    public static final C0048Al1 a = new Object();
    public static final HQ1 b = AbstractC3953ey2.a;
    public static final List c = AbstractC3953ey2.b;
    public static volatile int d = -1;
    public static final M92 e;
    public static final ME1 f;
    public static final AS g;
    public static volatile F82 h;
    public static final Set i;
    public static volatile FX j;
    public static ConnectivityManager k;
    public static Context l;
    public static InterfaceC7403sl1 m;

    /* JADX WARN: Type inference failed for: r0v0, types: [Al1, java.lang.Object] */
    static {
        C6654pl1 c6654pl1 = C6654pl1.a;
        M92 b2 = AbstractC8066vP2.b(c6654pl1);
        e = b2;
        f = new ME1(b2);
        g = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
        i = Collections.newSetFromMap(new ConcurrentHashMap());
        m = c6654pl1;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:1|(2:3|(8:5|6|7|(1:(11:10|11|12|13|14|15|(24:102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|118|119|(3:121|122|123)(4:137|138|139|140)|124|125|126|56|57)(12:17|18|19|20|21|22|23|24|25|(14:27|28|29|30|31|32|33|34|35|36|37|38|39|(1:42)(4:41|14|15|(0)(0)))(7:64|65|66|(2:67|(2:69|(2:71|72)(1:75))(7:76|77|78|79|80|81|82))|73|56|57)|47|48)|101|55|56|57)(2:170|171))(16:172|173|174|175|(1:177)|178|(1:180)|181|182|183|185|186|187|(4:189|190|191|192)(3:197|198|(13:203|(5:205|(7:207|208|209|210|(1:212)|213|214)|218|219|(2:222|220))(1:263)|223|224|225|(4:228|(2:235|236)(2:232|233)|234|226)|237|238|(3:241|242|239)|243|244|245|(1:247)(12:249|250|251|252|253|254|255|24|25|(0)(0)|47|48))(1:202))|193|194)|169|60|47|48))|275|6|7|(0)(0)|169|60|47|48|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x00f2, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0264 A[Catch: CancellationException -> 0x00f2, IOException -> 0x0408, TRY_LEAVE, TryCatch #12 {IOException -> 0x0408, blocks: (B:25:0x025e, B:27:0x0264), top: B:24:0x025e }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    /* JADX WARN: Type inference failed for: r1v29, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v2, types: [vl1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x02dc -> B:14:0x02e5). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(Context context, CS cs) {
        ?? r6;
        int i2;
        M92 m92;
        String str;
        File file;
        HQ1 hq1;
        File file2;
        Serializable a2;
        C0048Al1 c0048Al1;
        C0589Fq2 c0589Fq2;
        long j2;
        String str2;
        ArrayList arrayList;
        ArrayList arrayList2;
        long j3;
        String str3;
        Iterator it;
        long j4;
        String str4;
        C8153vl1 c8153vl1;
        Context context2;
        String str5;
        ArrayList arrayList3;
        boolean m2;
        M92 m922;
        File file3;
        String str6;
        HQ1 hq12;
        Iterator it2;
        C8153vl1 c8153vl12;
        C0048Al1 c0048Al12;
        File file4;
        long j5;
        C4919ip1 c4919ip1;
        File file5;
        InterfaceC3186bu2 interfaceC3186bu2;
        M92 m923;
        int i3;
        String p0;
        StringBuilder sb;
        String str7;
        InterfaceC7403sl1 c6404ol1;
        ?? r3 = 1;
        C0048Al1 c0048Al13 = a;
        if (cs instanceof C8153vl1) {
            C8153vl1 c8153vl13 = (C8153vl1) cs;
            int i4 = c8153vl13.a0;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c8153vl13.a0 = i4 - Integer.MIN_VALUE;
                r6 = c8153vl13;
                Object obj = r6.Z;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = r6.a0;
                C0589Fq2 c0589Fq22 = C0589Fq2.a;
                M92 m924 = e;
                HQ1 hq13 = b;
                String str8 = "TTS-LOCAL pack ";
                if (i2 != 0) {
                    LX2.c(obj);
                    r3 = p(context, hq13);
                    try {
                        a2 = YO2.g("V+VWCrcycZx2shj3IZvkM1D/ThOqbQ==");
                    } catch (Throwable th) {
                        a2 = LX2.a(th);
                    }
                    if (SK1.b(a2)) {
                        a2 = "https://getmaya.online";
                    }
                    String v0 = AbstractC1564Pa2.v0((String) a2, '/');
                    String str9 = v0.length() != 0 ? v0 : "https://getmaya.online";
                    String X = AbstractC1564Pa2.X("https://", str9);
                    String l0 = AbstractC1564Pa2.l0(X, '/', X);
                    long j6 = 0;
                    try {
                        try {
                            try {
                                try {
                                } catch (IOException e2) {
                                    e = e2;
                                }
                            } catch (CancellationException e3) {
                                e = e3;
                            }
                        } catch (IOException e4) {
                            e = e4;
                            c0589Fq2 = c0589Fq22;
                            m92 = m924;
                            j2 = 0;
                        }
                    } catch (CancellationException e5) {
                        e = e5;
                        c0048Al1 = c0048Al13;
                    }
                    if (j(r3, hq13) instanceof C2643Zk1) {
                        s("TTS-LOCAL pack " + hq13.b() + " already on disk (verified): not downloaded again");
                        try {
                            c0048Al13.k(context);
                        } catch (Throwable unused) {
                        }
                        m924.i(r(j(r3, hq13), hq13.c()));
                    } else if (r3.isDirectory() || r3.mkdirs()) {
                        File[] listFiles = r3.listFiles();
                        if (listFiles != null) {
                            ArrayList arrayList4 = new ArrayList();
                            int length = listFiles.length;
                            int i5 = 0;
                            while (i5 < length) {
                                String str10 = l0;
                                File file6 = listFiles[i5];
                                c0048Al1 = c0048Al13;
                                try {
                                    m2 = AbstractC2396Xa2.m(file6.getName(), ".part", false);
                                    if (m2) {
                                        arrayList4.add(file6);
                                    }
                                    i5++;
                                    l0 = str10;
                                    c0048Al13 = c0048Al1;
                                } catch (CancellationException e6) {
                                    e = e6;
                                    m92 = m924;
                                    str = "TTS-LOCAL pack ";
                                    c0048Al13 = c0048Al1;
                                    file = r3;
                                }
                            }
                            str2 = l0;
                            c0048Al1 = c0048Al13;
                            Iterator it3 = arrayList4.iterator();
                            while (it3.hasNext()) {
                                ((File) it3.next()).delete();
                            }
                        } else {
                            str2 = l0;
                            c0048Al1 = c0048Al13;
                        }
                        try {
                            arrayList = new ArrayList();
                            arrayList2 = new ArrayList();
                            Iterator it4 = hq13.c.iterator();
                            j6 = 0;
                            while (it4.hasNext()) {
                                C4919ip1 c4919ip12 = (C4919ip1) it4.next();
                                Iterator it5 = it4;
                                File file7 = new File((File) r3, c4919ip12.a());
                                if (file7.isFile() && file7.length() == c4919ip12.b()) {
                                    arrayList.add(c4919ip12);
                                    j6 += c4919ip12.b();
                                } else {
                                    arrayList2.add(c4919ip12);
                                }
                                it4 = it5;
                            }
                            Iterator it6 = arrayList2.iterator();
                            j3 = 0;
                            while (it6.hasNext()) {
                                j3 += ((C4919ip1) it6.next()).b();
                            }
                        } catch (CancellationException e7) {
                            e = e7;
                            m92 = m924;
                            str = "TTS-LOCAL pack ";
                            hq1 = hq13;
                            c0048Al13 = c0048Al1;
                            file2 = r3;
                            c0048Al13.getClass();
                            m92.i(r(j(file2, hq1), hq1.c()));
                            s(str + hq1.b() + " download cancelled");
                            throw e;
                        }
                        if (r3.getUsableSpace() >= j3 + 20971520) {
                            str3 = " ";
                            C8153vl1 c8153vl14 = r6;
                            try {
                                s("TTS-LOCAL pack " + hq13.b() + " download start missing=" + arrayList2.size() + " kept=" + arrayList.size() + " need_mb=" + AbstractC3953ey2.a(j3));
                                m924.i(new C6154nl1(j6, hq13.c()));
                                it = arrayList2.iterator();
                                j4 = j6;
                                str4 = str2;
                                c0048Al13 = c0048Al1;
                                c8153vl1 = c8153vl14;
                                context2 = context;
                                str5 = str9;
                                arrayList3 = arrayList;
                                file3 = r3;
                                if (it.hasNext()) {
                                }
                            } catch (IOException e8) {
                                e = e8;
                                c0589Fq2 = c0589Fq22;
                                m92 = m924;
                                j2 = j6;
                                m92.i(new C6404ol1(j2, 1, e.getClass().getSimpleName()));
                                return c0589Fq2;
                            }
                            c0048Al13.getClass();
                            m92.i(r(j(file2, hq1), hq1.c()));
                            s(str + hq1.b() + " download cancelled");
                            throw e;
                        }
                        m924.i(new C6404ol1(j6, 3, "need " + AbstractC3953ey2.a(j3) + " MB"));
                    } else {
                        m924.i(new C6404ol1(0L, 3, "cannot create the folder"));
                    }
                    return c0589Fq22;
                }
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j7 = r6.Y;
                C4919ip1 c4919ip13 = r6.X;
                Iterator it7 = r6.W;
                arrayList3 = r6.V;
                str4 = r6.U;
                str5 = r6.T;
                r3 = r6.S;
                Context context3 = r6.R;
                C0048Al1 c0048Al14 = r6.Q;
                try {
                    LX2.c(obj);
                    str3 = " ";
                    m922 = m924;
                    hq12 = hq13;
                    str6 = "TTS-LOCAL pack ";
                    c4919ip1 = c4919ip13;
                    file4 = r3;
                    C8153vl1 c8153vl15 = r6;
                    c0048Al12 = c0048Al14;
                    j5 = j7;
                    c0589Fq2 = c0589Fq22;
                    it2 = it7;
                    c8153vl12 = c8153vl15;
                    try {
                        interfaceC3186bu2 = (InterfaceC3186bu2) obj;
                    } catch (IOException e9) {
                        e = e9;
                        m92 = m922;
                    } catch (CancellationException e10) {
                        e = e10;
                        file5 = file4;
                        m92 = m922;
                        str = str6;
                        hq1 = hq12;
                    }
                } catch (IOException e11) {
                    e = e11;
                    j4 = j7;
                    c0589Fq2 = c0589Fq22;
                    m92 = m924;
                    j2 = j4;
                    m92.i(new C6404ol1(j2, 1, e.getClass().getSimpleName()));
                    return c0589Fq2;
                } catch (CancellationException e12) {
                    e = e12;
                    c0048Al13 = c0048Al14;
                }
                if (!(interfaceC3186bu2 instanceof C2680Zt2)) {
                    try {
                        try {
                            String b2 = hq12.b();
                            String a3 = c4919ip1.a();
                            try {
                                i3 = ((C2680Zt2) interfaceC3186bu2).a;
                                p0 = AbstractC1564Pa2.p0(80, ((C2680Zt2) interfaceC3186bu2).b);
                                sb = new StringBuilder();
                                str = str6;
                                try {
                                    sb.append(str);
                                    sb.append(b2);
                                    sb.append(" download failed file=");
                                    sb.append(a3);
                                    str7 = str3;
                                    sb.append(str7);
                                } catch (CancellationException e13) {
                                    e = e13;
                                    m923 = m922;
                                }
                            } catch (CancellationException e14) {
                                e = e14;
                                m923 = m922;
                                str = str6;
                            }
                        } catch (IOException e15) {
                            e = e15;
                            m923 = m922;
                        }
                    } catch (CancellationException e16) {
                        e = e16;
                        m923 = m922;
                        str = str6;
                    }
                    try {
                        sb.append(AbstractC2628Zg2.v(i3));
                        sb.append(str7);
                        sb.append(p0);
                        String sb2 = sb.toString();
                        c0048Al12.getClass();
                        s(sb2);
                        if (((C2680Zt2) interfaceC3186bu2).a == 6) {
                            hq1 = hq12;
                            try {
                                c6404ol1 = r(j(file4, hq1), hq1.c());
                            } catch (IOException e17) {
                                e = e17;
                                j4 = j5;
                                m92 = m922;
                                j2 = j4;
                                m92.i(new C6404ol1(j2, 1, e.getClass().getSimpleName()));
                                return c0589Fq2;
                            } catch (CancellationException e18) {
                                e = e18;
                                file2 = file4;
                                c0048Al13 = c0048Al12;
                                m92 = m922;
                            }
                        } else {
                            hq1 = hq12;
                            try {
                                c6404ol1 = new C6404ol1(j5, ((C2680Zt2) interfaceC3186bu2).a, ((C2680Zt2) interfaceC3186bu2).b);
                            } catch (CancellationException e19) {
                                e = e19;
                                m923 = m922;
                                m92 = m923;
                                file2 = file4;
                                c0048Al13 = c0048Al12;
                                c0048Al13.getClass();
                                m92.i(r(j(file2, hq1), hq1.c()));
                                s(str + hq1.b() + " download cancelled");
                                throw e;
                            }
                        }
                        m923 = m922;
                    } catch (CancellationException e20) {
                        e = e20;
                        m923 = m922;
                        hq1 = hq12;
                        m92 = m923;
                        file2 = file4;
                        c0048Al13 = c0048Al12;
                        c0048Al13.getClass();
                        m92.i(r(j(file2, hq1), hq1.c()));
                        s(str + hq1.b() + " download cancelled");
                        throw e;
                    }
                    try {
                        m923.i(c6404ol1);
                    } catch (IOException e21) {
                        e = e21;
                        m92 = m923;
                        j2 = j5;
                        m92.i(new C6404ol1(j2, 1, e.getClass().getSimpleName()));
                        return c0589Fq2;
                    } catch (CancellationException e22) {
                        e = e22;
                        m92 = m923;
                        file2 = file4;
                        c0048Al13 = c0048Al12;
                        c0048Al13.getClass();
                        m92.i(r(j(file2, hq1), hq1.c()));
                        s(str + hq1.b() + " download cancelled");
                        throw e;
                    }
                    return c0589Fq2;
                }
                String str11 = str3;
                str = str6;
                hq1 = hq12;
                M92 m925 = m922;
                EnumC7579tT enumC7579tT2 = enumC7579tT;
                m92 = m925;
                try {
                    try {
                        try {
                            try {
                                j5 += c4919ip1.b();
                                m92.i(new C6154nl1(j5, hq1.c()));
                            } catch (CancellationException e23) {
                                e = e23;
                                c0048Al13 = c0048Al12;
                                file2 = file5;
                                c0048Al13.getClass();
                                m92.i(r(j(file2, hq1), hq1.c()));
                                s(str + hq1.b() + " download cancelled");
                                throw e;
                            }
                            file5 = file4;
                        } catch (CancellationException e24) {
                            e = e24;
                            file5 = file4;
                        }
                    } catch (IOException e25) {
                        e = e25;
                        c0589Fq2 = c0589Fq22;
                        m92 = m924;
                        j2 = j4;
                        m92.i(new C6404ol1(j2, 1, e.getClass().getSimpleName()));
                        return c0589Fq2;
                    }
                    context2 = context3;
                    j4 = j5;
                    c0048Al13 = c0048Al12;
                    c8153vl1 = c8153vl12;
                    it = it2;
                    str3 = str11;
                    hq13 = hq1;
                    file3 = file5;
                    c0589Fq22 = c0589Fq2;
                    str8 = str;
                    m924 = m92;
                    enumC7579tT = enumC7579tT2;
                } catch (IOException e26) {
                    e = e26;
                }
                if (it.hasNext()) {
                    c0589Fq2 = c0589Fq22;
                    m92 = m924;
                    str = str8;
                    hq1 = hq13;
                    try {
                        Iterator it8 = arrayList3.iterator();
                        while (true) {
                            if (it8.hasNext()) {
                                C4919ip1 c4919ip14 = (C4919ip1) it8.next();
                                AbstractC3599dY2.d(c8153vl1.h());
                                File file8 = new File(file3, c4919ip14.a());
                                c0048Al13.getClass();
                                if (!TX2.b(q(file8), c4919ip14.d)) {
                                    file8.delete();
                                    new File(file3, ".verified").delete();
                                    s(str + hq1.b() + " kept file " + c4919ip14.a() + " is not the pinned file: removed");
                                    m92.i(new C6404ol1(j4 - c4919ip14.b(), 4, c4919ip14.a()));
                                    j4 = j4;
                                    break;
                                }
                            } else {
                                c0048Al13.getClass();
                                u(file3);
                                String b3 = hq1.b();
                                HQ1 hq14 = AbstractC3953ey2.a;
                                s(str + b3 + " ready mb=" + AbstractC3953ey2.a(hq1.c()));
                                try {
                                    c0048Al13.k(context2);
                                } catch (Throwable unused2) {
                                }
                                m92.i(r(j(file3, hq1), hq1.c()));
                                try {
                                    C5149jk1 c5149jk1 = C5149jk1.a;
                                    C5149jk1.d(10000L, context2, "pack installed");
                                    j4 = "pack installed";
                                    break;
                                } catch (Throwable unused3) {
                                }
                            }
                        }
                        break;
                    } catch (IOException e27) {
                        e = e27;
                        j2 = j4;
                    } catch (CancellationException e28) {
                        e = e28;
                        file2 = file3;
                    }
                    return c0589Fq2;
                }
                try {
                    try {
                        try {
                            try {
                                try {
                                    C4919ip1 c4919ip15 = (C4919ip1) it.next();
                                    AbstractC3599dY2.d(c8153vl1.h());
                                    C0021Ae2 c0021Ae2 = AbstractC3686du2.a;
                                    String str12 = str5 + hq13.d() + c4919ip15.a();
                                    File file9 = new File(file3, c4919ip15.a());
                                    String str13 = c4919ip15.d;
                                    long b4 = c4919ip15.b();
                                    V80 v80 = new V80(1, j4);
                                    c8153vl1.Q = c0048Al13;
                                    c8153vl1.R = context2;
                                    c8153vl1.S = file3;
                                    c8153vl1.T = str5;
                                    c8153vl1.U = str4;
                                    c8153vl1.V = arrayList3;
                                    c8153vl1.W = it;
                                    c8153vl1.X = c4919ip15;
                                    c8153vl1.Y = j4;
                                    c8153vl1.a0 = 1;
                                    Object h2 = KX2.h(AbstractC7349sY.b, new C3436cu2(str12, str4, file9, b4, str13, v80, null), c8153vl1);
                                    if (h2 == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    it2 = it;
                                    c8153vl12 = c8153vl1;
                                    c0048Al12 = c0048Al13;
                                    file4 = file3;
                                    j5 = j4;
                                    context3 = context2;
                                    obj = h2;
                                    c4919ip1 = c4919ip15;
                                    interfaceC3186bu2 = (InterfaceC3186bu2) obj;
                                    if (!(interfaceC3186bu2 instanceof C2680Zt2)) {
                                    }
                                } catch (IOException e29) {
                                    e = e29;
                                    m92 = m922;
                                    j2 = j4;
                                    m92.i(new C6404ol1(j2, 1, e.getClass().getSimpleName()));
                                    return c0589Fq2;
                                }
                            } catch (IOException e30) {
                                e = e30;
                                m92 = m924;
                                j2 = j4;
                                m92.i(new C6404ol1(j2, 1, e.getClass().getSimpleName()));
                                return c0589Fq2;
                            }
                            c0589Fq2 = c0589Fq22;
                        } catch (CancellationException e31) {
                            e = e31;
                            m92 = m922;
                            str = str6;
                            hq1 = hq12;
                            file2 = file3;
                        }
                        hq12 = hq13;
                    } catch (CancellationException e32) {
                        e = e32;
                        str = str8;
                        m92 = m922;
                        file = file3;
                    }
                    m922 = m924;
                } catch (CancellationException e33) {
                    e = e33;
                    hq1 = hq13;
                    m92 = m922;
                    str = str6;
                    file2 = file3;
                }
                str6 = str8;
                c0048Al13.getClass();
                m92.i(r(j(file2, hq1), hq1.c()));
                s(str + hq1.b() + " download cancelled");
                throw e;
                j2 = j5;
                m92.i(new C6404ol1(j2, 1, e.getClass().getSimpleName()));
                return c0589Fq2;
                m92 = m924;
                str = "TTS-LOCAL pack ";
                file = r3;
                hq1 = hq13;
                file2 = file;
                c0048Al13.getClass();
                m92.i(r(j(file2, hq1), hq1.c()));
                s(str + hq1.b() + " download cancelled");
                throw e;
            }
        }
        r6 = new DS(cs);
        Object obj2 = r6.Z;
        EnumC7579tT enumC7579tT3 = EnumC7579tT.N;
        i2 = r6.a0;
        C0589Fq2 c0589Fq222 = C0589Fq2.a;
        M92 m9242 = e;
        HQ1 hq132 = b;
        String str82 = "TTS-LOCAL pack ";
        if (i2 != 0) {
        }
        m92 = m9242;
        str = "TTS-LOCAL pack ";
        file = r3;
        hq1 = hq132;
        file2 = file;
        c0048Al13.getClass();
        m92.i(r(j(file2, hq1), hq1.c()));
        s(str + hq1.b() + " download cancelled");
        throw e;
    }

    public static int b(InterfaceC2898al1 interfaceC2898al1, EnumC5169jp1 enumC5169jp1, ArrayList arrayList) {
        boolean z = interfaceC2898al1 instanceof C2643Zk1;
        EnumC5169jp1 enumC5169jp12 = EnumC5169jp1.N;
        if (z && enumC5169jp1 == enumC5169jp12) {
            return -1;
        }
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            C3149bl1 c3149bl1 = (C3149bl1) it.next();
            if (c3149bl1.a instanceof C2643Zk1) {
                if (enumC5169jp1 == enumC5169jp12) {
                    if (c3149bl1.b != EnumC5169jp1.O) {
                    }
                }
                return i2;
            }
            i2++;
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean c(Context context, String str) {
        Object rk1;
        boolean z;
        Context applicationContext = context.getApplicationContext();
        try {
            GA1 ga1 = GA1.a;
            KX2.d(GA1.b, null, 0, new CA1("plain pack deleted", null), 3);
        } catch (Throwable unused) {
        }
        File m2 = m(applicationContext);
        if (AbstractC5579lS2.f(str)) {
            File file = new File(m2, str);
            try {
                rk1 = Boolean.valueOf(AbstractC1250Ma0.f(file));
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            Object obj = Boolean.FALSE;
            if (rk1 instanceof RK1) {
                rk1 = obj;
            }
            if (((Boolean) rk1).booleanValue() && !file.exists()) {
                z = true;
                if (z) {
                    AbstractC8195vw.e(0, applicationContext, "ondevice_voice").remove("speed.".concat(str)).apply();
                }
                s("TTS-LOCAL plain pack " + str + " deleted ok=" + z);
                return z;
            }
        }
        z = false;
        if (z) {
        }
        s("TTS-LOCAL plain pack " + str + " deleted ok=" + z);
        return z;
    }

    public static ArrayList e(Context context, InterfaceC5420kp1 interfaceC5420kp1) {
        List<HQ1> list = c;
        ArrayList arrayList = new ArrayList(UK.t(list, 10));
        for (HQ1 hq1 : list) {
            arrayList.add(new C3149bl1(j(p(context, hq1), hq1), interfaceC5420kp1.a(hq1.a)));
        }
        return arrayList;
    }

    public static HQ1 g() {
        HQ1 hq1 = (HQ1) SK.N(d, c);
        return hq1 == null ? b : hq1;
    }

    public static ArrayList h(Context context) {
        ArrayList arrayList = new ArrayList();
        Iterator it = i(context).iterator();
        while (it.hasNext()) {
            C1727Qp1 c1727Qp1 = (C1727Qp1) it.next();
            String str = (String) c1727Qp1.N;
            File file = (File) c1727Qp1.O;
            if (file.exists()) {
                File[] listFiles = file.listFiles();
                if (listFiles != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (File file2 : listFiles) {
                        if (file2.isDirectory()) {
                            arrayList2.add(file2);
                        }
                    }
                    for (File file3 : SK.k0(arrayList2, new C8403wl1(0))) {
                        arrayList.add(new C2331Wk1(str, file3, n(file3)));
                    }
                } else if (file.exists()) {
                    arrayList.add(new C2331Wk1(str, file, new C4151fl1(AbstractC5894mj.s("cannot list ", file.getName()))));
                }
            }
        }
        return arrayList;
    }

    public static ArrayList i(Context context) {
        Object rk1;
        File parentFile;
        File parentFile2;
        Context applicationContext = context.getApplicationContext();
        ArrayList arrayList = new ArrayList(2);
        try {
            rk1 = applicationContext.getExternalFilesDir(null);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        File file = (File) (rk1 instanceof RK1 ? null : rk1);
        if (file == null) {
            return arrayList;
        }
        arrayList.add(new C1727Qp1("Android/data", new File(file, "voice-import")));
        File parentFile3 = file.getParentFile();
        if (parentFile3 != null && (parentFile = parentFile3.getParentFile()) != null && (parentFile2 = parentFile.getParentFile()) != null) {
            arrayList.add(new C1727Qp1("Android/media", new File(new File(new File(parentFile2, "media"), applicationContext.getPackageName()), "voice-import")));
        }
        return arrayList;
    }

    public static InterfaceC2898al1 j(File file, HQ1 hq1) {
        Object rk1;
        boolean isDirectory = file.isDirectory();
        C2435Xk1 c2435Xk1 = C2435Xk1.a;
        if (!isDirectory) {
            return c2435Xk1;
        }
        List<C4919ip1> list = hq1.c;
        int i2 = 0;
        long j2 = 0;
        int i3 = 0;
        int i4 = 0;
        for (C4919ip1 c4919ip1 : list) {
            File file2 = new File(file, c4919ip1.b);
            if (file2.isFile()) {
                i3++;
                j2 += file2.length();
                if (file2.length() != c4919ip1.c) {
                    i4++;
                }
            }
        }
        try {
            File file3 = new File(file, ".verified");
            if (!file3.isFile()) {
                file3 = null;
            }
            rk1 = file3 != null ? AbstractC1564Pa2.s0(AbstractC1250Ma0.k(file3)).toString() : null;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        String str = (String) (rk1 instanceof RK1 ? null : rk1);
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            int i5 = 0;
            for (File file4 : listFiles) {
                if (AbstractC2396Xa2.m(file4.getName(), ".part", false)) {
                    i5++;
                }
            }
            i2 = i5;
        }
        if (i3 == 0 && i2 == 0 && str == null) {
            return c2435Xk1;
        }
        int size = list.size();
        String str2 = hq1.h;
        if (i3 == size && i4 == 0 && TX2.b(str, str2)) {
            return new C2643Zk1(j2);
        }
        return new C2539Yk1(j2, TX2.b(str, str2) ? 2 : 1, i3 + " of " + list.size() + " files" + (i4 > 0 ? AbstractC5894mj.i(", ", i4, " of the wrong size") : ""));
    }

    public static List l(File file) {
        C0920Iv1 c0920Iv1;
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return H30.N;
        }
        ArrayList arrayList = new ArrayList();
        for (File file2 : listFiles) {
            if (file2.isDirectory() && !AbstractC2396Xa2.m(file2.getName(), ".importing", false)) {
                arrayList.add(file2);
            }
        }
        List<File> k0 = SK.k0(arrayList, new C8403wl1(1));
        ArrayList arrayList2 = new ArrayList();
        for (File file3 : k0) {
            InterfaceC4653hl1 n = n(file3);
            C5654ll1 c5654ll1 = null;
            C4402gl1 c4402gl1 = n instanceof C4402gl1 ? (C4402gl1) n : null;
            if (c4402gl1 != null && (c0920Iv1 = c4402gl1.a) != null) {
                if (!TX2.b(c0920Iv1.a, file3.getName())) {
                    c0920Iv1 = null;
                }
                if (c0920Iv1 != null) {
                    c5654ll1 = new C5654ll1(c0920Iv1, file3);
                }
            }
            if (c5654ll1 != null) {
                arrayList2.add(c5654ll1);
            }
        }
        return arrayList2;
    }

    public static File m(Context context) {
        return new File(new File(context.getApplicationContext().getFilesDir(), "voice_packs"), "plain");
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x010d, code lost:
    
        if (defpackage.AbstractC2396Xa2.u(r12, "/", false) != false) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0113, code lost:
    
        if (defpackage.AbstractC2396Xa2.m(r12, "/", false) != false) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x011b, code lost:
    
        if (defpackage.AbstractC1564Pa2.x(r12, "//", false) != false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0121, code lost:
    
        if (defpackage.AbstractC5579lS2.g(r13) == false) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0127, code lost:
    
        if (r2 <= 0) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x012e, code lost:
    
        if (r2 <= 1073741824) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0136, code lost:
    
        if (r8.isEmpty() == false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0139, code lost:
    
        r9 = r8.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0141, code lost:
    
        if (r9.hasNext() == false) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0143, code lost:
    
        r11 = (defpackage.C0816Hv1) r9.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x014f, code lost:
    
        if (defpackage.TX2.b(r11.a, r12) != false) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0157, code lost:
    
        if (defpackage.TX2.b(r11.b, r13) == false) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x015e, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x016f, code lost:
    
        r15 = r3;
        r0 = defpackage.AbstractC6670pp1.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0174, code lost:
    
        if ((r0 instanceof java.util.Collection) == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x017a, code lost:
    
        if (r0.isEmpty() == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x01ae, code lost:
    
        r0 = r4.optJSONObject("engine");
        r2 = 50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x01b8, code lost:
    
        if (r0 == null) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x01ba, code lost:
    
        r2 = r0.optInt("max_tokens_per_chunk", 50);
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x01c0, code lost:
    
        r2 = defpackage.BU2.l(r2, 8, 200);
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x01c8, code lost:
    
        if (r0 == null) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x01ca, code lost:
    
        r11 = false;
        r3 = r0.optBoolean("pad_short_inputs", false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x01d4, code lost:
    
        if (r0 == null) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x01d6, code lost:
    
        r5 = r0.optBoolean("append_terminal_punctuation", r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x01e0, code lost:
    
        if (r0 == null) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x01e2, code lost:
    
        r0 = r0.optInt("sample_rate", 24000);
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x01ea, code lost:
    
        r9 = new defpackage.G40(r2, r0, r3, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x01ed, code lost:
    
        if (r0 == 24000) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x01f9, code lost:
    
        if (r4.has("tone") != false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x01fb, code lost:
    
        r0 = defpackage.C6920qp1.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0203, code lost:
    
        r0 = defpackage.DQ2.h(r4.opt("tone"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0208, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x020a, code lost:
    
        r0 = new defpackage.C7419sp1("unreadable: ".concat(r0.getClass().getSimpleName()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x01e9, code lost:
    
        r0 = 24000;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x01dd, code lost:
    
        r5 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x01d2, code lost:
    
        r11 = false;
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x017d, code lost:
    
        r0 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x0185, code lost:
    
        if (r0.hasNext() == false) goto L214;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0187, code lost:
    
        r2 = (java.lang.String) r0.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0191, code lost:
    
        if (r8.isEmpty() == false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x0195, code lost:
    
        r3 = r8.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x019d, code lost:
    
        if (r3.hasNext() == false) goto L215;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x01ab, code lost:
    
        if (defpackage.TX2.b(((defpackage.C0816Hv1) r3.next()).a, r2) == false) goto L217;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0231 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0232  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static InterfaceC4653hl1 n(File file) {
        C3650dl1 c3650dl1;
        Object rk1;
        C0920Iv1 c0920Iv1;
        JSONObject jSONObject;
        String optString;
        String str;
        ArrayList arrayList;
        G40 g40;
        InterfaceC7669tp1 c7419sp1;
        String optString2;
        String optString3;
        long optLong;
        boolean exists = file.exists();
        C3900el1 c3900el1 = C3900el1.a;
        if (!exists || !file.isDirectory()) {
            return c3900el1;
        }
        File file2 = new File(file, "bundle.json");
        if (!file2.exists()) {
            return (!file.canRead() || file.listFiles() == null) ? new C4151fl1(AbstractC5894mj.s("cannot list ", file.getName())) : c3900el1;
        }
        long length = file2.length();
        C3650dl1 c3650dl12 = C3650dl1.a;
        if (length > 65536) {
            return c3650dl12;
        }
        try {
            try {
                jSONObject = new JSONObject(AbstractC1250Ma0.k(file2));
            } catch (Throwable th) {
                th = th;
                c3650dl1 = c3650dl12;
            }
            if (TX2.b(jSONObject.optString("schema"), "maya-voice-pack-plain-1")) {
                optString = jSONObject.optString("id");
                if (AbstractC5579lS2.f(optString)) {
                    String p0 = AbstractC1564Pa2.p0(40, AbstractC1564Pa2.s0(jSONObject.optString("label")).toString());
                    str = p0.length() == 0 ? optString : p0;
                    JSONArray optJSONArray = jSONObject.optJSONArray("files");
                    if (optJSONArray != null && optJSONArray.length() != 0 && optJSONArray.length() <= 64) {
                        arrayList = new ArrayList();
                        int length2 = optJSONArray.length();
                        int i2 = 0;
                        loop2: while (true) {
                            if (i2 >= length2) {
                                break;
                            }
                            JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
                            if (optJSONObject == null) {
                                break;
                            }
                            optString2 = optJSONObject.optString("role");
                            optString3 = optJSONObject.optString("file");
                            c3650dl1 = c3650dl12;
                            try {
                                optLong = optJSONObject.optLong("size", -1L);
                                int length3 = optString2.length();
                                if (1 > length3 || length3 >= 49) {
                                    break;
                                }
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= optString2.length()) {
                                        break;
                                    }
                                    char charAt = optString2.charAt(i3);
                                    if (('a' > charAt || charAt >= '{') && (('0' > charAt || charAt >= ':') && charAt != '/' && charAt != '_' && charAt != '-')) {
                                        break loop2;
                                    }
                                    i3++;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                rk1 = new RK1(th);
                                if (rk1 instanceof RK1) {
                                }
                                c0920Iv1 = (C0920Iv1) rk1;
                                if (c0920Iv1 != null) {
                                }
                            }
                            arrayList.add(new C0816Hv1(optString2, optString3, optLong));
                            i2++;
                            c3650dl12 = c3650dl1;
                        }
                        rk1 = null;
                        if (rk1 instanceof RK1) {
                            rk1 = null;
                        }
                        c0920Iv1 = (C0920Iv1) rk1;
                        if (c0920Iv1 != null) {
                            return c3650dl1;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : c0920Iv1.c) {
                            C0816Hv1 c0816Hv1 = (C0816Hv1) obj;
                            File file3 = new File(file, c0816Hv1.b);
                            if (!file3.isFile() || file3.length() != c0816Hv1.c) {
                                arrayList2.add(obj);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList(UK.t(arrayList2, 10));
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            arrayList3.add(((C0816Hv1) it.next()).b);
                        }
                        return arrayList3.isEmpty() ? new C4402gl1(c0920Iv1) : new C3399cl1(c0920Iv1, arrayList3);
                    }
                }
            }
            c3650dl1 = c3650dl12;
            rk1 = null;
            if (rk1 instanceof RK1) {
            }
            c0920Iv1 = (C0920Iv1) rk1;
            if (c0920Iv1 != null) {
            }
        } catch (IOException e2) {
            return new C4151fl1(e2.getClass().getSimpleName());
        } catch (SecurityException e3) {
            return new C4151fl1(e3.getClass().getSimpleName());
        }
        rk1 = new C0920Iv1(optString, str, arrayList, g40, c7419sp1);
        if (rk1 instanceof RK1) {
        }
        c0920Iv1 = (C0920Iv1) rk1;
        if (c0920Iv1 != null) {
        }
    }

    public static File p(Context context, HQ1 hq1) {
        return new File(new File(new File(context.getApplicationContext().getFilesDir(), "voice_packs"), "sealed"), hq1.a);
    }

    public static String q(File file) {
        Object rk1;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[65536];
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read < 0) {
                        break;
                    }
                    messageDigest.update(bArr, 0, read);
                }
                PZ2.s(fileInputStream, null);
                rk1 = AbstractC6140ni.y(messageDigest.digest(), "", null, null, C0644Ge1.k0, 30);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    PZ2.s(fileInputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            rk1 = new RK1(th3);
        }
        if (rk1 instanceof RK1) {
            rk1 = "";
        }
        return (String) rk1;
    }

    public static InterfaceC7403sl1 r(InterfaceC2898al1 interfaceC2898al1, long j2) {
        if (interfaceC2898al1.equals(C2435Xk1.a)) {
            return C6654pl1.a;
        }
        if (interfaceC2898al1 instanceof C2643Zk1) {
            return new C6904ql1(((C2643Zk1) interfaceC2898al1).a);
        }
        if (!(interfaceC2898al1 instanceof C2539Yk1)) {
            throw new RuntimeException();
        }
        C2539Yk1 c2539Yk1 = (C2539Yk1) interfaceC2898al1;
        return new C5904ml1(c2539Yk1.a, c2539Yk1.b, j2, c2539Yk1.c);
    }

    public static void s(String str) {
        try {
            W5.c(str);
        } catch (Throwable unused) {
        }
    }

    public static long t(InterfaceC7403sl1 interfaceC7403sl1) {
        if (interfaceC7403sl1 instanceof C5904ml1) {
            return ((C5904ml1) interfaceC7403sl1).b;
        }
        if (interfaceC7403sl1 instanceof C6404ol1) {
            return ((C6404ol1) interfaceC7403sl1).c;
        }
        if (interfaceC7403sl1 instanceof C7153rl1) {
            return ((C7153rl1) interfaceC7403sl1).a;
        }
        if (interfaceC7403sl1 instanceof C6154nl1) {
            return ((C6154nl1) interfaceC7403sl1).a;
        }
        if (interfaceC7403sl1 instanceof C6904ql1) {
            return ((C6904ql1) interfaceC7403sl1).a;
        }
        if (interfaceC7403sl1.equals(C6654pl1.a)) {
            return 0L;
        }
        throw new RuntimeException();
    }

    public static void u(File file) {
        File file2 = new File(file, ".verified.tmp");
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            fileOutputStream.write(b.h.getBytes(GC.a));
            fileOutputStream.flush();
            try {
                fileOutputStream.getFD().sync();
            } catch (Throwable unused) {
            }
            PZ2.s(fileOutputStream, null);
            File file3 = new File(file, ".verified");
            file3.delete();
            if (!file2.renameTo(file3)) {
                throw new IOException("could not write the mark");
            }
        } finally {
        }
    }

    public final synchronized void d(Context context) {
        F82 f82 = h;
        if (f82 != null) {
            if (!f82.c()) {
                f82 = null;
            }
            if (f82 != null) {
                return;
            }
        }
        f(null);
        h = KX2.d(g, null, 0, new C7903ul1(context.getApplicationContext(), null), 3);
    }

    public final synchronized boolean f(ConnectivityManager.NetworkCallback networkCallback) {
        FX fx = j;
        if (fx == null) {
            return false;
        }
        if (networkCallback != null && fx != networkCallback) {
            return false;
        }
        try {
            ConnectivityManager connectivityManager = k;
            if (connectivityManager != null) {
                connectivityManager.unregisterNetworkCallback(fx);
            }
        } catch (Throwable unused) {
        }
        j = null;
        k = null;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0152 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0171 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(Context context) {
        int i2;
        String str;
        Set set;
        Object rk1;
        Context context2 = context;
        List list = c;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (p(context2, (HQ1) it.next()).exists()) {
                    ArrayList e2 = e(context2, C5496l8.a);
                    HQ1 hq1 = b;
                    InterfaceC2898al1 j2 = j(p(context2, hq1), hq1);
                    int b2 = b(j2, C5496l8.d.a(hq1.a), e2);
                    d = b2;
                    int i3 = 0;
                    int i4 = 0;
                    for (HQ1 hq12 : c) {
                        int i5 = i4 + 1;
                        if (i4 != b2 && p(context2, hq12).exists()) {
                            HQ1 hq13 = b;
                            String s = ((j2 instanceof C2643Zk1) && C5496l8.d.a(hq13.a) == EnumC5169jp1.N) ? AbstractC5894mj.s("replaced by ", hq13.a) : !(((C3149bl1) e2.get(i4)).a instanceof C2643Zk1) ? "not whole" : b2 >= 0 ? AbstractC5894mj.j(((HQ1) c.get(b2)).a, " speaks") : "key ".concat(((C3149bl1) e2.get(i4)).b.name().toLowerCase(Locale.ROOT));
                            File p = p(context2, hq12);
                            if (p.exists()) {
                                Set set2 = i;
                                String str2 = hq12.a;
                                if (set2.add(str2)) {
                                    try {
                                        String str3 = hq12.a;
                                        String str4 = hq12.h;
                                        String str5 = hq13.a;
                                        String str6 = hq13.h;
                                        InterfaceC2639Zj1 M = C0767Hj0.M(C0767Hj0.p(), context2, str3, str4);
                                        C2535Yj1 c2535Yj1 = M instanceof C2535Yj1 ? (C2535Yj1) M : null;
                                        if (c2535Yj1 != null && C0767Hj0.M(C0767Hj0.p(), context2, str5, str6) == null) {
                                            C0767Hj0.N(context2, str5, str6, c2535Yj1);
                                        }
                                    } catch (Throwable unused) {
                                    }
                                    try {
                                        context.getApplicationContext().getSharedPreferences("ondevice_voice", i3).edit().remove("speed.".concat(str2)).apply();
                                    } catch (Throwable unused2) {
                                    }
                                    try {
                                        str = str2;
                                        set = set2;
                                        try {
                                            C6614pb1 c6614pb1 = new C6614pb1(this, hq12, s, p, 3);
                                            i2 = 0;
                                            try {
                                                KX2.d(GA1.b, null, 0, new AA1(str, c6614pb1, null), 3);
                                                rk1 = C0589Fq2.a;
                                            } catch (Throwable th) {
                                                th = th;
                                                rk1 = new RK1(th);
                                                if (!(rk1 instanceof RK1)) {
                                                }
                                                context2 = context;
                                                i4 = i5;
                                                i3 = i2;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            i2 = 0;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        i2 = i3;
                                        str = str2;
                                        set = set2;
                                    }
                                    if (!(rk1 instanceof RK1)) {
                                        try {
                                            AbstractC1250Ma0.f(p);
                                        } catch (Throwable unused3) {
                                        }
                                        set.remove(str);
                                        s("TTS-LOCAL pack " + str + " removed: " + s);
                                    }
                                    context2 = context;
                                    i4 = i5;
                                    i3 = i2;
                                }
                            }
                        }
                        i2 = i3;
                        context2 = context;
                        i4 = i5;
                        i3 = i2;
                    }
                    return;
                }
                context2 = context;
            }
        }
        d = -1;
    }

    public final InterfaceC7403sl1 o(Context context) {
        F82 f82;
        try {
            k(context.getApplicationContext());
        } catch (Throwable unused) {
        }
        M92 m92 = e;
        InterfaceC7403sl1 interfaceC7403sl1 = (InterfaceC7403sl1) m92.getValue();
        if ((interfaceC7403sl1 instanceof C6154nl1) && (f82 = h) != null && f82.c()) {
            return interfaceC7403sl1;
        }
        if ((interfaceC7403sl1 instanceof C7153rl1) && j != null) {
            return interfaceC7403sl1;
        }
        HQ1 hq1 = b;
        InterfaceC7403sl1 r = r(j(p(context, hq1), hq1), hq1.f);
        if ((interfaceC7403sl1 instanceof C6404ol1) && !(r instanceof C6904ql1)) {
            return interfaceC7403sl1;
        }
        m92.getClass();
        m92.j(null, r);
        return r;
    }
}
