package defpackage;

import androidx.compose.animation.a;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class SY2 {
    /* JADX WARN: Removed duplicated region for block: B:34:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(String str, int i, int i2, boolean z, String str2, boolean z2, TO to, int i3, int i4) {
        int i5;
        String str3;
        int i6;
        boolean z3;
        int i7;
        String str4;
        boolean z4;
        String str5;
        int codePointAt;
        C5276kF1 v;
        to.d0(638357395);
        if ((i3 & 14) == 0) {
            i5 = (to.g(str) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 112) == 0) {
            i5 |= to.e(i) ? 32 : 16;
        }
        if ((i3 & 896) == 0) {
            i5 |= to.e(i2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i3 & 7168) == 0) {
            i5 |= to.h(z) ? 2048 : 1024;
        }
        int i8 = i4 & 16;
        if (i8 != 0) {
            i5 |= 24576;
        } else if ((57344 & i3) == 0) {
            str3 = str2;
            i5 |= to.g(str3) ? 16384 : 8192;
            i6 = i4 & 32;
            if (i6 == 0) {
                i5 |= 196608;
            } else if ((458752 & i3) == 0) {
                z3 = z2;
                i5 |= to.h(z3) ? 131072 : 65536;
                if ((374491 & i5) == 74898 || !to.F()) {
                    String str6 = i8 != 0 ? null : str3;
                    boolean z5 = i6 != 0 ? false : z3;
                    i7 = 0;
                    while (true) {
                        if (i7 >= str.length()) {
                            str4 = "?";
                            break;
                        }
                        codePointAt = str.codePointAt(i7);
                        if (Character.isLetterOrDigit(codePointAt)) {
                            str4 = new String(Character.toChars(codePointAt)).toUpperCase(Locale.ROOT);
                            break;
                        }
                        i7 += Character.charCount(codePointAt);
                    }
                    List list = C0651Gg0.H;
                    int size = list.size();
                    AbstractC5833mT2.j(str4, str, ((ZK) list.get(size > 0 ? Math.floorMod(str.hashCode(), size) : 0)).a, z, null, AbstractC1416Np2.o(-1337527803, to, new C3750eA(str6, i, z5)), AbstractC1416Np2.o(882622366, to, new C4001fA(i2, i, 0)), to, ((i5 << 3) & 112) | 1769472 | (i5 & 7168), 16);
                    z4 = z5;
                    str5 = str6;
                } else {
                    to.V();
                    str5 = str3;
                    z4 = z3;
                }
                v = to.v();
                if (v != null) {
                    v.d = new C4252gA(z, i, i2, i3, i4, z4, str, str5);
                    return;
                }
                return;
            }
            z3 = z2;
            if ((374491 & i5) == 74898) {
            }
            if (i8 != 0) {
            }
            if (i6 != 0) {
            }
            i7 = 0;
            while (true) {
                if (i7 >= str.length()) {
                }
                i7 += Character.charCount(codePointAt);
            }
            List list2 = C0651Gg0.H;
            int size2 = list2.size();
            AbstractC5833mT2.j(str4, str, ((ZK) list2.get(size2 > 0 ? Math.floorMod(str.hashCode(), size2) : 0)).a, z, null, AbstractC1416Np2.o(-1337527803, to, new C3750eA(str6, i, z5)), AbstractC1416Np2.o(882622366, to, new C4001fA(i2, i, 0)), to, ((i5 << 3) & 112) | 1769472 | (i5 & 7168), 16);
            z4 = z5;
            str5 = str6;
            v = to.v();
            if (v != null) {
            }
        }
        str3 = str2;
        i6 = i4 & 32;
        if (i6 == 0) {
        }
        z3 = z2;
        if ((374491 & i5) == 74898) {
        }
        if (i8 != 0) {
        }
        if (i6 != 0) {
        }
        i7 = 0;
        while (true) {
            if (i7 >= str.length()) {
            }
            i7 += Character.charCount(codePointAt);
        }
        List list22 = C0651Gg0.H;
        int size22 = list22.size();
        AbstractC5833mT2.j(str4, str, ((ZK) list22.get(size22 > 0 ? Math.floorMod(str.hashCode(), size22) : 0)).a, z, null, AbstractC1416Np2.o(-1337527803, to, new C3750eA(str6, i, z5)), AbstractC1416Np2.o(882622366, to, new C4001fA(i2, i, 0)), to, ((i5 << 3) & 112) | 1769472 | (i5 & 7168), 16);
        z4 = z5;
        str5 = str6;
        v = to.v();
        if (v != null) {
        }
    }

    public static final void b(LY1 ly1, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        to.d0(-2016958008);
        to.b0(-1671088126);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (Q == c0767Hj0) {
            Q = AbstractC6217o03.g(Long.valueOf(ly1 != null ? ly1.a : -1L), c7562tO2);
            to.l0(Q);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
        Object k = AbstractC2628Zg2.k(-1671086176, to, false);
        if (k == c0767Hj0) {
            k = AbstractC6217o03.g(null, c7562tO2);
            to.l0(k);
        }
        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
        to.r(false);
        String g = p13.g(R.string.toolsui_carrom_flash_pocket, to);
        String g2 = p13.g(R.string.toolsui_carrom_flash_foul, to);
        String g3 = p13.g(R.string.toolsui_carrom_flash_queen, to);
        String g4 = p13.g(R.string.toolsui_carrom_flash_cover, to);
        AbstractC6793qJ2.e(to, new C4503hA(ly1, g2, g4, g3, g, interfaceC1367Nd1, interfaceC1367Nd12, null), ly1 != null ? Long.valueOf(ly1.a) : null);
        I61 e = AbstractC5426kr.e(C7363sb1.S, false);
        int i2 = to.P;
        InterfaceC3431ct1 n = to.n();
        InterfaceC0216Cb1 h = CP0.h(to, interfaceC0216Cb1);
        KO.f.getClass();
        C0995Jo0 c0995Jo0 = JO.b;
        if (!(to.a instanceof InterfaceC1693Qh)) {
            AbstractC7216s03.c();
            throw null;
        }
        to.f0();
        if (to.O) {
            to.m(c0995Jo0);
        } else {
            to.o0();
        }
        YQ2.c(to, JO.f, e);
        YQ2.c(to, JO.e, n);
        C6060nO c6060nO = JO.g;
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
            AbstractC4244g8.n(i2, to, i2, c6060nO);
        }
        YQ2.c(to, JO.d, h);
        a.c(((String) interfaceC1367Nd12.getValue()) != null, null, S40.a(null, 3).a(S40.c(null, 0.6f, 5)), S40.b(null, 3), null, AbstractC1416Np2.o(-295107158, to, new C4754iA(g2, interfaceC1367Nd12, 0)), to, 200064, 18);
        to.r(true);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8217w1(ly1, interfaceC0216Cb1, i, 9);
        }
    }

    public static final long c(float f, int i, long j, boolean z) {
        int i2 = Reader.READ_DONE;
        int i3 = ((z || EO2.a(i, 2)) && JQ.e(j)) ? JQ.i(j) : Integer.MAX_VALUE;
        if (JQ.k(j) != i3) {
            i3 = BU2.l(AbstractC5297kK2.a(f), JQ.k(j), i3);
        }
        int h = JQ.h(j);
        int min = Math.min(0, 262142);
        int min2 = i3 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i3, 262142);
        int d = I03.d(min2 == Integer.MAX_VALUE ? min : min2);
        if (h != Integer.MAX_VALUE) {
            i2 = Math.min(d, h);
        }
        return I03.a(min, min2, Math.min(d, 0), i2);
    }

    public static final GR1 d(Object obj) {
        if (obj != AbstractC5285kH2.a) {
            return (GR1) obj;
        }
        throw new IllegalStateException("Does not contain segment".toString());
    }

    public static final boolean e(Object obj) {
        return obj == AbstractC5285kH2.a;
    }

    public static final String f(C6758qB c6758qB, int i, String str, TO to) {
        String h;
        int i2;
        int i3;
        to.b0(-1311664240);
        if (c6758qB.c[18]) {
            i2 = -1545917647;
            i3 = R.string.toolsui_carrom_queen_board;
        } else {
            int i4 = c6758qB.d;
            boolean z = c6758qB.e;
            if (!z || i4 != i) {
                if (z) {
                    to.b0(-1545912136);
                    h = p13.h(R.string.toolsui_carrom_queen_theirs, new Object[]{str}, to);
                    to.r(false);
                } else if (i4 == i) {
                    i2 = -1545909324;
                    i3 = R.string.toolsui_carrom_queen_cover_me;
                } else {
                    to.b0(-1545907172);
                    h = p13.h(R.string.toolsui_carrom_queen_cover_them, new Object[]{str}, to);
                    to.r(false);
                }
                to.r(false);
                return h;
            }
            i2 = -1545914480;
            i3 = R.string.toolsui_carrom_queen_mine;
        }
        h = AT0.f(to, i2, i3, to, false);
        to.r(false);
        return h;
    }
}
