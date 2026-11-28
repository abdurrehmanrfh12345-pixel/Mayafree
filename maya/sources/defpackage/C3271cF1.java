package defpackage;

import java.io.IOException;
import java.net.ProtocolException;
import java.security.MessageDigest;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.zip.Inflater;

/* renamed from: cF1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C3271cF1 implements CB2, EB2 {
    public static final List w = Collections.singletonList(OD1.HTTP_1_1);
    public final AbstractC8582xT2 a;
    public final Random b;
    public final long c;
    public final long e;
    public final String f;
    public TE1 g;
    public C3021bF1 h;
    public FB2 i;
    public GB2 j;
    public final C6635pg2 k;
    public String l;
    public VE1 m;
    public long p;
    public boolean q;
    public String s;
    public boolean t;
    public int u;
    public boolean v;
    public DB2 d = null;
    public final ArrayDeque n = new ArrayDeque();
    public final ArrayDeque o = new ArrayDeque();
    public int r = -1;

    public C3271cF1(C6885qg2 c6885qg2, PJ1 pj1, AbstractC8582xT2 abstractC8582xT2, Random random, long j, long j2) {
        this.a = abstractC8582xT2;
        this.b = random;
        this.c = j;
        this.e = j2;
        this.k = c6885qg2.f();
        String str = pj1.b;
        if (!"GET".equals(str)) {
            throw new IllegalArgumentException(AbstractC5894mj.s("Request must be GET: ", str).toString());
        }
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        this.f = C1779Rc1.F(bArr).a();
    }

    public final void a() {
        this.g.d();
    }

    public final void b(JK1 jk1, M50 m50) {
        int i = jk1.Q;
        if (i != 101) {
            StringBuilder sb = new StringBuilder("Expected HTTP 101 response but was '");
            sb.append(i);
            sb.append(' ');
            throw new ProtocolException(AT0.j(sb, jk1.P, '\''));
        }
        C0675Gm0 c0675Gm0 = jk1.S;
        String d = c0675Gm0.d("Connection");
        if (d == null) {
            d = null;
        }
        if (!"Upgrade".equalsIgnoreCase(d)) {
            throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + d + '\'');
        }
        String d2 = c0675Gm0.d("Upgrade");
        if (d2 == null) {
            d2 = null;
        }
        if (!"websocket".equalsIgnoreCase(d2)) {
            throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + d2 + '\'');
        }
        String d3 = c0675Gm0.d("Sec-WebSocket-Accept");
        String str = d3 != null ? d3 : null;
        byte[] bytes = AbstractC6454oy.g(new StringBuilder(), this.f, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").getBytes(GC.a);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        messageDigest.update(bytes, 0, bytes.length);
        String a = new C2677Zt(messageDigest.digest()).a();
        if (TX2.b(a, str)) {
            if (m50 == null) {
                throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
            }
            return;
        }
        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + a + "' but was '" + str + '\'');
    }

    public final boolean c(int i, String str) {
        String str2;
        synchronized (this) {
            C2677Zt c2677Zt = null;
            try {
                if (i < 1000 || i >= 5000) {
                    str2 = "Code must be in range [1000,5000): " + i;
                } else if ((1004 > i || i >= 1007) && (1015 > i || i >= 3000)) {
                    str2 = null;
                } else {
                    str2 = "Code " + i + " is reserved and may not be used.";
                }
                if (str2 != null) {
                    throw new IllegalArgumentException(str2.toString());
                }
                if (str != null) {
                    c2677Zt = new C2677Zt(str.getBytes(GC.a));
                    c2677Zt.P = str;
                    if (r1.length > 123) {
                        throw new IllegalArgumentException("reason.size() > 123: ".concat(str).toString());
                    }
                }
                if (!this.t && !this.q) {
                    this.q = true;
                    this.o.add(new ZE1(i, c2677Zt));
                    h();
                    return true;
                }
                return false;
            } finally {
            }
        }
    }

    public final void d(Exception exc, JK1 jk1) {
        synchronized (this) {
            if (this.t) {
                return;
            }
            this.t = true;
            VE1 ve1 = this.m;
            this.m = null;
            FB2 fb2 = this.i;
            this.i = null;
            GB2 gb2 = this.j;
            this.j = null;
            this.k.e();
            try {
                this.a.k(this, exc, jk1);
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
        }
    }

    public final void e(String str, VE1 ve1) {
        DB2 db2 = this.d;
        synchronized (this) {
            try {
                this.l = str;
                this.m = ve1;
                this.j = new GB2((OE1) ve1.O, this.b, db2.a, db2.c, this.e);
                this.h = new C3021bF1(this);
                long j = this.c;
                if (j != 0) {
                    long nanos = TimeUnit.MILLISECONDS.toNanos(j);
                    this.k.c(new C8918yp0(str.concat(" ping"), this, nanos, 1), nanos);
                }
                if (!this.o.isEmpty()) {
                    h();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.i = new FB2((PE1) ve1.N, this, db2.a, db2.e);
    }

    public final void f() {
        while (this.r == -1) {
            FB2 fb2 = this.i;
            fb2.d();
            if (!fb2.V) {
                int i = fb2.S;
                if (i != 1 && i != 2) {
                    byte[] bArr = AbstractC1013Js2.a;
                    throw new ProtocolException("Unknown opcode: ".concat(Integer.toHexString(i)));
                }
                while (!fb2.R) {
                    long j = fb2.T;
                    C1945Ss c1945Ss = fb2.Y;
                    if (j > 0) {
                        fb2.N.m0(c1945Ss, j);
                    }
                    if (fb2.U) {
                        if (fb2.W) {
                            C6752q91 c6752q91 = fb2.Z;
                            if (c6752q91 == null) {
                                c6752q91 = new C6752q91(fb2.Q, 1);
                                fb2.Z = c6752q91;
                            }
                            C1945Ss c1945Ss2 = c6752q91.P;
                            if (c1945Ss2.O != 0) {
                                throw new IllegalArgumentException("Failed requirement.".toString());
                            }
                            Inflater inflater = (Inflater) c6752q91.Q;
                            if (c6752q91.O) {
                                inflater.reset();
                            }
                            c1945Ss2.T(c1945Ss);
                            c1945Ss2.s0(65535);
                            long bytesRead = inflater.getBytesRead() + c1945Ss2.O;
                            do {
                                ((C3947ex0) c6752q91.R).c(c1945Ss, Long.MAX_VALUE);
                            } while (inflater.getBytesRead() < bytesRead);
                        }
                        EB2 eb2 = fb2.O;
                        if (i == 1) {
                            C3271cF1 c3271cF1 = (C3271cF1) eb2;
                            c3271cF1.a.m(c3271cF1, c1945Ss.P());
                        } else {
                            C3271cF1 c3271cF12 = (C3271cF1) eb2;
                            c3271cF12.a.l(c3271cF12, c1945Ss.o(c1945Ss.O));
                        }
                    } else {
                        while (!fb2.R) {
                            fb2.d();
                            if (!fb2.V) {
                                break;
                            } else {
                                fb2.c();
                            }
                        }
                        if (fb2.S != 0) {
                            int i2 = fb2.S;
                            byte[] bArr2 = AbstractC1013Js2.a;
                            throw new ProtocolException("Expected continuation opcode. Got: ".concat(Integer.toHexString(i2)));
                        }
                    }
                }
                throw new IOException("closed");
            }
            fb2.c();
        }
    }

    public final synchronized long g() {
        return this.p;
    }

    public final void h() {
        byte[] bArr = AbstractC1013Js2.a;
        C3021bF1 c3021bF1 = this.h;
        if (c3021bF1 != null) {
            this.k.c(c3021bF1, 0L);
        }
    }

    public final synchronized boolean i(int i, C2677Zt c2677Zt) {
        if (!this.t && !this.q) {
            long j = this.p;
            byte[] bArr = c2677Zt.N;
            if (bArr.length + j > 16777216) {
                c(1001, null);
                return false;
            }
            this.p = j + bArr.length;
            this.o.add(new C2770aF1(i, c2677Zt));
            h();
            return true;
        }
        return false;
    }

    public final boolean j(String str) {
        C2677Zt c2677Zt = new C2677Zt(str.getBytes(GC.a));
        c2677Zt.P = str;
        return i(1, c2677Zt);
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x00cc, code lost:
    
        if (r2 < 3000) goto L61;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0076 A[Catch: all -> 0x007f, TRY_ENTER, TryCatch #3 {all -> 0x007f, blocks: (B:20:0x0076, B:28:0x0082, B:30:0x0086, B:31:0x008f, B:34:0x009c, B:38:0x00a0, B:39:0x00a1, B:40:0x00a2, B:42:0x00a6, B:48:0x0119, B:50:0x011d, B:53:0x0133, B:54:0x0135, B:66:0x00ce, B:69:0x00f3, B:70:0x00fc, B:75:0x00e2, B:76:0x00fd, B:78:0x0107, B:79:0x010e, B:80:0x0136, B:81:0x013b, B:47:0x0116, B:33:0x0090), top: B:18:0x0074, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0124 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0129 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x012e A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0082 A[Catch: all -> 0x007f, TryCatch #3 {all -> 0x007f, blocks: (B:20:0x0076, B:28:0x0082, B:30:0x0086, B:31:0x008f, B:34:0x009c, B:38:0x00a0, B:39:0x00a1, B:40:0x00a2, B:42:0x00a6, B:48:0x0119, B:50:0x011d, B:53:0x0133, B:54:0x0135, B:66:0x00ce, B:69:0x00f3, B:70:0x00fc, B:75:0x00e2, B:76:0x00fd, B:78:0x0107, B:79:0x010e, B:80:0x0136, B:81:0x013b, B:47:0x0116, B:33:0x0090), top: B:18:0x0074, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f3 A[Catch: all -> 0x007f, TryCatch #3 {all -> 0x007f, blocks: (B:20:0x0076, B:28:0x0082, B:30:0x0086, B:31:0x008f, B:34:0x009c, B:38:0x00a0, B:39:0x00a1, B:40:0x00a2, B:42:0x00a6, B:48:0x0119, B:50:0x011d, B:53:0x0133, B:54:0x0135, B:66:0x00ce, B:69:0x00f3, B:70:0x00fc, B:75:0x00e2, B:76:0x00fd, B:78:0x0107, B:79:0x010e, B:80:0x0136, B:81:0x013b, B:47:0x0116, B:33:0x0090), top: B:18:0x0074, inners: #0, #2 }] */
    /* JADX WARN: Type inference failed for: r3v1, types: [Ss, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v4, types: [Zt] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [GB2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k() {
        Object obj;
        String str;
        ?? r8;
        int i;
        VE1 ve1;
        ?? r7;
        synchronized (this) {
            try {
                if (this.t) {
                    return false;
                }
                GB2 gb2 = this.j;
                Object poll = this.n.poll();
                String str2 = null;
                try {
                    if (poll == null) {
                        obj = this.o.poll();
                        if (obj instanceof ZE1) {
                            i = this.r;
                            str = this.s;
                            if (i != -1) {
                                ve1 = this.m;
                                this.m = null;
                                FB2 fb2 = this.i;
                                this.i = null;
                                r8 = this.j;
                                this.j = null;
                                this.k.e();
                                r7 = fb2;
                            } else {
                                long j = ((ZE1) obj).c;
                                this.k.c(new C3021bF1(this, this.l + " cancel"), TimeUnit.MILLISECONDS.toNanos(j));
                                ve1 = null;
                                r7 = 0;
                                r8 = null;
                            }
                            if (poll == null) {
                                gb2.c(10, (C2677Zt) poll);
                            } else if (obj instanceof C2770aF1) {
                                C2770aF1 c2770aF1 = (C2770aF1) obj;
                                gb2.d(c2770aF1.a, c2770aF1.b);
                                synchronized (this) {
                                    this.p -= c2770aF1.b.d();
                                }
                            } else {
                                if (!(obj instanceof ZE1)) {
                                    throw new AssertionError();
                                }
                                ZE1 ze1 = (ZE1) obj;
                                int i2 = ze1.a;
                                ?? r5 = ze1.b;
                                C2677Zt c2677Zt = C2677Zt.Q;
                                if (i2 != 0 || r5 != 0) {
                                    if (i2 != 0) {
                                        if (i2 >= 1000 && i2 < 5000) {
                                            if (1004 <= i2) {
                                                if (i2 < 1007) {
                                                    str2 = "Code " + i2 + " is reserved and may not be used.";
                                                    if (str2 != null) {
                                                        throw new IllegalArgumentException(str2.toString());
                                                    }
                                                }
                                            }
                                            if (1015 <= i2) {
                                            }
                                            if (str2 != null) {
                                            }
                                        }
                                        str2 = "Code must be in range [1000,5000): " + i2;
                                        if (str2 != null) {
                                        }
                                    }
                                    ?? obj2 = new Object();
                                    obj2.t0(i2);
                                    if (r5 != 0) {
                                        r5.q(obj2, r5.d());
                                    }
                                    c2677Zt = obj2.o(obj2.O);
                                }
                                try {
                                    gb2.c(8, c2677Zt);
                                    if (ve1 != null) {
                                        this.a.i(this, i, str);
                                    }
                                } finally {
                                    gb2.U = true;
                                }
                            }
                            return true;
                        }
                        if (obj == null) {
                            return false;
                        }
                        str = null;
                    } else {
                        obj = null;
                        str = null;
                    }
                    if (poll == null) {
                    }
                    return true;
                } finally {
                    if (ve1 != null) {
                        AbstractC1013Js2.d(ve1);
                    }
                    if (r7 != 0) {
                        AbstractC1013Js2.d(r7);
                    }
                    if (r8 != null) {
                        AbstractC1013Js2.d(r8);
                    }
                }
                String str3 = str;
                r8 = str3;
                i = -1;
                ve1 = r8;
                r7 = str3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
