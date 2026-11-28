package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: Jk0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0979Jk0 {
    public static final C0979Jk0 a = new Object();
    public static final C0021Ae2 b = new C0021Ae2(C1378Ng0.a0);
    public static final AS c = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
    public static final M92 d;
    public static final M92 e;
    public static final HashMap f;
    public static volatile C1727Qp1 g;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, Jk0] */
    static {
        M92 b2 = AbstractC8066vP2.b(I30.N);
        d = b2;
        e = b2;
        f = new HashMap();
    }

    public static final void a(Context context, String str) {
        try {
            l(context, str).delete();
            File[] listFiles = k(context, str).listFiles();
            if (listFiles != null) {
                ArrayList arrayList = new ArrayList();
                for (File file : listFiles) {
                    if (AbstractC2396Xa2.m(file.getName(), ".part", false)) {
                        arrayList.add(file);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((File) it.next()).delete();
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static final Boolean b(String str, File file, long j, String str2, InterfaceC0543Ff0 interfaceC0543Ff0, CS cs) {
        File file2;
        Throwable th;
        long g2;
        Throwable th2;
        Throwable th3;
        File file3;
        Object rk1;
        if (str2.length() > 0 && file.isFile() && (j <= 0 || file.length() == j)) {
            try {
                rk1 = m(file);
            } catch (Throwable th4) {
                rk1 = new RK1(th4);
            }
            if (rk1 instanceof RK1) {
                rk1 = null;
            }
            if (TX2.b(rk1, str2)) {
                return Boolean.FALSE;
            }
        }
        File file4 = new File(file.getParentFile(), AbstractC5894mj.j(file.getName(), ".part"));
        try {
            C0868Ii1 c0868Ii1 = (C0868Ii1) b.getValue();
            OJ1 oj1 = new OJ1();
            oj1.f("https://getmaya.online/models/guardian/" + str);
            JK1 f2 = c0868Ii1.b(oj1.a()).f();
            int i = f2.Q;
            try {
                try {
                    if (i == 404) {
                        throw new IOException("not-on-server");
                    }
                    try {
                        if (!f2.c()) {
                            throw new IOException("HTTP " + i);
                        }
                        YE1 ye1 = f2.T;
                        if (ye1 == null) {
                            throw new IOException("empty body");
                        }
                        if (ye1.g() > 0) {
                            try {
                                g2 = ye1.g();
                            } catch (Throwable th5) {
                                th = th5;
                                file2 = file4;
                                try {
                                    throw th;
                                } catch (Throwable th6) {
                                    PZ2.s(f2, th);
                                    throw th6;
                                }
                            }
                        } else {
                            g2 = j;
                        }
                        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                        InputStream c2 = ye1.c();
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file4);
                            try {
                                byte[] bArr = new byte[65536];
                                int i2 = -1;
                                long j2 = 0;
                                while (true) {
                                    AbstractC3599dY2.d(cs.h());
                                    int read = c2.read(bArr);
                                    if (read < 0) {
                                        break;
                                    }
                                    try {
                                        fileOutputStream.write(bArr, 0, read);
                                        messageDigest.update(bArr, 0, read);
                                        file3 = file4;
                                        j2 += read;
                                        if (g2 > 0) {
                                            try {
                                                int l = BU2.l((int) ((100 * j2) / g2), 0, 99);
                                                if (l != i2) {
                                                    interfaceC0543Ff0.l(new Integer(l));
                                                    i2 = l;
                                                    file4 = file3;
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                                th3 = th;
                                                file2 = file3;
                                                try {
                                                    throw th3;
                                                } catch (Throwable th8) {
                                                    try {
                                                        PZ2.s(fileOutputStream, th3);
                                                        throw th8;
                                                    } catch (Throwable th9) {
                                                        th = th9;
                                                        th2 = th;
                                                        try {
                                                            throw th2;
                                                        } catch (Throwable th10) {
                                                            PZ2.s(c2, th2);
                                                            throw th10;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        file4 = file3;
                                    } catch (Throwable th11) {
                                        th = th11;
                                        file3 = file4;
                                    }
                                }
                                File file5 = file4;
                                try {
                                    PZ2.s(fileOutputStream, null);
                                    try {
                                        PZ2.s(c2, null);
                                        if (j2 <= 0) {
                                            throw new IOException("zero bytes");
                                        }
                                        try {
                                            if (j > 0 && j2 != j) {
                                                throw new IOException("size " + j2 + " != " + j);
                                            }
                                            String y = AbstractC6140ni.y(messageDigest.digest(), "", null, null, C0551Fh0.d0, 30);
                                            if (str2.length() > 0 && !y.equals(str2)) {
                                                throw new IOException("checksum");
                                            }
                                            file.delete();
                                            if (!file5.renameTo(file)) {
                                                throw new IOException("could not install");
                                            }
                                            PZ2.s(f2, null);
                                            file5.delete();
                                            return Boolean.TRUE;
                                        } catch (Throwable th12) {
                                            th = th12;
                                            file2 = file5;
                                            throw th;
                                        }
                                    } catch (Throwable th13) {
                                        th = th13;
                                        file2 = file5;
                                        th = th;
                                        throw th;
                                    }
                                } catch (Throwable th14) {
                                    th = th14;
                                    file2 = file5;
                                    th2 = th;
                                    throw th2;
                                }
                            } catch (Throwable th15) {
                                file2 = file4;
                                th3 = th15;
                            }
                        } catch (Throwable th16) {
                            th = th16;
                            file2 = file4;
                        }
                    } catch (Throwable th17) {
                        th = th17;
                        file2 = file4;
                    }
                } catch (Throwable th18) {
                    th = th18;
                    file2.delete();
                    throw th;
                }
            } catch (Throwable th19) {
                th = th19;
                th = th;
                throw th;
            }
        } catch (Throwable th20) {
            th = th20;
            file2 = file4;
        }
    }

    public static final void c(String str, AbstractC0459Ek0 abstractC0459Ek0) {
        Map map;
        M92 m92 = d;
        Map map2 = (Map) m92.getValue();
        if (map2.isEmpty()) {
            map = Collections.singletonMap(str, abstractC0459Ek0);
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map2);
            linkedHashMap.put(str, abstractC0459Ek0);
            map = linkedHashMap;
        }
        m92.j(null, map);
    }

    public static long d(Context context, String str) {
        H72 h72 = I72.g;
        O72 k = H72.k(str);
        if (k == null) {
            return 0L;
        }
        long e2 = e(context, k.a);
        long e3 = e(context, k.b);
        if (e2 <= 0 || e3 <= 0) {
            return 0L;
        }
        return e2 + e3;
    }

    public static final long e(Context context, String str) {
        Object rk1;
        try {
            AssetFileDescriptor openFd = context.getAssets().openFd(str);
            try {
                long length = openFd.getLength();
                PZ2.s(openFd, null);
                rk1 = Long.valueOf(length);
            } finally {
            }
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (SK1.a(rk1) != null) {
            try {
                InputStream open = context.getAssets().open(str);
                try {
                    long available = open.available();
                    PZ2.s(open, null);
                    rk1 = Long.valueOf(available);
                } finally {
                }
            } catch (Throwable th2) {
                rk1 = new RK1(th2);
            }
        }
        if (rk1 instanceof RK1) {
            rk1 = -1L;
        }
        return ((Number) rk1).longValue();
    }

    public static ArrayList f(Context context) {
        InputStream open = context.getAssets().open("guardian/models.json");
        try {
            String str = new String(TX2.g(open), GC.a);
            PZ2.s(open, null);
            return C1083Kk0.a(str);
        } finally {
        }
    }

    public static AbstractC0459Ek0 h(Context context, String str) {
        long length = j(context, str) ? new File(k(context, str), "cohort.bin").length() + new File(k(context, str), "model.tflite").length() : 0L;
        long d2 = d(context, str);
        return length > 0 ? new C0251Ck0(length, false) : d2 > 0 ? new C0251Ck0(d2, true) : C0355Dk0.a;
    }

    public static boolean j(Context context, String str) {
        File file = new File(k(context, str), "model.tflite");
        return l(context, str).isFile() && file.isFile() && file.length() > 0 && new File(k(context, str), "cohort.bin").isFile();
    }

    public static File k(Context context, String str) {
        return new File(new File(context.getApplicationContext().getFilesDir(), "guardian_models"), str);
    }

    public static File l(Context context, String str) {
        return new File(k(context, str), ".ok");
    }

    public static String m(File file) {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[65536];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read < 0) {
                    PZ2.s(fileInputStream, null);
                    return AbstractC6140ni.y(messageDigest.digest(), "", null, null, C0551Fh0.e0, 30);
                }
                messageDigest.update(bArr, 0, read);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                PZ2.s(fileInputStream, th);
                throw th2;
            }
        }
    }

    public final synchronized void g(String str) {
        InterfaceC1974Sz0 interfaceC1974Sz0 = (InterfaceC1974Sz0) f.get(str);
        if (interfaceC1974Sz0 != null) {
            interfaceC1974Sz0.g(null);
        }
    }

    public final synchronized InterfaceC1974Sz0 i(Context context, String str) {
        HashMap hashMap = f;
        InterfaceC1974Sz0 interfaceC1974Sz0 = (InterfaceC1974Sz0) hashMap.get(str);
        if (interfaceC1974Sz0 != null) {
            if (!interfaceC1974Sz0.c()) {
                interfaceC1974Sz0 = null;
            }
            if (interfaceC1974Sz0 != null) {
                return interfaceC1974Sz0;
            }
        }
        F82 d2 = KX2.d(c, null, 0, new C0667Gk0(null, context.getApplicationContext(), str), 3);
        hashMap.put(str, d2);
        return d2;
    }
}
