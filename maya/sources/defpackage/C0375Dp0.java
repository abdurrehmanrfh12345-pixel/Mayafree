package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: Dp0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0375Dp0 implements Closeable {
    public static final Logger R = Logger.getLogger(AbstractC5919mp0.class.getName());
    public final InterfaceC5434kt N;
    public final boolean O;
    public final C0271Cp0 P;
    public final C3164bp0 Q;

    public C0375Dp0(InterfaceC5434kt interfaceC5434kt, boolean z) {
        this.N = interfaceC5434kt;
        this.O = z;
        C0271Cp0 c0271Cp0 = new C0271Cp0(interfaceC5434kt);
        this.P = c0271Cp0;
        this.Q = new C3164bp0(c0271Cp0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:163:0x0241, code lost:
    
        throw new java.io.IOException(defpackage.AbstractC4244g8.j("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: ", r9));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(boolean z, C7668tp0 c7668tp0) {
        int i;
        int i2;
        Object[] array;
        int i3 = 0;
        try {
            this.N.i0(9L);
            int t = AbstractC1013Js2.t(this.N);
            if (t > 16384) {
                throw new IOException(AbstractC4244g8.j("FRAME_SIZE_ERROR: ", t));
            }
            int readByte = this.N.readByte() & 255;
            byte readByte2 = this.N.readByte();
            int i4 = readByte2 & 255;
            int readInt = this.N.readInt();
            int i5 = Integer.MAX_VALUE & readInt;
            Logger logger = R;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(AbstractC5919mp0.a(true, i5, t, readByte, i4));
            }
            if (z && readByte != 4) {
                StringBuilder sb = new StringBuilder("Expected a SETTINGS frame but was ");
                String[] strArr = AbstractC5919mp0.b;
                sb.append(readByte < strArr.length ? strArr[readByte] : AbstractC1013Js2.i("0x%02x", Integer.valueOf(readByte)));
                throw new IOException(sb.toString());
            }
            switch (readByte) {
                case 0:
                    g(c7668tp0, t, i4, i5);
                    return true;
                case 1:
                    w(c7668tp0, t, i4, i5);
                    return true;
                case 2:
                    if (t != 5) {
                        throw new IOException(AbstractC5894mj.i("TYPE_PRIORITY length: ", t, " != 5"));
                    }
                    if (i5 == 0) {
                        throw new IOException("TYPE_PRIORITY streamId == 0");
                    }
                    InterfaceC5434kt interfaceC5434kt = this.N;
                    interfaceC5434kt.readInt();
                    interfaceC5434kt.readByte();
                    c7668tp0.getClass();
                    return true;
                case 3:
                    if (t != 4) {
                        throw new IOException(AbstractC5894mj.i("TYPE_RST_STREAM length: ", t, " != 4"));
                    }
                    if (i5 == 0) {
                        throw new IOException("TYPE_RST_STREAM streamId == 0");
                    }
                    int readInt2 = this.N.readInt();
                    int[] D = AbstractC8195vw.D(14);
                    int length = D.length;
                    int i6 = 0;
                    while (true) {
                        if (i6 < length) {
                            int i7 = D[i6];
                            if (AbstractC8195vw.C(i7) == readInt2) {
                                i = i7;
                            } else {
                                i6++;
                            }
                        } else {
                            i = 0;
                        }
                    }
                    if (i == 0) {
                        throw new IOException(AbstractC4244g8.j("TYPE_RST_STREAM unexpected error code: ", readInt2));
                    }
                    C0063Ap0 c0063Ap0 = c7668tp0.O;
                    c0063Ap0.getClass();
                    if (i5 != 0 && (readInt & 1) == 0) {
                        i3 = 1;
                    }
                    if (i3 != 0) {
                        c0063Ap0.W.c(new C8418wp0(c0063Ap0.Q + '[' + i5 + "] onReset", c0063Ap0, i5, i), 0L);
                        return true;
                    }
                    C0791Hp0 m = c0063Ap0.m(i5);
                    if (m == null) {
                        return true;
                    }
                    synchronized (m) {
                        if (m.m == 0) {
                            m.m = i;
                            m.notifyAll();
                        }
                    }
                    return true;
                case 4:
                    if (i5 != 0) {
                        throw new IOException("TYPE_SETTINGS streamId != 0");
                    }
                    if ((readByte2 & 1) != 0) {
                        if (t == 0) {
                            return true;
                        }
                        throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
                    }
                    if (t % 6 != 0) {
                        throw new IOException(AbstractC4244g8.j("TYPE_SETTINGS length % 6 != 0: ", t));
                    }
                    C8585xU1 c8585xU1 = new C8585xU1();
                    C8704xy0 u = BU2.u(BU2.v(0, t), 6);
                    int i8 = u.N;
                    int i9 = u.O;
                    int i10 = u.P;
                    if ((i10 > 0 && i8 <= i9) || (i10 < 0 && i9 <= i8)) {
                        while (true) {
                            InterfaceC5434kt interfaceC5434kt2 = this.N;
                            short readShort = interfaceC5434kt2.readShort();
                            byte[] bArr = AbstractC1013Js2.a;
                            int i11 = readShort & 65535;
                            int readInt3 = interfaceC5434kt2.readInt();
                            if (i11 != 2) {
                                if (i11 == 3) {
                                    i11 = 4;
                                } else if (i11 != 4) {
                                    if (i11 == 5 && (readInt3 < 16384 || readInt3 > 16777215)) {
                                    }
                                } else {
                                    if (readInt3 < 0) {
                                        throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                    }
                                    i11 = 7;
                                }
                            } else if (readInt3 != 0 && readInt3 != 1) {
                                throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                            }
                            c8585xU1.b(i11, readInt3);
                            if (i8 != i9) {
                                i8 += i10;
                            }
                        }
                    }
                    C0063Ap0 c0063Ap02 = c7668tp0.O;
                    c0063Ap02.V.c(new C7418sp0(AbstractC6454oy.g(new StringBuilder(), c0063Ap02.Q, " applyAndAckSettings"), c7668tp0, c8585xU1), 0L);
                    return true;
                case 5:
                    y(c7668tp0, t, i4, i5);
                    return true;
                case 6:
                    if (t != 8) {
                        throw new IOException(AbstractC4244g8.j("TYPE_PING length != 8: ", t));
                    }
                    if (i5 != 0) {
                        throw new IOException("TYPE_PING streamId != 0");
                    }
                    int readInt4 = this.N.readInt();
                    int readInt5 = this.N.readInt();
                    if ((readByte2 & 1) == 0) {
                        c7668tp0.O.V.c(new C7168rp0(AbstractC6454oy.g(new StringBuilder(), c7668tp0.O.Q, " ping"), c7668tp0.O, readInt4, readInt5, 0), 0L);
                        return true;
                    }
                    C0063Ap0 c0063Ap03 = c7668tp0.O;
                    synchronized (c0063Ap03) {
                        try {
                            if (readInt4 == 1) {
                                c0063Ap03.a0++;
                            } else if (readInt4 == 2) {
                                c0063Ap03.c0++;
                            } else if (readInt4 == 3) {
                                c0063Ap03.notifyAll();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return true;
                case 7:
                    if (t < 8) {
                        throw new IOException(AbstractC4244g8.j("TYPE_GOAWAY length < 8: ", t));
                    }
                    if (i5 != 0) {
                        throw new IOException("TYPE_GOAWAY streamId != 0");
                    }
                    int readInt6 = this.N.readInt();
                    int readInt7 = this.N.readInt();
                    int i12 = t - 8;
                    int[] D2 = AbstractC8195vw.D(14);
                    int length2 = D2.length;
                    int i13 = 0;
                    while (true) {
                        if (i13 < length2) {
                            i2 = D2[i13];
                            if (AbstractC8195vw.C(i2) != readInt7) {
                                i13++;
                            }
                        } else {
                            i2 = 0;
                        }
                    }
                    if (i2 == 0) {
                        throw new IOException(AbstractC4244g8.j("TYPE_GOAWAY unexpected error code: ", readInt7));
                    }
                    C2677Zt c2677Zt = C2677Zt.Q;
                    if (i12 > 0) {
                        c2677Zt = this.N.o(i12);
                    }
                    c2677Zt.d();
                    C0063Ap0 c0063Ap04 = c7668tp0.O;
                    synchronized (c0063Ap04) {
                        array = c0063Ap04.P.values().toArray(new C0791Hp0[0]);
                        c0063Ap04.T = true;
                    }
                    C0791Hp0[] c0791Hp0Arr = (C0791Hp0[]) array;
                    int length3 = c0791Hp0Arr.length;
                    while (i3 < length3) {
                        C0791Hp0 c0791Hp0 = c0791Hp0Arr[i3];
                        if (c0791Hp0.a > readInt6 && c0791Hp0.g()) {
                            synchronized (c0791Hp0) {
                                if (c0791Hp0.m == 0) {
                                    c0791Hp0.m = 8;
                                    c0791Hp0.notifyAll();
                                }
                            }
                            c7668tp0.O.m(c0791Hp0.a);
                        }
                        i3++;
                    }
                    return true;
                case 8:
                    if (t != 4) {
                        throw new IOException(AbstractC4244g8.j("TYPE_WINDOW_UPDATE length !=4: ", t));
                    }
                    long readInt8 = this.N.readInt() & 2147483647L;
                    if (readInt8 == 0) {
                        throw new IOException("windowSizeIncrement was 0");
                    }
                    if (i5 == 0) {
                        C0063Ap0 c0063Ap05 = c7668tp0.O;
                        synchronized (c0063Ap05) {
                            c0063Ap05.j0 += readInt8;
                            c0063Ap05.notifyAll();
                        }
                        return true;
                    }
                    C0791Hp0 g = c7668tp0.O.g(i5);
                    if (g == null) {
                        return true;
                    }
                    synchronized (g) {
                        g.f += readInt8;
                        if (readInt8 > 0) {
                            g.notifyAll();
                        }
                    }
                    return true;
                default:
                    this.N.r(t);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.N.close();
    }

    public final void d(C7668tp0 c7668tp0) {
        if (this.O) {
            if (!c(true, c7668tp0)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        C2677Zt c2677Zt = AbstractC5919mp0.a;
        C2677Zt o = this.N.o(c2677Zt.N.length);
        Level level = Level.FINE;
        Logger logger = R;
        if (logger.isLoggable(level)) {
            logger.fine(AbstractC1013Js2.i("<< CONNECTION " + o.e(), new Object[0]));
        }
        if (!c2677Zt.equals(o)) {
            throw new IOException("Expected a connection header but was ".concat(o.p()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [Ss, java.lang.Object] */
    public final void g(C7668tp0 c7668tp0, int i, int i2, int i3) {
        int i4;
        int i5;
        C0791Hp0 c0791Hp0;
        boolean z;
        boolean z2;
        if (i3 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z3 = (i2 & 1) != 0;
        if ((i2 & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        if ((i2 & 8) != 0) {
            byte readByte = this.N.readByte();
            byte[] bArr = AbstractC1013Js2.a;
            i5 = readByte & 255;
            i4 = i;
        } else {
            i4 = i;
            i5 = 0;
        }
        int d = AbstractC4084fU2.d(i4, i2, i5);
        InterfaceC5434kt interfaceC5434kt = this.N;
        c7668tp0.O.getClass();
        long j = 0;
        if (i3 != 0 && (i3 & 1) == 0) {
            C0063Ap0 c0063Ap0 = c7668tp0.O;
            c0063Ap0.getClass();
            ?? obj = new Object();
            long j2 = d;
            interfaceC5434kt.i0(j2);
            interfaceC5434kt.X(obj, j2);
            c0063Ap0.W.c(new C7918up0(c0063Ap0.Q + '[' + i3 + "] onData", c0063Ap0, i3, obj, d, z3), 0L);
        } else {
            C0791Hp0 g = c7668tp0.O.g(i3);
            if (g == null) {
                c7668tp0.O.D(i3, 2);
                long j3 = d;
                c7668tp0.O.y(j3);
                interfaceC5434kt.r(j3);
            } else {
                byte[] bArr2 = AbstractC1013Js2.a;
                C0583Fp0 c0583Fp0 = g.i;
                long j4 = d;
                c0583Fp0.getClass();
                long j5 = j4;
                while (true) {
                    if (j5 <= j) {
                        c0791Hp0 = g;
                        byte[] bArr3 = AbstractC1013Js2.a;
                        c0583Fp0.S.b.y(j4);
                        break;
                    }
                    synchronized (c0583Fp0.S) {
                        z = c0583Fp0.O;
                        c0791Hp0 = g;
                        z2 = c0583Fp0.Q.O + j5 > c0583Fp0.N;
                    }
                    if (z2) {
                        interfaceC5434kt.r(j5);
                        c0583Fp0.S.e(4);
                        break;
                    }
                    if (z) {
                        interfaceC5434kt.r(j5);
                        break;
                    }
                    long X = interfaceC5434kt.X(c0583Fp0.P, j5);
                    if (X == -1) {
                        throw new EOFException();
                    }
                    j5 -= X;
                    C0791Hp0 c0791Hp02 = c0583Fp0.S;
                    synchronized (c0791Hp02) {
                        try {
                            if (c0583Fp0.R) {
                                c0583Fp0.P.c();
                                j = 0;
                            } else {
                                C1945Ss c1945Ss = c0583Fp0.Q;
                                j = 0;
                                boolean z4 = c1945Ss.O == 0;
                                c1945Ss.T(c0583Fp0.P);
                                if (z4) {
                                    c0791Hp02.notifyAll();
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    g = c0791Hp0;
                }
                if (z3) {
                    c0791Hp0.i(AbstractC1013Js2.b, true);
                }
            }
        }
        this.N.r(i5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00eb, code lost:
    
        throw new java.io.IOException("Invalid dynamic table size update " + r6.b);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List m(int i, int i2, int i3, int i4) {
        int g;
        C0271Cp0 c0271Cp0 = this.P;
        c0271Cp0.R = i;
        c0271Cp0.O = i;
        c0271Cp0.S = i2;
        c0271Cp0.P = i3;
        c0271Cp0.Q = i4;
        while (true) {
            C3164bp0 c3164bp0 = this.Q;
            PE1 pe1 = (PE1) c3164bp0.g;
            boolean K = pe1.K();
            ArrayList arrayList = (ArrayList) c3164bp0.f;
            if (K) {
                List q0 = SK.q0(arrayList);
                arrayList.clear();
                return q0;
            }
            byte readByte = pe1.readByte();
            byte[] bArr = AbstractC1013Js2.a;
            int i5 = readByte & 255;
            if (i5 == 128) {
                throw new IOException("index == 0");
            }
            if ((readByte & 128) == 128) {
                g = c3164bp0.g(i5, 127);
                int i6 = g - 1;
                if (i6 >= 0) {
                    C0571Fm0[] c0571Fm0Arr = AbstractC3664dp0.a;
                    if (i6 <= c0571Fm0Arr.length - 1) {
                        arrayList.add(c0571Fm0Arr[i6]);
                    }
                }
                int length = c3164bp0.c + 1 + (i6 - AbstractC3664dp0.a.length);
                if (length < 0) {
                    break;
                }
                C0571Fm0[] c0571Fm0Arr2 = (C0571Fm0[]) c3164bp0.h;
                if (length >= c0571Fm0Arr2.length) {
                    break;
                }
                arrayList.add(c0571Fm0Arr2[length]);
            } else if (i5 == 64) {
                C0571Fm0[] c0571Fm0Arr3 = AbstractC3664dp0.a;
                C2677Zt f = c3164bp0.f();
                AbstractC3664dp0.a(f);
                c3164bp0.d(new C0571Fm0(f, c3164bp0.f()));
            } else if ((readByte & 64) == 64) {
                c3164bp0.d(new C0571Fm0(c3164bp0.c(c3164bp0.g(i5, 63) - 1), c3164bp0.f()));
            } else if ((readByte & 32) == 32) {
                int g2 = c3164bp0.g(i5, 31);
                c3164bp0.b = g2;
                if (g2 < 0 || g2 > 4096) {
                    break;
                }
                int i7 = c3164bp0.e;
                if (g2 < i7) {
                    if (g2 == 0) {
                        AbstractC6140ni.t((C0571Fm0[]) c3164bp0.h, null);
                        c3164bp0.c = ((C0571Fm0[]) c3164bp0.h).length - 1;
                        c3164bp0.d = 0;
                        c3164bp0.e = 0;
                    } else {
                        c3164bp0.a(i7 - g2);
                    }
                }
            } else if (i5 == 16 || i5 == 0) {
                C0571Fm0[] c0571Fm0Arr4 = AbstractC3664dp0.a;
                C2677Zt f2 = c3164bp0.f();
                AbstractC3664dp0.a(f2);
                arrayList.add(new C0571Fm0(f2, c3164bp0.f()));
            } else {
                arrayList.add(new C0571Fm0(c3164bp0.c(c3164bp0.g(i5, 15) - 1), c3164bp0.f()));
            }
        }
        throw new IOException(AbstractC4244g8.j("Header index too large ", g));
    }

    public final void w(C7668tp0 c7668tp0, int i, int i2, int i3) {
        int i4;
        int i5 = 1;
        if (i3 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        boolean z = false;
        boolean z2 = (i2 & 1) != 0;
        if ((i2 & 8) != 0) {
            byte readByte = this.N.readByte();
            byte[] bArr = AbstractC1013Js2.a;
            i4 = readByte & 255;
        } else {
            i4 = 0;
        }
        if ((i2 & 32) != 0) {
            InterfaceC5434kt interfaceC5434kt = this.N;
            interfaceC5434kt.readInt();
            interfaceC5434kt.readByte();
            byte[] bArr2 = AbstractC1013Js2.a;
            c7668tp0.getClass();
            i -= 5;
        }
        List m = m(AbstractC4084fU2.d(i, i2, i4), i4, i2, i3);
        c7668tp0.O.getClass();
        if (i3 != 0 && (i3 & 1) == 0) {
            z = true;
        }
        if (z) {
            C0063Ap0 c0063Ap0 = c7668tp0.O;
            c0063Ap0.W.c(new C8168vp0(c0063Ap0.Q + '[' + i3 + "] onHeaders", c0063Ap0, i3, m, z2), 0L);
            return;
        }
        C0063Ap0 c0063Ap02 = c7668tp0.O;
        synchronized (c0063Ap02) {
            C0791Hp0 g = c0063Ap02.g(i3);
            if (g != null) {
                g.i(AbstractC1013Js2.v(m), z2);
                return;
            }
            if (c0063Ap02.T) {
                return;
            }
            if (i3 <= c0063Ap02.R) {
                return;
            }
            if (i3 % 2 == c0063Ap02.S % 2) {
                return;
            }
            C0791Hp0 c0791Hp0 = new C0791Hp0(i3, c0063Ap02, false, z2, AbstractC1013Js2.v(m));
            c0063Ap02.R = i3;
            c0063Ap02.P.put(Integer.valueOf(i3), c0791Hp0);
            c0063Ap02.U.f().c(new C6919qp0(c0063Ap02.Q + '[' + i3 + "] onStream", c0063Ap02, c0791Hp0, i5), 0L);
        }
    }

    public final void y(C7668tp0 c7668tp0, int i, int i2, int i3) {
        int i4;
        if (i3 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        if ((i2 & 8) != 0) {
            byte readByte = this.N.readByte();
            byte[] bArr = AbstractC1013Js2.a;
            i4 = readByte & 255;
        } else {
            i4 = 0;
        }
        int readInt = this.N.readInt() & Reader.READ_DONE;
        List m = m(AbstractC4084fU2.d(i - 4, i2, i4), i4, i2, i3);
        C0063Ap0 c0063Ap0 = c7668tp0.O;
        synchronized (c0063Ap0) {
            if (c0063Ap0.n0.contains(Integer.valueOf(readInt))) {
                c0063Ap0.D(readInt, 2);
                return;
            }
            c0063Ap0.n0.add(Integer.valueOf(readInt));
            c0063Ap0.W.c(new C8168vp0(c0063Ap0.Q + '[' + readInt + "] onRequest", c0063Ap0, readInt, m), 0L);
        }
    }
}
