package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: fU2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4084fU2 {
    /* JADX WARN: Code restructure failed: missing block: B:54:0x018b, code lost:
    
        if (defpackage.TX2.b(r60.Q(), java.lang.Integer.valueOf(r15)) == false) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(C8584xU0 c8584xU0, TO to, int i) {
        int i2;
        C4971j2 c4971j2;
        C0767Hj0 c0767Hj0;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        float f;
        C9113zb1 c9113zb1;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        TO to2;
        boolean z;
        InterfaceC1367Nd1 interfaceC1367Nd13;
        int i3;
        char c;
        C9113zb1 c9113zb12;
        boolean z2;
        int i4 = 18;
        int i5 = 6;
        to.d0(-873853071);
        if ((i & 14) == 0) {
            i2 = (to.i(c8584xU0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            InterfaceC9036zI0 interfaceC9036zI0 = (InterfaceC9036zI0) to.l(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            to.b0(-1172249378);
            Object Q = to.Q();
            C0767Hj0 c0767Hj02 = OO.a;
            if (Q == c0767Hj02) {
                Q = C4971j2.f.t(context);
                to.l0(Q);
            }
            C4971j2 c4971j22 = (C4971j2) Q;
            to.r(false);
            Object Q2 = to.Q();
            if (Q2 == c0767Hj02) {
                Q2 = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q2).N;
            to.b0(-1172245683);
            Object Q3 = to.Q();
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q3 == c0767Hj02) {
                Q3 = AbstractC6454oy.c(RQ2.b(context, "android.permission.CAMERA") == 0, c7562tO2, to);
            }
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) Q3;
            Object k = AbstractC2628Zg2.k(-1172239243, to, false);
            if (k == c0767Hj02) {
                k = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(-1172237611, to, false);
            if (k2 == c0767Hj02) {
                k2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(-1172235918, to, false);
            if (k3 == c0767Hj02) {
                k3 = AbstractC6217o03.g("", c7562tO2);
                to.l0(k3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) k3;
            Object k4 = AbstractC2628Zg2.k(-1172225867, to, false);
            if (k4 == c0767Hj02) {
                k4 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k4);
            }
            InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) k4;
            to.r(false);
            H2 h2 = new H2(i5);
            to.b0(-1172220999);
            Object Q4 = to.Q();
            if (Q4 == c0767Hj02) {
                Q4 = new TR0(interfaceC1367Nd14, i4);
                to.l0(Q4);
            }
            to.r(false);
            C6315oP0 r = AbstractC2819aR2.r(h2, (InterfaceC0543Ff0) Q4, to, 56);
            AbstractC6793qJ2.e(to, new C3017bE1(r, interfaceC1367Nd14, null), C0589Fq2.a);
            C9113zb1 c9113zb13 = C9113zb1.b;
            FillElement fillElement = d.c;
            InterfaceC0216Cb1 m = a.m(androidx.compose.foundation.a.a(fillElement, K03.d(), null, 6), 24);
            C2449Xo c2449Xo = C7363sb1.b0;
            C3841eW2 c3841eW2 = AbstractC3385ci.c;
            C7547tL a = AbstractC7047rL.a(c3841eW2, c2449Xo, to, 48);
            int i6 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, m);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z3 = to.a instanceof InterfaceC1693Qh;
            if (!z3) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            C6060nO c6060nO = JO.f;
            YQ2.c(to, c6060nO, a);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O) {
                c4971j2 = c4971j22;
            } else {
                c4971j2 = c4971j22;
            }
            AbstractC4244g8.n(i6, to, i6, c6060nO3);
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            float f2 = 20;
            AbstractC2020Tk2.b(IB0.h(c9113zb13, f2, to, R.string.toolsui_pc_scan_qr, to), null, K03.e().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.E(), to, 0, 0, 65530);
            AbstractC2020Tk2.b(IB0.h(c9113zb13, 6, to, R.string.toolsui_pc_qr_steps, to), null, K03.e().q, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65018);
            float f3 = 18;
            InterfaceC0216Cb1 b = androidx.compose.foundation.a.b(LZ2.f(a.e(AbstractC4244g8.d(c9113zb13, f3, to, c9113zb13, 1.0f), 1.0f), AbstractC6304oM1.b(f3)), ZK.b, PO2.a);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i7 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to, b);
            if (!z3) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO, e);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
                AbstractC4244g8.n(i7, to, i7, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h3);
            if (((Boolean) interfaceC1367Nd14.getValue()).booleanValue()) {
                to.b0(-1943148647);
                c0767Hj0 = c0767Hj02;
                f = f2;
                interfaceC1367Nd1 = interfaceC1367Nd15;
                androidx.compose.ui.viewinterop.a.a(new C3768eE1(interfaceC9036zI0, context, (AS) interfaceC7329sT, interfaceC1367Nd15, interfaceC1367Nd16, interfaceC1367Nd17, c4971j2, c8584xU0, interfaceC1367Nd18), fillElement, null, to, 48);
                to.r(false);
                to2 = to;
                interfaceC1367Nd12 = interfaceC1367Nd17;
                c9113zb1 = c9113zb13;
                z = true;
            } else {
                c0767Hj0 = c0767Hj02;
                interfaceC1367Nd1 = interfaceC1367Nd15;
                f = f2;
                to.b0(-1941040833);
                C7547tL a2 = AbstractC7047rL.a(c3841eW2, c2449Xo, to, 48);
                int i8 = to.P;
                InterfaceC3431ct1 n3 = to.n();
                InterfaceC0216Cb1 h4 = CP0.h(to, c9113zb13);
                if (!z3) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    to.m(c0995Jo0);
                } else {
                    to.o0();
                }
                YQ2.c(to, c6060nO, a2);
                YQ2.c(to, c6060nO2, n3);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i8))) {
                    AbstractC4244g8.n(i8, to, i8, c6060nO3);
                }
                YQ2.c(to, c6060nO4, h4);
                AbstractC2020Tk2.b(p13.g(R.string.toolsui_pc_camera_needed, to), null, K03.e().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f), to, 0, 0, 65530);
                AbstractC8216w03.a(to, d.f(c9113zb13, 12));
                C4885ih c4885ih = new C4885ih(r, 26);
                C9169zp1 c9169zp1 = AbstractC1429Nt.a;
                f3 = f3;
                c9113zb1 = c9113zb13;
                interfaceC1367Nd12 = interfaceC1367Nd17;
                to2 = to;
                AbstractC6028nG.c(c4885ih, null, false, null, AbstractC1429Nt.a(K03.e().k, 0L, 0L, 0L, to, 14), null, null, null, null, KN.a, to, 805306368, 494);
                z = true;
                to2.r(true);
                to2.r(false);
            }
            to2.r(z);
            C9113zb1 c9113zb14 = c9113zb1;
            AbstractC8216w03.a(to2, d.f(c9113zb14, f3));
            to2.b0(2090994606);
            if (((Boolean) interfaceC1367Nd16.getValue()).booleanValue()) {
                AbstractC7517tD1.a(null, K03.e().k, 0.0f, 0L, 0, to, 0, 29);
            }
            if (AbstractC2396Xa2.p((String) AT0.c(to2, false, 2090996907, interfaceC1367Nd12)) ^ z) {
                interfaceC1367Nd13 = interfaceC1367Nd12;
                c = 14;
                i3 = 12;
                AbstractC2020Tk2.b((String) interfaceC1367Nd12.getValue(), null, K03.e().q, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f), to, 0, 0, 65018);
            } else {
                interfaceC1367Nd13 = interfaceC1367Nd12;
                i3 = 12;
                c = 14;
            }
            if (((Boolean) AT0.c(to2, false, 2091002341, interfaceC1367Nd18)).booleanValue()) {
                AbstractC8216w03.a(to2, d.f(c9113zb14, i3));
                to2.b0(2091007907);
                Object Q5 = to.Q();
                if (Q5 == c0767Hj0) {
                    Q5 = new C3381ch(interfaceC1367Nd18, interfaceC1367Nd1, interfaceC1367Nd13, 2);
                    to2.l0(Q5);
                }
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) Q5;
                to2.r(false);
                C9169zp1 c9169zp12 = AbstractC1429Nt.a;
                c9113zb12 = c9113zb14;
                z2 = z;
                AbstractC6028nG.c(interfaceC0439Ef0, null, false, null, AbstractC1429Nt.a(K03.e().k, 0L, 0L, 0L, to, 14), null, null, null, null, KN.b, to, 805306374, 494);
            } else {
                c9113zb12 = c9113zb14;
                z2 = z;
            }
            to2.r(false);
            AbstractC8216w03.a(to2, d.f(c9113zb12, f));
            AbstractC6028nG.g(c8584xU0, null, false, null, null, null, null, null, null, KN.c, to, (i2 & 14) | 805306368, 510);
            to2.r(z2);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new H4(i, 14, c8584xU0);
        }
    }

    public static boolean b(InterfaceC0543Ff0 interfaceC0543Ff0, String str) {
        Object rk1;
        if (!AbstractC2396Xa2.p(str)) {
            try {
                rk1 = (Boolean) interfaceC0543Ff0.l(str);
                rk1.getClass();
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            Object obj = Boolean.FALSE;
            if (rk1 instanceof RK1) {
                rk1 = obj;
            }
            if (((Boolean) rk1).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static long c(String str) {
        int i = GE2.l;
        long j = -3750763034362895579L;
        for (int i2 = 0; i2 < str.getBytes(GC.a).length; i2++) {
            j = (j ^ (r8[i2] & 255)) * 1099511628211L;
        }
        return j;
    }

    public static int d(int i, int i2, int i3) {
        if ((i2 & 8) != 0) {
            i--;
        }
        if (i3 <= i) {
            return i - i3;
        }
        throw new IOException(AbstractC3637di0.k(i3, i, "PROTOCOL_ERROR padding ", " > remaining length "));
    }

    public static GE2 e(File file) {
        Object rk1;
        ByteBuffer order;
        byte[] bArr;
        try {
            order = ByteBuffer.wrap(AbstractC1250Ma0.i(file)).order(ByteOrder.LITTLE_ENDIAN);
            bArr = new byte[4];
            order.get(bArr);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (!new String(bArr, GC.b).equals("HLM1")) {
            return null;
        }
        order.getInt();
        float f = order.getFloat();
        float f2 = order.getFloat();
        float f3 = order.getFloat();
        float f4 = order.getFloat();
        int i = order.getInt();
        int i2 = order.getInt();
        int i3 = order.getInt();
        order.getDouble();
        C1727Qp1 f5 = f(order, i);
        long[] jArr = (long[]) f5.N;
        byte[] bArr2 = (byte[]) f5.O;
        C1727Qp1 f6 = f(order, i2);
        long[] jArr2 = (long[]) f6.N;
        byte[] bArr3 = (byte[]) f6.O;
        C1727Qp1 f7 = f(order, i3);
        rk1 = new GE2(f, f2, f3, f4, jArr, bArr2, jArr2, bArr3, (long[]) f7.N, (byte[]) f7.O);
        return (GE2) (rk1 instanceof RK1 ? null : rk1);
    }

    public static final C1727Qp1 f(ByteBuffer byteBuffer, int i) {
        long[] jArr = new long[i];
        byteBuffer.asLongBuffer().get(jArr);
        byteBuffer.position((i * 8) + byteBuffer.position());
        byte[] bArr = new byte[i];
        byteBuffer.get(bArr);
        return new C1727Qp1(jArr, bArr);
    }

    public static C1074Ki g(File file, InterfaceC0543Ff0 interfaceC0543Ff0) {
        String i = i(file);
        if (i != null && b(interfaceC0543Ff0, i)) {
            return new C1074Ki(i, 1);
        }
        boolean isFile = file.isFile();
        if (isFile) {
            try {
                File h = h(file, ".corrupt");
                h.delete();
                file.renameTo(h);
            } catch (Throwable unused) {
            }
        }
        String i2 = i(h(file, ".bak"));
        if (i2 == null || !b(interfaceC0543Ff0, i2)) {
            return new C1074Ki(null, (isFile || i2 != null) ? 4 : 3);
        }
        return new C1074Ki(i2, 2);
    }

    public static File h(File file, String str) {
        return new File(file.getParentFile(), AbstractC5894mj.j(file.getName(), str));
    }

    public static String i(File file) {
        Object rk1;
        if (!file.isFile()) {
            return null;
        }
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), GC.a);
            try {
                StringWriter stringWriter = new StringWriter();
                char[] cArr = new char[8192];
                for (int read = inputStreamReader.read(cArr); read >= 0; read = inputStreamReader.read(cArr)) {
                    stringWriter.write(cArr, 0, read);
                }
                rk1 = stringWriter.toString();
                PZ2.s(inputStreamReader, null);
            } finally {
            }
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return (String) (rk1 instanceof RK1 ? null : rk1);
    }

    public static boolean j(File file, String str) {
        try {
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            File h = h(file, ".tmp");
            FileOutputStream fileOutputStream = new FileOutputStream(h);
            try {
                fileOutputStream.write(str.getBytes(GC.a));
                fileOutputStream.flush();
                try {
                    fileOutputStream.getFD().sync();
                } catch (Throwable unused) {
                }
                PZ2.s(fileOutputStream, null);
                if (file.exists()) {
                    File h2 = h(file, ".bak");
                    h2.delete();
                    file.renameTo(h2);
                }
                if (h.renameTo(file)) {
                    return true;
                }
                AbstractC1250Ma0.e(h, file, true);
                h.delete();
                return true;
            } finally {
            }
        } catch (Exception unused2) {
            return false;
        }
    }
}
