package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: vT2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8082vT2 {
    public static final void a(String str, boolean z, InterfaceC0216Cb1 interfaceC0216Cb1, String str2, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        to.d0(1348597211);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.h(z) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if ((i & 7168) == 0) {
            i3 |= to.g(str2) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? 16384 : 8192;
        }
        if ((i3 & 46811) == 9362 && to.F()) {
            to.V();
            interfaceC0216Cb12 = interfaceC0216Cb1;
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = 14;
            float f2 = 12;
            interfaceC0216Cb12 = c9113zb1;
            AbstractC8582xT2.d(d.d(c9113zb1, 1.0f), AbstractC0443Eg0.j0, C0651Gg0.c, CX2.a(1, C0651Gg0.h), new C9169zp1(f, f2, f, f2), AbstractC3385ci.g(10), null, AbstractC1416Np2.o(-954368886, to, new G4(str2, interfaceC0439Ef0, z, str)), to, 12804144, 64);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C4173fr(str, z, interfaceC0216Cb12, str2, interfaceC0439Ef0, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(String str, InterfaceC0439Ef0 interfaceC0439Ef0, String str2, InterfaceC0959Jf0 interfaceC0959Jf0, String str3, InterfaceC0439Ef0 interfaceC0439Ef02, boolean z, TO to, int i, int i2) {
        int i3;
        InterfaceC0959Jf0 interfaceC0959Jf02;
        int i4;
        String str4;
        int i5;
        InterfaceC0439Ef0 interfaceC0439Ef03;
        int i6;
        boolean z2;
        String str5;
        boolean z3;
        InterfaceC0439Ef0 interfaceC0439Ef04;
        C5276kF1 v;
        to.d0(-31841405);
        if ((i & 14) == 0) {
            i3 = (to.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= to.g(str2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i7 = i2 & 8;
        if (i7 != 0) {
            i3 |= 3072;
        } else if ((i & 7168) == 0) {
            interfaceC0959Jf02 = interfaceC0959Jf0;
            i3 |= to.i(interfaceC0959Jf02) ? 2048 : 1024;
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 24576;
            } else if ((57344 & i) == 0) {
                str4 = str3;
                i3 |= to.g(str4) ? 16384 : 8192;
                i5 = i2 & 32;
                if (i5 != 0) {
                    i3 |= 196608;
                } else if ((458752 & i) == 0) {
                    interfaceC0439Ef03 = interfaceC0439Ef02;
                    i3 |= to.i(interfaceC0439Ef03) ? 131072 : 65536;
                    i6 = i2 & 64;
                    if (i6 == 0) {
                        i3 |= 1572864;
                    } else if ((i & 3670016) == 0) {
                        z2 = z;
                        i3 |= to.h(z2) ? 1048576 : 524288;
                        if ((2995931 & i3) == 599186 || !to.F()) {
                            InterfaceC0959Jf0 interfaceC0959Jf03 = i7 != 0 ? null : interfaceC0959Jf02;
                            String str6 = i4 != 0 ? null : str4;
                            InterfaceC0439Ef0 interfaceC0439Ef05 = i5 == 0 ? interfaceC0439Ef03 : null;
                            boolean z4 = i6 != 0 ? false : z2;
                            boolean z5 = z4;
                            AbstractC7578tS2.a(interfaceC0439Ef0, AbstractC1416Np2.o(-529334213, to, new C0567Fl0(str6, interfaceC0439Ef05, z4)), null, AbstractC1416Np2.o(-793981703, to, new C0671Gl0(0, interfaceC0439Ef0, str2)), null, AbstractC1416Np2.o(-1058629193, to, new C4909in(str, 4)), interfaceC0959Jf03, AbstractC6304oM1.b(AbstractC0443Eg0.A), C0651Gg0.b, 0L, C0651Gg0.i, C0651Gg0.j, 0.0f, null, to, ((i3 >> 3) & 14) | 199728 | ((i3 << 9) & 3670016), 0, 12820);
                            interfaceC0959Jf02 = interfaceC0959Jf03;
                            str5 = str6;
                            z3 = z5;
                            interfaceC0439Ef04 = interfaceC0439Ef05;
                        } else {
                            to.V();
                            str5 = str4;
                            interfaceC0439Ef04 = interfaceC0439Ef03;
                            z3 = z2;
                        }
                        v = to.v();
                        if (v != null) {
                            v.d = new NI(str, interfaceC0439Ef0, str2, interfaceC0959Jf02, str5, interfaceC0439Ef04, z3, i, i2);
                            return;
                        }
                        return;
                    }
                    z2 = z;
                    if ((2995931 & i3) == 599186) {
                    }
                    if (i7 != 0) {
                    }
                    if (i4 != 0) {
                    }
                    if (i5 == 0) {
                    }
                    if (i6 != 0) {
                    }
                    boolean z52 = z4;
                    AbstractC7578tS2.a(interfaceC0439Ef0, AbstractC1416Np2.o(-529334213, to, new C0567Fl0(str6, interfaceC0439Ef05, z4)), null, AbstractC1416Np2.o(-793981703, to, new C0671Gl0(0, interfaceC0439Ef0, str2)), null, AbstractC1416Np2.o(-1058629193, to, new C4909in(str, 4)), interfaceC0959Jf03, AbstractC6304oM1.b(AbstractC0443Eg0.A), C0651Gg0.b, 0L, C0651Gg0.i, C0651Gg0.j, 0.0f, null, to, ((i3 >> 3) & 14) | 199728 | ((i3 << 9) & 3670016), 0, 12820);
                    interfaceC0959Jf02 = interfaceC0959Jf03;
                    str5 = str6;
                    z3 = z52;
                    interfaceC0439Ef04 = interfaceC0439Ef05;
                    v = to.v();
                    if (v != null) {
                    }
                }
                interfaceC0439Ef03 = interfaceC0439Ef02;
                i6 = i2 & 64;
                if (i6 == 0) {
                }
                z2 = z;
                if ((2995931 & i3) == 599186) {
                }
                if (i7 != 0) {
                }
                if (i4 != 0) {
                }
                if (i5 == 0) {
                }
                if (i6 != 0) {
                }
                boolean z522 = z4;
                AbstractC7578tS2.a(interfaceC0439Ef0, AbstractC1416Np2.o(-529334213, to, new C0567Fl0(str6, interfaceC0439Ef05, z4)), null, AbstractC1416Np2.o(-793981703, to, new C0671Gl0(0, interfaceC0439Ef0, str2)), null, AbstractC1416Np2.o(-1058629193, to, new C4909in(str, 4)), interfaceC0959Jf03, AbstractC6304oM1.b(AbstractC0443Eg0.A), C0651Gg0.b, 0L, C0651Gg0.i, C0651Gg0.j, 0.0f, null, to, ((i3 >> 3) & 14) | 199728 | ((i3 << 9) & 3670016), 0, 12820);
                interfaceC0959Jf02 = interfaceC0959Jf03;
                str5 = str6;
                z3 = z522;
                interfaceC0439Ef04 = interfaceC0439Ef05;
                v = to.v();
                if (v != null) {
                }
            }
            str4 = str3;
            i5 = i2 & 32;
            if (i5 != 0) {
            }
            interfaceC0439Ef03 = interfaceC0439Ef02;
            i6 = i2 & 64;
            if (i6 == 0) {
            }
            z2 = z;
            if ((2995931 & i3) == 599186) {
            }
            if (i7 != 0) {
            }
            if (i4 != 0) {
            }
            if (i5 == 0) {
            }
            if (i6 != 0) {
            }
            boolean z5222 = z4;
            AbstractC7578tS2.a(interfaceC0439Ef0, AbstractC1416Np2.o(-529334213, to, new C0567Fl0(str6, interfaceC0439Ef05, z4)), null, AbstractC1416Np2.o(-793981703, to, new C0671Gl0(0, interfaceC0439Ef0, str2)), null, AbstractC1416Np2.o(-1058629193, to, new C4909in(str, 4)), interfaceC0959Jf03, AbstractC6304oM1.b(AbstractC0443Eg0.A), C0651Gg0.b, 0L, C0651Gg0.i, C0651Gg0.j, 0.0f, null, to, ((i3 >> 3) & 14) | 199728 | ((i3 << 9) & 3670016), 0, 12820);
            interfaceC0959Jf02 = interfaceC0959Jf03;
            str5 = str6;
            z3 = z5222;
            interfaceC0439Ef04 = interfaceC0439Ef05;
            v = to.v();
            if (v != null) {
            }
        }
        interfaceC0959Jf02 = interfaceC0959Jf0;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        str4 = str3;
        i5 = i2 & 32;
        if (i5 != 0) {
        }
        interfaceC0439Ef03 = interfaceC0439Ef02;
        i6 = i2 & 64;
        if (i6 == 0) {
        }
        z2 = z;
        if ((2995931 & i3) == 599186) {
        }
        if (i7 != 0) {
        }
        if (i4 != 0) {
        }
        if (i5 == 0) {
        }
        if (i6 != 0) {
        }
        boolean z52222 = z4;
        AbstractC7578tS2.a(interfaceC0439Ef0, AbstractC1416Np2.o(-529334213, to, new C0567Fl0(str6, interfaceC0439Ef05, z4)), null, AbstractC1416Np2.o(-793981703, to, new C0671Gl0(0, interfaceC0439Ef0, str2)), null, AbstractC1416Np2.o(-1058629193, to, new C4909in(str, 4)), interfaceC0959Jf03, AbstractC6304oM1.b(AbstractC0443Eg0.A), C0651Gg0.b, 0L, C0651Gg0.i, C0651Gg0.j, 0.0f, null, to, ((i3 >> 3) & 14) | 199728 | ((i3 << 9) & 3670016), 0, 12820);
        interfaceC0959Jf02 = interfaceC0959Jf03;
        str5 = str6;
        z3 = z52222;
        interfaceC0439Ef04 = interfaceC0439Ef05;
        v = to.v();
        if (v != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x013e, code lost:
    
        if (r13 == r12) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(String str, InterfaceC0543Ff0 interfaceC0543Ff0, String str2, InterfaceC0216Cb1 interfaceC0216Cb1, String str3, int i, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i2, int i3) {
        int i4;
        InterfaceC0439Ef0 interfaceC0439Ef02;
        int i5;
        int i6;
        InterfaceC0439Ef0 interfaceC0439Ef03;
        String str4;
        boolean g;
        Object Q;
        boolean z;
        C0767Hj0 c0767Hj0;
        boolean z2;
        Object Q2;
        boolean z3;
        Object Q3;
        InterfaceC0439Ef0 interfaceC0439Ef04;
        int i7;
        String str5;
        C5276kF1 v;
        to.d0(-1139154868);
        if ((i2 & 14) == 0) {
            i4 = (to.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 112) == 0) {
            i4 |= to.i(interfaceC0543Ff0) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i4 |= to.g(str2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 7168) == 0) {
            i4 |= to.g(interfaceC0216Cb1) ? 2048 : 1024;
        }
        if ((57344 & i2) == 0) {
            i4 |= 8192;
        }
        int i8 = 196608 | i4;
        int i9 = i3 & 64;
        if (i9 != 0) {
            i8 = 1769472 | i4;
        } else if ((i2 & 3670016) == 0) {
            interfaceC0439Ef02 = interfaceC0439Ef0;
            i8 |= to.i(interfaceC0439Ef02) ? 1048576 : 524288;
            if ((2995931 & i8) == 599186 || !to.F()) {
                to.X();
                if ((i2 & 1) != 0 || to.D()) {
                    i5 = i8 & (-57345);
                    if (i9 != 0) {
                        interfaceC0439Ef02 = C1378Ng0.p0;
                    }
                    i6 = 7;
                    interfaceC0439Ef03 = interfaceC0439Ef02;
                    str4 = str2;
                } else {
                    to.V();
                    i5 = i8 & (-57345);
                    i6 = i;
                    interfaceC0439Ef03 = interfaceC0439Ef02;
                    str4 = str3;
                }
                to.s();
                C6054nM1 b = AbstractC6304oM1.b(AbstractC0443Eg0.W0 / 2);
                to.b0(2056864002);
                g = to.g(str4);
                Q = to.Q();
                C0767Hj0 c0767Hj02 = OO.a;
                if (!g || Q == c0767Hj02) {
                    Q = new J8(str4, 17);
                    to.l0(Q);
                }
                to.r(false);
                InterfaceC0216Cb1 b2 = AbstractC6832qT1.b(interfaceC0216Cb1, false, (InterfaceC0543Ff0) Q);
                C6655pl2 a = C6655pl2.a(AbstractC0547Fg0.D, C0651Gg0.i, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214);
                L62 l62 = new L62(C0651Gg0.q);
                C6013nC0 c6013nC0 = new C6013nC0(0, null, 0, i6, 119);
                to.b0(2056872816);
                int i10 = 3670016 & i5;
                z = i10 != 1048576;
                Object Q4 = to.Q();
                if (z) {
                    c0767Hj0 = c0767Hj02;
                } else {
                    c0767Hj0 = c0767Hj02;
                }
                Q4 = new C7741u7(interfaceC0439Ef03, 3);
                to.l0(Q4);
                InterfaceC0543Ff0 interfaceC0543Ff02 = (InterfaceC0543Ff0) Q4;
                to.r(false);
                to.b0(2056873488);
                z2 = i10 != 1048576;
                Q2 = to.Q();
                if (!z2 || Q2 == c0767Hj0) {
                    Q2 = new C7741u7(interfaceC0439Ef03, 4);
                    to.l0(Q2);
                }
                InterfaceC0543Ff0 interfaceC0543Ff03 = (InterfaceC0543Ff0) Q2;
                to.r(false);
                to.b0(2056874224);
                z3 = i10 != 1048576;
                Q3 = to.Q();
                if (!z3 || Q3 == c0767Hj0) {
                    Q3 = new C7741u7(interfaceC0439Ef03, 5);
                    to.l0(Q3);
                }
                to.r(false);
                AbstractC0266Co.a(str, interfaceC0543Ff0, b2, false, false, a, c6013nC0, new C5513lC0(interfaceC0543Ff02, interfaceC0543Ff03, null, (InterfaceC0543Ff0) Q3, 28), true, 0, 0, null, null, null, l62, AbstractC1416Np2.o(-1233055146, to, new C2226Vk0(b, str, str2, 1)), to, 100663296 | (i5 & 14) | (i5 & 112), 196608, 15896);
                interfaceC0439Ef04 = interfaceC0439Ef03;
                i7 = i6;
                str5 = str4;
            } else {
                to.V();
                str5 = str3;
                i7 = i;
                interfaceC0439Ef04 = interfaceC0439Ef02;
            }
            v = to.v();
            if (v == null) {
                v.d = new C0775Hl0(str, interfaceC0543Ff0, str2, interfaceC0216Cb1, str5, i7, interfaceC0439Ef04, i2, i3);
                return;
            }
            return;
        }
        interfaceC0439Ef02 = interfaceC0439Ef0;
        if ((2995931 & i8) == 599186) {
        }
        to.X();
        if ((i2 & 1) != 0) {
        }
        i5 = i8 & (-57345);
        if (i9 != 0) {
        }
        i6 = 7;
        interfaceC0439Ef03 = interfaceC0439Ef02;
        str4 = str2;
        to.s();
        C6054nM1 b3 = AbstractC6304oM1.b(AbstractC0443Eg0.W0 / 2);
        to.b0(2056864002);
        g = to.g(str4);
        Q = to.Q();
        C0767Hj0 c0767Hj022 = OO.a;
        if (!g) {
        }
        Q = new J8(str4, 17);
        to.l0(Q);
        to.r(false);
        InterfaceC0216Cb1 b22 = AbstractC6832qT1.b(interfaceC0216Cb1, false, (InterfaceC0543Ff0) Q);
        C6655pl2 a2 = C6655pl2.a(AbstractC0547Fg0.D, C0651Gg0.i, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214);
        L62 l622 = new L62(C0651Gg0.q);
        C6013nC0 c6013nC02 = new C6013nC0(0, null, 0, i6, 119);
        to.b0(2056872816);
        int i102 = 3670016 & i5;
        if (i102 != 1048576) {
        }
        Object Q42 = to.Q();
        if (z) {
        }
        Q42 = new C7741u7(interfaceC0439Ef03, 3);
        to.l0(Q42);
        InterfaceC0543Ff0 interfaceC0543Ff022 = (InterfaceC0543Ff0) Q42;
        to.r(false);
        to.b0(2056873488);
        if (i102 != 1048576) {
        }
        Q2 = to.Q();
        if (!z2) {
        }
        Q2 = new C7741u7(interfaceC0439Ef03, 4);
        to.l0(Q2);
        InterfaceC0543Ff0 interfaceC0543Ff032 = (InterfaceC0543Ff0) Q2;
        to.r(false);
        to.b0(2056874224);
        if (i102 != 1048576) {
        }
        Q3 = to.Q();
        if (!z3) {
        }
        Q3 = new C7741u7(interfaceC0439Ef03, 5);
        to.l0(Q3);
        to.r(false);
        AbstractC0266Co.a(str, interfaceC0543Ff0, b22, false, false, a2, c6013nC02, new C5513lC0(interfaceC0543Ff022, interfaceC0543Ff032, null, (InterfaceC0543Ff0) Q3, 28), true, 0, 0, null, null, null, l622, AbstractC1416Np2.o(-1233055146, to, new C2226Vk0(b3, str, str2, 1)), to, 100663296 | (i5 & 14) | (i5 & 112), 196608, 15896);
        interfaceC0439Ef04 = interfaceC0439Ef03;
        i7 = i6;
        str5 = str4;
        v = to.v();
        if (v == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(String str, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, TO to, int i, int i2) {
        int i3;
        boolean z2;
        C5276kF1 v;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        boolean z3;
        to.d0(-842730556);
        if ((i & 14) == 0) {
            i3 = (to.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i3 | 48;
        int i5 = i2 & 4;
        if (i5 != 0) {
            i4 = i3 | 432;
        } else if ((i & 896) == 0) {
            z2 = z;
            i4 |= to.h(z2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            if ((i4 & 731) == 146 || !to.F()) {
                C9113zb1 c9113zb1 = C9113zb1.b;
                if (i5 != 0) {
                    z2 = false;
                }
                boolean z4 = z2;
                if (str != null || AbstractC2396Xa2.p(str)) {
                    v = to.v();
                    if (v == null) {
                        v.d = new C0879Il0(str, c9113zb1, z4, i, i2, 0);
                        return;
                    }
                    return;
                }
                AbstractC2020Tk2.b(str, c9113zb1, z4 ? C0651Gg0.z : C0651Gg0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.O, to, i4 & 126, 1572864, 65528);
                interfaceC0216Cb12 = c9113zb1;
                z3 = z4;
            } else {
                to.V();
                interfaceC0216Cb12 = interfaceC0216Cb1;
                z3 = z2;
            }
            C5276kF1 v2 = to.v();
            if (v2 != null) {
                v2.d = new C0879Il0(str, interfaceC0216Cb12, z3, i, i2, 1);
                return;
            }
            return;
        }
        z2 = z;
        if ((i4 & 731) == 146) {
        }
        C9113zb1 c9113zb12 = C9113zb1.b;
        if (i5 != 0) {
        }
        boolean z42 = z2;
        if (str != null) {
        }
        v = to.v();
        if (v == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, InterfaceC2629Zh interfaceC2629Zh, C5802mM c5802mM, TO to, int i, int i2) {
        InterfaceC2629Zh interfaceC2629Zh2;
        InterfaceC2629Zh interfaceC2629Zh3;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        boolean z2;
        to.d0(-1368074801);
        int i3 = i | 54;
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 = i | 438;
        } else if ((i & 896) == 0) {
            interfaceC2629Zh2 = interfaceC2629Zh;
            i3 |= to.g(interfaceC2629Zh) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            if ((i & 7168) == 0) {
                i3 |= to.i(c5802mM) ? 2048 : 1024;
            }
            if ((i3 & 5851) == 1170 || !to.F()) {
                C9113zb1 c9113zb1 = C9113zb1.b;
                if (i4 == 0) {
                    C7562tO2 c7562tO2 = AbstractC3385ci.a;
                    interfaceC2629Zh3 = AbstractC3385ci.g(AbstractC0443Eg0.d);
                } else {
                    interfaceC2629Zh3 = interfaceC2629Zh2;
                }
                InterfaceC0216Cb1 b = XT2.b(a.b(d.c, C0651Gg0.a, PO2.a));
                to.b0(761033457);
                InterfaceC0216Cb1 e = FY2.e(c9113zb1, FY2.d(0, to, 0, 1));
                to.r(false);
                InterfaceC0216Cb1 k = b.k(e);
                float f = AbstractC0443Eg0.b;
                InterfaceC0216Cb1 p = androidx.compose.foundation.layout.a.p(k, f, AbstractC0443Eg0.a, f, AbstractC0443Eg0.c);
                int i5 = (i3 & 7168) | ((i3 >> 3) & 112);
                C7547tL a = AbstractC7047rL.a(interfaceC2629Zh3, C7363sb1.a0, to, (i5 >> 3) & 14);
                int i6 = to.P;
                InterfaceC3431ct1 n = to.n();
                InterfaceC0216Cb1 h = CP0.h(to, p);
                KO.f.getClass();
                C0995Jo0 c0995Jo0 = JO.b;
                if (to.a instanceof InterfaceC1693Qh) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    to.m(c0995Jo0);
                } else {
                    to.o0();
                }
                YQ2.c(to, JO.f, a);
                YQ2.c(to, JO.e, n);
                C6060nO c6060nO = JO.g;
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                    AbstractC4244g8.n(i6, to, i6, c6060nO);
                }
                YQ2.c(to, JO.d, h);
                c5802mM.i(C7797uL.a, to, Integer.valueOf(((i5 >> 6) & 112) | 6));
                to.r(true);
                interfaceC2629Zh2 = interfaceC2629Zh3;
                interfaceC0216Cb12 = c9113zb1;
                z2 = true;
            } else {
                to.V();
                interfaceC0216Cb12 = interfaceC0216Cb1;
                z2 = z;
            }
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new C4992j70(interfaceC0216Cb12, z2, interfaceC2629Zh2, c5802mM, i, i2);
                return;
            }
            return;
        }
        interfaceC2629Zh2 = interfaceC2629Zh;
        if ((i & 7168) == 0) {
        }
        if ((i3 & 5851) == 1170) {
        }
        C9113zb1 c9113zb12 = C9113zb1.b;
        if (i4 == 0) {
        }
        InterfaceC0216Cb1 b2 = XT2.b(a.b(d.c, C0651Gg0.a, PO2.a));
        to.b0(761033457);
        InterfaceC0216Cb1 e2 = FY2.e(c9113zb12, FY2.d(0, to, 0, 1));
        to.r(false);
        InterfaceC0216Cb1 k2 = b2.k(e2);
        float f2 = AbstractC0443Eg0.b;
        InterfaceC0216Cb1 p2 = androidx.compose.foundation.layout.a.p(k2, f2, AbstractC0443Eg0.a, f2, AbstractC0443Eg0.c);
        int i52 = (i3 & 7168) | ((i3 >> 3) & 112);
        C7547tL a2 = AbstractC7047rL.a(interfaceC2629Zh3, C7363sb1.a0, to, (i52 >> 3) & 14);
        int i62 = to.P;
        InterfaceC3431ct1 n2 = to.n();
        InterfaceC0216Cb1 h2 = CP0.h(to, p2);
        KO.f.getClass();
        C0995Jo0 c0995Jo02 = JO.b;
        if (to.a instanceof InterfaceC1693Qh) {
        }
    }

    public static final void f(int i, TO to, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, String str, String str2) {
        int i2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        to.d0(-447119303);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.g(str2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2 | 3072;
        if ((i3 & 5851) == 1170 && to.F()) {
            to.V();
            interfaceC0216Cb12 = interfaceC0216Cb1;
        } else {
            interfaceC0216Cb12 = C9113zb1.b;
            InterfaceC0216Cb1 d = d.d(interfaceC0216Cb12, 1.0f);
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.g(6), C7363sb1.Y, to, 54);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, d);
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
            YQ2.c(to, JO.f, b);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            L62 l62 = C7402sl0.a;
            C1854Rv0 c1854Rv0 = (C1854Rv0) C7402sl0.f.getValue();
            long j = C0651Gg0.i;
            AbstractC5333kT2.e(c1854Rv0, str2, j, AbstractC0443Eg0.I0, AbstractC0443Eg0.J0, interfaceC0439Ef0, null, 0L, to, ((i3 >> 3) & 112) | 27648 | ((i3 << 12) & 458752), 192);
            C6655pl2 c6655pl2 = AbstractC0547Fg0.l;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC2020Tk2.b(str, AbstractC6832qT1.b(new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), false, C7652tl0.a0), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, c6655pl2, to, i3 & 14, 1575936, 57336);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6653pl0(str, interfaceC0439Ef0, str2, interfaceC0216Cb12, i);
        }
    }

    public static void g(String str, boolean z) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void h(Handler handler) {
        Looper myLooper = Looper.myLooper();
        if (myLooper != handler.getLooper()) {
            throw new IllegalStateException(AT0.i("Must be called on ", handler.getLooper().getThread().getName(), " thread, but got ", myLooper != null ? myLooper.getThread().getName() : "null current looper", "."));
        }
    }

    public static void i(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Given String is empty or null");
        }
    }

    public static void j(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException(str2);
        }
    }

    public static void k(Object obj) {
        if (obj == null) {
            throw new NullPointerException("null reference");
        }
    }

    public static void l(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void m(String str, boolean z) {
        if (!z) {
            throw new IllegalStateException(str);
        }
    }

    public static final C6655pl2 n(C6655pl2 c6655pl2, TO to) {
        to.b0(851504510);
        PW pw = (PW) to.l(AbstractC3560dP.f);
        if (pw.n() == 1.0f) {
            to.r(false);
            return c6655pl2;
        }
        C7494t72 c7494t72 = c6655pl2.a;
        long g = UO2.g(C7404sl2.c(c7494t72.b) / pw.n(), 4294967296L);
        C2351Wp1 c2351Wp1 = c6655pl2.b;
        boolean z = !UO2.f(c2351Wp1.c);
        long j = c2351Wp1.c;
        long g2 = z ? UO2.g(C7404sl2.c(j) / pw.n(), 4294967296L) : j;
        long j2 = c7494t72.h;
        C6655pl2 a = C6655pl2.a(c6655pl2, 0L, g, null, null, null, null, UO2.f(j2) ^ true ? UO2.g(C7404sl2.c(j2) / pw.n(), 4294967296L) : j2, null, 0, g2, null, null, 16646013);
        to.r(false);
        return a;
    }

    public static final C0745Hd2 o(TO to) {
        to.b0(80071022);
        long j = C0651Gg0.s;
        long j2 = C0651Gg0.q;
        C0745Hd2 e = AbstractC5285kH2.e(j, j2, j2, C0651Gg0.j, C0651Gg0.c, C0651Gg0.h, to, 65416);
        to.r(false);
        return e;
    }

    public static Intent p(Context context, Uri uri) {
        Object rk1;
        List<ResolveInfo> queryIntentActivities;
        Object obj;
        PackageManager.ResolveInfoFlags of;
        Intent addFlags = new Intent("android.intent.action.VIEW").setDataAndType(uri, "application/vnd.android.package-archive").addFlags(1);
        try {
            PackageManager packageManager = context.getPackageManager();
            if (Build.VERSION.SDK_INT >= 33) {
                of = PackageManager.ResolveInfoFlags.of(1048576L);
                queryIntentActivities = packageManager.queryIntentActivities(addFlags, of);
            } else {
                queryIntentActivities = packageManager.queryIntentActivities(addFlags, 1048576);
            }
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = queryIntentActivities.iterator();
            while (it.hasNext()) {
                ActivityInfo activityInfo = ((ResolveInfo) it.next()).activityInfo;
                String str = activityInfo != null ? activityInfo.packageName : null;
                if (str != null) {
                    arrayList.add(str);
                }
            }
            List E = SK.E(arrayList);
            Iterator it2 = E.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (AbstractC1564Pa2.x((String) obj, "packageinstaller", false)) {
                    break;
                }
            }
            rk1 = (String) obj;
            if (rk1 == null) {
                rk1 = (String) SK.i0(E);
            }
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        String str2 = (String) (rk1 instanceof RK1 ? null : rk1);
        if (str2 != null) {
            addFlags.setPackage(str2);
        }
        return addFlags;
    }

    public static boolean q(Context context, Uri uri, Context context2) {
        Object rk1;
        Intent p = p(context, uri);
        if (context2 == null) {
            p.addFlags(268435456);
        } else {
            context = context2;
        }
        try {
            context.startActivity(p);
            rk1 = C0589Fq2.a;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return !(rk1 instanceof RK1);
    }

    public static C3507dB2 r(JSONObject jSONObject) {
        List list;
        int optInt = jSONObject.optInt("id", -1);
        if (optInt <= 0) {
            return null;
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("options");
        int optInt2 = jSONObject.optInt("maxlength", -1);
        String o = C6035nH2.o("tag", jSONObject);
        Locale locale = Locale.ROOT;
        String lowerCase = o.toLowerCase(locale);
        String lowerCase2 = C6035nH2.o("type", jSONObject).toLowerCase(locale);
        String lowerCase3 = C6035nH2.o("role", jSONObject).toLowerCase(locale);
        String o2 = C6035nH2.o("label", jSONObject);
        String o3 = C6035nH2.o("text", jSONObject);
        String o4 = C6035nH2.o("placeholder", jSONObject);
        String o5 = C6035nH2.o("name", jSONObject);
        String o6 = C6035nH2.o("hid", jSONObject);
        String lowerCase4 = C6035nH2.o("ac", jSONObject).toLowerCase(locale);
        String lowerCase5 = C6035nH2.o("im", jSONObject).toLowerCase(locale);
        String o7 = C6035nH2.o("value", jSONObject);
        boolean optBoolean = jSONObject.optBoolean("filled", false);
        Boolean valueOf = (!jSONObject.has("checked") || jSONObject.isNull("checked")) ? null : Boolean.valueOf(jSONObject.optBoolean("checked"));
        boolean optBoolean2 = jSONObject.optBoolean("required", false);
        boolean optBoolean3 = jSONObject.optBoolean("visible", true);
        boolean optBoolean4 = jSONObject.optBoolean("disabled", false);
        boolean optBoolean5 = jSONObject.optBoolean("readonly", false);
        int i = (optInt2 < 0 || optInt2 >= 100001) ? -1 : optInt2;
        int optInt3 = jSONObject.optInt("form", -1);
        boolean optBoolean6 = jSONObject.optBoolean("submit", false);
        String o8 = C6035nH2.o("href", jSONObject);
        if (optJSONArray == null) {
            list = H30.N;
        } else {
            C9204zy0 v = BU2.v(0, optJSONArray.length());
            ArrayList arrayList = new ArrayList(UK.t(v, 10));
            Iterator it = v.iterator();
            while (((C8954yy0) it).P) {
                arrayList.add(optJSONArray.optString(((AbstractC7704ty0) it).a()));
            }
            list = arrayList;
        }
        return new C3507dB2(optInt, lowerCase, lowerCase2, lowerCase3, o2, o3, o4, o5, o6, lowerCase4, lowerCase5, o7, optBoolean, valueOf, optBoolean2, optBoolean3, optBoolean4, optBoolean5, i, optInt3, optBoolean6, o8, list, jSONObject.optInt("sel", -1), jSONObject.optBoolean("optEmpty", true));
    }
}
