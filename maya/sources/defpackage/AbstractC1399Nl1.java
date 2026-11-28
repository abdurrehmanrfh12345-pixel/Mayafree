package defpackage;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: Nl1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1399Nl1 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final List e;
    public final List f;
    public final C0021Ae2 g;
    public final AS h;
    public final AtomicBoolean i;
    public volatile int j;
    public volatile F82 k;
    public volatile long l;
    public volatile long m;
    public volatile long n;

    public AbstractC1399Nl1(String str, String str2, String str3, String str4, List list, List list2, int i) {
        list = (i & 16) != 0 ? H30.N : list;
        list2 = (i & 32) != 0 ? null : list2;
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = list;
        this.f = list2 == null ? TK.m("model.onnx", "pieces.tsv", str3) : list2;
        this.g = new C0021Ae2(C6864qb1.V);
        this.h = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
        this.i = new AtomicBoolean(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x025b -> B:11:0x0264). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(AbstractC1399Nl1 abstractC1399Nl1, String str, File file, long j, String str2, CS cs) {
        C1295Ml1 c1295Ml1;
        AbstractC1399Nl1 abstractC1399Nl12;
        int i;
        int i2;
        File file2;
        long j2;
        C1295Ml1 c1295Ml12;
        String str3;
        int i3;
        File file3;
        String str4;
        File[] listFiles;
        File file4;
        String str5;
        long j3;
        AbstractC1399Nl1 abstractC1399Nl13;
        IOException iOException;
        String str6;
        File file5;
        String str7;
        File file6;
        long j4;
        int i4;
        abstractC1399Nl1.getClass();
        if (cs instanceof C1295Ml1) {
            c1295Ml1 = (C1295Ml1) cs;
            int i5 = c1295Ml1.Z;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c1295Ml1.Z = i5 - Integer.MIN_VALUE;
                abstractC1399Nl12 = abstractC1399Nl1;
                Object obj = c1295Ml1.X;
                Object obj2 = EnumC7579tT.N;
                i = c1295Ml1.Z;
                Object obj3 = C0589Fq2.a;
                if (i != 0) {
                    LX2.c(obj);
                    if (str2.length() <= 0 || !file.isFile() || file.length() != j || !i(file).equals(str2)) {
                        File parentFile = file.getParentFile();
                        String name = file.getName();
                        File file7 = new File(parentFile, str2.length() == 0 ? name.concat(".part") : AbstractC2628Zg2.l(name, ".", AbstractC1564Pa2.p0(12, str2), ".part"));
                        File parentFile2 = file.getParentFile();
                        if (parentFile2 == null || (listFiles = parentFile2.listFiles()) == null) {
                            i2 = 0;
                        } else {
                            ArrayList arrayList = new ArrayList();
                            for (File file8 : listFiles) {
                                if (!TX2.b(file8.getName(), file7.getName())) {
                                    if (AbstractC2396Xa2.u(file8.getName(), file.getName() + ".", false) && AbstractC2396Xa2.m(file8.getName(), ".part", false)) {
                                        arrayList.add(file8);
                                    }
                                }
                            }
                            i2 = 0;
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                ((File) it.next()).delete();
                            }
                        }
                        file2 = file;
                        j2 = j;
                        c1295Ml12 = c1295Ml1;
                        str3 = str2;
                        i3 = i2;
                        file3 = file7;
                        str4 = str;
                        i4 = i3 + 1;
                        if (j2 <= 0) {
                        }
                        c1295Ml12.Q = abstractC1399Nl12;
                        c1295Ml12.R = str4;
                        c1295Ml12.S = file2;
                        c1295Ml12.T = str3;
                        c1295Ml12.U = file3;
                        c1295Ml12.V = j2;
                        c1295Ml12.W = i4;
                        c1295Ml12.Z = 1;
                        abstractC1399Nl12.e(str4, file3, j2, c1295Ml12);
                        if (obj3 == obj2) {
                        }
                    }
                    return obj3;
                }
                if (i == 1) {
                    int i6 = c1295Ml1.W;
                    j3 = c1295Ml1.V;
                    file6 = c1295Ml1.U;
                    str7 = c1295Ml1.T;
                    file5 = c1295Ml1.S;
                    str5 = c1295Ml1.R;
                    abstractC1399Nl13 = c1295Ml1.Q;
                    try {
                        LX2.c(obj);
                    } catch (IOException e) {
                        str6 = str7;
                        file2 = file5;
                        file4 = file6;
                        iOException = e;
                        i3 = i6;
                        File file9 = file4;
                        if (i3 < 4) {
                        }
                    }
                    abstractC1399Nl12 = abstractC1399Nl13;
                    j2 = j3;
                    str3 = str7;
                    file2 = file5;
                    j4 = 0;
                    file3 = file6;
                    if (j2 <= j4) {
                    }
                    if (str3.length() > 0) {
                    }
                    file2.delete();
                    if (!file3.renameTo(file2)) {
                    }
                    return obj3;
                }
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3 = c1295Ml1.W;
                long j5 = c1295Ml1.V;
                File file10 = c1295Ml1.U;
                String str8 = c1295Ml1.T;
                File file11 = c1295Ml1.S;
                String str9 = c1295Ml1.R;
                AbstractC1399Nl1 abstractC1399Nl14 = c1295Ml1.Q;
                LX2.c(obj);
                boolean z = true;
                Object obj4 = obj3;
                j2 = j5;
                file2 = file11;
                str4 = str9;
                obj3 = obj2;
                file3 = file10;
                abstractC1399Nl12 = abstractC1399Nl14;
                c1295Ml12 = c1295Ml1;
                str3 = str8;
                obj2 = obj3;
                obj3 = obj4;
                i4 = i3 + 1;
                if (j2 <= 0 && file3.length() == j2) {
                    j4 = 0;
                    if (j2 <= j4) {
                    }
                    if (str3.length() > 0) {
                    }
                    file2.delete();
                    if (!file3.renameTo(file2)) {
                    }
                    return obj3;
                }
                try {
                } catch (IOException e2) {
                    str5 = str4;
                    str6 = str3;
                    c1295Ml1 = c1295Ml12;
                    iOException = e2;
                    i3 = i4;
                    j3 = j2;
                    file4 = file3;
                    abstractC1399Nl13 = abstractC1399Nl12;
                    File file92 = file4;
                    if (i3 < 4) {
                        throw iOException;
                    }
                    File file12 = W5.a;
                    String str10 = abstractC1399Nl13.d;
                    String name2 = file2.getName();
                    long length = file92.length();
                    String simpleName = iOException.getClass().getSimpleName();
                    obj4 = obj3;
                    z = true;
                    Object obj5 = obj2;
                    StringBuilder sb = new StringBuilder();
                    sb.append(str10);
                    sb.append(" fetch ");
                    sb.append(name2);
                    sb.append(" broke at ");
                    sb.append(length);
                    YK1.f(sb, " of ", j3, " (");
                    sb.append(simpleName);
                    sb.append(") - again from there, try ");
                    sb.append(i3 + 1);
                    W5.c(sb.toString());
                    c1295Ml1.Q = abstractC1399Nl13;
                    c1295Ml1.R = str5;
                    c1295Ml1.S = file2;
                    c1295Ml1.T = str6;
                    c1295Ml1.U = file92;
                    c1295Ml1.V = j3;
                    c1295Ml1.W = i3;
                    c1295Ml1.Z = 2;
                    obj3 = obj5;
                    if (AbstractC4040fJ2.d(i3 * 3000, c1295Ml1) != obj3) {
                        c1295Ml12 = c1295Ml1;
                        j2 = j3;
                        str3 = str6;
                        str4 = str5;
                        AbstractC1399Nl1 abstractC1399Nl15 = abstractC1399Nl13;
                        file3 = file92;
                        abstractC1399Nl12 = abstractC1399Nl15;
                        obj2 = obj3;
                        obj3 = obj4;
                        i4 = i3 + 1;
                        if (j2 <= 0) {
                        }
                        c1295Ml12.Q = abstractC1399Nl12;
                        c1295Ml12.R = str4;
                        c1295Ml12.S = file2;
                        c1295Ml12.T = str3;
                        c1295Ml12.U = file3;
                        c1295Ml12.V = j2;
                        c1295Ml12.W = i4;
                        c1295Ml12.Z = 1;
                        abstractC1399Nl12.e(str4, file3, j2, c1295Ml12);
                        if (obj3 == obj2) {
                        }
                    }
                    return obj3;
                }
                c1295Ml12.Q = abstractC1399Nl12;
                c1295Ml12.R = str4;
                c1295Ml12.S = file2;
                c1295Ml12.T = str3;
                c1295Ml12.U = file3;
                c1295Ml12.V = j2;
                c1295Ml12.W = i4;
                c1295Ml12.Z = 1;
                abstractC1399Nl12.e(str4, file3, j2, c1295Ml12);
                if (obj3 == obj2) {
                    return obj2;
                }
                file5 = file2;
                str7 = str3;
                j3 = j2;
                file6 = file3;
                abstractC1399Nl13 = abstractC1399Nl12;
                abstractC1399Nl12 = abstractC1399Nl13;
                j2 = j3;
                str3 = str7;
                file2 = file5;
                j4 = 0;
                file3 = file6;
                if (j2 <= j4 && file3.length() != j2) {
                    long length2 = file3.length();
                    file3.delete();
                    StringBuilder f = AbstractC8232w42.f(length2, "size ", " != ");
                    f.append(j2);
                    throw new IOException(f.toString());
                }
                if (str3.length() > 0) {
                    abstractC1399Nl12.getClass();
                    if (!i(file3).equals(str3)) {
                        file3.delete();
                        throw new IOException("checksum");
                    }
                }
                file2.delete();
                if (!file3.renameTo(file2)) {
                    throw new IOException("could not install");
                }
                return obj3;
            }
        }
        abstractC1399Nl12 = abstractC1399Nl1;
        c1295Ml1 = new C1295Ml1(abstractC1399Nl12, cs);
        Object obj6 = c1295Ml1.X;
        Object obj22 = EnumC7579tT.N;
        i = c1295Ml1.Z;
        Object obj32 = C0589Fq2.a;
        if (i != 0) {
        }
    }

    public static final String b(AbstractC1399Nl1 abstractC1399Nl1, String str) {
        C0868Ii1 c0868Ii1 = (C0868Ii1) abstractC1399Nl1.g.getValue();
        OJ1 g = AbstractC4244g8.g(str);
        g.c.p("Cache-Control", "no-cache");
        JK1 f = c0868Ii1.b(g.a()).f();
        try {
            if (!f.c()) {
                throw new IOException("HTTP " + f.Q);
            }
            YE1 ye1 = f.T;
            if (ye1 == null) {
                throw new IOException("empty body");
            }
            String y = ye1.y();
            PZ2.s(f, null);
            return y;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                PZ2.s(f, th);
                throw th2;
            }
        }
    }

    public static String i(File file) {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[65536];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read < 0) {
                    PZ2.s(fileInputStream, null);
                    return AbstractC6140ni.y(messageDigest.digest(), "", null, null, C0644Ge1.m0, 30);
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

    public final File c(Context context) {
        return new File(context.getApplicationContext().getFilesDir(), this.b);
    }

    public final void d(Context context, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0) {
        Context applicationContext = context.getApplicationContext();
        if (z) {
            this.j = 0;
        }
        if (this.j >= 2 || !this.i.compareAndSet(false, true)) {
            return;
        }
        this.j++;
        this.l = 0L;
        this.m = 0L;
        this.k = KX2.d(this.h, null, 0, new C1192Ll1(this, applicationContext, interfaceC0439Ef0, null), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a9 A[Catch: all -> 0x00b6, TryCatch #1 {all -> 0x00b6, blocks: (B:12:0x0041, B:14:0x0047, B:16:0x004d, B:18:0x0051, B:26:0x0068, B:29:0x0073, B:31:0x007d, B:34:0x0097, B:41:0x00a9, B:44:0x00bb, B:46:0x00e2, B:60:0x010d, B:77:0x011e, B:78:0x0121, B:82:0x0122, B:83:0x0129, B:84:0x012a, B:85:0x013d, B:86:0x013e, B:87:0x0148, B:48:0x00e6, B:59:0x010a, B:70:0x0118, B:71:0x011b, B:67:0x0116, B:51:0x00ed, B:55:0x00f2, B:57:0x00fd, B:74:0x011c), top: B:11:0x0041, inners: #0, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fd A[Catch: all -> 0x0108, LOOP:0: B:55:0x00f2->B:57:0x00fd, LOOP_END, TRY_LEAVE, TryCatch #3 {all -> 0x0108, blocks: (B:51:0x00ed, B:55:0x00f2, B:57:0x00fd), top: B:50:0x00ed, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x010a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(String str, File file, long j, C1295Ml1 c1295Ml1) {
        char c;
        InputStream c2;
        FileOutputStream fileOutputStream;
        byte[] bArr;
        long j2;
        int read;
        Long l;
        String obj;
        long length = file.length();
        if (length <= 0 || j <= 0 || length >= j) {
            length = 0;
        }
        OJ1 g = AbstractC4244g8.g(str);
        if (length > 0) {
            g.c.p("Range", AbstractC1815Rl1.f(length, "bytes=", "-"));
        }
        JK1 f = ((C0868Ii1) this.g.getValue()).b(g.a()).f();
        try {
            if (f.Q == 416) {
                file.delete();
                throw new IOException("HTTP 416");
            }
            if (!f.c()) {
                throw new IOException("HTTP " + f.Q);
            }
            YE1 ye1 = f.T;
            if (ye1 == null) {
                throw new IOException("empty body");
            }
            int i = f.Q;
            String d = f.S.d("Content-Range");
            if (d == null) {
                d = null;
            }
            boolean z = true;
            try {
                try {
                    if (length > 0 && i == 206) {
                        if (d != null && (obj = AbstractC1564Pa2.s0(d).toString()) != null && AbstractC2396Xa2.u(obj, "bytes ", true)) {
                            String substring = obj.substring(6);
                            l = AbstractC2292Wa2.l(AbstractC1564Pa2.s0(AbstractC1564Pa2.l0(substring, '-', substring)).toString());
                            if (l != null && l.longValue() == length) {
                                c = 1;
                                if (c != 1) {
                                    z = false;
                                }
                                if (length > 0) {
                                    File file2 = W5.a;
                                    W5.c(this.d + " fetch " + file.getName() + " resume from=" + length + " " + (z ? "appended" : "server sent it whole"));
                                }
                                c2 = ye1.c();
                                fileOutputStream = new FileOutputStream(file, z);
                                bArr = new byte[65536];
                                j2 = z ? length : 0L;
                                while (true) {
                                    AbstractC3599dY2.d(c1295Ml1.O);
                                    read = c2.read(bArr);
                                    if (read < 0) {
                                        PZ2.s(fileOutputStream, null);
                                        PZ2.s(c2, null);
                                        PZ2.s(f, null);
                                        return;
                                    } else {
                                        fileOutputStream.write(bArr, 0, read);
                                        j2 += read;
                                        this.l = this.n + j2;
                                    }
                                }
                            }
                        }
                        l = null;
                        if (l != null) {
                            c = 1;
                            if (c != 1) {
                            }
                            if (length > 0) {
                            }
                            c2 = ye1.c();
                            fileOutputStream = new FileOutputStream(file, z);
                            bArr = new byte[65536];
                            if (z) {
                            }
                            while (true) {
                                AbstractC3599dY2.d(c1295Ml1.O);
                                read = c2.read(bArr);
                                if (read < 0) {
                                }
                                fileOutputStream.write(bArr, 0, read);
                                j2 += read;
                                this.l = this.n + j2;
                            }
                        }
                    }
                    bArr = new byte[65536];
                    if (z) {
                    }
                    while (true) {
                        AbstractC3599dY2.d(c1295Ml1.O);
                        read = c2.read(bArr);
                        if (read < 0) {
                        }
                        fileOutputStream.write(bArr, 0, read);
                        j2 += read;
                        this.l = this.n + j2;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        PZ2.s(fileOutputStream, th);
                        throw th2;
                    }
                }
                fileOutputStream = new FileOutputStream(file, z);
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    PZ2.s(c2, th3);
                    throw th4;
                }
            }
            c = 2;
            if (c != 1) {
            }
            if (length > 0) {
            }
            c2 = ye1.c();
        } finally {
        }
    }

    public final String f(Context context) {
        Object rk1;
        try {
            rk1 = AbstractC1564Pa2.s0(AbstractC1250Ma0.k(new File(c(context), ".ok"))).toString();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = "";
        }
        return (String) rk1;
    }

    public final boolean g(Context context) {
        if (new File(c(context), ".ok").isFile()) {
            List list = this.f;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (!new File(c(context), (String) it.next()).isFile()) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final Integer h() {
        long j = this.m;
        if (!this.i.get() || j <= 0) {
            return null;
        }
        return Integer.valueOf(BU2.l((int) ((this.l * 100) / j), 0, 99));
    }
}
