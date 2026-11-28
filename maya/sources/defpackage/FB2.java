package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class FB2 implements Closeable {
    public final InterfaceC5434kt N;
    public final EB2 O;
    public final boolean P;
    public final boolean Q;
    public boolean R;
    public int S;
    public long T;
    public boolean U;
    public boolean V;
    public boolean W;
    public C6752q91 Z;
    public final C1945Ss X = new Object();
    public final C1945Ss Y = new Object();
    public final byte[] a0 = null;

    /* JADX WARN: Type inference failed for: r1v1, types: [Ss, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [Ss, java.lang.Object] */
    public FB2(PE1 pe1, C3271cF1 c3271cF1, boolean z, boolean z2) {
        this.N = pe1;
        this.O = c3271cF1;
        this.P = z;
        this.Q = z2;
    }

    public final void c() {
        String str;
        short s;
        FB2 fb2;
        GB2 gb2;
        long j = this.T;
        if (j > 0) {
            this.N.m0(this.X, j);
        }
        switch (this.S) {
            case 8:
                C1945Ss c1945Ss = this.X;
                long j2 = c1945Ss.O;
                if (j2 == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                VE1 ve1 = null;
                if (j2 != 0) {
                    s = c1945Ss.readShort();
                    str = this.X.P();
                    String j3 = (s < 1000 || s >= 5000) ? AbstractC4244g8.j("Code must be in range [1000,5000): ", s) : ((1004 > s || s >= 1007) && (1015 > s || s >= 3000)) ? null : AbstractC5894mj.i("Code ", s, " is reserved and may not be used.");
                    if (j3 != null) {
                        throw new ProtocolException(j3);
                    }
                } else {
                    str = "";
                    s = 1005;
                }
                C3271cF1 c3271cF1 = (C3271cF1) this.O;
                if (s == -1) {
                    c3271cF1.getClass();
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                synchronized (c3271cF1) {
                    if (c3271cF1.r != -1) {
                        throw new IllegalStateException("already closed".toString());
                    }
                    c3271cF1.r = s;
                    c3271cF1.s = str;
                    if (c3271cF1.q && c3271cF1.o.isEmpty()) {
                        VE1 ve12 = c3271cF1.m;
                        c3271cF1.m = null;
                        fb2 = c3271cF1.i;
                        c3271cF1.i = null;
                        gb2 = c3271cF1.j;
                        c3271cF1.j = null;
                        c3271cF1.k.e();
                        ve1 = ve12;
                    } else {
                        fb2 = null;
                        gb2 = null;
                    }
                }
                try {
                    c3271cF1.a.j(c3271cF1, s, str);
                    if (ve1 != null) {
                        c3271cF1.a.i(c3271cF1, s, str);
                    }
                    this.R = true;
                    return;
                } finally {
                    if (ve1 != null) {
                        AbstractC1013Js2.d(ve1);
                    }
                    if (fb2 != null) {
                        AbstractC1013Js2.d(fb2);
                    }
                    if (gb2 != null) {
                        AbstractC1013Js2.d(gb2);
                    }
                }
            case 9:
                EB2 eb2 = this.O;
                C1945Ss c1945Ss2 = this.X;
                C2677Zt o = c1945Ss2.o(c1945Ss2.O);
                C3271cF1 c3271cF12 = (C3271cF1) eb2;
                synchronized (c3271cF12) {
                    try {
                        if (!c3271cF12.t && (!c3271cF12.q || !c3271cF12.o.isEmpty())) {
                            c3271cF12.n.add(o);
                            c3271cF12.h();
                            return;
                        }
                        return;
                    } finally {
                    }
                }
            case 10:
                EB2 eb22 = this.O;
                C1945Ss c1945Ss3 = this.X;
                c1945Ss3.o(c1945Ss3.O);
                C3271cF1 c3271cF13 = (C3271cF1) eb22;
                synchronized (c3271cF13) {
                    c3271cF13.v = false;
                }
                return;
            default:
                int i = this.S;
                byte[] bArr = AbstractC1013Js2.a;
                throw new ProtocolException("Unknown control opcode: ".concat(Integer.toHexString(i)));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C6752q91 c6752q91 = this.Z;
        if (c6752q91 != null) {
            c6752q91.close();
        }
    }

    public final void d() {
        boolean z;
        if (this.R) {
            throw new IOException("closed");
        }
        InterfaceC5434kt interfaceC5434kt = this.N;
        long h = interfaceC5434kt.f().h();
        interfaceC5434kt.f().b();
        try {
            byte readByte = interfaceC5434kt.readByte();
            byte[] bArr = AbstractC1013Js2.a;
            interfaceC5434kt.f().g(h, TimeUnit.NANOSECONDS);
            int i = readByte & 15;
            this.S = i;
            boolean z2 = (readByte & 128) != 0;
            this.U = z2;
            boolean z3 = (readByte & 8) != 0;
            this.V = z3;
            if (z3 && !z2) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z4 = (readByte & 64) != 0;
            if (i == 1 || i == 2) {
                if (!z4) {
                    z = false;
                } else {
                    if (!this.P) {
                        throw new ProtocolException("Unexpected rsv1 flag");
                    }
                    z = true;
                }
                this.W = z;
            } else if (z4) {
                throw new ProtocolException("Unexpected rsv1 flag");
            }
            if ((readByte & 32) != 0) {
                throw new ProtocolException("Unexpected rsv2 flag");
            }
            if ((readByte & 16) != 0) {
                throw new ProtocolException("Unexpected rsv3 flag");
            }
            byte readByte2 = interfaceC5434kt.readByte();
            boolean z5 = (readByte2 & 128) != 0;
            if (z5) {
                throw new ProtocolException("Server-sent frames must not be masked.");
            }
            long j = readByte2 & Byte.MAX_VALUE;
            this.T = j;
            if (j == 126) {
                this.T = interfaceC5434kt.readShort() & 65535;
            } else if (j == 127) {
                long readLong = interfaceC5434kt.readLong();
                this.T = readLong;
                if (readLong < 0) {
                    throw new ProtocolException("Frame length 0x" + Long.toHexString(this.T) + " > 0x7FFFFFFFFFFFFFFF");
                }
            }
            if (this.V && this.T > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (z5) {
                interfaceC5434kt.readFully(this.a0);
            }
        } catch (Throwable th) {
            interfaceC5434kt.f().g(h, TimeUnit.NANOSECONDS);
            throw th;
        }
    }
}
