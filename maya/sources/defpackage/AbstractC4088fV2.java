package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.ui.draw.a;
import androidx.security.crypto.MasterKey;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: fV2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4088fV2 {
    /* JADX WARN: Removed duplicated region for block: B:101:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(AbstractC1519Op1 abstractC1519Op1, String str, InterfaceC0216Cb1 interfaceC0216Cb1, P8 p8, KR kr, float f, AbstractC3043bL abstractC3043bL, TO to, int i, int i2) {
        int i3;
        P8 p82;
        int i4;
        KR kr2;
        int i5;
        float f2;
        int i6;
        AbstractC3043bL abstractC3043bL2;
        KR kr3;
        float f3;
        P8 p83;
        AbstractC3043bL abstractC3043bL3;
        to.d0(1142754848);
        if ((i & 6) == 0) {
            i3 = (to.i(abstractC1519Op1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= to.g(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= to.g(interfaceC0216Cb1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i7 = i2 & 8;
        if (i7 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            p82 = p8;
            i3 |= to.g(p82) ? 2048 : 1024;
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                kr2 = kr;
                i3 |= to.g(kr2) ? 16384 : 8192;
                i5 = i2 & 32;
                if (i5 != 0) {
                    i3 |= 196608;
                } else if ((196608 & i) == 0) {
                    f2 = f;
                    i3 |= to.d(f2) ? 131072 : 65536;
                    i6 = i2 & 64;
                    if (i6 == 0) {
                        i3 |= 1572864;
                    } else if ((1572864 & i) == 0) {
                        abstractC3043bL2 = abstractC3043bL;
                        i3 |= to.g(abstractC3043bL2) ? 1048576 : 524288;
                        if ((599187 & i3) == 599186 || !to.F()) {
                            if (i7 != 0) {
                                p82 = C7363sb1.S;
                            }
                            kr3 = i4 != 0 ? JR.b : kr2;
                            f3 = i5 != 0 ? 1.0f : f2;
                            AbstractC3043bL abstractC3043bL4 = i6 != 0 ? null : abstractC3043bL2;
                            InterfaceC0216Cb1 interfaceC0216Cb12 = C9113zb1.b;
                            if (str != null) {
                                to.b0(1040258775);
                                boolean z = (i3 & 112) == 32;
                                Object Q = to.Q();
                                if (z || Q == OO.a) {
                                    Q = new J8(str, 23);
                                    to.l0(Q);
                                }
                                interfaceC0216Cb12 = AbstractC6832qT1.b(interfaceC0216Cb12, false, (InterfaceC0543Ff0) Q);
                                to.r(false);
                            } else {
                                to.b0(1040398089);
                                to.r(false);
                            }
                            InterfaceC0216Cb1 d = a.d(LZ2.g(interfaceC0216Cb1.k(interfaceC0216Cb12)), abstractC1519Op1, p82, kr3, f3, abstractC3043bL4, 2);
                            C1561Pa c1561Pa = C1561Pa.h;
                            int i8 = to.P;
                            InterfaceC0216Cb1 h = CP0.h(to, d);
                            InterfaceC3431ct1 n = to.n();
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
                            YQ2.c(to, JO.f, c1561Pa);
                            YQ2.c(to, JO.e, n);
                            YQ2.c(to, JO.d, h);
                            C6060nO c6060nO = JO.g;
                            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i8))) {
                                AbstractC4244g8.n(i8, to, i8, c6060nO);
                            }
                            to.r(true);
                            p83 = p82;
                            abstractC3043bL3 = abstractC3043bL4;
                        } else {
                            to.V();
                            p83 = p82;
                            kr3 = kr2;
                            f3 = f2;
                            abstractC3043bL3 = abstractC3043bL2;
                        }
                        C5276kF1 v = to.v();
                        if (v != null) {
                            v.d = new C3935eu0(abstractC1519Op1, str, interfaceC0216Cb1, p83, kr3, f3, abstractC3043bL3, i, i2);
                            return;
                        }
                        return;
                    }
                    abstractC3043bL2 = abstractC3043bL;
                    if ((599187 & i3) == 599186) {
                    }
                    if (i7 != 0) {
                    }
                    if (i4 != 0) {
                    }
                    if (i5 != 0) {
                    }
                    if (i6 != 0) {
                    }
                    InterfaceC0216Cb1 interfaceC0216Cb122 = C9113zb1.b;
                    if (str != null) {
                    }
                    InterfaceC0216Cb1 d2 = a.d(LZ2.g(interfaceC0216Cb1.k(interfaceC0216Cb122)), abstractC1519Op1, p82, kr3, f3, abstractC3043bL4, 2);
                    C1561Pa c1561Pa2 = C1561Pa.h;
                    int i82 = to.P;
                    InterfaceC0216Cb1 h2 = CP0.h(to, d2);
                    InterfaceC3431ct1 n2 = to.n();
                    KO.f.getClass();
                    C0995Jo0 c0995Jo02 = JO.b;
                    if (!(to.a instanceof InterfaceC1693Qh)) {
                    }
                }
                f2 = f;
                i6 = i2 & 64;
                if (i6 == 0) {
                }
                abstractC3043bL2 = abstractC3043bL;
                if ((599187 & i3) == 599186) {
                }
                if (i7 != 0) {
                }
                if (i4 != 0) {
                }
                if (i5 != 0) {
                }
                if (i6 != 0) {
                }
                InterfaceC0216Cb1 interfaceC0216Cb1222 = C9113zb1.b;
                if (str != null) {
                }
                InterfaceC0216Cb1 d22 = a.d(LZ2.g(interfaceC0216Cb1.k(interfaceC0216Cb1222)), abstractC1519Op1, p82, kr3, f3, abstractC3043bL4, 2);
                C1561Pa c1561Pa22 = C1561Pa.h;
                int i822 = to.P;
                InterfaceC0216Cb1 h22 = CP0.h(to, d22);
                InterfaceC3431ct1 n22 = to.n();
                KO.f.getClass();
                C0995Jo0 c0995Jo022 = JO.b;
                if (!(to.a instanceof InterfaceC1693Qh)) {
                }
            }
            kr2 = kr;
            i5 = i2 & 32;
            if (i5 != 0) {
            }
            f2 = f;
            i6 = i2 & 64;
            if (i6 == 0) {
            }
            abstractC3043bL2 = abstractC3043bL;
            if ((599187 & i3) == 599186) {
            }
            if (i7 != 0) {
            }
            if (i4 != 0) {
            }
            if (i5 != 0) {
            }
            if (i6 != 0) {
            }
            InterfaceC0216Cb1 interfaceC0216Cb12222 = C9113zb1.b;
            if (str != null) {
            }
            InterfaceC0216Cb1 d222 = a.d(LZ2.g(interfaceC0216Cb1.k(interfaceC0216Cb12222)), abstractC1519Op1, p82, kr3, f3, abstractC3043bL4, 2);
            C1561Pa c1561Pa222 = C1561Pa.h;
            int i8222 = to.P;
            InterfaceC0216Cb1 h222 = CP0.h(to, d222);
            InterfaceC3431ct1 n222 = to.n();
            KO.f.getClass();
            C0995Jo0 c0995Jo0222 = JO.b;
            if (!(to.a instanceof InterfaceC1693Qh)) {
            }
        }
        p82 = p8;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        kr2 = kr;
        i5 = i2 & 32;
        if (i5 != 0) {
        }
        f2 = f;
        i6 = i2 & 64;
        if (i6 == 0) {
        }
        abstractC3043bL2 = abstractC3043bL;
        if ((599187 & i3) == 599186) {
        }
        if (i7 != 0) {
        }
        if (i4 != 0) {
        }
        if (i5 != 0) {
        }
        if (i6 != 0) {
        }
        InterfaceC0216Cb1 interfaceC0216Cb122222 = C9113zb1.b;
        if (str != null) {
        }
        InterfaceC0216Cb1 d2222 = a.d(LZ2.g(interfaceC0216Cb1.k(interfaceC0216Cb122222)), abstractC1519Op1, p82, kr3, f3, abstractC3043bL4, 2);
        C1561Pa c1561Pa2222 = C1561Pa.h;
        int i82222 = to.P;
        InterfaceC0216Cb1 h2222 = CP0.h(to, d2222);
        InterfaceC3431ct1 n2222 = to.n();
        KO.f.getClass();
        C0995Jo0 c0995Jo02222 = JO.b;
        if (!(to.a instanceof InterfaceC1693Qh)) {
        }
    }

    public static final void b(C4109fb c4109fb, String str, InterfaceC0216Cb1 interfaceC0216Cb1, KR kr, TO to, int i, int i2) {
        C2657Zo c2657Zo = C7363sb1.S;
        KR kr2 = (i2 & 16) != 0 ? JR.b : kr;
        boolean g = to.g(c4109fb);
        Object Q = to.Q();
        if (g || Q == OO.a) {
            C3163bp c3163bp = new C3163bp(c4109fb, 0L, OX2.a(c4109fb.a.getWidth(), c4109fb.a.getHeight()));
            c3163bp.h = 1;
            to.l0(c3163bp);
            Q = c3163bp;
        }
        a((C3163bp) Q, str, interfaceC0216Cb1, c2657Zo, kr2, 1.0f, null, to, i & 4194288, 0);
    }

    public static C1825Ro c(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_battery_saver", 0);
            return new C1825Ro(sharedPreferences.getBoolean("enabled", false), sharedPreferences.getBoolean("keep_wake_word", true), sharedPreferences.getBoolean("keep_screen_awareness", false), sharedPreferences.getBoolean("keep_guardian_monitor", false), sharedPreferences.getBoolean("keep_character", false));
        } catch (Exception unused) {
            return new C1825Ro(false, true, false, false, false);
        }
    }

    public static C4278gG1 d(EnumC7197rw1 enumC7197rw1) {
        int ordinal = enumC7197rw1.ordinal();
        if (ordinal == 0) {
            return C4278gG1.h;
        }
        if (ordinal == 1) {
            return C4278gG1.i;
        }
        throw new RuntimeException();
    }

    public static List e(String str) {
        return str.equals("facebook") ? Collections.singletonList(EnumC7197rw1.R) : str.equals("both") ? TK.m(EnumC7197rw1.Q, EnumC7197rw1.R) : Collections.singletonList(EnumC7197rw1.Q);
    }

    public static C1929So f(Context context) {
        C1825Ro c = c(context);
        boolean z = AbstractC3098bY2.a;
        C8363wb1 c8363wb1 = C8363wb1.a;
        return new C1929So(c, z, C8363wb1.c());
    }

    public static void g(Context context, String str, boolean z) {
        try {
            context.getApplicationContext().getSharedPreferences("maya_battery_saver", 0).edit().putBoolean(str, z).apply();
        } catch (Throwable unused) {
        }
    }

    public static int h(Set set) {
        Iterator it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i += next != null ? next.hashCode() : 0;
        }
        return i;
    }

    public static boolean i(Set set, Collection collection) {
        collection.getClass();
        if (collection instanceof NL2) {
            collection = ((NL2) collection).a();
        }
        boolean z = false;
        if (!(collection instanceof Set) || collection.size() <= set.size()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z |= set.remove(it.next());
            }
            return z;
        }
        Iterator it2 = set.iterator();
        collection.getClass();
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }
}
