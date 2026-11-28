package defpackage;

import com.getmaya.android.agentic.ondevice.PocketTtsNative;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* renamed from: Re1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1787Re1 {
    public static final Map a = CP0.f(new C1727Qp1("text", 0), new C1727Qp1("main", 1), new C1727Qp1("flow", 2), new C1727Qp1("decoder", 3));

    public static C7895uj1 a(I40 i40, String str) {
        try {
            i40.d.l(str);
        } catch (Throwable unused) {
        }
        return new C7895uj1(str);
    }

    public static C7395sj1 b(long j, int i, String str) {
        String nativeLastError = PocketTtsNative.nativeLastError(j);
        if (nativeLastError == null) {
            nativeLastError = "";
        }
        return new C7395sj1(AbstractC3637di0.l(str, i, " ", " ", AbstractC1564Pa2.p0(120, nativeLastError)));
    }

    public static InterfaceC1683Qe1 c(J40 j40) {
        InterfaceC8645xj1 c7395sj1;
        String load = PocketTtsNative.INSTANCE.load();
        if (load != null) {
            return new C1475Oe1(new C7645tj1(3, load));
        }
        long nativeNew = PocketTtsNative.nativeNew(2);
        if (nativeNew == 0) {
            return new C1475Oe1(new C7395sj1("no engine"));
        }
        try {
            if (j40 instanceof I40) {
                c7395sj1 = f(nativeNew, (I40) j40);
            } else {
                if (!(j40 instanceof H40)) {
                    throw new RuntimeException();
                }
                c7395sj1 = d(nativeNew, (H40) j40);
            }
            if (c7395sj1 == null) {
                G40 engine = j40.getEngine();
                int nativeConfigure = PocketTtsNative.nativeConfigure(nativeNew, 0.3f, -4.0f, -1, 1, 1, engine.a, engine.b, engine.c, 6);
                if (nativeConfigure != 0) {
                    c7395sj1 = b(nativeNew, nativeConfigure, "configure");
                } else {
                    int nativeReady = PocketTtsNative.nativeReady(nativeNew);
                    c7395sj1 = nativeReady != 0 ? b(nativeNew, nativeReady, "ready") : null;
                }
            }
        } catch (Throwable th) {
            c7395sj1 = new C7395sj1(th.getClass().getSimpleName());
        }
        if (c7395sj1 == null) {
            return new C1579Pe1(new C1371Ne1(nativeNew, j40.b(), j40.c()));
        }
        PocketTtsNative.nativeClose(nativeNew);
        return new C1475Oe1(c7395sj1);
    }

    public static InterfaceC8645xj1 d(long j, H40 h40) {
        for (String str : AbstractC6670pp1.a) {
            String e = e(h40, str);
            if (e == null) {
                return new C7895uj1(AbstractC5894mj.j(str, " is missing"));
            }
            int nativeGraphFromFile = PocketTtsNative.nativeGraphFromFile(j, ((Number) CP0.c(str, a)).intValue(), e);
            if (nativeGraphFromFile != 0) {
                return b(j, nativeGraphFromFile, str);
            }
        }
        String e2 = e(h40, "tokenizer");
        if (e2 == null) {
            return new C7895uj1("the tokenizer is missing");
        }
        int nativeTokenizerFromFile = PocketTtsNative.nativeTokenizerFromFile(j, e2);
        if (nativeTokenizerFromFile != 0) {
            return b(j, nativeTokenizerFromFile, "tokenizer");
        }
        for (String str2 : SK.j0(h40.a.f)) {
            String e3 = e(h40, "voice/" + str2);
            if (e3 == null) {
                return new C7895uj1(AbstractC1815Rl1.g("the ", str2, " voice is missing"));
            }
            int nativeVoiceFromFile = PocketTtsNative.nativeVoiceFromFile(j, str2, e3);
            if (nativeVoiceFromFile <= 0) {
                return b(j, nativeVoiceFromFile, "voice " + str2);
            }
        }
        return null;
    }

    public static final String e(H40 h40, String str) {
        Object obj;
        Iterator it = h40.a.c.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (TX2.b(((C0816Hv1) obj).a, str)) {
                break;
            }
        }
        C0816Hv1 c0816Hv1 = (C0816Hv1) obj;
        if (c0816Hv1 == null) {
            return null;
        }
        File file = new File(h40.b, c0816Hv1.b);
        if (!file.isFile()) {
            file = null;
        }
        if (file != null) {
            return file.getAbsolutePath();
        }
        return null;
    }

    public static InterfaceC8645xj1 f(long j, I40 i40) {
        if (!i40.b.isDirectory()) {
            return C8145vj1.a;
        }
        HQ1 hq1 = i40.a;
        String str = hq1.a;
        InterfaceC5420kp1 interfaceC5420kp1 = i40.c;
        byte[] b = interfaceC5420kp1.b(str);
        if (b == null) {
            return new C6896qj1(interfaceC5420kp1.a(hq1.a));
        }
        try {
            for (String str2 : AbstractC6670pp1.a) {
                InterfaceC8645xj1 g = g(j, i40, str2, b);
                if (g != null) {
                    return g;
                }
                int nativeGraphFromStage = PocketTtsNative.nativeGraphFromStage(j, ((Number) CP0.c(str2, a)).intValue());
                if (nativeGraphFromStage != 0) {
                    return b(j, nativeGraphFromStage, str2);
                }
            }
            InterfaceC8645xj1 g2 = g(j, i40, "tokenizer", b);
            if (g2 != null) {
                return g2;
            }
            int nativeTokenizerFromStage = PocketTtsNative.nativeTokenizerFromStage(j);
            if (nativeTokenizerFromStage != 0) {
                return b(j, nativeTokenizerFromStage, "tokenizer");
            }
            for (String str3 : SK.j0(hq1.g)) {
                InterfaceC8645xj1 g3 = g(j, i40, "voice/" + str3, b);
                if (g3 != null) {
                    return g3;
                }
                int nativeVoiceFromStage = PocketTtsNative.nativeVoiceFromStage(j, str3);
                if (nativeVoiceFromStage <= 0) {
                    return b(j, nativeVoiceFromStage, "voice " + str3);
                }
            }
            Arrays.fill(b, 0, b.length, (byte) 0);
            PocketTtsNative.nativeUnstage(j);
            return null;
        } finally {
            Arrays.fill(b, 0, b.length, (byte) 0);
            PocketTtsNative.nativeUnstage(j);
        }
    }

    public static InterfaceC8645xj1 g(long j, I40 i40, String str, byte[] bArr) {
        BufferedInputStream bufferedInputStream;
        Object rk1;
        MessageDigest messageDigest;
        FileInputStream fileInputStream;
        C4919ip1 a2 = i40.a.a(str);
        if (a2 == null) {
            return new C7895uj1(AbstractC1815Rl1.g("no ", str, " in the pack"));
        }
        File file = i40.b;
        String str2 = a2.b;
        File file2 = new File(file, str2);
        if (!file2.isFile()) {
            return a(i40, str2 + " is missing");
        }
        ByteBuffer nativeStage = PocketTtsNative.nativeStage(j, a2.e);
        if (nativeStage == null) {
            return new C7395sj1("no memory for ".concat(str));
        }
        BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file2), 65536);
        try {
            bufferedInputStream = bufferedInputStream2;
            try {
                InterfaceC4669hp1 f = AbstractC7062rO2.f(bufferedInputStream2, bArr, i40.a.a + "/" + str, a2.e, new N2(nativeStage, 18));
                PZ2.s(bufferedInputStream, null);
                if ((f instanceof C4418gp1) && nativeStage.remaining() == 0) {
                    return null;
                }
                PocketTtsNative.nativeUnstage(j);
                C4167fp1 c4167fp1 = f instanceof C4167fp1 ? (C4167fp1) f : null;
                if (c4167fp1 == null) {
                    return a(i40, str2 + " is short");
                }
                int i = c4167fp1.a;
                int C = AbstractC8195vw.C(i);
                String str3 = c4167fp1.b;
                switch (C) {
                    case 0:
                    case 1:
                    case 2:
                    case 4:
                    case 6:
                        StringBuilder i2 = AbstractC1815Rl1.i(str2, ": ");
                        i2.append(AbstractC1815Rl1.p(i));
                        i2.append(" ");
                        i2.append(str3);
                        return a(i40, i2.toString());
                    case 3:
                        try {
                            messageDigest = MessageDigest.getInstance("SHA-256");
                            fileInputStream = new FileInputStream(file2);
                        } catch (Throwable th) {
                            rk1 = new RK1(th);
                        }
                        try {
                            byte[] bArr2 = new byte[65536];
                            while (true) {
                                int read = fileInputStream.read(bArr2);
                                if (read < 0) {
                                    PZ2.s(fileInputStream, null);
                                    rk1 = AbstractC6140ni.y(messageDigest.digest(), "", null, null, C0644Ge1.Q, 30);
                                    if (rk1 instanceof RK1) {
                                        rk1 = "";
                                    }
                                    if (((String) rk1).equals(a2.d)) {
                                        return new C7145rj1(AbstractC5894mj.j(str2, " does not open with the key the server gave"));
                                    }
                                    return a(i40, str2 + " is not the pinned file");
                                }
                                messageDigest.update(bArr2, 0, read);
                            }
                        } finally {
                        }
                    case 5:
                        return new C7395sj1("no memory for ".concat(str));
                    case 7:
                        return new C7145rj1(str3);
                    default:
                        throw new RuntimeException();
                }
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                try {
                    throw th3;
                } catch (Throwable th4) {
                    PZ2.s(bufferedInputStream, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            th = th5;
            bufferedInputStream = bufferedInputStream2;
        }
    }
}
