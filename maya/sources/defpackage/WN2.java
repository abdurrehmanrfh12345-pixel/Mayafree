package defpackage;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class WN2 implements FO2 {
    public final AbstractC4299gL2 a;
    public final q13 b;
    public final boolean c;
    public final C7562tO2 d;

    public WN2(q13 q13Var, AbstractC4299gL2 abstractC4299gL2) {
        C7562tO2 c7562tO2 = AbstractC5555lM2.a;
        this.b = q13Var;
        this.c = abstractC4299gL2 instanceof BM2;
        this.d = c7562tO2;
        this.a = abstractC4299gL2;
    }

    @Override // defpackage.FO2
    public final void a(Object obj) {
        this.b.getClass();
        q13.Q(obj);
        this.d.getClass();
        C7562tO2.R(obj);
    }

    @Override // defpackage.FO2
    public final void b(Object obj, C1121Kt2 c1121Kt2) {
        Iterator c = ((BM2) obj).zzb.c();
        if (c.hasNext()) {
            ((DM2) ((Map.Entry) c.next()).getKey()).getClass();
            throw null;
        }
        C6317oP2 c6317oP2 = ((IM2) obj).zzc;
        for (int i = 0; i < c6317oP2.a; i++) {
            c1121Kt2.J(c6317oP2.b[i] >>> 3, c6317oP2.c[i]);
        }
    }

    @Override // defpackage.FO2
    public final int c(Object obj) {
        C6317oP2 c6317oP2 = ((IM2) obj).zzc;
        int i = c6317oP2.d;
        if (i == -1) {
            i = 0;
            for (int i2 = 0; i2 < c6317oP2.a; i2++) {
                int i3 = c6317oP2.b[i2] >>> 3;
                JL2 jl2 = (JL2) c6317oP2.c[i2];
                int l = PL2.l(8);
                int l2 = PL2.l(i3) + PL2.l(16);
                int l3 = PL2.l(24);
                int g = jl2.g();
                i += l + l + l2 + AbstractC8452wx2.c(g, g, l3);
            }
            c6317oP2.d = i;
        }
        if (!this.c) {
            return i;
        }
        NO2 no2 = ((BM2) obj).zzb.a;
        int i4 = no2.O;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            i5 += C6305oM2.i(no2.d(i6));
        }
        Iterator it = no2.b().iterator();
        while (it.hasNext()) {
            i5 += C6305oM2.i((Map.Entry) it.next());
        }
        return i + i5;
    }

    @Override // defpackage.FO2
    public final void d(Object obj, Object obj2) {
        KO2.t(obj, obj2);
        if (this.c) {
            KO2.s(obj, obj2);
        }
    }

    @Override // defpackage.FO2
    public final Object e() {
        AbstractC4299gL2 abstractC4299gL2 = this.a;
        return abstractC4299gL2 instanceof IM2 ? (IM2) ((IM2) abstractC4299gL2).m(4, null) : ((AbstractC8804yM2) ((IM2) abstractC4299gL2).m(5, null)).e();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0071 A[EDGE_INSN: B:24:0x0071->B:25:0x0071 BREAK  A[LOOP:1: B:10:0x003f->B:18:0x003f], SYNTHETIC] */
    @Override // defpackage.FO2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Object obj, byte[] bArr, int i, int i2, C7050rL2 c7050rL2) {
        IM2 im2 = (IM2) obj;
        C6317oP2 c6317oP2 = im2.zzc;
        if (c6317oP2 == C6317oP2.f) {
            c6317oP2 = C6317oP2.b();
            im2.zzc = c6317oP2;
        }
        ((BM2) obj).n();
        while (i < i2) {
            int m = AbstractC4570hQ2.m(bArr, i, c7050rL2);
            int i3 = c7050rL2.a;
            AbstractC4299gL2 abstractC4299gL2 = this.a;
            C4303gM2 c4303gM2 = c7050rL2.d;
            if (i3 == 11) {
                int i4 = 0;
                JL2 jl2 = null;
                while (m < i2) {
                    m = AbstractC4570hQ2.m(bArr, m, c7050rL2);
                    int i5 = c7050rL2.a;
                    int i6 = i5 >>> 3;
                    int i7 = i5 & 7;
                    if (i6 != 2) {
                        if (i6 == 3 && i7 == 2) {
                            m = AbstractC4570hQ2.e(bArr, m, c7050rL2);
                            jl2 = (JL2) c7050rL2.c;
                        }
                        if (i5 != 12) {
                            break;
                        } else {
                            m = AbstractC4570hQ2.s(i5, bArr, m, i2, c7050rL2);
                        }
                    } else if (i7 == 0) {
                        m = AbstractC4570hQ2.m(bArr, m, c7050rL2);
                        i4 = c7050rL2.a;
                        c4303gM2.a(abstractC4299gL2, i4);
                    } else if (i5 != 12) {
                    }
                }
                if (jl2 != null) {
                    c6317oP2.c((i4 << 3) | 2, jl2);
                }
                i = m;
            } else if ((i3 & 7) == 2) {
                c4303gM2.a(abstractC4299gL2, i3 >>> 3);
                i = AbstractC4570hQ2.l(i3, bArr, m, i2, c6317oP2, c7050rL2);
            } else {
                i = AbstractC4570hQ2.s(i3, bArr, m, i2, c7050rL2);
            }
        }
        if (i != i2) {
            throw new IOException("Failed to parse the message.");
        }
    }

    @Override // defpackage.FO2
    public final boolean g(Object obj, Object obj2) {
        if (!((IM2) obj).zzc.equals(((IM2) obj2).zzc)) {
            return false;
        }
        if (this.c) {
            return ((BM2) obj).zzb.equals(((BM2) obj2).zzb);
        }
        return true;
    }

    @Override // defpackage.FO2
    public final boolean h(Object obj) {
        return ((BM2) obj).zzb.f();
    }

    @Override // defpackage.FO2
    public final int i(Object obj) {
        int hashCode = ((IM2) obj).zzc.hashCode();
        if (!this.c) {
            return hashCode;
        }
        return ((BM2) obj).zzb.a.hashCode() + (hashCode * 53);
    }
}
