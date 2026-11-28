package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* renamed from: pv, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C6692pv implements InterfaceC1450Ny0 {
    public final boolean a;

    public C6692pv(boolean z) {
        this.a = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x019b, code lost:
    
        if ("close".equalsIgnoreCase(r1) != false) goto L111;
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x013e A[Catch: IOException -> 0x0112, TryCatch #3 {IOException -> 0x0112, blocks: (B:35:0x00fe, B:37:0x0104, B:38:0x0114, B:41:0x0138, B:43:0x013e, B:44:0x0141, B:45:0x0155), top: B:34:0x00fe }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x018e A[Catch: IOException -> 0x016f, TryCatch #4 {IOException -> 0x016f, blocks: (B:48:0x015a, B:52:0x0162, B:53:0x0180, B:55:0x018e, B:58:0x0197, B:66:0x01ac, B:68:0x01b0, B:71:0x01bd, B:73:0x01d0, B:74:0x01da, B:75:0x01e4, B:79:0x019d, B:80:0x0172), top: B:47:0x015a }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01b0 A[Catch: IOException -> 0x016f, TryCatch #4 {IOException -> 0x016f, blocks: (B:48:0x015a, B:52:0x0162, B:53:0x0180, B:55:0x018e, B:58:0x0197, B:66:0x01ac, B:68:0x01b0, B:71:0x01bd, B:73:0x01d0, B:74:0x01da, B:75:0x01e4, B:79:0x019d, B:80:0x0172), top: B:47:0x015a }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01bd A[Catch: IOException -> 0x016f, TryCatch #4 {IOException -> 0x016f, blocks: (B:48:0x015a, B:52:0x0162, B:53:0x0180, B:55:0x018e, B:58:0x0197, B:66:0x01ac, B:68:0x01b0, B:71:0x01bd, B:73:0x01d0, B:74:0x01da, B:75:0x01e4, B:79:0x019d, B:80:0x0172), top: B:47:0x015a }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x012f  */
    @Override // defpackage.InterfaceC1450Ny0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JK1 a(ME0 me0) {
        IK1 ik1;
        boolean z;
        boolean z2;
        IOException iOException;
        IK1 ik12;
        boolean z3;
        int i;
        JK1 a;
        YE1 ye1;
        IOException iOException2;
        IK1 c;
        boolean z4;
        boolean z5;
        boolean z6;
        long c2;
        M50 m50 = (M50) me0.h;
        N50 n50 = (N50) m50.g;
        N50 n502 = (N50) m50.g;
        C3841eW2 c3841eW2 = (C3841eW2) m50.e;
        WE1 we1 = (WE1) m50.h;
        PJ1 pj1 = (PJ1) me0.i;
        SO2 so2 = pj1.d;
        long currentTimeMillis = System.currentTimeMillis();
        try {
            try {
                c3841eW2.getClass();
                n50.a(pj1);
                try {
                    boolean a2 = AbstractC5086jU2.a(pj1.b);
                    TE1 te1 = (TE1) m50.d;
                    if (!a2 || so2 == null) {
                        z = true;
                        iOException2 = null;
                        te1.i(m50, true, false, null);
                        ik1 = null;
                    } else {
                        try {
                            if ("100-continue".equalsIgnoreCase(pj1.c.d("Expect"))) {
                                try {
                                    n502.d();
                                    c = m50.c(true);
                                    try {
                                        c3841eW2.getClass();
                                        z4 = false;
                                    } catch (IOException e) {
                                        e = e;
                                        ik1 = c;
                                        z = true;
                                        if (e instanceof C8563xP) {
                                            throw e;
                                        }
                                        if (!m50.c) {
                                            throw e;
                                        }
                                        z2 = z;
                                        iOException = e;
                                        if (ik1 == null) {
                                        }
                                        ik12 = ik1;
                                        ik12.a = pj1;
                                        ik12.e = we1.e;
                                        ik12.k = currentTimeMillis;
                                        z3 = z2;
                                        ik12.l = System.currentTimeMillis();
                                        JK1 a3 = ik12.a();
                                        i = a3.Q;
                                        if (i != 100) {
                                        }
                                        IK1 c3 = m50.c(false);
                                        if (z3) {
                                        }
                                        c3.a = pj1;
                                        c3.e = we1.e;
                                        c3.k = currentTimeMillis;
                                        c3.l = System.currentTimeMillis();
                                        a3 = c3.a();
                                        i = a3.Q;
                                        c3841eW2.getClass();
                                        if (this.a) {
                                        }
                                        IK1 d = a3.d();
                                        d.g = m50.b(a3);
                                        a = d.a();
                                        if (!"close".equalsIgnoreCase(a.N.c.d("Connection"))) {
                                        }
                                        n502.h().k();
                                        if (i != 204) {
                                        }
                                        ye1 = a.T;
                                        if ((ye1 == null ? ye1.g() : -1L) > 0) {
                                        }
                                        return a;
                                    }
                                } catch (IOException e2) {
                                    c3841eW2.getClass();
                                    m50.d(e2);
                                    throw e2;
                                }
                            } else {
                                z4 = true;
                                c = null;
                            }
                            try {
                                if (c == null) {
                                    try {
                                        m50.b = false;
                                        z6 = z4;
                                        try {
                                            c2 = pj1.d.c();
                                            c3841eW2.getClass();
                                            ik1 = c;
                                        } catch (IOException e3) {
                                            e = e3;
                                            ik1 = c;
                                        }
                                    } catch (IOException e4) {
                                        e = e4;
                                        z5 = z4;
                                        ik1 = c;
                                    }
                                    try {
                                        z5 = z6;
                                        OE1 oe1 = new OE1(new K50(m50, n502.e(pj1, c2), c2));
                                        so2.j(oe1);
                                        oe1.close();
                                    } catch (IOException e5) {
                                        e = e5;
                                        z5 = z6;
                                        z = z5;
                                        if (e instanceof C8563xP) {
                                        }
                                    }
                                } else {
                                    z5 = z4;
                                    ik1 = c;
                                    te1.i(m50, true, false, null);
                                    if (!(we1.g != null)) {
                                        n502.h().k();
                                    }
                                }
                                z = z5;
                                iOException2 = null;
                            } catch (IOException e6) {
                                e = e6;
                            }
                        } catch (IOException e7) {
                            e = e7;
                            z = true;
                            ik1 = null;
                            if (e instanceof C8563xP) {
                            }
                        }
                    }
                    try {
                        n50.c();
                        z2 = z;
                        iOException = iOException2;
                    } catch (IOException e8) {
                        try {
                            m50.d(e8);
                            throw e8;
                        } catch (IOException e9) {
                            e = e9;
                            if (e instanceof C8563xP) {
                            }
                        }
                    }
                } catch (IOException e10) {
                    e = e10;
                    z = true;
                    ik1 = null;
                    if (e instanceof C8563xP) {
                    }
                }
            } catch (IOException e11) {
                c3841eW2.getClass();
                m50.d(e11);
                throw e11;
            }
        } catch (IOException e12) {
            e = e12;
        }
        try {
            if (ik1 == null) {
                try {
                    ik1 = m50.c(false);
                    if (z2) {
                        c3841eW2.getClass();
                        ik12 = ik1;
                        z2 = false;
                        ik12.a = pj1;
                        ik12.e = we1.e;
                        ik12.k = currentTimeMillis;
                        z3 = z2;
                        ik12.l = System.currentTimeMillis();
                        JK1 a32 = ik12.a();
                        i = a32.Q;
                        if (i != 100) {
                            if (102 <= i && i < 200) {
                            }
                            c3841eW2.getClass();
                            if (this.a || i != 101) {
                                IK1 d2 = a32.d();
                                d2.g = m50.b(a32);
                                a = d2.a();
                            } else {
                                IK1 d3 = a32.d();
                                d3.g = AbstractC1013Js2.c;
                                a = d3.a();
                            }
                            if (!"close".equalsIgnoreCase(a.N.c.d("Connection"))) {
                                String d4 = a.S.d("Connection");
                                if (d4 == null) {
                                    d4 = null;
                                }
                            }
                            n502.h().k();
                            if (i != 204 || i == 205) {
                                ye1 = a.T;
                                if ((ye1 == null ? ye1.g() : -1L) > 0) {
                                    StringBuilder sb = new StringBuilder("HTTP ");
                                    sb.append(i);
                                    sb.append(" had non-zero Content-Length: ");
                                    YE1 ye12 = a.T;
                                    sb.append(ye12 != null ? Long.valueOf(ye12.g()) : null);
                                    throw new ProtocolException(sb.toString());
                                }
                            }
                            return a;
                        }
                        IK1 c32 = m50.c(false);
                        if (z3) {
                            c3841eW2.getClass();
                        }
                        c32.a = pj1;
                        c32.e = we1.e;
                        c32.k = currentTimeMillis;
                        c32.l = System.currentTimeMillis();
                        a32 = c32.a();
                        i = a32.Q;
                        c3841eW2.getClass();
                        if (this.a) {
                        }
                        IK1 d22 = a32.d();
                        d22.g = m50.b(a32);
                        a = d22.a();
                        if (!"close".equalsIgnoreCase(a.N.c.d("Connection"))) {
                        }
                        n502.h().k();
                        if (i != 204) {
                        }
                        ye1 = a.T;
                        if ((ye1 == null ? ye1.g() : -1L) > 0) {
                        }
                        return a;
                    }
                } catch (IOException e13) {
                    e = e13;
                    if (iOException != null) {
                        throw e;
                    }
                    AbstractC4817iP2.c(iOException, e);
                    throw iOException;
                }
            }
            if (this.a) {
            }
            IK1 d222 = a32.d();
            d222.g = m50.b(a32);
            a = d222.a();
            if (!"close".equalsIgnoreCase(a.N.c.d("Connection"))) {
            }
            n502.h().k();
            if (i != 204) {
            }
            ye1 = a.T;
            if ((ye1 == null ? ye1.g() : -1L) > 0) {
            }
            return a;
        } catch (IOException e14) {
            e = e14;
            if (iOException != null) {
            }
        }
        ik12 = ik1;
        ik12.a = pj1;
        ik12.e = we1.e;
        ik12.k = currentTimeMillis;
        z3 = z2;
        ik12.l = System.currentTimeMillis();
        JK1 a322 = ik12.a();
        i = a322.Q;
        if (i != 100) {
        }
        IK1 c322 = m50.c(false);
        if (z3) {
        }
        c322.a = pj1;
        c322.e = we1.e;
        c322.k = currentTimeMillis;
        c322.l = System.currentTimeMillis();
        a322 = c322.a();
        i = a322.Q;
        c3841eW2.getClass();
    }
}
