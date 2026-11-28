package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* renamed from: xi0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8640xi0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8640xi0(int i, C5651lk2 c5651lk2, QG1 qg1) {
        super(1);
        this.O = 4;
        this.P = i;
        this.Q = c5651lk2;
        this.R = qg1;
    }

    /* JADX WARN: Removed duplicated region for block: B:271:0x05b3  */
    @Override // defpackage.InterfaceC0543Ff0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj) {
        boolean z;
        int i;
        String str;
        UO uo;
        long[] jArr;
        int i2;
        UO uo2;
        long[] jArr2;
        int i3;
        Integer e;
        Integer d;
        Integer d2;
        Integer e2;
        C2332Wk2 c2332Wk2;
        C2332Wk2 c2332Wk22;
        C2436Xk2 c2436Xk2;
        C2436Xk2 c2436Xk22;
        C2332Wk2 c2332Wk23;
        C2332Wk2 c2332Wk24;
        C2436Xk2 c2436Xk23;
        C2436Xk2 c2436Xk24;
        Integer d3;
        Integer e3;
        Integer e4;
        Integer d4;
        C7700tx0 c7700tx0;
        int i4 = 16;
        C0669Gk2 c0669Gk2 = null;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        int i5 = 0;
        Object obj2 = this.R;
        Object obj3 = this.Q;
        int i6 = this.P;
        int i7 = 1;
        switch (this.O) {
            case 0:
                String str2 = (String) obj;
                SG1 sg1 = (SG1) obj3;
                int i8 = sg1.N;
                sg1.N = i8 + 1;
                if (i8 < 40000) {
                    C3886ei c3886ei = (C3886ei) obj2;
                    if (c3886ei.d() == i6) {
                        c3886ei.o();
                    }
                    c3886ei.h(str2);
                }
                return c0589Fq2;
            case 1:
                Set set = (Set) ((InterfaceC0543Ff0) obj3).l(Long.valueOf(((Number) obj).longValue()));
                if (set != null) {
                    List<FC0> list = (List) obj2;
                    if ((list instanceof Collection) && list.isEmpty()) {
                        i = 0;
                    } else {
                        i = 0;
                        for (FC0 fc0 : list) {
                            String str3 = fc0.b;
                            if ((str3 != null && set.contains(str3)) || ((str = fc0.c) != null && set.contains(str))) {
                                i++;
                                if (i < 0) {
                                    TK.r();
                                    throw null;
                                }
                            }
                        }
                    }
                    if (i >= i6) {
                        z = true;
                        return Boolean.valueOf(z);
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            case 2:
                UO uo3 = (UO) obj;
                C5276kF1 c5276kF1 = (C5276kF1) obj3;
                if (c5276kF1.e == i6) {
                    C8871yd1 c8871yd1 = (C8871yd1) obj2;
                    if (TX2.b(c8871yd1, c5276kF1.f) && (uo3 instanceof YO)) {
                        long[] jArr3 = c8871yd1.a;
                        int length = jArr3.length - 2;
                        if (length >= 0) {
                            int i9 = 0;
                            while (true) {
                                long j = jArr3[i9];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i10 = 8;
                                    int i11 = 8 - ((~(i9 - length)) >>> 31);
                                    int i12 = i5;
                                    while (i12 < i11) {
                                        if ((j & 255) < 128) {
                                            int i13 = (i9 << 3) + i12;
                                            Object obj4 = c8871yd1.b[i13];
                                            boolean z2 = c8871yd1.c[i13] != i6;
                                            if (z2) {
                                                YO yo = (YO) uo3;
                                                uo2 = uo3;
                                                yo.T.y(obj4, c5276kF1);
                                                if (obj4 instanceof C2840aX) {
                                                    C2840aX c2840aX = (C2840aX) obj4;
                                                    jArr2 = jArr3;
                                                    if (!((C0640Gd1) yo.T.O).b(c2840aX)) {
                                                        yo.W.z(c2840aX);
                                                    }
                                                    C0640Gd1 c0640Gd1 = c5276kF1.g;
                                                    if (c0640Gd1 != null) {
                                                        c0640Gd1.g(obj4);
                                                    }
                                                    if (z2) {
                                                        c8871yd1.e(i13);
                                                    }
                                                    i3 = 8;
                                                }
                                            } else {
                                                uo2 = uo3;
                                            }
                                            jArr2 = jArr3;
                                            if (z2) {
                                            }
                                            i3 = 8;
                                        } else {
                                            uo2 = uo3;
                                            jArr2 = jArr3;
                                            i3 = i10;
                                        }
                                        j >>= i3;
                                        i12++;
                                        i10 = i3;
                                        i7 = 1;
                                        uo3 = uo2;
                                        jArr3 = jArr2;
                                    }
                                    uo = uo3;
                                    jArr = jArr3;
                                    i2 = i7;
                                    if (i11 != i10) {
                                    }
                                } else {
                                    uo = uo3;
                                    jArr = jArr3;
                                    i2 = i7;
                                }
                                if (i9 != length) {
                                    i9 += i2;
                                    i7 = i2;
                                    uo3 = uo;
                                    jArr3 = jArr;
                                    i5 = 0;
                                }
                            }
                        }
                    }
                }
                return c0589Fq2;
            case 3:
                AbstractC8443wv1 abstractC8443wv1 = (AbstractC8443wv1) obj;
                C8819yQ1 c8819yQ1 = (C8819yQ1) obj3;
                int l = BU2.l(c8819yQ1.a0.g(), 0, i6);
                int i14 = c8819yQ1.b0 ? l - i6 : -l;
                boolean z3 = c8819yQ1.c0;
                int i15 = z3 ? 0 : i14;
                if (!z3) {
                    i14 = 0;
                }
                C0303Cx0 c0303Cx0 = new C0303Cx0((AbstractC8693xv1) obj2, i15, i14, 2);
                abstractC8443wv1.a = true;
                c0303Cx0.l(abstractC8443wv1);
                abstractC8443wv1.a = false;
                return c0589Fq2;
            default:
                C6151nk2 c6151nk2 = (C6151nk2) obj;
                C5651lk2 c5651lk2 = (C5651lk2) obj3;
                switch (AbstractC8195vw.C(i6)) {
                    case 0:
                        c6151nk2.e.a = null;
                        if (c6151nk2.g.N.length() > 0) {
                            if (C4904il2.b(c6151nk2.f)) {
                                c6151nk2.i();
                                break;
                            } else if (c6151nk2.f()) {
                                int e5 = C4904il2.e(c6151nk2.f);
                                c6151nk2.p(e5, e5);
                                break;
                            } else {
                                int d5 = C4904il2.d(c6151nk2.f);
                                c6151nk2.p(d5, d5);
                                break;
                            }
                        }
                        break;
                    case 1:
                        c6151nk2.e.a = null;
                        if (c6151nk2.g.N.length() > 0) {
                            if (C4904il2.b(c6151nk2.f)) {
                                c6151nk2.l();
                                break;
                            } else if (c6151nk2.f()) {
                                int d6 = C4904il2.d(c6151nk2.f);
                                c6151nk2.p(d6, d6);
                                break;
                            } else {
                                int e6 = C4904il2.e(c6151nk2.f);
                                c6151nk2.p(e6, e6);
                                break;
                            }
                        }
                        break;
                    case 2:
                        C4654hl2 c4654hl2 = c6151nk2.e;
                        c4654hl2.a = null;
                        if (c6151nk2.g.N.length() > 0) {
                            if (c6151nk2.f()) {
                                c4654hl2.a = null;
                                if (c6151nk2.g.N.length() > 0 && (d = c6151nk2.d()) != null) {
                                    int intValue = d.intValue();
                                    c6151nk2.p(intValue, intValue);
                                    break;
                                }
                            } else {
                                c4654hl2.a = null;
                                if (c6151nk2.g.N.length() > 0 && (e = c6151nk2.e()) != null) {
                                    int intValue2 = e.intValue();
                                    c6151nk2.p(intValue2, intValue2);
                                    break;
                                }
                            }
                        }
                        break;
                    case 3:
                        C4654hl2 c4654hl22 = c6151nk2.e;
                        c4654hl22.a = null;
                        if (c6151nk2.g.N.length() > 0) {
                            if (c6151nk2.f()) {
                                c4654hl22.a = null;
                                if (c6151nk2.g.N.length() > 0 && (e2 = c6151nk2.e()) != null) {
                                    int intValue3 = e2.intValue();
                                    c6151nk2.p(intValue3, intValue3);
                                    break;
                                }
                            } else {
                                c4654hl22.a = null;
                                if (c6151nk2.g.N.length() > 0 && (d2 = c6151nk2.d()) != null) {
                                    int intValue4 = d2.intValue();
                                    c6151nk2.p(intValue4, intValue4);
                                    break;
                                }
                            }
                        }
                        break;
                    case 4:
                        c6151nk2.j();
                        break;
                    case 5:
                        c6151nk2.k();
                        break;
                    case 6:
                        c6151nk2.n();
                        break;
                    case 7:
                        c6151nk2.m();
                        break;
                    case 8:
                        c6151nk2.e.a = null;
                        if (c6151nk2.g.N.length() > 0) {
                            if (c6151nk2.f()) {
                                c6151nk2.n();
                                break;
                            } else {
                                c6151nk2.m();
                                break;
                            }
                        }
                        break;
                    case 9:
                        c6151nk2.e.a = null;
                        if (c6151nk2.g.N.length() > 0) {
                            if (c6151nk2.f()) {
                                c6151nk2.m();
                                break;
                            } else {
                                c6151nk2.n();
                                break;
                            }
                        }
                        break;
                    case 10:
                        if (c6151nk2.g.N.length() > 0 && (c2332Wk2 = c6151nk2.c) != null) {
                            int g = c6151nk2.g(c2332Wk2, -1);
                            c6151nk2.p(g, g);
                            break;
                        }
                        break;
                    case 11:
                        if (c6151nk2.g.N.length() > 0 && (c2332Wk22 = c6151nk2.c) != null) {
                            int g2 = c6151nk2.g(c2332Wk22, 1);
                            c6151nk2.p(g2, g2);
                            break;
                        }
                        break;
                    case 12:
                        if (c6151nk2.g.N.length() > 0 && (c2436Xk2 = c6151nk2.i) != null) {
                            int h = c6151nk2.h(c2436Xk2, -1);
                            c6151nk2.p(h, h);
                            break;
                        }
                        break;
                    case TYPE_UINT32_VALUE:
                        if (c6151nk2.g.N.length() > 0 && (c2436Xk22 = c6151nk2.i) != null) {
                            int h2 = c6151nk2.h(c2436Xk22, 1);
                            c6151nk2.p(h2, h2);
                            break;
                        }
                        break;
                    case TYPE_ENUM_VALUE:
                        c6151nk2.e.a = null;
                        if (c6151nk2.g.N.length() > 0) {
                            c6151nk2.p(0, 0);
                            break;
                        }
                        break;
                    case 15:
                        c6151nk2.e.a = null;
                        C9119zd c9119zd = c6151nk2.g;
                        if (c9119zd.N.length() > 0) {
                            int length2 = c9119zd.N.length();
                            c6151nk2.p(length2, length2);
                            break;
                        }
                        break;
                    case 16:
                        c5651lk2.b.d(false);
                        break;
                    case TYPE_SINT32_VALUE:
                        c5651lk2.b.n();
                        break;
                    case TYPE_SINT64_VALUE:
                        c5651lk2.b.f();
                        break;
                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                        List a = c6151nk2.a(C3893ej2.R);
                        if (a != null) {
                            c5651lk2.a(a);
                            break;
                        }
                        break;
                    case 20:
                        List a2 = c6151nk2.a(C3893ej2.S);
                        if (a2 != null) {
                            c5651lk2.a(a2);
                            break;
                        }
                        break;
                    case 21:
                        List a3 = c6151nk2.a(C3893ej2.T);
                        if (a3 != null) {
                            c5651lk2.a(a3);
                            break;
                        }
                        break;
                    case 22:
                        List a4 = c6151nk2.a(C3893ej2.U);
                        if (a4 != null) {
                            c5651lk2.a(a4);
                            break;
                        }
                        break;
                    case 23:
                        List a5 = c6151nk2.a(C3893ej2.V);
                        if (a5 != null) {
                            c5651lk2.a(a5);
                            break;
                        }
                        break;
                    case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                        List a6 = c6151nk2.a(C3893ej2.W);
                        if (a6 != null) {
                            c5651lk2.a(a6);
                            break;
                        }
                        break;
                    case 25:
                        c6151nk2.e.a = null;
                        C9119zd c9119zd2 = c6151nk2.g;
                        if (c9119zd2.N.length() > 0) {
                            c6151nk2.p(0, c9119zd2.N.length());
                            break;
                        }
                        break;
                    case 26:
                        c6151nk2.i();
                        c6151nk2.o();
                        break;
                    case 27:
                        c6151nk2.l();
                        c6151nk2.o();
                        break;
                    case 28:
                        if (c6151nk2.g.N.length() > 0 && (c2332Wk23 = c6151nk2.c) != null) {
                            int g3 = c6151nk2.g(c2332Wk23, -1);
                            c6151nk2.p(g3, g3);
                        }
                        c6151nk2.o();
                        break;
                    case 29:
                        if (c6151nk2.g.N.length() > 0 && (c2332Wk24 = c6151nk2.c) != null) {
                            int g4 = c6151nk2.g(c2332Wk24, 1);
                            c6151nk2.p(g4, g4);
                        }
                        c6151nk2.o();
                        break;
                    case 30:
                        if (c6151nk2.g.N.length() > 0 && (c2436Xk23 = c6151nk2.i) != null) {
                            int h3 = c6151nk2.h(c2436Xk23, -1);
                            c6151nk2.p(h3, h3);
                        }
                        c6151nk2.o();
                        break;
                    case 31:
                        if (c6151nk2.g.N.length() > 0 && (c2436Xk24 = c6151nk2.i) != null) {
                            int h4 = c6151nk2.h(c2436Xk24, 1);
                            c6151nk2.p(h4, h4);
                        }
                        c6151nk2.o();
                        break;
                    case 32:
                        c6151nk2.e.a = null;
                        if (c6151nk2.g.N.length() > 0) {
                            c6151nk2.p(0, 0);
                        }
                        c6151nk2.o();
                        break;
                    case 33:
                        c6151nk2.e.a = null;
                        C9119zd c9119zd3 = c6151nk2.g;
                        if (c9119zd3.N.length() > 0) {
                            int length3 = c9119zd3.N.length();
                            c6151nk2.p(length3, length3);
                        }
                        c6151nk2.o();
                        break;
                    case 34:
                        C4654hl2 c4654hl23 = c6151nk2.e;
                        c4654hl23.a = null;
                        if (c6151nk2.g.N.length() > 0) {
                            if (c6151nk2.f()) {
                                c4654hl23.a = null;
                                if (c6151nk2.g.N.length() > 0 && (e3 = c6151nk2.e()) != null) {
                                    int intValue5 = e3.intValue();
                                    c6151nk2.p(intValue5, intValue5);
                                }
                            } else {
                                c4654hl23.a = null;
                                if (c6151nk2.g.N.length() > 0 && (d3 = c6151nk2.d()) != null) {
                                    int intValue6 = d3.intValue();
                                    c6151nk2.p(intValue6, intValue6);
                                }
                            }
                        }
                        c6151nk2.o();
                        break;
                    case 35:
                        C4654hl2 c4654hl24 = c6151nk2.e;
                        c4654hl24.a = null;
                        if (c6151nk2.g.N.length() > 0) {
                            if (c6151nk2.f()) {
                                c4654hl24.a = null;
                                if (c6151nk2.g.N.length() > 0 && (d4 = c6151nk2.d()) != null) {
                                    int intValue7 = d4.intValue();
                                    c6151nk2.p(intValue7, intValue7);
                                }
                            } else {
                                c4654hl24.a = null;
                                if (c6151nk2.g.N.length() > 0 && (e4 = c6151nk2.e()) != null) {
                                    int intValue8 = e4.intValue();
                                    c6151nk2.p(intValue8, intValue8);
                                }
                            }
                        }
                        c6151nk2.o();
                        break;
                    case 36:
                        c6151nk2.j();
                        c6151nk2.o();
                        break;
                    case 37:
                        c6151nk2.k();
                        c6151nk2.o();
                        break;
                    case 38:
                        c6151nk2.n();
                        c6151nk2.o();
                        break;
                    case 39:
                        c6151nk2.m();
                        c6151nk2.o();
                        break;
                    case 40:
                        c6151nk2.e.a = null;
                        if (c6151nk2.g.N.length() > 0) {
                            if (c6151nk2.f()) {
                                c6151nk2.n();
                            } else {
                                c6151nk2.m();
                            }
                        }
                        c6151nk2.o();
                        break;
                    case 41:
                        c6151nk2.e.a = null;
                        if (c6151nk2.g.N.length() > 0) {
                            if (c6151nk2.f()) {
                                c6151nk2.m();
                            } else {
                                c6151nk2.n();
                            }
                        }
                        c6151nk2.o();
                        break;
                    case 42:
                        c6151nk2.e.a = null;
                        if (c6151nk2.g.N.length() > 0) {
                            long j2 = c6151nk2.f;
                            int i16 = C4904il2.c;
                            int i17 = (int) (j2 & 4294967295L);
                            c6151nk2.p(i17, i17);
                            break;
                        }
                        break;
                    case 43:
                        if (c5651lk2.e) {
                            c5651lk2.a.u.l(new C2374Wv0(c5651lk2.l));
                            break;
                        } else {
                            c5651lk2.a(Collections.singletonList(new EL("\n", 1)));
                            break;
                        }
                    case 44:
                        if (c5651lk2.e) {
                            ((QG1) obj2).N = false;
                            break;
                        } else {
                            c5651lk2.a(Collections.singletonList(new EL("\t", 1)));
                            break;
                        }
                    case 45:
                        C0173Bq2 c0173Bq2 = c5651lk2.h;
                        if (c0173Bq2 != null) {
                            c0173Bq2.a(C0669Gk2.a(c6151nk2.h, c6151nk2.g, c6151nk2.f, 4));
                        }
                        C0173Bq2 c0173Bq22 = c5651lk2.h;
                        if (c0173Bq22 != null) {
                            C7700tx0 c7700tx02 = c0173Bq22.b;
                            if (c7700tx02 != null && (c7700tx0 = (C7700tx0) c7700tx02.O) != null) {
                                c0173Bq22.b = c7700tx0;
                                c0173Bq22.d -= ((C0669Gk2) c7700tx02.P).a.N.length();
                                c0173Bq22.c = new C7700tx0(i4, c0173Bq22.c, (C0669Gk2) c7700tx02.P);
                                c0669Gk2 = (C0669Gk2) c7700tx0.P;
                            }
                            if (c0669Gk2 != null) {
                                c5651lk2.k.l(c0669Gk2);
                                break;
                            }
                        }
                        break;
                    case 46:
                        C0173Bq2 c0173Bq23 = c5651lk2.h;
                        if (c0173Bq23 != null) {
                            C7700tx0 c7700tx03 = c0173Bq23.c;
                            if (c7700tx03 != null) {
                                c0173Bq23.c = (C7700tx0) c7700tx03.O;
                                C0669Gk2 c0669Gk22 = (C0669Gk2) c7700tx03.P;
                                c0173Bq23.b = new C7700tx0(i4, c0173Bq23.b, c0669Gk22);
                                c0173Bq23.d = c0669Gk22.a.N.length() + c0173Bq23.d;
                                c0669Gk2 = (C0669Gk2) c7700tx03.P;
                            }
                            if (c0669Gk2 != null) {
                                c5651lk2.k.l(c0669Gk2);
                                break;
                            }
                        }
                        break;
                }
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8640xi0(Serializable serializable, AbstractList abstractList, int i, int i2) {
        super(1);
        this.O = i2;
        this.Q = serializable;
        this.R = abstractList;
        this.P = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8640xi0(Object obj, int i, Object obj2, int i2) {
        super(1);
        this.O = i2;
        this.Q = obj;
        this.P = i;
        this.R = obj2;
    }
}
