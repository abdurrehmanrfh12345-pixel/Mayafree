package defpackage;

import androidx.security.crypto.MasterKey;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Map;

/* renamed from: Tk2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2020Tk2 {
    public static final C4061fP a = new C4061fP(C5253k92.Y, C7562tO2.d0);

    public static final void a(C6655pl2 c6655pl2, InterfaceC0959Jf0 interfaceC0959Jf0, TO to, int i) {
        int i2;
        to.d0(-460300127);
        if ((i & 6) == 0) {
            i2 = (to.g(c6655pl2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.i(interfaceC0959Jf0) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && to.F()) {
            to.V();
        } else {
            C4061fP c4061fP = a;
            AbstractC8466x03.a(c4061fP.a(((C6655pl2) to.l(c4061fP)).d(c6655pl2)), interfaceC0959Jf0, to, (i2 & 112) | 8);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6126ne1(c6655pl2, interfaceC0959Jf0, i, 13);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0239  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(String str, InterfaceC0216Cb1 interfaceC0216Cb1, long j, long j2, C2510Yd0 c2510Yd0, C3370ce0 c3370ce0, AbstractC0223Cd0 abstractC0223Cd0, long j3, C2224Vj2 c2224Vj2, C1496Oj2 c1496Oj2, long j4, int i, boolean z, int i2, int i3, InterfaceC0543Ff0 interfaceC0543Ff0, C6655pl2 c6655pl2, TO to, int i4, int i5, int i6) {
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        AbstractC0223Cd0 abstractC0223Cd02;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        long j5;
        long j6;
        C2510Yd0 c2510Yd02;
        C3370ce0 c3370ce02;
        long j7;
        C1496Oj2 c1496Oj22;
        long j8;
        int i21;
        boolean z2;
        int i22;
        InterfaceC0543Ff0 interfaceC0543Ff02;
        C2224Vj2 c2224Vj22;
        int i23;
        int i24;
        C6655pl2 c6655pl22;
        long b;
        boolean z3;
        int i25;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        boolean z4;
        C1496Oj2 c1496Oj23;
        long j9;
        long j10;
        int i26;
        int i27;
        C2510Yd0 c2510Yd03;
        long j11;
        C6655pl2 c6655pl23;
        C3370ce0 c3370ce03;
        AbstractC0223Cd0 abstractC0223Cd03;
        InterfaceC0543Ff0 interfaceC0543Ff03;
        long j12;
        C2224Vj2 c2224Vj23;
        to.d0(-2055108902);
        if ((i4 & 6) == 0) {
            i7 = (to.g(str) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        int i28 = i6 & 2;
        if (i28 != 0) {
            i7 |= 48;
        } else if ((i4 & 48) == 0) {
            i7 |= to.g(interfaceC0216Cb1) ? 32 : 16;
            i8 = i6 & 4;
            if (i8 == 0) {
                i7 |= 384;
            } else if ((i4 & 384) == 0) {
                i7 |= to.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            }
            i9 = i6 & 8;
            if (i9 == 0) {
                i7 |= 3072;
            } else if ((i4 & 3072) == 0) {
                i7 |= to.f(j2) ? 2048 : 1024;
            }
            int i29 = i7 | 24576;
            i10 = i6 & 32;
            if (i10 == 0) {
                i29 = i7 | 221184;
            } else if ((i4 & 196608) == 0) {
                i29 |= to.g(c3370ce0) ? 131072 : 65536;
                i11 = i6 & 64;
                int i30 = 524288;
                if (i11 != 0) {
                    i29 |= 1572864;
                    abstractC0223Cd02 = abstractC0223Cd0;
                } else {
                    abstractC0223Cd02 = abstractC0223Cd0;
                    if ((i4 & 1572864) == 0) {
                        i29 |= to.g(abstractC0223Cd02) ? 1048576 : 524288;
                    }
                }
                i12 = i6 & 128;
                if (i12 != 0) {
                    i29 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    i29 |= to.f(j3) ? 8388608 : 4194304;
                }
                i13 = i29 | 100663296;
                i14 = i6 & 512;
                if (i14 != 0) {
                    i13 = i29 | 905969664;
                } else if ((805306368 & i4) == 0) {
                    i13 |= to.g(c1496Oj2) ? 536870912 : 268435456;
                    i15 = i6 & 1024;
                    if (i15 == 0) {
                        i16 = i5 | 6;
                    } else if ((i5 & 6) == 0) {
                        i16 = i5 | (to.f(j4) ? 4 : 2);
                    } else {
                        i16 = i5;
                    }
                    i17 = i6 & 2048;
                    if (i17 == 0) {
                        i16 |= 48;
                    } else if ((i5 & 48) == 0) {
                        i16 |= to.e(i) ? 32 : 16;
                    }
                    int i31 = i16;
                    i18 = i6 & 4096;
                    if (i18 == 0) {
                        i31 |= 384;
                    } else if ((i5 & 384) == 0) {
                        i31 |= to.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                        i19 = i6 & 8192;
                        if (i19 != 0) {
                            i31 |= 3072;
                        } else if ((i5 & 3072) == 0) {
                            i31 |= to.e(i2) ? 2048 : 1024;
                            int i32 = i31 | 24576;
                            i20 = i6 & 32768;
                            if (i20 == 0) {
                                i32 = i31 | 221184;
                            } else if ((i5 & 196608) == 0) {
                                i32 |= to.i(interfaceC0543Ff0) ? 131072 : 65536;
                                if ((i5 & 1572864) == 0) {
                                    if ((i6 & 65536) == 0 && to.g(c6655pl2)) {
                                        i30 = 1048576;
                                    }
                                    i32 |= i30;
                                }
                                if ((i13 & 306783379) != 306783378 && (599187 & i32) == 599186 && to.F()) {
                                    to.V();
                                    interfaceC0216Cb13 = interfaceC0216Cb1;
                                    j9 = j;
                                    j11 = j2;
                                    c2510Yd03 = c2510Yd0;
                                    c3370ce03 = c3370ce0;
                                    c2224Vj23 = c2224Vj2;
                                    c1496Oj23 = c1496Oj2;
                                    j10 = j4;
                                    i25 = i;
                                    z4 = z;
                                    i26 = i2;
                                    i27 = i3;
                                    interfaceC0543Ff03 = interfaceC0543Ff0;
                                    c6655pl23 = c6655pl2;
                                    abstractC0223Cd03 = abstractC0223Cd02;
                                    j12 = j3;
                                } else {
                                    to.X();
                                    if ((i4 & 1) != 0 || to.D()) {
                                        interfaceC0216Cb12 = i28 != 0 ? C9113zb1.b : interfaceC0216Cb1;
                                        j5 = i8 != 0 ? ZK.h : j;
                                        j6 = i9 != 0 ? C7404sl2.c : j2;
                                        c2510Yd02 = null;
                                        c3370ce02 = i10 != 0 ? null : c3370ce0;
                                        if (i11 != 0) {
                                            abstractC0223Cd02 = null;
                                        }
                                        j7 = i12 != 0 ? C7404sl2.c : j3;
                                        c1496Oj22 = i14 != 0 ? null : c1496Oj2;
                                        j8 = i15 != 0 ? C7404sl2.c : j4;
                                        i21 = i17 != 0 ? 1 : i;
                                        z2 = i18 != 0 ? true : z;
                                        i22 = i19 != 0 ? Reader.READ_DONE : i2;
                                        interfaceC0543Ff02 = i20 != 0 ? null : interfaceC0543Ff0;
                                        if ((i6 & 65536) != 0) {
                                            i23 = i32 & (-3670017);
                                            i24 = 1;
                                            c6655pl22 = (C6655pl2) to.l(a);
                                            c2224Vj22 = null;
                                            to.s();
                                            to.b0(-1827892941);
                                            if (j5 == 16) {
                                                b = j5;
                                                z3 = false;
                                            } else {
                                                to.b0(-1827892168);
                                                b = c6655pl22.b();
                                                if (b == 16) {
                                                    b = ((ZK) to.l(AbstractC6072nR.a)).a;
                                                }
                                                z3 = false;
                                                to.r(false);
                                            }
                                            to.r(z3);
                                            int i33 = i23 << 9;
                                            ZU2.b(str, interfaceC0216Cb12, C6655pl2.e(c6655pl22, b, j6, c3370ce02, c2510Yd02, abstractC0223Cd02, j7, c2224Vj22, c1496Oj22 == null ? c1496Oj22.a : Integer.MIN_VALUE, j8, 16609104), interfaceC0543Ff02, i21, z2, i22, i24, null, to, (i13 & 126) | ((i23 >> 6) & 7168) | (i33 & 57344) | (i33 & 458752) | (i33 & 3670016) | (i33 & 29360128), MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
                                            i25 = i21;
                                            interfaceC0216Cb13 = interfaceC0216Cb12;
                                            z4 = z2;
                                            c1496Oj23 = c1496Oj22;
                                            j9 = j5;
                                            j10 = j8;
                                            i26 = i22;
                                            i27 = i24;
                                            c2510Yd03 = c2510Yd02;
                                            j11 = j6;
                                            c6655pl23 = c6655pl22;
                                            c3370ce03 = c3370ce02;
                                            abstractC0223Cd03 = abstractC0223Cd02;
                                            interfaceC0543Ff03 = interfaceC0543Ff02;
                                            j12 = j7;
                                            c2224Vj23 = c2224Vj22;
                                        } else {
                                            c2224Vj22 = null;
                                            i23 = i32;
                                            i24 = 1;
                                        }
                                    } else {
                                        to.V();
                                        if ((i6 & 65536) != 0) {
                                            i32 &= -3670017;
                                        }
                                        interfaceC0216Cb12 = interfaceC0216Cb1;
                                        j5 = j;
                                        j6 = j2;
                                        c2510Yd02 = c2510Yd0;
                                        c3370ce02 = c3370ce0;
                                        j7 = j3;
                                        c2224Vj22 = c2224Vj2;
                                        c1496Oj22 = c1496Oj2;
                                        j8 = j4;
                                        i21 = i;
                                        z2 = z;
                                        i22 = i2;
                                        i24 = i3;
                                        interfaceC0543Ff02 = interfaceC0543Ff0;
                                        i23 = i32;
                                    }
                                    c6655pl22 = c6655pl2;
                                    to.s();
                                    to.b0(-1827892941);
                                    if (j5 == 16) {
                                    }
                                    to.r(z3);
                                    int i332 = i23 << 9;
                                    ZU2.b(str, interfaceC0216Cb12, C6655pl2.e(c6655pl22, b, j6, c3370ce02, c2510Yd02, abstractC0223Cd02, j7, c2224Vj22, c1496Oj22 == null ? c1496Oj22.a : Integer.MIN_VALUE, j8, 16609104), interfaceC0543Ff02, i21, z2, i22, i24, null, to, (i13 & 126) | ((i23 >> 6) & 7168) | (i332 & 57344) | (i332 & 458752) | (i332 & 3670016) | (i332 & 29360128), MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
                                    i25 = i21;
                                    interfaceC0216Cb13 = interfaceC0216Cb12;
                                    z4 = z2;
                                    c1496Oj23 = c1496Oj22;
                                    j9 = j5;
                                    j10 = j8;
                                    i26 = i22;
                                    i27 = i24;
                                    c2510Yd03 = c2510Yd02;
                                    j11 = j6;
                                    c6655pl23 = c6655pl22;
                                    c3370ce03 = c3370ce02;
                                    abstractC0223Cd03 = abstractC0223Cd02;
                                    interfaceC0543Ff03 = interfaceC0543Ff02;
                                    j12 = j7;
                                    c2224Vj23 = c2224Vj22;
                                }
                                C5276kF1 v = to.v();
                                if (v != null) {
                                    v.d = new C1812Rk2(str, interfaceC0216Cb13, j9, j11, c2510Yd03, c3370ce03, abstractC0223Cd03, j12, c2224Vj23, c1496Oj23, j10, i25, z4, i26, i27, interfaceC0543Ff03, c6655pl23, i4, i5, i6);
                                    return;
                                }
                                return;
                            }
                            if ((i5 & 1572864) == 0) {
                            }
                            if ((i13 & 306783379) != 306783378) {
                            }
                            to.X();
                            if ((i4 & 1) != 0) {
                            }
                            if (i28 != 0) {
                            }
                            if (i8 != 0) {
                            }
                            if (i9 != 0) {
                            }
                            c2510Yd02 = null;
                            if (i10 != 0) {
                            }
                            if (i11 != 0) {
                            }
                            if (i12 != 0) {
                            }
                            if (i14 != 0) {
                            }
                            if (i15 != 0) {
                            }
                            if (i17 != 0) {
                            }
                            if (i18 != 0) {
                            }
                            if (i19 != 0) {
                            }
                            if (i20 != 0) {
                            }
                            if ((i6 & 65536) != 0) {
                            }
                        }
                        int i322 = i31 | 24576;
                        i20 = i6 & 32768;
                        if (i20 == 0) {
                        }
                        if ((i5 & 1572864) == 0) {
                        }
                        if ((i13 & 306783379) != 306783378) {
                        }
                        to.X();
                        if ((i4 & 1) != 0) {
                        }
                        if (i28 != 0) {
                        }
                        if (i8 != 0) {
                        }
                        if (i9 != 0) {
                        }
                        c2510Yd02 = null;
                        if (i10 != 0) {
                        }
                        if (i11 != 0) {
                        }
                        if (i12 != 0) {
                        }
                        if (i14 != 0) {
                        }
                        if (i15 != 0) {
                        }
                        if (i17 != 0) {
                        }
                        if (i18 != 0) {
                        }
                        if (i19 != 0) {
                        }
                        if (i20 != 0) {
                        }
                        if ((i6 & 65536) != 0) {
                        }
                    }
                    i19 = i6 & 8192;
                    if (i19 != 0) {
                    }
                    int i3222 = i31 | 24576;
                    i20 = i6 & 32768;
                    if (i20 == 0) {
                    }
                    if ((i5 & 1572864) == 0) {
                    }
                    if ((i13 & 306783379) != 306783378) {
                    }
                    to.X();
                    if ((i4 & 1) != 0) {
                    }
                    if (i28 != 0) {
                    }
                    if (i8 != 0) {
                    }
                    if (i9 != 0) {
                    }
                    c2510Yd02 = null;
                    if (i10 != 0) {
                    }
                    if (i11 != 0) {
                    }
                    if (i12 != 0) {
                    }
                    if (i14 != 0) {
                    }
                    if (i15 != 0) {
                    }
                    if (i17 != 0) {
                    }
                    if (i18 != 0) {
                    }
                    if (i19 != 0) {
                    }
                    if (i20 != 0) {
                    }
                    if ((i6 & 65536) != 0) {
                    }
                }
                i15 = i6 & 1024;
                if (i15 == 0) {
                }
                i17 = i6 & 2048;
                if (i17 == 0) {
                }
                int i312 = i16;
                i18 = i6 & 4096;
                if (i18 == 0) {
                }
                i19 = i6 & 8192;
                if (i19 != 0) {
                }
                int i32222 = i312 | 24576;
                i20 = i6 & 32768;
                if (i20 == 0) {
                }
                if ((i5 & 1572864) == 0) {
                }
                if ((i13 & 306783379) != 306783378) {
                }
                to.X();
                if ((i4 & 1) != 0) {
                }
                if (i28 != 0) {
                }
                if (i8 != 0) {
                }
                if (i9 != 0) {
                }
                c2510Yd02 = null;
                if (i10 != 0) {
                }
                if (i11 != 0) {
                }
                if (i12 != 0) {
                }
                if (i14 != 0) {
                }
                if (i15 != 0) {
                }
                if (i17 != 0) {
                }
                if (i18 != 0) {
                }
                if (i19 != 0) {
                }
                if (i20 != 0) {
                }
                if ((i6 & 65536) != 0) {
                }
            }
            i11 = i6 & 64;
            int i302 = 524288;
            if (i11 != 0) {
            }
            i12 = i6 & 128;
            if (i12 != 0) {
            }
            i13 = i29 | 100663296;
            i14 = i6 & 512;
            if (i14 != 0) {
            }
            i15 = i6 & 1024;
            if (i15 == 0) {
            }
            i17 = i6 & 2048;
            if (i17 == 0) {
            }
            int i3122 = i16;
            i18 = i6 & 4096;
            if (i18 == 0) {
            }
            i19 = i6 & 8192;
            if (i19 != 0) {
            }
            int i322222 = i3122 | 24576;
            i20 = i6 & 32768;
            if (i20 == 0) {
            }
            if ((i5 & 1572864) == 0) {
            }
            if ((i13 & 306783379) != 306783378) {
            }
            to.X();
            if ((i4 & 1) != 0) {
            }
            if (i28 != 0) {
            }
            if (i8 != 0) {
            }
            if (i9 != 0) {
            }
            c2510Yd02 = null;
            if (i10 != 0) {
            }
            if (i11 != 0) {
            }
            if (i12 != 0) {
            }
            if (i14 != 0) {
            }
            if (i15 != 0) {
            }
            if (i17 != 0) {
            }
            if (i18 != 0) {
            }
            if (i19 != 0) {
            }
            if (i20 != 0) {
            }
            if ((i6 & 65536) != 0) {
            }
        }
        i8 = i6 & 4;
        if (i8 == 0) {
        }
        i9 = i6 & 8;
        if (i9 == 0) {
        }
        int i292 = i7 | 24576;
        i10 = i6 & 32;
        if (i10 == 0) {
        }
        i11 = i6 & 64;
        int i3022 = 524288;
        if (i11 != 0) {
        }
        i12 = i6 & 128;
        if (i12 != 0) {
        }
        i13 = i292 | 100663296;
        i14 = i6 & 512;
        if (i14 != 0) {
        }
        i15 = i6 & 1024;
        if (i15 == 0) {
        }
        i17 = i6 & 2048;
        if (i17 == 0) {
        }
        int i31222 = i16;
        i18 = i6 & 4096;
        if (i18 == 0) {
        }
        i19 = i6 & 8192;
        if (i19 != 0) {
        }
        int i3222222 = i31222 | 24576;
        i20 = i6 & 32768;
        if (i20 == 0) {
        }
        if ((i5 & 1572864) == 0) {
        }
        if ((i13 & 306783379) != 306783378) {
        }
        to.X();
        if ((i4 & 1) != 0) {
        }
        if (i28 != 0) {
        }
        if (i8 != 0) {
        }
        if (i9 != 0) {
        }
        c2510Yd02 = null;
        if (i10 != 0) {
        }
        if (i11 != 0) {
        }
        if (i12 != 0) {
        }
        if (i14 != 0) {
        }
        if (i15 != 0) {
        }
        if (i17 != 0) {
        }
        if (i18 != 0) {
        }
        if (i19 != 0) {
        }
        if (i20 != 0) {
        }
        if ((i6 & 65536) != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(C9119zd c9119zd, InterfaceC0216Cb1 interfaceC0216Cb1, long j, long j2, C2510Yd0 c2510Yd0, C3370ce0 c3370ce0, AbstractC0223Cd0 abstractC0223Cd0, long j3, C2224Vj2 c2224Vj2, C1496Oj2 c1496Oj2, long j4, int i, boolean z, int i2, int i3, Map map, InterfaceC0543Ff0 interfaceC0543Ff0, C6655pl2 c6655pl2, TO to, int i4, int i5, int i6) {
        int i7;
        int i8;
        long j5;
        int i9;
        int i10;
        int i11;
        boolean z2;
        int i12;
        int i13;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        long j6;
        C2510Yd0 c2510Yd02;
        int i14;
        long j7;
        int i15;
        Map map2;
        boolean z3;
        InterfaceC0543Ff0 interfaceC0543Ff02;
        C3370ce0 c3370ce02;
        C2224Vj2 c2224Vj22;
        C1496Oj2 c1496Oj22;
        int i16;
        long j8;
        AbstractC0223Cd0 abstractC0223Cd02;
        long b;
        boolean z4;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        long j9;
        C2224Vj2 c2224Vj23;
        C2510Yd0 c2510Yd03;
        boolean z5;
        Map map3;
        C3370ce0 c3370ce03;
        AbstractC0223Cd0 abstractC0223Cd03;
        long j10;
        C5276kF1 v;
        to.d0(2027001676);
        if ((i4 & 6) == 0) {
            i7 = (to.g(c9119zd) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        int i17 = i6 & 2;
        if (i17 != 0) {
            i7 |= 48;
        } else if ((i4 & 48) == 0) {
            i7 |= to.g(interfaceC0216Cb1) ? 32 : 16;
            i8 = i6 & 4;
            if (i8 == 0) {
                i7 |= 384;
            } else if ((i4 & 384) == 0) {
                j5 = j;
                i7 |= to.f(j5) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                i9 = i7 | 920349696;
                int i18 = i5 | 6;
                i10 = i6 & 2048;
                if (i10 != 0) {
                    i18 = i5 | 54;
                } else if ((i5 & 48) == 0) {
                    i18 |= to.e(i) ? 32 : 16;
                }
                i11 = i6 & 4096;
                if (i11 != 0) {
                    i18 |= 384;
                } else if ((i5 & 384) == 0) {
                    z2 = z;
                    i18 |= to.h(z2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
                    i12 = i6 & 8192;
                    if (i12 == 0) {
                        i18 |= 3072;
                    } else if ((i5 & 3072) == 0) {
                        i18 |= to.e(i2) ? 2048 : 1024;
                        i13 = i18 | 1794048;
                        if ((i5 & 12582912) == 0) {
                            i13 |= to.g(c6655pl2) ? 8388608 : 4194304;
                        }
                        if ((i9 & 306783379) != 306783378 && (4793491 & i13) == 4793490 && to.F()) {
                            to.V();
                            interfaceC0216Cb13 = interfaceC0216Cb1;
                            j6 = j2;
                            c2510Yd03 = c2510Yd0;
                            c3370ce03 = c3370ce0;
                            c2224Vj23 = c2224Vj2;
                            c1496Oj22 = c1496Oj2;
                            j7 = j4;
                            i16 = i;
                            i14 = i2;
                            i15 = i3;
                            map3 = map;
                            interfaceC0543Ff02 = interfaceC0543Ff0;
                            z5 = z2;
                            j10 = j5;
                            abstractC0223Cd03 = abstractC0223Cd0;
                            j9 = j3;
                        } else {
                            to.X();
                            if ((i4 & 1) != 0 || to.D()) {
                                interfaceC0216Cb12 = i17 != 0 ? C9113zb1.b : interfaceC0216Cb1;
                                if (i8 != 0) {
                                    j5 = ZK.h;
                                }
                                j6 = C7404sl2.c;
                                int i19 = i10 != 0 ? 1 : i;
                                if (i11 != 0) {
                                    z2 = true;
                                }
                                c2510Yd02 = null;
                                i14 = i12 != 0 ? Reader.READ_DONE : i2;
                                j7 = j6;
                                i15 = 1;
                                map2 = I30.N;
                                z3 = z2;
                                interfaceC0543Ff02 = C3893ej2.d0;
                                c3370ce02 = null;
                                c2224Vj22 = null;
                                c1496Oj22 = null;
                                i16 = i19;
                                j8 = j7;
                                abstractC0223Cd02 = null;
                            } else {
                                to.V();
                                interfaceC0216Cb12 = interfaceC0216Cb1;
                                j6 = j2;
                                c2510Yd02 = c2510Yd0;
                                c3370ce02 = c3370ce0;
                                abstractC0223Cd02 = abstractC0223Cd0;
                                j8 = j3;
                                c1496Oj22 = c1496Oj2;
                                j7 = j4;
                                i16 = i;
                                i14 = i2;
                                i15 = i3;
                                map2 = map;
                                interfaceC0543Ff02 = interfaceC0543Ff0;
                                z3 = z2;
                                c2224Vj22 = c2224Vj2;
                            }
                            to.s();
                            to.b0(-1827697581);
                            long j11 = j5;
                            if (j5 != 16) {
                                b = j11;
                                z4 = false;
                            } else {
                                to.b0(-1827696808);
                                b = c6655pl2.b();
                                if (b == 16) {
                                    b = ((ZK) to.l(AbstractC6072nR.a)).a;
                                }
                                z4 = false;
                                to.r(false);
                            }
                            to.r(z4);
                            int i20 = i13 << 9;
                            ZU2.a(c9119zd, interfaceC0216Cb12, C6655pl2.e(c6655pl2, b, j6, c3370ce02, c2510Yd02, abstractC0223Cd02, j8, c2224Vj22, c1496Oj22 != null ? c1496Oj22.a : Integer.MIN_VALUE, j7, 16609104), interfaceC0543Ff02, i16, z3, i14, i15, map2, null, to, (i9 & 126) | ((i13 >> 9) & 7168) | (57344 & i20) | (458752 & i20) | (3670016 & i20) | (29360128 & i20) | (i20 & 234881024));
                            interfaceC0216Cb13 = interfaceC0216Cb12;
                            j9 = j8;
                            c2224Vj23 = c2224Vj22;
                            c2510Yd03 = c2510Yd02;
                            z5 = z3;
                            map3 = map2;
                            c3370ce03 = c3370ce02;
                            abstractC0223Cd03 = abstractC0223Cd02;
                            j10 = j11;
                        }
                        v = to.v();
                        if (v != null) {
                            v.d = new C1916Sk2(c9119zd, interfaceC0216Cb13, j10, j6, c2510Yd03, c3370ce03, abstractC0223Cd03, j9, c2224Vj23, c1496Oj22, j7, i16, z5, i14, i15, map3, interfaceC0543Ff02, c6655pl2, i4, i5, i6);
                            return;
                        }
                        return;
                    }
                    i13 = i18 | 1794048;
                    if ((i5 & 12582912) == 0) {
                    }
                    if ((i9 & 306783379) != 306783378) {
                    }
                    to.X();
                    if ((i4 & 1) != 0) {
                    }
                    if (i17 != 0) {
                    }
                    if (i8 != 0) {
                    }
                    j6 = C7404sl2.c;
                    if (i10 != 0) {
                    }
                    if (i11 != 0) {
                    }
                    if (i12 != 0) {
                    }
                    c2510Yd02 = null;
                    i14 = i12 != 0 ? Reader.READ_DONE : i2;
                    j7 = j6;
                    i15 = 1;
                    map2 = I30.N;
                    z3 = z2;
                    interfaceC0543Ff02 = C3893ej2.d0;
                    c3370ce02 = null;
                    c2224Vj22 = null;
                    c1496Oj22 = null;
                    i16 = i19;
                    j8 = j7;
                    abstractC0223Cd02 = null;
                    to.s();
                    to.b0(-1827697581);
                    long j112 = j5;
                    if (j5 != 16) {
                    }
                    to.r(z4);
                    int i202 = i13 << 9;
                    ZU2.a(c9119zd, interfaceC0216Cb12, C6655pl2.e(c6655pl2, b, j6, c3370ce02, c2510Yd02, abstractC0223Cd02, j8, c2224Vj22, c1496Oj22 != null ? c1496Oj22.a : Integer.MIN_VALUE, j7, 16609104), interfaceC0543Ff02, i16, z3, i14, i15, map2, null, to, (i9 & 126) | ((i13 >> 9) & 7168) | (57344 & i202) | (458752 & i202) | (3670016 & i202) | (29360128 & i202) | (i202 & 234881024));
                    interfaceC0216Cb13 = interfaceC0216Cb12;
                    j9 = j8;
                    c2224Vj23 = c2224Vj22;
                    c2510Yd03 = c2510Yd02;
                    z5 = z3;
                    map3 = map2;
                    c3370ce03 = c3370ce02;
                    abstractC0223Cd03 = abstractC0223Cd02;
                    j10 = j112;
                    v = to.v();
                    if (v != null) {
                    }
                }
                z2 = z;
                i12 = i6 & 8192;
                if (i12 == 0) {
                }
                i13 = i18 | 1794048;
                if ((i5 & 12582912) == 0) {
                }
                if ((i9 & 306783379) != 306783378) {
                }
                to.X();
                if ((i4 & 1) != 0) {
                }
                if (i17 != 0) {
                }
                if (i8 != 0) {
                }
                j6 = C7404sl2.c;
                if (i10 != 0) {
                }
                if (i11 != 0) {
                }
                if (i12 != 0) {
                }
                c2510Yd02 = null;
                i14 = i12 != 0 ? Reader.READ_DONE : i2;
                j7 = j6;
                i15 = 1;
                map2 = I30.N;
                z3 = z2;
                interfaceC0543Ff02 = C3893ej2.d0;
                c3370ce02 = null;
                c2224Vj22 = null;
                c1496Oj22 = null;
                i16 = i19;
                j8 = j7;
                abstractC0223Cd02 = null;
                to.s();
                to.b0(-1827697581);
                long j1122 = j5;
                if (j5 != 16) {
                }
                to.r(z4);
                int i2022 = i13 << 9;
                ZU2.a(c9119zd, interfaceC0216Cb12, C6655pl2.e(c6655pl2, b, j6, c3370ce02, c2510Yd02, abstractC0223Cd02, j8, c2224Vj22, c1496Oj22 != null ? c1496Oj22.a : Integer.MIN_VALUE, j7, 16609104), interfaceC0543Ff02, i16, z3, i14, i15, map2, null, to, (i9 & 126) | ((i13 >> 9) & 7168) | (57344 & i2022) | (458752 & i2022) | (3670016 & i2022) | (29360128 & i2022) | (i2022 & 234881024));
                interfaceC0216Cb13 = interfaceC0216Cb12;
                j9 = j8;
                c2224Vj23 = c2224Vj22;
                c2510Yd03 = c2510Yd02;
                z5 = z3;
                map3 = map2;
                c3370ce03 = c3370ce02;
                abstractC0223Cd03 = abstractC0223Cd02;
                j10 = j1122;
                v = to.v();
                if (v != null) {
                }
            }
            j5 = j;
            i9 = i7 | 920349696;
            int i182 = i5 | 6;
            i10 = i6 & 2048;
            if (i10 != 0) {
            }
            i11 = i6 & 4096;
            if (i11 != 0) {
            }
            z2 = z;
            i12 = i6 & 8192;
            if (i12 == 0) {
            }
            i13 = i182 | 1794048;
            if ((i5 & 12582912) == 0) {
            }
            if ((i9 & 306783379) != 306783378) {
            }
            to.X();
            if ((i4 & 1) != 0) {
            }
            if (i17 != 0) {
            }
            if (i8 != 0) {
            }
            j6 = C7404sl2.c;
            if (i10 != 0) {
            }
            if (i11 != 0) {
            }
            if (i12 != 0) {
            }
            c2510Yd02 = null;
            i14 = i12 != 0 ? Reader.READ_DONE : i2;
            j7 = j6;
            i15 = 1;
            map2 = I30.N;
            z3 = z2;
            interfaceC0543Ff02 = C3893ej2.d0;
            c3370ce02 = null;
            c2224Vj22 = null;
            c1496Oj22 = null;
            i16 = i19;
            j8 = j7;
            abstractC0223Cd02 = null;
            to.s();
            to.b0(-1827697581);
            long j11222 = j5;
            if (j5 != 16) {
            }
            to.r(z4);
            int i20222 = i13 << 9;
            ZU2.a(c9119zd, interfaceC0216Cb12, C6655pl2.e(c6655pl2, b, j6, c3370ce02, c2510Yd02, abstractC0223Cd02, j8, c2224Vj22, c1496Oj22 != null ? c1496Oj22.a : Integer.MIN_VALUE, j7, 16609104), interfaceC0543Ff02, i16, z3, i14, i15, map2, null, to, (i9 & 126) | ((i13 >> 9) & 7168) | (57344 & i20222) | (458752 & i20222) | (3670016 & i20222) | (29360128 & i20222) | (i20222 & 234881024));
            interfaceC0216Cb13 = interfaceC0216Cb12;
            j9 = j8;
            c2224Vj23 = c2224Vj22;
            c2510Yd03 = c2510Yd02;
            z5 = z3;
            map3 = map2;
            c3370ce03 = c3370ce02;
            abstractC0223Cd03 = abstractC0223Cd02;
            j10 = j11222;
            v = to.v();
            if (v != null) {
            }
        }
        i8 = i6 & 4;
        if (i8 == 0) {
        }
        j5 = j;
        i9 = i7 | 920349696;
        int i1822 = i5 | 6;
        i10 = i6 & 2048;
        if (i10 != 0) {
        }
        i11 = i6 & 4096;
        if (i11 != 0) {
        }
        z2 = z;
        i12 = i6 & 8192;
        if (i12 == 0) {
        }
        i13 = i1822 | 1794048;
        if ((i5 & 12582912) == 0) {
        }
        if ((i9 & 306783379) != 306783378) {
        }
        to.X();
        if ((i4 & 1) != 0) {
        }
        if (i17 != 0) {
        }
        if (i8 != 0) {
        }
        j6 = C7404sl2.c;
        if (i10 != 0) {
        }
        if (i11 != 0) {
        }
        if (i12 != 0) {
        }
        c2510Yd02 = null;
        i14 = i12 != 0 ? Reader.READ_DONE : i2;
        j7 = j6;
        i15 = 1;
        map2 = I30.N;
        z3 = z2;
        interfaceC0543Ff02 = C3893ej2.d0;
        c3370ce02 = null;
        c2224Vj22 = null;
        c1496Oj22 = null;
        i16 = i19;
        j8 = j7;
        abstractC0223Cd02 = null;
        to.s();
        to.b0(-1827697581);
        long j112222 = j5;
        if (j5 != 16) {
        }
        to.r(z4);
        int i202222 = i13 << 9;
        ZU2.a(c9119zd, interfaceC0216Cb12, C6655pl2.e(c6655pl2, b, j6, c3370ce02, c2510Yd02, abstractC0223Cd02, j8, c2224Vj22, c1496Oj22 != null ? c1496Oj22.a : Integer.MIN_VALUE, j7, 16609104), interfaceC0543Ff02, i16, z3, i14, i15, map2, null, to, (i9 & 126) | ((i13 >> 9) & 7168) | (57344 & i202222) | (458752 & i202222) | (3670016 & i202222) | (29360128 & i202222) | (i202222 & 234881024));
        interfaceC0216Cb13 = interfaceC0216Cb12;
        j9 = j8;
        c2224Vj23 = c2224Vj22;
        c2510Yd03 = c2510Yd02;
        z5 = z3;
        map3 = map2;
        c3370ce03 = c3370ce02;
        abstractC0223Cd03 = abstractC0223Cd02;
        j10 = j112222;
        v = to.v();
        if (v != null) {
        }
    }
}
