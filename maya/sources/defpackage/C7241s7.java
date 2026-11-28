package defpackage;

import java.util.Locale;
import java.util.Set;

/* renamed from: s7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7241s7 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ QG1 O;
    public final /* synthetic */ InterfaceC1974Sz0 P;
    public final /* synthetic */ C8237w6 Q;
    public final /* synthetic */ C8741y7 R;
    public final /* synthetic */ long S;
    public final /* synthetic */ SG1 T;
    public final /* synthetic */ QG1 U;
    public final /* synthetic */ SG1 V;
    public final /* synthetic */ QG1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7241s7(QG1 qg1, F82 f82, C8237w6 c8237w6, C8741y7 c8741y7, long j, SG1 sg1, QG1 qg12, SG1 sg12, QG1 qg13) {
        super(1);
        this.O = qg1;
        this.P = f82;
        this.Q = c8237w6;
        this.R = c8741y7;
        this.S = j;
        this.T = sg1;
        this.U = qg12;
        this.V = sg12;
        this.W = qg13;
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x00f6, code lost:
    
        if (r1.length() > 24) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0151  */
    @Override // defpackage.InterfaceC0543Ff0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj) {
        boolean z;
        int C;
        String str = (String) obj;
        QG1 qg1 = this.O;
        if (qg1.N) {
            qg1.N = false;
            this.P.g(null);
            if (this.Q.v == 0) {
                this.Q.v = System.currentTimeMillis();
            }
            this.R.r.l("AGENTIC first-text ms=" + (System.currentTimeMillis() - this.S) + " round=" + this.T.N);
        }
        int i = 3;
        if (!this.U.N) {
            SG1 sg1 = this.V;
            int i2 = sg1.N;
            boolean z2 = this.R.m;
            int i3 = 0;
            int i4 = 0;
            while (i3 < str.length()) {
                int codePointAt = str.codePointAt(i3);
                i3 += Character.charCount(codePointAt);
                if (AbstractC7352sY2.b(codePointAt, z2)) {
                    i4++;
                }
            }
            sg1.N = i4 + i2;
            if (this.V.N >= 3) {
                return Boolean.FALSE;
            }
        }
        this.Q.t.append(str);
        C5988n6 c5988n6 = this.Q.d;
        synchronized (c5988n6) {
            z = c5988n6.c == null;
        }
        if (z) {
            Set set = AbstractC1489Oi.a;
            String stringBuffer = this.Q.t.toString();
            String obj2 = AbstractC1564Pa2.s0(this.R.F).toString();
            Locale locale = Locale.ROOT;
            String lowerCase = obj2.toLowerCase(locale);
            if (lowerCase.length() != 0) {
                String lowerCase2 = AbstractC1564Pa2.w0(stringBuffer).toString().toLowerCase(locale);
                while (true) {
                    if (lowerCase2.length() == 0) {
                        break;
                    }
                    if (!AbstractC2396Xa2.u(lowerCase2, lowerCase, false)) {
                        if (!AbstractC2396Xa2.u(lowerCase, lowerCase2, false)) {
                            if (lowerCase2.charAt(0) != '[') {
                                break;
                            }
                            int K = AbstractC1564Pa2.K(lowerCase2, ']', 0, false, 6);
                            if (K >= 0) {
                                if (K > 24) {
                                    break;
                                }
                                lowerCase2 = AbstractC1564Pa2.w0(lowerCase2.substring(K + 1)).toString();
                            }
                        } else {
                            break;
                        }
                    } else {
                        i = 1;
                        break;
                    }
                }
                C = AbstractC8195vw.C(i);
                if (C != 0) {
                    this.W.N = true;
                    return Boolean.FALSE;
                }
                if (C == 1) {
                    this.Q.d.a(true);
                    C8741y7 c8741y7 = this.R;
                    C8237w6 c8237w6 = this.Q;
                    c8741y7.getClass();
                    if (c8237w6.j > 0) {
                        synchronized (c8741y7.C) {
                            c8741y7.P = false;
                            c8741y7.Q = 0L;
                        }
                    }
                    if (this.Q.g) {
                        this.R.r.l("ATTEND reply mark=speaks round=" + this.T.N);
                    }
                    str = this.Q.t.toString();
                } else if (C == 2) {
                    return Boolean.TRUE;
                }
            }
            i = 2;
            C = AbstractC8195vw.C(i);
            if (C != 0) {
            }
        }
        C0311Cz0 c0311Cz0 = this.Q.F;
        if (c0311Cz0 != null) {
            if (str.length() == 0) {
                str = "";
            } else {
                StringBuilder sb = (StringBuilder) c0311Cz0.d;
                sb.append(str);
                try {
                    str = c0311Cz0.a();
                } catch (Exception e) {
                    Set set2 = C1404Nm2.a;
                    C1404Nm2.f(e);
                    str = sb.toString();
                    sb.setLength(0);
                    c0311Cz0.a = false;
                }
            }
        }
        if (str.length() == 0) {
            return Boolean.TRUE;
        }
        C8741y7 c8741y72 = this.R;
        C8237w6 c8237w62 = this.Q;
        c8741y72.getClass();
        C8741y7.D0(c8237w62, str);
        if (!this.Q.s) {
            C5009jB1 c5009jB1 = this.Q.G;
            C8237w6 c8237w63 = this.Q;
            synchronized (c5009jB1) {
                try {
                    if (!c5009jB1.c) {
                        if (c5009jB1.b) {
                            c5009jB1.d.append(str);
                        } else {
                            c8237w63.a.c(str);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Boolean.TRUE;
    }
}
