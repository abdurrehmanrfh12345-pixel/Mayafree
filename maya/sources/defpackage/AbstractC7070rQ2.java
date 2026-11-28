package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StrictMode;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;

/* renamed from: rQ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7070rQ2 {
    public static final void a(int i, TO to) {
        to.d0(-2127341259);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) AbstractC9098zX2.b(new Object[0], null, C7711u.P, to, 3080, 6);
            to.b0(-1675484380);
            boolean booleanValue = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
            Object obj = OO.a;
            if (booleanValue) {
                to.b0(-1675482604);
                boolean g = to.g(interfaceC1367Nd1);
                Object Q = to.Q();
                if (g || Q == obj) {
                    Q = new r(interfaceC1367Nd1, 0);
                    to.l0(Q);
                }
                to.r(false);
                AbstractC3312cP2.c((InterfaceC0439Ef0) Q, to, 0);
                to.r(false);
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new C7211s(i, 0);
                    return;
                }
                return;
            }
            to.r(false);
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) AbstractC9098zX2.b(new Object[0], null, C7711u.Q, to, 3080, 6);
            to.b0(-1675472896);
            if (((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) {
                to.b0(-1675471306);
                boolean g2 = to.g(interfaceC1367Nd12);
                Object Q2 = to.Q();
                if (g2 || Q2 == obj) {
                    Q2 = new r(interfaceC1367Nd12, 1);
                    to.l0(Q2);
                }
                to.r(false);
                AbstractC7820uQ2.a((InterfaceC0439Ef0) Q2, to, 0);
                to.r(false);
                C5276kF1 v2 = to.v();
                if (v2 != null) {
                    v2.d = new C7211s(i, 1);
                    return;
                }
                return;
            }
            to.r(false);
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            FillElement fillElement = d.c;
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            ZK zk = new ZK(C1589Ph.c().f);
            c1589Ph.a();
            FX2.a(a.a(fillElement, UG.g0(TK.m(zk, new ZK(C1589Ph.c().s)), 0.0f, 0.0f, 14), null, 6), null, false, AbstractC1416Np2.o(-2034665077, to, new C7461t(context, interfaceC1367Nd12, interfaceC1367Nd1)), to, 3072);
        }
        C5276kF1 v3 = to.v();
        if (v3 != null) {
            v3.d = new C7211s(i, 2);
        }
    }

    public static InterfaceC1047Kb0 b(InterfaceC1047Kb0 interfaceC1047Kb0, int i) {
        int i2;
        if (i < 0 && i != -2 && i != -1) {
            throw new IllegalArgumentException(AbstractC4244g8.j("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was ", i).toString());
        }
        if (i == -1) {
            i2 = 2;
            i = 0;
        } else {
            i2 = 1;
        }
        boolean z = interfaceC1047Kb0 instanceof InterfaceC2206Vf0;
        F30 f30 = F30.N;
        return z ? ((InterfaceC2206Vf0) interfaceC1047Kb0).b(f30, i, i2) : new AbstractC6762qC(i, i2, f30, interfaceC1047Kb0);
    }

    public static void c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static final Object d(InterfaceC1047Kb0 interfaceC1047Kb0, InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        int i = AbstractC3613dc0.a;
        Object a = b(new C8261wC(new C3362cc0(interfaceC0959Jf0, null, 0), interfaceC1047Kb0, F30.N, -2, 1), 0).a(C0964Jg1.N, cs);
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (a != enumC7579tT) {
            a = c0589Fq2;
        }
        return a == enumC7579tT ? a : c0589Fq2;
    }

    public static long e(int i, long j) {
        return I03.a(i == 1 ? JQ.k(j) : JQ.j(j), i == 1 ? JQ.i(j) : JQ.h(j), i == 1 ? JQ.j(j) : JQ.k(j), i == 1 ? JQ.h(j) : JQ.i(j));
    }

    public static long f(int i, long j) {
        return I03.a(0, JQ.i(j), (i & 4) != 0 ? JQ.j(j) : 0, JQ.h(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public static boolean g(File file, Resources resources, int i) {
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        int read;
        try {
            inputStream = resources.openRawResource(i);
            try {
                StrictMode.ThreadPolicy allowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
                boolean z = false;
                ?? r1 = 0;
                FileOutputStream fileOutputStream2 = null;
                try {
                    try {
                        fileOutputStream = new FileOutputStream(file, false);
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (IOException e) {
                    e = e;
                }
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        read = inputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, read);
                    }
                    c(fileOutputStream);
                    StrictMode.setThreadPolicy(allowThreadDiskWrites);
                    z = true;
                    r1 = read;
                } catch (IOException e2) {
                    e = e2;
                    fileOutputStream2 = fileOutputStream;
                    e.getMessage();
                    c(fileOutputStream2);
                    StrictMode.setThreadPolicy(allowThreadDiskWrites);
                    r1 = fileOutputStream2;
                    c(inputStream);
                    return z;
                } catch (Throwable th2) {
                    th = th2;
                    r1 = fileOutputStream;
                    c(r1);
                    StrictMode.setThreadPolicy(allowThreadDiskWrites);
                    throw th;
                }
                c(inputStream);
                return z;
            } catch (Throwable th3) {
                th = th3;
                c(inputStream);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStream = null;
        }
    }

    public static final InterfaceC1047Kb0 h(InterfaceC1047Kb0 interfaceC1047Kb0) {
        if (interfaceC1047Kb0 instanceof K92) {
            return interfaceC1047Kb0;
        }
        C5501l90 c5501l90 = C5501l90.a0;
        C6060nO c6060nO = C6060nO.p0;
        if (interfaceC1047Kb0 instanceof FY) {
            FY fy = (FY) interfaceC1047Kb0;
            if (fy.O == c5501l90 && fy.P == c6060nO) {
                return interfaceC1047Kb0;
            }
        }
        return new FY(interfaceC1047Kb0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, UG1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object i(InterfaceC1047Kb0 interfaceC1047Kb0, CS cs) {
        C4114fc0 c4114fc0;
        Object obj;
        int i;
        Object obj2;
        UG1 ug1;
        C6712q e;
        C5862mb c5862mb;
        if (cs instanceof C4114fc0) {
            C4114fc0 c4114fc02 = (C4114fc0) cs;
            int i2 = c4114fc02.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4114fc02.T = i2 - Integer.MIN_VALUE;
                c4114fc0 = c4114fc02;
                Object obj3 = c4114fc0.S;
                obj = EnumC7579tT.N;
                i = c4114fc0.T;
                obj2 = VN2.a;
                if (i != 0) {
                    LX2.c(obj3);
                    ?? obj4 = new Object();
                    obj4.N = obj2;
                    C5862mb c5862mb2 = new C5862mb((Object) obj4, 3);
                    try {
                        c4114fc0.Q = obj4;
                        c4114fc0.R = c5862mb2;
                        c4114fc0.T = 1;
                        if (interfaceC1047Kb0.a(c5862mb2, c4114fc0) != obj) {
                            ug1 = obj4;
                        }
                    } catch (C6712q e2) {
                        ug1 = obj4;
                        e = e2;
                        c5862mb = c5862mb2;
                        if (e.N != c5862mb) {
                            throw e;
                        }
                        obj = ug1.N;
                        if (obj == obj2) {
                        }
                        return obj;
                    }
                    return obj;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c5862mb = c4114fc0.R;
                ug1 = c4114fc0.Q;
                try {
                    LX2.c(obj3);
                } catch (C6712q e3) {
                    e = e3;
                    if (e.N != c5862mb) {
                    }
                    obj = ug1.N;
                    if (obj == obj2) {
                    }
                    return obj;
                }
                obj = ug1.N;
                if (obj == obj2) {
                    throw new NoSuchElementException("Expected at least one element");
                }
                return obj;
            }
        }
        c4114fc0 = new DS(cs);
        Object obj32 = c4114fc0.S;
        obj = EnumC7579tT.N;
        i = c4114fc0.T;
        obj2 = VN2.a;
        if (i != 0) {
        }
        obj = ug1.N;
        if (obj == obj2) {
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Object, UG1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object j(InterfaceC1047Kb0 interfaceC1047Kb0, InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        C4365gc0 c4365gc0;
        Object obj;
        int i;
        Object obj2;
        InterfaceC0959Jf0 interfaceC0959Jf02;
        UG1 ug1;
        C6712q e;
        C3112bc0 c3112bc0;
        if (cs instanceof C4365gc0) {
            C4365gc0 c4365gc02 = (C4365gc0) cs;
            int i2 = c4365gc02.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4365gc02.U = i2 - Integer.MIN_VALUE;
                c4365gc0 = c4365gc02;
                Object obj3 = c4365gc0.T;
                obj = EnumC7579tT.N;
                i = c4365gc0.U;
                obj2 = VN2.a;
                if (i != 0) {
                    LX2.c(obj3);
                    ?? obj4 = new Object();
                    obj4.N = obj2;
                    C3112bc0 c3112bc02 = new C3112bc0(1, interfaceC0959Jf0, (Object) obj4);
                    try {
                        c4365gc0.Q = interfaceC0959Jf0;
                        c4365gc0.R = obj4;
                        c4365gc0.S = c3112bc02;
                        c4365gc0.U = 1;
                        if (interfaceC1047Kb0.a(c3112bc02, c4365gc0) != obj) {
                            interfaceC0959Jf02 = interfaceC0959Jf0;
                            ug1 = obj4;
                        }
                    } catch (C6712q e2) {
                        interfaceC0959Jf02 = interfaceC0959Jf0;
                        ug1 = obj4;
                        e = e2;
                        c3112bc0 = c3112bc02;
                        if (e.N != c3112bc0) {
                        }
                        obj = ug1.N;
                        if (obj == obj2) {
                        }
                        return obj;
                    }
                    return obj;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c3112bc0 = c4365gc0.S;
                ug1 = c4365gc0.R;
                interfaceC0959Jf02 = c4365gc0.Q;
                try {
                    LX2.c(obj3);
                } catch (C6712q e3) {
                    e = e3;
                    if (e.N != c3112bc0) {
                        throw e;
                    }
                    obj = ug1.N;
                    if (obj == obj2) {
                    }
                    return obj;
                }
                obj = ug1.N;
                if (obj == obj2) {
                    throw new NoSuchElementException("Expected at least one element matching the predicate " + interfaceC0959Jf02);
                }
                return obj;
            }
        }
        c4365gc0 = new DS(cs);
        Object obj32 = c4365gc0.T;
        obj = EnumC7579tT.N;
        i = c4365gc0.U;
        obj2 = VN2.a;
        if (i != 0) {
        }
        obj = ug1.N;
        if (obj == obj2) {
        }
        return obj;
    }

    public static File k(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i = 0; i < 100; i++) {
            File file = new File(cacheDir, str + i);
            if (file.createNewFile()) {
                return file;
            }
        }
        return null;
    }

    public static MappedByteBuffer l(Context context, Uri uri) {
        try {
            ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
            if (openFileDescriptor == null) {
                if (openFileDescriptor != null) {
                    openFileDescriptor.close();
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(openFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    openFileDescriptor.close();
                    return map;
                } finally {
                }
            } catch (Throwable th) {
                try {
                    openFileDescriptor.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public static final ME1 m(InterfaceC1047Kb0 interfaceC1047Kb0, AS as, DY1 dy1, Object obj) {
        C7866uc0 e = AbstractC9070zQ2.e(interfaceC1047Kb0, 1);
        M92 b = AbstractC8066vP2.b(obj);
        int i = dy1.equals(CY1.a) ? 1 : 4;
        C5116jc0 c5116jc0 = new C5116jc0(dy1, (InterfaceC1047Kb0) e.d, b, obj, null);
        InterfaceC5580lT d = AbstractC6209nz0.d(as, (InterfaceC5580lT) e.e);
        M rf0 = i == 2 ? new RF0(d, c5116jc0) : new M(d, true);
        rf0.v0(i, rf0, c5116jc0);
        return new ME1(b);
    }

    public static final long n(long j) {
        return I03.a(JQ.k(j), JQ.i(j), JQ.j(j), JQ.h(j));
    }
}
