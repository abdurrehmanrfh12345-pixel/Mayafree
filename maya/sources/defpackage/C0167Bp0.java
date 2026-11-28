package defpackage;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* renamed from: Bp0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0167Bp0 implements N50 {
    public static final List g = AbstractC1013Js2.l("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");
    public static final List h = AbstractC1013Js2.l("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");
    public final WE1 a;
    public final ME0 b;
    public final C0063Ap0 c;
    public volatile C0791Hp0 d;
    public final OD1 e;
    public volatile boolean f;

    public C0167Bp0(C0868Ii1 c0868Ii1, WE1 we1, ME0 me0, C0063Ap0 c0063Ap0) {
        this.a = we1;
        this.b = me0;
        this.c = c0063Ap0;
        OD1 od1 = OD1.H2_PRIOR_KNOWLEDGE;
        this.e = c0868Ii1.f0.contains(od1) ? od1 : OD1.HTTP_2;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00fb A[Catch: all -> 0x00c3, TRY_LEAVE, TryCatch #1 {all -> 0x00c3, blocks: (B:33:0x00b6, B:35:0x00bd, B:36:0x00c6, B:38:0x00ca, B:40:0x00e1, B:42:0x00e9, B:46:0x00f5, B:48:0x00fb, B:80:0x0184, B:81:0x0189), top: B:32:0x00b6, outer: #0 }] */
    @Override // defpackage.N50
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(PJ1 pj1) {
        int i;
        C0791Hp0 c0791Hp0;
        boolean z;
        if (this.d != null) {
            return;
        }
        boolean z2 = pj1.d != null;
        C0675Gm0 c0675Gm0 = pj1.c;
        ArrayList arrayList = new ArrayList(c0675Gm0.size() + 4);
        arrayList.add(new C0571Fm0(C0571Fm0.f, pj1.b));
        C2677Zt c2677Zt = C0571Fm0.g;
        C1414Np0 c1414Np0 = pj1.a;
        String b = c1414Np0.b();
        String d = c1414Np0.d();
        if (d != null) {
            b = b + '?' + d;
        }
        arrayList.add(new C0571Fm0(c2677Zt, b));
        String d2 = c0675Gm0.d("Host");
        if (d2 != null) {
            arrayList.add(new C0571Fm0(C0571Fm0.i, d2));
        }
        arrayList.add(new C0571Fm0(C0571Fm0.h, c1414Np0.a));
        int size = c0675Gm0.size();
        for (int i2 = 0; i2 < size; i2++) {
            String lowerCase = c0675Gm0.e(i2).toLowerCase(Locale.US);
            if (!g.contains(lowerCase) || (lowerCase.equals("te") && TX2.b(c0675Gm0.h(i2), "trailers"))) {
                arrayList.add(new C0571Fm0(lowerCase, c0675Gm0.h(i2)));
            }
        }
        C0063Ap0 c0063Ap0 = this.c;
        boolean z3 = !z2;
        synchronized (c0063Ap0.l0) {
            synchronized (c0063Ap0) {
                try {
                    if (c0063Ap0.S > 1073741823) {
                        c0063Ap0.w(8);
                    }
                    if (c0063Ap0.T) {
                        throw new IOException();
                    }
                    i = c0063Ap0.S;
                    c0063Ap0.S = i + 2;
                    c0791Hp0 = new C0791Hp0(i, c0063Ap0, z3, false, null);
                    if (z2 && c0063Ap0.i0 < c0063Ap0.j0 && c0791Hp0.e < c0791Hp0.f) {
                        z = false;
                        if (c0791Hp0.h()) {
                            c0063Ap0.P.put(Integer.valueOf(i), c0791Hp0);
                        }
                    }
                    z = true;
                    if (c0791Hp0.h()) {
                    }
                } finally {
                }
            }
            C0895Ip0 c0895Ip0 = c0063Ap0.l0;
            synchronized (c0895Ip0) {
                if (c0895Ip0.R) {
                    throw new IOException("closed");
                }
                c0895Ip0.S.d(arrayList);
                long j = c0895Ip0.P.O;
                long min = Math.min(c0895Ip0.Q, j);
                int i3 = j == min ? 4 : 0;
                if (z3) {
                    i3 |= 1;
                }
                c0895Ip0.g(i, (int) min, 1, i3);
                c0895Ip0.N.j(c0895Ip0.P, min);
                if (j > min) {
                    c0895Ip0.D(i, j - min);
                }
            }
        }
        if (z) {
            c0063Ap0.l0.flush();
        }
        this.d = c0791Hp0;
        if (this.f) {
            this.d.e(9);
            throw new IOException("Canceled");
        }
        C0687Gp0 c0687Gp0 = this.d.k;
        long j2 = this.b.d;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c0687Gp0.g(j2, timeUnit);
        this.d.l.g(this.b.e, timeUnit);
    }

    @Override // defpackage.N50
    public final InterfaceC6994r72 b(JK1 jk1) {
        return this.d.i;
    }

    @Override // defpackage.N50
    public final void c() {
        this.d.f().close();
    }

    @Override // defpackage.N50
    public final void cancel() {
        this.f = true;
        C0791Hp0 c0791Hp0 = this.d;
        if (c0791Hp0 != null) {
            c0791Hp0.e(9);
        }
    }

    @Override // defpackage.N50
    public final void d() {
        this.c.flush();
    }

    @Override // defpackage.N50
    public final InterfaceC4856iZ1 e(PJ1 pj1, long j) {
        return this.d.f();
    }

    @Override // defpackage.N50
    public final long f(JK1 jk1) {
        if (AbstractC0999Jp0.a(jk1)) {
            return AbstractC1013Js2.k(jk1);
        }
        return 0L;
    }

    @Override // defpackage.N50
    public final IK1 g(boolean z) {
        C0675Gm0 c0675Gm0;
        C0791Hp0 c0791Hp0 = this.d;
        if (c0791Hp0 == null) {
            throw new IOException("stream wasn't created");
        }
        synchronized (c0791Hp0) {
            c0791Hp0.k.i();
            while (c0791Hp0.g.isEmpty() && c0791Hp0.m == 0) {
                try {
                    c0791Hp0.j();
                } catch (Throwable th) {
                    c0791Hp0.k.m();
                    throw th;
                }
            }
            c0791Hp0.k.m();
            if (!(!c0791Hp0.g.isEmpty())) {
                IOException iOException = c0791Hp0.n;
                if (iOException != null) {
                    throw iOException;
                }
                throw new C0941Ja2(c0791Hp0.m);
            }
            c0675Gm0 = (C0675Gm0) c0791Hp0.g.removeFirst();
        }
        OD1 od1 = this.e;
        ArrayList arrayList = new ArrayList(20);
        int size = c0675Gm0.size();
        C3874ef c3874ef = null;
        for (int i = 0; i < size; i++) {
            String e = c0675Gm0.e(i);
            String h2 = c0675Gm0.h(i);
            if (TX2.b(e, ":status")) {
                c3874ef = Q03.e("HTTP/1.1 " + h2);
            } else if (!h.contains(e)) {
                arrayList.add(e);
                arrayList.add(AbstractC1564Pa2.s0(h2).toString());
            }
        }
        if (c3874ef == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        IK1 ik1 = new IK1();
        ik1.b = od1;
        ik1.c = c3874ef.O;
        ik1.d = (String) c3874ef.Q;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        C0622Fz c0622Fz = new C0622Fz(2, false);
        c0622Fz.a.addAll(Arrays.asList(strArr));
        ik1.f = c0622Fz;
        if (z && ik1.c == 100) {
            return null;
        }
        return ik1;
    }

    @Override // defpackage.N50
    public final WE1 h() {
        return this.a;
    }
}
