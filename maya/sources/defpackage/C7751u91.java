package defpackage;

import androidx.security.crypto.MasterKey;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* renamed from: u91, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7751u91 implements KO1 {
    public static final int[] o = new int[0];
    public static final Unsafe p = AbstractC9178zr2.m();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final AbstractC4461h0 e;
    public final boolean f;
    public final boolean g;
    public final int[] h;
    public final int i;
    public final int j;
    public final C5884mg1 k;
    public final AbstractC5791mJ0 l;
    public final C0797Hq2 m;
    public final C9064zP0 n;

    public C7751u91(int[] iArr, Object[] objArr, int i, int i2, AbstractC4461h0 abstractC4461h0, boolean z, int[] iArr2, int i3, int i4, C5884mg1 c5884mg1, AbstractC5791mJ0 abstractC5791mJ0, C0797Hq2 c0797Hq2, G60 g60, C9064zP0 c9064zP0) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = abstractC4461h0 instanceof AbstractC1382Nh0;
        this.g = z;
        this.h = iArr2;
        this.i = i3;
        this.j = i4;
        this.k = c5884mg1;
        this.l = abstractC5791mJ0;
        this.m = c0797Hq2;
        this.e = abstractC4461h0;
        this.n = c9064zP0;
    }

    public static Field C(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder g = AbstractC8232w42.g("Field ", str, " for ");
            g.append(cls.getName());
            g.append(" not found. Known fields are ");
            g.append(Arrays.toString(declaredFields));
            throw new RuntimeException(g.toString());
        }
    }

    public static int H(int i) {
        return (i & 267386880) >>> 20;
    }

    public static void L(int i, Object obj, CP cp) {
        if (!(obj instanceof String)) {
            cp.J(i, (C2573Yt) obj);
        } else {
            ((PK) cp.O).Y(i, (String) obj);
        }
    }

    public static boolean k(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC1382Nh0) {
            return ((AbstractC1382Nh0) obj).j();
        }
        return true;
    }

    public static List m(Object obj, long j) {
        return (List) AbstractC9178zr2.c.i(obj, j);
    }

    public static C7751u91 s(GE1 ge1, C5884mg1 c5884mg1, AbstractC5791mJ0 abstractC5791mJ0, C0797Hq2 c0797Hq2, G60 g60, C9064zP0 c9064zP0) {
        if (ge1 instanceof GE1) {
            return t(ge1, c5884mg1, abstractC5791mJ0, c0797Hq2, g60, c9064zP0);
        }
        AbstractC8232w42.l(ge1);
        throw null;
    }

    public static C7751u91 t(GE1 ge1, C5884mg1 c5884mg1, AbstractC5791mJ0 abstractC5791mJ0, C0797Hq2 c0797Hq2, G60 g60, C9064zP0 c9064zP0) {
        int i;
        int charAt;
        int charAt2;
        int charAt3;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        char charAt4;
        int i6;
        char charAt5;
        int i7;
        char charAt6;
        int i8;
        char charAt7;
        int i9;
        char charAt8;
        int i10;
        char charAt9;
        int i11;
        char charAt10;
        int i12;
        char charAt11;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        Field C;
        char charAt12;
        int i24;
        int i25;
        int i26;
        Field C2;
        Field C3;
        int i27;
        char charAt13;
        int i28;
        char charAt14;
        int i29;
        char charAt15;
        int i30;
        char charAt16;
        int i31 = 0;
        boolean z = ge1.d() == 2;
        String c = ge1.c();
        int length = c.length();
        if (c.charAt(0) >= 55296) {
            int i32 = 1;
            while (true) {
                i = i32 + 1;
                if (c.charAt(i32) < 55296) {
                    break;
                }
                i32 = i;
            }
        } else {
            i = 1;
        }
        int i33 = i + 1;
        int charAt17 = c.charAt(i);
        if (charAt17 >= 55296) {
            int i34 = charAt17 & 8191;
            int i35 = 13;
            while (true) {
                i30 = i33 + 1;
                charAt16 = c.charAt(i33);
                if (charAt16 < 55296) {
                    break;
                }
                i34 |= (charAt16 & 8191) << i35;
                i35 += 13;
                i33 = i30;
            }
            charAt17 = i34 | (charAt16 << i35);
            i33 = i30;
        }
        if (charAt17 == 0) {
            i4 = 0;
            charAt = 0;
            charAt2 = 0;
            i2 = 0;
            charAt3 = 0;
            iArr = o;
            i3 = 0;
        } else {
            int i36 = i33 + 1;
            int charAt18 = c.charAt(i33);
            if (charAt18 >= 55296) {
                int i37 = charAt18 & 8191;
                int i38 = 13;
                while (true) {
                    i12 = i36 + 1;
                    charAt11 = c.charAt(i36);
                    if (charAt11 < 55296) {
                        break;
                    }
                    i37 |= (charAt11 & 8191) << i38;
                    i38 += 13;
                    i36 = i12;
                }
                charAt18 = i37 | (charAt11 << i38);
                i36 = i12;
            }
            int i39 = i36 + 1;
            int charAt19 = c.charAt(i36);
            if (charAt19 >= 55296) {
                int i40 = charAt19 & 8191;
                int i41 = 13;
                while (true) {
                    i11 = i39 + 1;
                    charAt10 = c.charAt(i39);
                    if (charAt10 < 55296) {
                        break;
                    }
                    i40 |= (charAt10 & 8191) << i41;
                    i41 += 13;
                    i39 = i11;
                }
                charAt19 = i40 | (charAt10 << i41);
                i39 = i11;
            }
            int i42 = i39 + 1;
            int charAt20 = c.charAt(i39);
            if (charAt20 >= 55296) {
                int i43 = charAt20 & 8191;
                int i44 = 13;
                while (true) {
                    i10 = i42 + 1;
                    charAt9 = c.charAt(i42);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i43 |= (charAt9 & 8191) << i44;
                    i44 += 13;
                    i42 = i10;
                }
                charAt20 = i43 | (charAt9 << i44);
                i42 = i10;
            }
            int i45 = i42 + 1;
            charAt = c.charAt(i42);
            if (charAt >= 55296) {
                int i46 = charAt & 8191;
                int i47 = 13;
                while (true) {
                    i9 = i45 + 1;
                    charAt8 = c.charAt(i45);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i46 |= (charAt8 & 8191) << i47;
                    i47 += 13;
                    i45 = i9;
                }
                charAt = i46 | (charAt8 << i47);
                i45 = i9;
            }
            int i48 = i45 + 1;
            int charAt21 = c.charAt(i45);
            if (charAt21 >= 55296) {
                int i49 = charAt21 & 8191;
                int i50 = 13;
                while (true) {
                    i8 = i48 + 1;
                    charAt7 = c.charAt(i48);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i49 |= (charAt7 & 8191) << i50;
                    i50 += 13;
                    i48 = i8;
                }
                charAt21 = i49 | (charAt7 << i50);
                i48 = i8;
            }
            int i51 = i48 + 1;
            charAt2 = c.charAt(i48);
            if (charAt2 >= 55296) {
                int i52 = charAt2 & 8191;
                int i53 = 13;
                while (true) {
                    i7 = i51 + 1;
                    charAt6 = c.charAt(i51);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i52 |= (charAt6 & 8191) << i53;
                    i53 += 13;
                    i51 = i7;
                }
                charAt2 = i52 | (charAt6 << i53);
                i51 = i7;
            }
            int i54 = i51 + 1;
            int charAt22 = c.charAt(i51);
            if (charAt22 >= 55296) {
                int i55 = charAt22 & 8191;
                int i56 = 13;
                while (true) {
                    i6 = i54 + 1;
                    charAt5 = c.charAt(i54);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i55 |= (charAt5 & 8191) << i56;
                    i56 += 13;
                    i54 = i6;
                }
                charAt22 = i55 | (charAt5 << i56);
                i54 = i6;
            }
            int i57 = i54 + 1;
            charAt3 = c.charAt(i54);
            if (charAt3 >= 55296) {
                int i58 = charAt3 & 8191;
                int i59 = i57;
                int i60 = 13;
                while (true) {
                    i5 = i59 + 1;
                    charAt4 = c.charAt(i59);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i58 |= (charAt4 & 8191) << i60;
                    i60 += 13;
                    i59 = i5;
                }
                charAt3 = i58 | (charAt4 << i60);
                i57 = i5;
            }
            int[] iArr2 = new int[charAt3 + charAt2 + charAt22];
            i2 = (charAt18 * 2) + charAt19;
            i3 = charAt20;
            i4 = charAt21;
            iArr = iArr2;
            i31 = charAt18;
            i33 = i57;
        }
        Unsafe unsafe = p;
        Object[] b = ge1.b();
        Class<?> cls = ge1.a().getClass();
        int[] iArr3 = new int[i4 * 3];
        Object[] objArr = new Object[i4 * 2];
        int i61 = charAt2 + charAt3;
        int i62 = i61;
        int i63 = charAt3;
        int i64 = 0;
        int i65 = 0;
        while (i33 < length) {
            int i66 = i33 + 1;
            int charAt23 = c.charAt(i33);
            if (charAt23 >= 55296) {
                int i67 = charAt23 & 8191;
                int i68 = i66;
                int i69 = 13;
                while (true) {
                    i29 = i68 + 1;
                    charAt15 = c.charAt(i68);
                    i13 = length;
                    if (charAt15 < 55296) {
                        break;
                    }
                    i67 |= (charAt15 & 8191) << i69;
                    i69 += 13;
                    i68 = i29;
                    length = i13;
                }
                charAt23 = i67 | (charAt15 << i69);
                i14 = i29;
            } else {
                i13 = length;
                i14 = i66;
            }
            int i70 = i14 + 1;
            int charAt24 = c.charAt(i14);
            if (charAt24 >= 55296) {
                int i71 = charAt24 & 8191;
                int i72 = i70;
                int i73 = 13;
                while (true) {
                    i28 = i72 + 1;
                    charAt14 = c.charAt(i72);
                    i15 = i61;
                    if (charAt14 < 55296) {
                        break;
                    }
                    i71 |= (charAt14 & 8191) << i73;
                    i73 += 13;
                    i72 = i28;
                    i61 = i15;
                }
                charAt24 = i71 | (charAt14 << i73);
                i16 = i28;
            } else {
                i15 = i61;
                i16 = i70;
            }
            int i74 = charAt24 & 255;
            int i75 = charAt3;
            if ((charAt24 & 1024) != 0) {
                iArr[i64] = i65;
                i64++;
            }
            if (i74 >= 51) {
                int i76 = i16 + 1;
                int charAt25 = c.charAt(i16);
                if (charAt25 >= 55296) {
                    int i77 = charAt25 & 8191;
                    int i78 = i76;
                    int i79 = 13;
                    while (true) {
                        i27 = i78 + 1;
                        charAt13 = c.charAt(i78);
                        i17 = charAt;
                        if (charAt13 < 55296) {
                            break;
                        }
                        i77 |= (charAt13 & 8191) << i79;
                        i79 += 13;
                        i78 = i27;
                        charAt = i17;
                    }
                    charAt25 = i77 | (charAt13 << i79);
                    i25 = i27;
                } else {
                    i17 = charAt;
                    i25 = i76;
                }
                int i80 = i74 - 51;
                int i81 = i25;
                if (i80 == 9 || i80 == 17) {
                    i26 = 2;
                    objArr[((i65 / 3) * 2) + 1] = b[i2];
                    i2++;
                } else {
                    if (i80 == 12 && !z) {
                        objArr[((i65 / 3) * 2) + 1] = b[i2];
                        i2++;
                    }
                    i26 = 2;
                }
                int i82 = charAt25 * i26;
                Object obj = b[i82];
                if (obj instanceof Field) {
                    C2 = (Field) obj;
                } else {
                    C2 = C(cls, (String) obj);
                    b[i82] = C2;
                }
                int i83 = i2;
                i22 = (int) unsafe.objectFieldOffset(C2);
                int i84 = i82 + 1;
                Object obj2 = b[i84];
                if (obj2 instanceof Field) {
                    C3 = (Field) obj2;
                } else {
                    C3 = C(cls, (String) obj2);
                    b[i84] = C3;
                }
                i19 = (int) unsafe.objectFieldOffset(C3);
                i21 = 0;
                i18 = i3;
                i23 = i83;
                i20 = i81;
            } else {
                i17 = charAt;
                int i85 = i2 + 1;
                Field C4 = C(cls, (String) b[i2]);
                i18 = i3;
                if (i74 == 9 || i74 == 17) {
                    objArr[((i65 / 3) * 2) + 1] = C4.getType();
                } else {
                    if (i74 == 27 || i74 == 49) {
                        i24 = i2 + 2;
                        objArr[((i65 / 3) * 2) + 1] = b[i85];
                    } else if (i74 == 12 || i74 == 30 || i74 == 44) {
                        if (!z) {
                            i24 = i2 + 2;
                            objArr[((i65 / 3) * 2) + 1] = b[i85];
                        }
                    } else if (i74 == 50) {
                        int i86 = i63 + 1;
                        iArr[i63] = i65;
                        int i87 = (i65 / 3) * 2;
                        int i88 = i2 + 2;
                        objArr[i87] = b[i85];
                        if ((charAt24 & 2048) != 0) {
                            i85 = i2 + 3;
                            objArr[i87 + 1] = b[i88];
                            i63 = i86;
                        } else {
                            i63 = i86;
                            i85 = i88;
                        }
                    }
                    i85 = i24;
                }
                int objectFieldOffset = (int) unsafe.objectFieldOffset(C4);
                if ((charAt24 & 4096) != 4096 || i74 > 17) {
                    i19 = 1048575;
                    i20 = i16;
                    i21 = 0;
                } else {
                    int i89 = i16 + 1;
                    int charAt26 = c.charAt(i16);
                    if (charAt26 >= 55296) {
                        int i90 = charAt26 & 8191;
                        int i91 = 13;
                        while (true) {
                            i20 = i89 + 1;
                            charAt12 = c.charAt(i89);
                            if (charAt12 < 55296) {
                                break;
                            }
                            i90 |= (charAt12 & 8191) << i91;
                            i91 += 13;
                            i89 = i20;
                        }
                        charAt26 = i90 | (charAt12 << i91);
                    } else {
                        i20 = i89;
                    }
                    int i92 = (charAt26 / 32) + (i31 * 2);
                    Object obj3 = b[i92];
                    if (obj3 instanceof Field) {
                        C = (Field) obj3;
                    } else {
                        C = C(cls, (String) obj3);
                        b[i92] = C;
                    }
                    i19 = (int) unsafe.objectFieldOffset(C);
                    i21 = charAt26 % 32;
                }
                if (i74 >= 18 && i74 <= 49) {
                    iArr[i62] = objectFieldOffset;
                    i62++;
                }
                int i93 = i85;
                i22 = objectFieldOffset;
                i23 = i93;
            }
            int i94 = i65 + 1;
            iArr3[i65] = charAt23;
            int i95 = i65 + 2;
            String str = c;
            iArr3[i94] = ((charAt24 & 512) != 0 ? 536870912 : 0) | ((charAt24 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? 268435456 : 0) | (i74 << 20) | i22;
            i65 += 3;
            iArr3[i95] = (i21 << 20) | i19;
            i2 = i23;
            charAt3 = i75;
            c = str;
            i3 = i18;
            length = i13;
            i61 = i15;
            i33 = i20;
            charAt = i17;
        }
        return new C7751u91(iArr3, objArr, i3, charAt, ge1.a(), z, iArr, charAt3, i61, c5884mg1, abstractC5791mJ0, c0797Hq2, g60, c9064zP0);
    }

    public static long u(int i) {
        return i & 1048575;
    }

    public static int v(Object obj, long j) {
        return ((Integer) AbstractC9178zr2.c.i(obj, j)).intValue();
    }

    public static long w(Object obj, long j) {
        return ((Long) AbstractC9178zr2.c.i(obj, j)).longValue();
    }

    public final void A(Object obj, int i, NK nk) {
        if ((536870912 & i) != 0) {
            nk.C(2);
            AbstractC9178zr2.s(obj, i & 1048575, ((MK) nk.e).x());
        } else if (!this.f) {
            AbstractC9178zr2.s(obj, i & 1048575, nk.k());
        } else {
            nk.C(2);
            AbstractC9178zr2.s(obj, i & 1048575, ((MK) nk.e).w());
        }
    }

    public final void B(Object obj, int i, NK nk) {
        boolean z = (536870912 & i) != 0;
        AbstractC5791mJ0 abstractC5791mJ0 = this.l;
        if (z) {
            nk.y(abstractC5791mJ0.c(obj, i & 1048575), true);
        } else {
            nk.y(abstractC5791mJ0.c(obj, i & 1048575), false);
        }
    }

    public final void D(Object obj, int i) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        AbstractC9178zr2.q(obj, j, (1 << (i2 >>> 20)) | AbstractC9178zr2.c.g(obj, j));
    }

    public final void E(Object obj, int i, int i2) {
        AbstractC9178zr2.q(obj, this.a[i2 + 2] & 1048575, i);
    }

    public final void F(Object obj, int i, AbstractC4461h0 abstractC4461h0) {
        p.putObject(obj, I(i) & 1048575, abstractC4461h0);
        D(obj, i);
    }

    public final void G(Object obj, int i, int i2, AbstractC4461h0 abstractC4461h0) {
        p.putObject(obj, I(i2) & 1048575, abstractC4461h0);
        E(obj, i, i2);
    }

    public final int I(int i) {
        return this.a[i + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x003a. Please report as an issue. */
    public final void J(Object obj, CP cp) {
        int i;
        boolean z;
        int[] iArr = this.a;
        int length = iArr.length;
        Unsafe unsafe = p;
        int i2 = 1048575;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length) {
            int I = I(i4);
            int i6 = iArr[i4];
            int H = H(I);
            if (H <= 17) {
                int i7 = iArr[i4 + 2];
                int i8 = i7 & i2;
                if (i8 != i3) {
                    i5 = unsafe.getInt(obj, i8);
                    i3 = i8;
                }
                i = 1 << (i7 >>> 20);
            } else {
                i = 0;
            }
            int i9 = i;
            long j = I & i2;
            switch (H) {
                case 0:
                    if ((i5 & i9) == 0) {
                        break;
                    } else {
                        cp.K(i6, AbstractC9178zr2.c.e(obj, j));
                        break;
                    }
                case 1:
                    if ((i5 & i9) == 0) {
                        break;
                    } else {
                        cp.O(i6, AbstractC9178zr2.c.f(obj, j));
                        break;
                    }
                case 2:
                    if ((i5 & i9) == 0) {
                        break;
                    } else {
                        cp.R(i6, unsafe.getLong(obj, j));
                        break;
                    }
                case 3:
                    if ((i5 & i9) == 0) {
                        break;
                    } else {
                        cp.Y(i6, unsafe.getLong(obj, j));
                        break;
                    }
                case 4:
                    if ((i5 & i9) == 0) {
                        break;
                    } else {
                        cp.Q(i6, unsafe.getInt(obj, j));
                        break;
                    }
                case 5:
                    if ((i5 & i9) == 0) {
                        break;
                    } else {
                        cp.N(i6, unsafe.getLong(obj, j));
                        break;
                    }
                case 6:
                    if ((i5 & i9) == 0) {
                        break;
                    } else {
                        cp.M(i6, unsafe.getInt(obj, j));
                        break;
                    }
                case 7:
                    if ((i5 & i9) == 0) {
                        break;
                    } else {
                        cp.I(i6, AbstractC9178zr2.c.c(obj, j));
                        break;
                    }
                case 8:
                    if ((i5 & i9) == 0) {
                        break;
                    } else {
                        L(i6, unsafe.getObject(obj, j), cp);
                        break;
                    }
                case 9:
                    if ((i5 & i9) == 0) {
                        break;
                    } else {
                        cp.S(i6, unsafe.getObject(obj, j), g(i4));
                        break;
                    }
                case 10:
                    if ((i5 & i9) == 0) {
                        break;
                    } else {
                        cp.J(i6, (C2573Yt) unsafe.getObject(obj, j));
                        break;
                    }
                case 11:
                    if ((i5 & i9) == 0) {
                        break;
                    } else {
                        cp.X(i6, unsafe.getInt(obj, j));
                        break;
                    }
                case 12:
                    if ((i5 & i9) == 0) {
                        break;
                    } else {
                        cp.L(i6, unsafe.getInt(obj, j));
                        break;
                    }
                case TYPE_UINT32_VALUE:
                    if ((i5 & i9) == 0) {
                        break;
                    } else {
                        cp.T(i6, unsafe.getInt(obj, j));
                        break;
                    }
                case TYPE_ENUM_VALUE:
                    if ((i5 & i9) == 0) {
                        break;
                    } else {
                        cp.U(i6, unsafe.getLong(obj, j));
                        break;
                    }
                case 15:
                    if ((i5 & i9) == 0) {
                        break;
                    } else {
                        cp.V(i6, unsafe.getInt(obj, j));
                        break;
                    }
                case 16:
                    if ((i5 & i9) == 0) {
                        break;
                    } else {
                        cp.W(i6, unsafe.getLong(obj, j));
                        break;
                    }
                case TYPE_SINT32_VALUE:
                    if ((i5 & i9) == 0) {
                        break;
                    } else {
                        cp.P(i6, unsafe.getObject(obj, j), g(i4));
                        break;
                    }
                case TYPE_SINT64_VALUE:
                    OO1.F(iArr[i4], (List) unsafe.getObject(obj, j), cp, false);
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    OO1.J(iArr[i4], (List) unsafe.getObject(obj, j), cp, false);
                    break;
                case 20:
                    OO1.M(iArr[i4], (List) unsafe.getObject(obj, j), cp, false);
                    break;
                case 21:
                    OO1.U(iArr[i4], (List) unsafe.getObject(obj, j), cp, false);
                    break;
                case 22:
                    OO1.L(iArr[i4], (List) unsafe.getObject(obj, j), cp, false);
                    break;
                case 23:
                    OO1.I(iArr[i4], (List) unsafe.getObject(obj, j), cp, false);
                    break;
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                    OO1.H(iArr[i4], (List) unsafe.getObject(obj, j), cp, false);
                    break;
                case 25:
                    OO1.D(iArr[i4], (List) unsafe.getObject(obj, j), cp, false);
                    break;
                case 26:
                    OO1.S(iArr[i4], (List) unsafe.getObject(obj, j), cp);
                    break;
                case 27:
                    OO1.N(iArr[i4], (List) unsafe.getObject(obj, j), cp, g(i4));
                    break;
                case 28:
                    OO1.E(iArr[i4], (List) unsafe.getObject(obj, j), cp);
                    break;
                case 29:
                    z = false;
                    OO1.T(iArr[i4], (List) unsafe.getObject(obj, j), cp, false);
                    break;
                case 30:
                    z = false;
                    OO1.G(iArr[i4], (List) unsafe.getObject(obj, j), cp, false);
                    break;
                case 31:
                    z = false;
                    OO1.O(iArr[i4], (List) unsafe.getObject(obj, j), cp, false);
                    break;
                case 32:
                    z = false;
                    OO1.P(iArr[i4], (List) unsafe.getObject(obj, j), cp, false);
                    break;
                case 33:
                    z = false;
                    OO1.Q(iArr[i4], (List) unsafe.getObject(obj, j), cp, false);
                    break;
                case 34:
                    z = false;
                    OO1.R(iArr[i4], (List) unsafe.getObject(obj, j), cp, false);
                    break;
                case 35:
                    OO1.F(iArr[i4], (List) unsafe.getObject(obj, j), cp, true);
                    break;
                case 36:
                    OO1.J(iArr[i4], (List) unsafe.getObject(obj, j), cp, true);
                    break;
                case 37:
                    OO1.M(iArr[i4], (List) unsafe.getObject(obj, j), cp, true);
                    break;
                case 38:
                    OO1.U(iArr[i4], (List) unsafe.getObject(obj, j), cp, true);
                    break;
                case 39:
                    OO1.L(iArr[i4], (List) unsafe.getObject(obj, j), cp, true);
                    break;
                case 40:
                    OO1.I(iArr[i4], (List) unsafe.getObject(obj, j), cp, true);
                    break;
                case 41:
                    OO1.H(iArr[i4], (List) unsafe.getObject(obj, j), cp, true);
                    break;
                case 42:
                    OO1.D(iArr[i4], (List) unsafe.getObject(obj, j), cp, true);
                    break;
                case 43:
                    OO1.T(iArr[i4], (List) unsafe.getObject(obj, j), cp, true);
                    break;
                case 44:
                    OO1.G(iArr[i4], (List) unsafe.getObject(obj, j), cp, true);
                    break;
                case 45:
                    OO1.O(iArr[i4], (List) unsafe.getObject(obj, j), cp, true);
                    break;
                case 46:
                    OO1.P(iArr[i4], (List) unsafe.getObject(obj, j), cp, true);
                    break;
                case 47:
                    OO1.Q(iArr[i4], (List) unsafe.getObject(obj, j), cp, true);
                    break;
                case ZT2.f /* 48 */:
                    OO1.R(iArr[i4], (List) unsafe.getObject(obj, j), cp, true);
                    break;
                case 49:
                    OO1.K(iArr[i4], (List) unsafe.getObject(obj, j), cp, g(i4));
                    break;
                case 50:
                    K(cp, i6, unsafe.getObject(obj, j), i4);
                    break;
                case 51:
                    if (l(obj, i6, i4)) {
                        cp.K(i6, ((Double) AbstractC9178zr2.c.i(obj, j)).doubleValue());
                    }
                    break;
                case 52:
                    if (l(obj, i6, i4)) {
                        cp.O(i6, ((Float) AbstractC9178zr2.c.i(obj, j)).floatValue());
                    }
                    break;
                case 53:
                    if (l(obj, i6, i4)) {
                        cp.R(i6, w(obj, j));
                    }
                    break;
                case 54:
                    if (l(obj, i6, i4)) {
                        cp.Y(i6, w(obj, j));
                    }
                    break;
                case 55:
                    if (l(obj, i6, i4)) {
                        cp.Q(i6, v(obj, j));
                    }
                    break;
                case 56:
                    if (l(obj, i6, i4)) {
                        cp.N(i6, w(obj, j));
                    }
                    break;
                case 57:
                    if (l(obj, i6, i4)) {
                        cp.M(i6, v(obj, j));
                    }
                    break;
                case 58:
                    if (l(obj, i6, i4)) {
                        cp.I(i6, ((Boolean) AbstractC9178zr2.c.i(obj, j)).booleanValue());
                    }
                    break;
                case 59:
                    if (l(obj, i6, i4)) {
                        L(i6, unsafe.getObject(obj, j), cp);
                    }
                    break;
                case 60:
                    if (l(obj, i6, i4)) {
                        cp.S(i6, unsafe.getObject(obj, j), g(i4));
                    }
                    break;
                case 61:
                    if (l(obj, i6, i4)) {
                        cp.J(i6, (C2573Yt) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (l(obj, i6, i4)) {
                        cp.X(i6, v(obj, j));
                    }
                    break;
                case 63:
                    if (l(obj, i6, i4)) {
                        cp.L(i6, v(obj, j));
                    }
                    break;
                case 64:
                    if (l(obj, i6, i4)) {
                        cp.T(i6, v(obj, j));
                    }
                    break;
                case 65:
                    if (l(obj, i6, i4)) {
                        cp.U(i6, w(obj, j));
                    }
                    break;
                case 66:
                    if (l(obj, i6, i4)) {
                        cp.V(i6, v(obj, j));
                    }
                    break;
                case 67:
                    if (l(obj, i6, i4)) {
                        cp.W(i6, w(obj, j));
                    }
                    break;
                case 68:
                    if (l(obj, i6, i4)) {
                        cp.P(i6, unsafe.getObject(obj, j), g(i4));
                    }
                    break;
            }
            i4 += 3;
            i2 = 1048575;
        }
        this.m.getClass();
        ((AbstractC1382Nh0) obj).unknownFields.d(cp);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x005f. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x0143. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:14:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0146 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K(CP cp, int i, Object obj, int i2) {
        int G;
        int a;
        int E;
        EE2 ee2;
        int a2;
        int E2;
        if (obj != null) {
            Object f = f(i2);
            this.n.getClass();
            C1476Oe2 c1476Oe2 = ((C8564xP0) f).a;
            PK pk = (PK) cp.O;
            pk.getClass();
            for (Map.Entry entry : ((C8814yP0) obj).entrySet()) {
                pk.a0(i, 2);
                Object key = entry.getKey();
                Object value = entry.getValue();
                EE2 ee22 = (EE2) c1476Oe2.O;
                int i3 = C4859ia0.c;
                int C = PK.C(1);
                BE2 be2 = EE2.Q;
                if (ee22 == be2) {
                    C *= 2;
                }
                int i4 = 8;
                switch (ee22.ordinal()) {
                    case 0:
                        ((Double) key).getClass();
                        G = 8;
                        int i5 = G + C;
                        int C2 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                            C2 *= 2;
                        }
                        switch (ee2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                pk.c0(i4 + C2 + i5);
                                Object key2 = entry.getKey();
                                Object value2 = entry.getValue();
                                C4859ia0.b(pk, (EE2) c1476Oe2.O, 1, key2);
                                C4859ia0.b(pk, ee2, 2, value2);
                            case 1:
                                ((Float) value).getClass();
                                i4 = 4;
                                pk.c0(i4 + C2 + i5);
                                Object key22 = entry.getKey();
                                Object value22 = entry.getValue();
                                C4859ia0.b(pk, (EE2) c1476Oe2.O, 1, key22);
                                C4859ia0.b(pk, ee2, 2, value22);
                            case 2:
                                i4 = PK.G(((Long) value).longValue());
                                pk.c0(i4 + C2 + i5);
                                Object key222 = entry.getKey();
                                Object value222 = entry.getValue();
                                C4859ia0.b(pk, (EE2) c1476Oe2.O, 1, key222);
                                C4859ia0.b(pk, ee2, 2, value222);
                            case 3:
                                i4 = PK.G(((Long) value).longValue());
                                pk.c0(i4 + C2 + i5);
                                Object key2222 = entry.getKey();
                                Object value2222 = entry.getValue();
                                C4859ia0.b(pk, (EE2) c1476Oe2.O, 1, key2222);
                                C4859ia0.b(pk, ee2, 2, value2222);
                            case 4:
                                i4 = PK.u(((Integer) value).intValue());
                                pk.c0(i4 + C2 + i5);
                                Object key22222 = entry.getKey();
                                Object value22222 = entry.getValue();
                                C4859ia0.b(pk, (EE2) c1476Oe2.O, 1, key22222);
                                C4859ia0.b(pk, ee2, 2, value22222);
                            case 5:
                                ((Long) value).getClass();
                                pk.c0(i4 + C2 + i5);
                                Object key222222 = entry.getKey();
                                Object value222222 = entry.getValue();
                                C4859ia0.b(pk, (EE2) c1476Oe2.O, 1, key222222);
                                C4859ia0.b(pk, ee2, 2, value222222);
                            case 6:
                                ((Integer) value).getClass();
                                i4 = 4;
                                pk.c0(i4 + C2 + i5);
                                Object key2222222 = entry.getKey();
                                Object value2222222 = entry.getValue();
                                C4859ia0.b(pk, (EE2) c1476Oe2.O, 1, key2222222);
                                C4859ia0.b(pk, ee2, 2, value2222222);
                            case 7:
                                ((Boolean) value).getClass();
                                i4 = 1;
                                pk.c0(i4 + C2 + i5);
                                Object key22222222 = entry.getKey();
                                Object value22222222 = entry.getValue();
                                C4859ia0.b(pk, (EE2) c1476Oe2.O, 1, key22222222);
                                C4859ia0.b(pk, ee2, 2, value22222222);
                            case 8:
                                i4 = value instanceof C2573Yt ? PK.m((C2573Yt) value) : PK.B((String) value);
                                pk.c0(i4 + C2 + i5);
                                Object key222222222 = entry.getKey();
                                Object value222222222 = entry.getValue();
                                C4859ia0.b(pk, (EE2) c1476Oe2.O, 1, key222222222);
                                C4859ia0.b(pk, ee2, 2, value222222222);
                            case 9:
                                i4 = ((AbstractC1382Nh0) ((AbstractC4461h0) value)).b(null);
                                pk.c0(i4 + C2 + i5);
                                Object key2222222222 = entry.getKey();
                                Object value2222222222 = entry.getValue();
                                C4859ia0.b(pk, (EE2) c1476Oe2.O, 1, key2222222222);
                                C4859ia0.b(pk, ee2, 2, value2222222222);
                            case 10:
                                a2 = ((AbstractC4461h0) value).a();
                                E2 = PK.E(a2);
                                i4 = E2 + a2;
                                pk.c0(i4 + C2 + i5);
                                Object key22222222222 = entry.getKey();
                                Object value22222222222 = entry.getValue();
                                C4859ia0.b(pk, (EE2) c1476Oe2.O, 1, key22222222222);
                                C4859ia0.b(pk, ee2, 2, value22222222222);
                            case 11:
                                if (value instanceof C2573Yt) {
                                    i4 = PK.m((C2573Yt) value);
                                    pk.c0(i4 + C2 + i5);
                                    Object key222222222222 = entry.getKey();
                                    Object value222222222222 = entry.getValue();
                                    C4859ia0.b(pk, (EE2) c1476Oe2.O, 1, key222222222222);
                                    C4859ia0.b(pk, ee2, 2, value222222222222);
                                } else {
                                    a2 = ((byte[]) value).length;
                                    E2 = PK.E(a2);
                                    i4 = E2 + a2;
                                    pk.c0(i4 + C2 + i5);
                                    Object key2222222222222 = entry.getKey();
                                    Object value2222222222222 = entry.getValue();
                                    C4859ia0.b(pk, (EE2) c1476Oe2.O, 1, key2222222222222);
                                    C4859ia0.b(pk, ee2, 2, value2222222222222);
                                }
                            case 12:
                                i4 = PK.E(((Integer) value).intValue());
                                pk.c0(i4 + C2 + i5);
                                Object key22222222222222 = entry.getKey();
                                Object value22222222222222 = entry.getValue();
                                C4859ia0.b(pk, (EE2) c1476Oe2.O, 1, key22222222222222);
                                C4859ia0.b(pk, ee2, 2, value22222222222222);
                            case TYPE_UINT32_VALUE:
                                i4 = PK.u(((Integer) value).intValue());
                                pk.c0(i4 + C2 + i5);
                                Object key222222222222222 = entry.getKey();
                                Object value222222222222222 = entry.getValue();
                                C4859ia0.b(pk, (EE2) c1476Oe2.O, 1, key222222222222222);
                                C4859ia0.b(pk, ee2, 2, value222222222222222);
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                i4 = 4;
                                pk.c0(i4 + C2 + i5);
                                Object key2222222222222222 = entry.getKey();
                                Object value2222222222222222 = entry.getValue();
                                C4859ia0.b(pk, (EE2) c1476Oe2.O, 1, key2222222222222222);
                                C4859ia0.b(pk, ee2, 2, value2222222222222222);
                            case 15:
                                ((Long) value).getClass();
                                pk.c0(i4 + C2 + i5);
                                Object key22222222222222222 = entry.getKey();
                                Object value22222222222222222 = entry.getValue();
                                C4859ia0.b(pk, (EE2) c1476Oe2.O, 1, key22222222222222222);
                                C4859ia0.b(pk, ee2, 2, value22222222222222222);
                            case 16:
                                int intValue = ((Integer) value).intValue();
                                i4 = PK.E((intValue >> 31) ^ (intValue << 1));
                                pk.c0(i4 + C2 + i5);
                                Object key222222222222222222 = entry.getKey();
                                Object value222222222222222222 = entry.getValue();
                                C4859ia0.b(pk, (EE2) c1476Oe2.O, 1, key222222222222222222);
                                C4859ia0.b(pk, ee2, 2, value222222222222222222);
                            case TYPE_SINT32_VALUE:
                                long longValue = ((Long) value).longValue();
                                i4 = PK.G((longValue >> 63) ^ (longValue << 1));
                                pk.c0(i4 + C2 + i5);
                                Object key2222222222222222222 = entry.getKey();
                                Object value2222222222222222222 = entry.getValue();
                                C4859ia0.b(pk, (EE2) c1476Oe2.O, 1, key2222222222222222222);
                                C4859ia0.b(pk, ee2, 2, value2222222222222222222);
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                    case 1:
                        ((Float) key).getClass();
                        G = 4;
                        int i52 = G + C;
                        int C22 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                        }
                        switch (ee2.ordinal()) {
                        }
                    case 2:
                        G = PK.G(((Long) key).longValue());
                        int i522 = G + C;
                        int C222 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                        }
                        switch (ee2.ordinal()) {
                        }
                    case 3:
                        G = PK.G(((Long) key).longValue());
                        int i5222 = G + C;
                        int C2222 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                        }
                        switch (ee2.ordinal()) {
                        }
                    case 4:
                        G = PK.u(((Integer) key).intValue());
                        int i52222 = G + C;
                        int C22222 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                        }
                        switch (ee2.ordinal()) {
                        }
                    case 5:
                        ((Long) key).getClass();
                        G = 8;
                        int i522222 = G + C;
                        int C222222 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                        }
                        switch (ee2.ordinal()) {
                        }
                    case 6:
                        ((Integer) key).getClass();
                        G = 4;
                        int i5222222 = G + C;
                        int C2222222 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                        }
                        switch (ee2.ordinal()) {
                        }
                    case 7:
                        ((Boolean) key).getClass();
                        G = 1;
                        int i52222222 = G + C;
                        int C22222222 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                        }
                        switch (ee2.ordinal()) {
                        }
                    case 8:
                        G = key instanceof C2573Yt ? PK.m((C2573Yt) key) : PK.B((String) key);
                        int i522222222 = G + C;
                        int C222222222 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                        }
                        switch (ee2.ordinal()) {
                        }
                    case 9:
                        G = ((AbstractC1382Nh0) ((AbstractC4461h0) key)).b(null);
                        int i5222222222 = G + C;
                        int C2222222222 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                        }
                        switch (ee2.ordinal()) {
                        }
                    case 10:
                        a = ((AbstractC4461h0) key).a();
                        E = PK.E(a);
                        G = a + E;
                        int i52222222222 = G + C;
                        int C22222222222 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                        }
                        switch (ee2.ordinal()) {
                        }
                    case 11:
                        if (key instanceof C2573Yt) {
                            G = PK.m((C2573Yt) key);
                            int i522222222222 = G + C;
                            int C222222222222 = PK.C(2);
                            ee2 = (EE2) c1476Oe2.Q;
                            if (ee2 == be2) {
                            }
                            switch (ee2.ordinal()) {
                            }
                        } else {
                            a = ((byte[]) key).length;
                            E = PK.E(a);
                            G = a + E;
                            int i5222222222222 = G + C;
                            int C2222222222222 = PK.C(2);
                            ee2 = (EE2) c1476Oe2.Q;
                            if (ee2 == be2) {
                            }
                            switch (ee2.ordinal()) {
                            }
                        }
                    case 12:
                        G = PK.E(((Integer) key).intValue());
                        int i52222222222222 = G + C;
                        int C22222222222222 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                        }
                        switch (ee2.ordinal()) {
                        }
                    case TYPE_UINT32_VALUE:
                        G = PK.u(((Integer) key).intValue());
                        int i522222222222222 = G + C;
                        int C222222222222222 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                        }
                        switch (ee2.ordinal()) {
                        }
                    case TYPE_ENUM_VALUE:
                        ((Integer) key).getClass();
                        G = 4;
                        int i5222222222222222 = G + C;
                        int C2222222222222222 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                        }
                        switch (ee2.ordinal()) {
                        }
                    case 15:
                        ((Long) key).getClass();
                        G = 8;
                        int i52222222222222222 = G + C;
                        int C22222222222222222 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                        }
                        switch (ee2.ordinal()) {
                        }
                    case 16:
                        int intValue2 = ((Integer) key).intValue();
                        G = PK.E((intValue2 >> 31) ^ (intValue2 << 1));
                        int i522222222222222222 = G + C;
                        int C222222222222222222 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                        }
                        switch (ee2.ordinal()) {
                        }
                    case TYPE_SINT32_VALUE:
                        long longValue2 = ((Long) key).longValue();
                        G = PK.G((longValue2 << 1) ^ (longValue2 >> 63));
                        int i5222222222222222222 = G + C;
                        int C2222222222222222222 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                        }
                        switch (ee2.ordinal()) {
                        }
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            }
        }
    }

    @Override // defpackage.KO1
    public final void a(Object obj, CP cp) {
        cp.getClass();
        if (!this.g) {
            J(obj, cp);
            return;
        }
        int[] iArr = this.a;
        int length = iArr.length;
        for (int i = 0; i < length; i += 3) {
            int I = I(i);
            int i2 = iArr[i];
            switch (H(I)) {
                case 0:
                    if (j(obj, i)) {
                        cp.K(i2, AbstractC9178zr2.c.e(obj, I & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (j(obj, i)) {
                        cp.O(i2, AbstractC9178zr2.c.f(obj, I & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (j(obj, i)) {
                        cp.R(i2, AbstractC9178zr2.c.h(obj, I & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (j(obj, i)) {
                        cp.Y(i2, AbstractC9178zr2.c.h(obj, I & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (j(obj, i)) {
                        cp.Q(i2, AbstractC9178zr2.c.g(obj, I & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (j(obj, i)) {
                        cp.N(i2, AbstractC9178zr2.c.h(obj, I & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (j(obj, i)) {
                        cp.M(i2, AbstractC9178zr2.c.g(obj, I & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (j(obj, i)) {
                        cp.I(i2, AbstractC9178zr2.c.c(obj, I & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (j(obj, i)) {
                        L(i2, AbstractC9178zr2.c.i(obj, I & 1048575), cp);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    if (j(obj, i)) {
                        cp.S(i2, AbstractC9178zr2.c.i(obj, I & 1048575), g(i));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (j(obj, i)) {
                        cp.J(i2, (C2573Yt) AbstractC9178zr2.c.i(obj, I & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (j(obj, i)) {
                        cp.X(i2, AbstractC9178zr2.c.g(obj, I & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (j(obj, i)) {
                        cp.L(i2, AbstractC9178zr2.c.g(obj, I & 1048575));
                        break;
                    } else {
                        break;
                    }
                case TYPE_UINT32_VALUE:
                    if (j(obj, i)) {
                        cp.T(i2, AbstractC9178zr2.c.g(obj, I & 1048575));
                        break;
                    } else {
                        break;
                    }
                case TYPE_ENUM_VALUE:
                    if (j(obj, i)) {
                        cp.U(i2, AbstractC9178zr2.c.h(obj, I & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (j(obj, i)) {
                        cp.V(i2, AbstractC9178zr2.c.g(obj, I & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (j(obj, i)) {
                        cp.W(i2, AbstractC9178zr2.c.h(obj, I & 1048575));
                        break;
                    } else {
                        break;
                    }
                case TYPE_SINT32_VALUE:
                    if (j(obj, i)) {
                        cp.P(i2, AbstractC9178zr2.c.i(obj, I & 1048575), g(i));
                        break;
                    } else {
                        break;
                    }
                case TYPE_SINT64_VALUE:
                    OO1.F(iArr[i], (List) AbstractC9178zr2.c.i(obj, I & 1048575), cp, false);
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    OO1.J(iArr[i], (List) AbstractC9178zr2.c.i(obj, I & 1048575), cp, false);
                    break;
                case 20:
                    OO1.M(iArr[i], (List) AbstractC9178zr2.c.i(obj, I & 1048575), cp, false);
                    break;
                case 21:
                    OO1.U(iArr[i], (List) AbstractC9178zr2.c.i(obj, I & 1048575), cp, false);
                    break;
                case 22:
                    OO1.L(iArr[i], (List) AbstractC9178zr2.c.i(obj, I & 1048575), cp, false);
                    break;
                case 23:
                    OO1.I(iArr[i], (List) AbstractC9178zr2.c.i(obj, I & 1048575), cp, false);
                    break;
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                    OO1.H(iArr[i], (List) AbstractC9178zr2.c.i(obj, I & 1048575), cp, false);
                    break;
                case 25:
                    OO1.D(iArr[i], (List) AbstractC9178zr2.c.i(obj, I & 1048575), cp, false);
                    break;
                case 26:
                    OO1.S(iArr[i], (List) AbstractC9178zr2.c.i(obj, I & 1048575), cp);
                    break;
                case 27:
                    OO1.N(iArr[i], (List) AbstractC9178zr2.c.i(obj, I & 1048575), cp, g(i));
                    break;
                case 28:
                    OO1.E(iArr[i], (List) AbstractC9178zr2.c.i(obj, I & 1048575), cp);
                    break;
                case 29:
                    OO1.T(iArr[i], (List) AbstractC9178zr2.c.i(obj, I & 1048575), cp, false);
                    break;
                case 30:
                    OO1.G(iArr[i], (List) AbstractC9178zr2.c.i(obj, I & 1048575), cp, false);
                    break;
                case 31:
                    OO1.O(iArr[i], (List) AbstractC9178zr2.c.i(obj, I & 1048575), cp, false);
                    break;
                case 32:
                    OO1.P(iArr[i], (List) AbstractC9178zr2.c.i(obj, I & 1048575), cp, false);
                    break;
                case 33:
                    OO1.Q(iArr[i], (List) AbstractC9178zr2.c.i(obj, I & 1048575), cp, false);
                    break;
                case 34:
                    OO1.R(iArr[i], (List) AbstractC9178zr2.c.i(obj, I & 1048575), cp, false);
                    break;
                case 35:
                    OO1.F(iArr[i], (List) AbstractC9178zr2.c.i(obj, I & 1048575), cp, true);
                    break;
                case 36:
                    OO1.J(iArr[i], (List) AbstractC9178zr2.c.i(obj, I & 1048575), cp, true);
                    break;
                case 37:
                    OO1.M(iArr[i], (List) AbstractC9178zr2.c.i(obj, I & 1048575), cp, true);
                    break;
                case 38:
                    OO1.U(iArr[i], (List) AbstractC9178zr2.c.i(obj, I & 1048575), cp, true);
                    break;
                case 39:
                    OO1.L(iArr[i], (List) AbstractC9178zr2.c.i(obj, I & 1048575), cp, true);
                    break;
                case 40:
                    OO1.I(iArr[i], (List) AbstractC9178zr2.c.i(obj, I & 1048575), cp, true);
                    break;
                case 41:
                    OO1.H(iArr[i], (List) AbstractC9178zr2.c.i(obj, I & 1048575), cp, true);
                    break;
                case 42:
                    OO1.D(iArr[i], (List) AbstractC9178zr2.c.i(obj, I & 1048575), cp, true);
                    break;
                case 43:
                    OO1.T(iArr[i], (List) AbstractC9178zr2.c.i(obj, I & 1048575), cp, true);
                    break;
                case 44:
                    OO1.G(iArr[i], (List) AbstractC9178zr2.c.i(obj, I & 1048575), cp, true);
                    break;
                case 45:
                    OO1.O(iArr[i], (List) AbstractC9178zr2.c.i(obj, I & 1048575), cp, true);
                    break;
                case 46:
                    OO1.P(iArr[i], (List) AbstractC9178zr2.c.i(obj, I & 1048575), cp, true);
                    break;
                case 47:
                    OO1.Q(iArr[i], (List) AbstractC9178zr2.c.i(obj, I & 1048575), cp, true);
                    break;
                case ZT2.f /* 48 */:
                    OO1.R(iArr[i], (List) AbstractC9178zr2.c.i(obj, I & 1048575), cp, true);
                    break;
                case 49:
                    OO1.K(iArr[i], (List) AbstractC9178zr2.c.i(obj, I & 1048575), cp, g(i));
                    break;
                case 50:
                    K(cp, i2, AbstractC9178zr2.c.i(obj, I & 1048575), i);
                    break;
                case 51:
                    if (l(obj, i2, i)) {
                        cp.K(i2, ((Double) AbstractC9178zr2.c.i(obj, I & 1048575)).doubleValue());
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (l(obj, i2, i)) {
                        cp.O(i2, ((Float) AbstractC9178zr2.c.i(obj, I & 1048575)).floatValue());
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (l(obj, i2, i)) {
                        cp.R(i2, w(obj, I & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (l(obj, i2, i)) {
                        cp.Y(i2, w(obj, I & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (l(obj, i2, i)) {
                        cp.Q(i2, v(obj, I & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (l(obj, i2, i)) {
                        cp.N(i2, w(obj, I & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (l(obj, i2, i)) {
                        cp.M(i2, v(obj, I & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (l(obj, i2, i)) {
                        cp.I(i2, ((Boolean) AbstractC9178zr2.c.i(obj, I & 1048575)).booleanValue());
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (l(obj, i2, i)) {
                        L(i2, AbstractC9178zr2.c.i(obj, I & 1048575), cp);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (l(obj, i2, i)) {
                        cp.S(i2, AbstractC9178zr2.c.i(obj, I & 1048575), g(i));
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (l(obj, i2, i)) {
                        cp.J(i2, (C2573Yt) AbstractC9178zr2.c.i(obj, I & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (l(obj, i2, i)) {
                        cp.X(i2, v(obj, I & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (l(obj, i2, i)) {
                        cp.L(i2, v(obj, I & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (l(obj, i2, i)) {
                        cp.T(i2, v(obj, I & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (l(obj, i2, i)) {
                        cp.U(i2, w(obj, I & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (l(obj, i2, i)) {
                        cp.V(i2, v(obj, I & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (l(obj, i2, i)) {
                        cp.W(i2, w(obj, I & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (l(obj, i2, i)) {
                        cp.P(i2, AbstractC9178zr2.c.i(obj, I & 1048575), g(i));
                        break;
                    } else {
                        break;
                    }
            }
        }
        this.m.getClass();
        ((AbstractC1382Nh0) obj).unknownFields.d(cp);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:14:0x0071. Please report as an issue. */
    @Override // defpackage.KO1
    public final void b(Object obj, NK nk, F60 f60) {
        int H;
        MK mk;
        AbstractC5791mJ0 abstractC5791mJ0;
        f60.getClass();
        if (!k(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: " + obj);
        }
        C0797Hq2 c0797Hq2 = this.m;
        int[] iArr = this.h;
        int i = this.j;
        int i2 = this.i;
        C0693Gq2 c0693Gq2 = null;
        while (true) {
            try {
                int b = nk.b();
                int x = x(b);
                if (x >= 0) {
                    int I = I(x);
                    try {
                        H = H(I);
                        mk = (MK) nk.e;
                        abstractC5791mJ0 = this.l;
                    } catch (C8708xz0 unused) {
                        c0797Hq2.getClass();
                        if (c0693Gq2 == null) {
                            c0693Gq2 = C0797Hq2.a(obj);
                        }
                        if (!C0797Hq2.c(c0693Gq2, nk)) {
                            while (i2 < i) {
                                d(iArr[i2], obj, c0693Gq2);
                                i2++;
                            }
                            if (c0693Gq2 == null) {
                                return;
                            }
                            ((AbstractC1382Nh0) obj).unknownFields = c0693Gq2;
                            return;
                        }
                    }
                    switch (H) {
                        case 0:
                            long u = u(I);
                            nk.C(1);
                            AbstractC9178zr2.c.m(obj, u, mk.l());
                            D(obj, x);
                        case 1:
                            long u2 = u(I);
                            nk.C(5);
                            AbstractC9178zr2.c.n(obj, u2, mk.p());
                            D(obj, x);
                        case 2:
                            long u3 = u(I);
                            nk.C(0);
                            AbstractC9178zr2.r(obj, u3, mk.r());
                            D(obj, x);
                        case 3:
                            long u4 = u(I);
                            nk.C(0);
                            AbstractC9178zr2.r(obj, u4, mk.A());
                            D(obj, x);
                        case 4:
                            long u5 = u(I);
                            nk.C(0);
                            AbstractC9178zr2.q(obj, u5, mk.q());
                            D(obj, x);
                        case 5:
                            long u6 = u(I);
                            nk.C(1);
                            AbstractC9178zr2.r(obj, u6, mk.o());
                            D(obj, x);
                        case 6:
                            long u7 = u(I);
                            nk.C(5);
                            AbstractC9178zr2.q(obj, u7, mk.n());
                            D(obj, x);
                        case 7:
                            long u8 = u(I);
                            nk.C(0);
                            AbstractC9178zr2.c.k(obj, u8, mk.j());
                            D(obj, x);
                        case 8:
                            A(obj, I, nk);
                            D(obj, x);
                        case 9:
                            AbstractC4461h0 abstractC4461h0 = (AbstractC4461h0) q(obj, x);
                            KO1 g = g(x);
                            nk.C(2);
                            nk.f(abstractC4461h0, g, f60);
                            F(obj, x, abstractC4461h0);
                        case 10:
                            AbstractC9178zr2.s(obj, u(I), nk.k());
                            D(obj, x);
                        case 11:
                            long u9 = u(I);
                            nk.C(0);
                            AbstractC9178zr2.q(obj, u9, mk.z());
                            D(obj, x);
                        case 12:
                            nk.C(0);
                            int m = mk.m();
                            e(x);
                            AbstractC9178zr2.q(obj, u(I), m);
                            D(obj, x);
                        case TYPE_UINT32_VALUE:
                            long u10 = u(I);
                            nk.C(5);
                            AbstractC9178zr2.q(obj, u10, mk.s());
                            D(obj, x);
                        case TYPE_ENUM_VALUE:
                            long u11 = u(I);
                            nk.C(1);
                            AbstractC9178zr2.r(obj, u11, mk.t());
                            D(obj, x);
                        case 15:
                            long u12 = u(I);
                            nk.C(0);
                            AbstractC9178zr2.q(obj, u12, mk.u());
                            D(obj, x);
                        case 16:
                            long u13 = u(I);
                            nk.C(0);
                            AbstractC9178zr2.r(obj, u13, mk.v());
                            D(obj, x);
                        case TYPE_SINT32_VALUE:
                            AbstractC4461h0 abstractC4461h02 = (AbstractC4461h0) q(obj, x);
                            KO1 g2 = g(x);
                            nk.C(3);
                            nk.e(abstractC4461h02, g2, f60);
                            F(obj, x, abstractC4461h02);
                        case TYPE_SINT64_VALUE:
                            nk.m(abstractC5791mJ0.c(obj, u(I)));
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                            nk.r(abstractC5791mJ0.c(obj, u(I)));
                        case 20:
                            nk.t(abstractC5791mJ0.c(obj, u(I)));
                        case 21:
                            nk.A(abstractC5791mJ0.c(obj, u(I)));
                        case 22:
                            nk.s(abstractC5791mJ0.c(obj, u(I)));
                        case 23:
                            nk.q(abstractC5791mJ0.c(obj, u(I)));
                        case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                            nk.p(abstractC5791mJ0.c(obj, u(I)));
                        case 25:
                            nk.j(abstractC5791mJ0.c(obj, u(I)));
                        case 26:
                            B(obj, I, nk);
                        case 27:
                            z(obj, I, nk, g(x), f60);
                        case 28:
                            nk.l(abstractC5791mJ0.c(obj, u(I)));
                        case 29:
                            nk.z(abstractC5791mJ0.c(obj, u(I)));
                        case 30:
                            List c = abstractC5791mJ0.c(obj, u(I));
                            nk.n(c);
                            e(x);
                            OO1.z(obj, b, c, c0693Gq2, c0797Hq2);
                        case 31:
                            nk.u(abstractC5791mJ0.c(obj, u(I)));
                        case 32:
                            nk.v(abstractC5791mJ0.c(obj, u(I)));
                        case 33:
                            nk.w(abstractC5791mJ0.c(obj, u(I)));
                        case 34:
                            nk.x(abstractC5791mJ0.c(obj, u(I)));
                        case 35:
                            nk.m(abstractC5791mJ0.c(obj, u(I)));
                        case 36:
                            nk.r(abstractC5791mJ0.c(obj, u(I)));
                        case 37:
                            nk.t(abstractC5791mJ0.c(obj, u(I)));
                        case 38:
                            nk.A(abstractC5791mJ0.c(obj, u(I)));
                        case 39:
                            nk.s(abstractC5791mJ0.c(obj, u(I)));
                        case 40:
                            nk.q(abstractC5791mJ0.c(obj, u(I)));
                        case 41:
                            nk.p(abstractC5791mJ0.c(obj, u(I)));
                        case 42:
                            nk.j(abstractC5791mJ0.c(obj, u(I)));
                        case 43:
                            nk.z(abstractC5791mJ0.c(obj, u(I)));
                        case 44:
                            List c2 = abstractC5791mJ0.c(obj, u(I));
                            nk.n(c2);
                            e(x);
                            OO1.z(obj, b, c2, c0693Gq2, c0797Hq2);
                        case 45:
                            nk.u(abstractC5791mJ0.c(obj, u(I)));
                        case 46:
                            nk.v(abstractC5791mJ0.c(obj, u(I)));
                        case 47:
                            nk.w(abstractC5791mJ0.c(obj, u(I)));
                        case ZT2.f /* 48 */:
                            nk.x(abstractC5791mJ0.c(obj, u(I)));
                        case 49:
                            y(obj, u(I), nk, g(x), f60);
                        case 50:
                            n(obj, x, f(x), f60, nk);
                        case 51:
                            long u14 = u(I);
                            nk.C(1);
                            AbstractC9178zr2.s(obj, u14, Double.valueOf(mk.l()));
                            E(obj, b, x);
                        case 52:
                            long u15 = u(I);
                            nk.C(5);
                            AbstractC9178zr2.s(obj, u15, Float.valueOf(mk.p()));
                            E(obj, b, x);
                        case 53:
                            long u16 = u(I);
                            nk.C(0);
                            AbstractC9178zr2.s(obj, u16, Long.valueOf(mk.r()));
                            E(obj, b, x);
                        case 54:
                            long u17 = u(I);
                            nk.C(0);
                            AbstractC9178zr2.s(obj, u17, Long.valueOf(mk.A()));
                            E(obj, b, x);
                        case 55:
                            long u18 = u(I);
                            nk.C(0);
                            AbstractC9178zr2.s(obj, u18, Integer.valueOf(mk.q()));
                            E(obj, b, x);
                        case 56:
                            long u19 = u(I);
                            nk.C(1);
                            AbstractC9178zr2.s(obj, u19, Long.valueOf(mk.o()));
                            E(obj, b, x);
                        case 57:
                            long u20 = u(I);
                            nk.C(5);
                            AbstractC9178zr2.s(obj, u20, Integer.valueOf(mk.n()));
                            E(obj, b, x);
                        case 58:
                            long u21 = u(I);
                            nk.C(0);
                            AbstractC9178zr2.s(obj, u21, Boolean.valueOf(mk.j()));
                            E(obj, b, x);
                        case 59:
                            A(obj, I, nk);
                            E(obj, b, x);
                        case 60:
                            AbstractC4461h0 abstractC4461h03 = (AbstractC4461h0) r(obj, b, x);
                            KO1 g3 = g(x);
                            nk.C(2);
                            nk.f(abstractC4461h03, g3, f60);
                            G(obj, b, x, abstractC4461h03);
                        case 61:
                            AbstractC9178zr2.s(obj, u(I), nk.k());
                            E(obj, b, x);
                        case 62:
                            long u22 = u(I);
                            nk.C(0);
                            AbstractC9178zr2.s(obj, u22, Integer.valueOf(mk.z()));
                            E(obj, b, x);
                        case 63:
                            nk.C(0);
                            int m2 = mk.m();
                            e(x);
                            AbstractC9178zr2.s(obj, u(I), Integer.valueOf(m2));
                            E(obj, b, x);
                        case 64:
                            long u23 = u(I);
                            nk.C(5);
                            AbstractC9178zr2.s(obj, u23, Integer.valueOf(mk.s()));
                            E(obj, b, x);
                        case 65:
                            long u24 = u(I);
                            nk.C(1);
                            AbstractC9178zr2.s(obj, u24, Long.valueOf(mk.t()));
                            E(obj, b, x);
                        case 66:
                            long u25 = u(I);
                            nk.C(0);
                            AbstractC9178zr2.s(obj, u25, Integer.valueOf(mk.u()));
                            E(obj, b, x);
                        case 67:
                            long u26 = u(I);
                            nk.C(0);
                            AbstractC9178zr2.s(obj, u26, Long.valueOf(mk.v()));
                            E(obj, b, x);
                        case 68:
                            AbstractC4461h0 abstractC4461h04 = (AbstractC4461h0) r(obj, b, x);
                            KO1 g4 = g(x);
                            nk.C(3);
                            nk.e(abstractC4461h04, g4, f60);
                            G(obj, b, x, abstractC4461h04);
                        default:
                            if (c0693Gq2 == null) {
                                c0797Hq2.getClass();
                                c0693Gq2 = C0797Hq2.a(obj);
                            }
                            c0797Hq2.getClass();
                            if (!C0797Hq2.c(c0693Gq2, nk)) {
                                while (i2 < i) {
                                    d(iArr[i2], obj, c0693Gq2);
                                    i2++;
                                }
                                if (c0693Gq2 == null) {
                                    return;
                                }
                            }
                            break;
                    }
                } else if (b == Integer.MAX_VALUE) {
                    while (i2 < i) {
                        d(iArr[i2], obj, c0693Gq2);
                        i2++;
                    }
                    if (c0693Gq2 == null) {
                        return;
                    } else {
                        c0797Hq2.getClass();
                    }
                } else {
                    c0797Hq2.getClass();
                    if (c0693Gq2 == null) {
                        c0693Gq2 = C0797Hq2.a(obj);
                    }
                    if (!C0797Hq2.c(c0693Gq2, nk)) {
                        while (i2 < i) {
                            d(iArr[i2], obj, c0693Gq2);
                            i2++;
                        }
                        if (c0693Gq2 == null) {
                            return;
                        }
                    }
                }
            } catch (Throwable th) {
                while (i2 < i) {
                    d(iArr[i2], obj, c0693Gq2);
                    i2++;
                }
                if (c0693Gq2 != null) {
                    c0797Hq2.getClass();
                    ((AbstractC1382Nh0) obj).unknownFields = c0693Gq2;
                }
                throw th;
            }
        }
    }

    public final boolean c(Object obj, Object obj2, int i) {
        return j(obj, i) == j(obj2, i);
    }

    public final void d(int i, Object obj, Object obj2) {
        int i2 = this.a[i];
        if (AbstractC9178zr2.c.i(obj, I(i) & 1048575) == null) {
            return;
        }
        e(i);
    }

    public final void e(int i) {
        AbstractC8232w42.l(this.b[((i / 3) * 2) + 1]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0074, code lost:
    
        if (defpackage.OO1.C(r5.i(r12, r7), r5.i(r13, r7)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x008a, code lost:
    
        if (r5.h(r12, r7) == r5.h(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009e, code lost:
    
        if (r5.g(r12, r7) == r5.g(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b4, code lost:
    
        if (r5.h(r12, r7) == r5.h(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c8, code lost:
    
        if (r5.g(r12, r7) == r5.g(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00dc, code lost:
    
        if (r5.g(r12, r7) == r5.g(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f0, code lost:
    
        if (r5.g(r12, r7) == r5.g(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0108, code lost:
    
        if (defpackage.OO1.C(r5.i(r12, r7), r5.i(r13, r7)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0120, code lost:
    
        if (defpackage.OO1.C(r5.i(r12, r7), r5.i(r13, r7)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0138, code lost:
    
        if (defpackage.OO1.C(r5.i(r12, r7), r5.i(r13, r7)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x014c, code lost:
    
        if (r5.c(r12, r7) == r5.c(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0160, code lost:
    
        if (r5.g(r12, r7) == r5.g(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0176, code lost:
    
        if (r5.h(r12, r7) == r5.h(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x018a, code lost:
    
        if (r5.g(r12, r7) == r5.g(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x019f, code lost:
    
        if (r5.h(r12, r7) == r5.h(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b4, code lost:
    
        if (r5.h(r12, r7) == r5.h(r13, r7)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01cf, code lost:
    
        if (java.lang.Float.floatToIntBits(r5.f(r12, r7)) == java.lang.Float.floatToIntBits(r5.f(r13, r7))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01ec, code lost:
    
        if (java.lang.Double.doubleToLongBits(r5.e(r12, r7)) == java.lang.Double.doubleToLongBits(r5.e(r13, r7))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0039, code lost:
    
        if (defpackage.OO1.C(r9.i(r12, r7), r9.i(r13, r7)) != false) goto L105;
     */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01f1 A[LOOP:0: B:2:0x0005->B:86:0x01f1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01f0 A[SYNTHETIC] */
    @Override // defpackage.KO1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj, Object obj2) {
        int[] iArr = this.a;
        int length = iArr.length;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= length) {
                this.m.getClass();
                return ((AbstractC1382Nh0) obj).unknownFields.equals(((AbstractC1382Nh0) obj2).unknownFields);
            }
            int I = I(i);
            long j = I & 1048575;
            switch (H(I)) {
                case 0:
                    if (c(obj, obj2, i)) {
                        AbstractC8928yr2 abstractC8928yr2 = AbstractC9178zr2.c;
                        break;
                    }
                    z = false;
                    if (z) {
                        return false;
                    }
                    i += 3;
                case 1:
                    if (c(obj, obj2, i)) {
                        AbstractC8928yr2 abstractC8928yr22 = AbstractC9178zr2.c;
                        break;
                    }
                    z = false;
                    if (z) {
                    }
                    break;
                case 2:
                    if (c(obj, obj2, i)) {
                        AbstractC8928yr2 abstractC8928yr23 = AbstractC9178zr2.c;
                        break;
                    }
                    z = false;
                    if (z) {
                    }
                    break;
                case 3:
                    if (c(obj, obj2, i)) {
                        AbstractC8928yr2 abstractC8928yr24 = AbstractC9178zr2.c;
                        break;
                    }
                    z = false;
                    if (z) {
                    }
                    break;
                case 4:
                    if (c(obj, obj2, i)) {
                        AbstractC8928yr2 abstractC8928yr25 = AbstractC9178zr2.c;
                        break;
                    }
                    z = false;
                    if (z) {
                    }
                    break;
                case 5:
                    if (c(obj, obj2, i)) {
                        AbstractC8928yr2 abstractC8928yr26 = AbstractC9178zr2.c;
                        break;
                    }
                    z = false;
                    if (z) {
                    }
                    break;
                case 6:
                    if (c(obj, obj2, i)) {
                        AbstractC8928yr2 abstractC8928yr27 = AbstractC9178zr2.c;
                        break;
                    }
                    z = false;
                    if (z) {
                    }
                    break;
                case 7:
                    if (c(obj, obj2, i)) {
                        AbstractC8928yr2 abstractC8928yr28 = AbstractC9178zr2.c;
                        break;
                    }
                    z = false;
                    if (z) {
                    }
                    break;
                case 8:
                    if (c(obj, obj2, i)) {
                        AbstractC8928yr2 abstractC8928yr29 = AbstractC9178zr2.c;
                        break;
                    }
                    z = false;
                    if (z) {
                    }
                    break;
                case 9:
                    if (c(obj, obj2, i)) {
                        AbstractC8928yr2 abstractC8928yr210 = AbstractC9178zr2.c;
                        break;
                    }
                    z = false;
                    if (z) {
                    }
                    break;
                case 10:
                    if (c(obj, obj2, i)) {
                        AbstractC8928yr2 abstractC8928yr211 = AbstractC9178zr2.c;
                        break;
                    }
                    z = false;
                    if (z) {
                    }
                    break;
                case 11:
                    if (c(obj, obj2, i)) {
                        AbstractC8928yr2 abstractC8928yr212 = AbstractC9178zr2.c;
                        break;
                    }
                    z = false;
                    if (z) {
                    }
                    break;
                case 12:
                    if (c(obj, obj2, i)) {
                        AbstractC8928yr2 abstractC8928yr213 = AbstractC9178zr2.c;
                        break;
                    }
                    z = false;
                    if (z) {
                    }
                    break;
                case TYPE_UINT32_VALUE:
                    if (c(obj, obj2, i)) {
                        AbstractC8928yr2 abstractC8928yr214 = AbstractC9178zr2.c;
                        break;
                    }
                    z = false;
                    if (z) {
                    }
                    break;
                case TYPE_ENUM_VALUE:
                    if (c(obj, obj2, i)) {
                        AbstractC8928yr2 abstractC8928yr215 = AbstractC9178zr2.c;
                        break;
                    }
                    z = false;
                    if (z) {
                    }
                    break;
                case 15:
                    if (c(obj, obj2, i)) {
                        AbstractC8928yr2 abstractC8928yr216 = AbstractC9178zr2.c;
                        break;
                    }
                    z = false;
                    if (z) {
                    }
                    break;
                case 16:
                    if (c(obj, obj2, i)) {
                        AbstractC8928yr2 abstractC8928yr217 = AbstractC9178zr2.c;
                        break;
                    }
                    z = false;
                    if (z) {
                    }
                    break;
                case TYPE_SINT32_VALUE:
                    if (c(obj, obj2, i)) {
                        AbstractC8928yr2 abstractC8928yr218 = AbstractC9178zr2.c;
                        break;
                    }
                    z = false;
                    if (z) {
                    }
                    break;
                case TYPE_SINT64_VALUE:
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                case 20:
                case 21:
                case 22:
                case 23:
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case ZT2.f /* 48 */:
                case 49:
                    AbstractC8928yr2 abstractC8928yr219 = AbstractC9178zr2.c;
                    z = OO1.C(abstractC8928yr219.i(obj, j), abstractC8928yr219.i(obj2, j));
                    if (z) {
                    }
                    break;
                case 50:
                    AbstractC8928yr2 abstractC8928yr220 = AbstractC9178zr2.c;
                    z = OO1.C(abstractC8928yr220.i(obj, j), abstractC8928yr220.i(obj2, j));
                    if (z) {
                    }
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long j2 = iArr[i + 2] & 1048575;
                    AbstractC8928yr2 abstractC8928yr221 = AbstractC9178zr2.c;
                    if (abstractC8928yr221.g(obj, j2) == abstractC8928yr221.g(obj2, j2)) {
                        break;
                    }
                    z = false;
                    if (z) {
                    }
                    break;
                default:
                    if (z) {
                    }
                    break;
            }
        }
    }

    public final Object f(int i) {
        return this.b[(i / 3) * 2];
    }

    public final KO1 g(int i) {
        int i2 = (i / 3) * 2;
        Object[] objArr = this.b;
        KO1 ko1 = (KO1) objArr[i2];
        if (ko1 != null) {
            return ko1;
        }
        KO1 a = MD1.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    @Override // defpackage.KO1
    public final int getSerializedSize(Object obj) {
        return this.g ? i(obj) : h(obj);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0034. Please report as an issue. */
    public final int h(Object obj) {
        int i;
        int n;
        int l;
        Unsafe unsafe = p;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (true) {
            int[] iArr = this.a;
            if (i2 >= iArr.length) {
                this.m.getClass();
                return ((AbstractC1382Nh0) obj).unknownFields.b() + i3;
            }
            int I = I(i2);
            int i6 = iArr[i2];
            int H = H(I);
            if (H <= 17) {
                int i7 = iArr[i2 + 2];
                int i8 = i7 & 1048575;
                i = 1 << (i7 >>> 20);
                if (i8 != i5) {
                    i4 = unsafe.getInt(obj, i8);
                    i5 = i8;
                }
            } else {
                i = 0;
            }
            long j = I & 1048575;
            switch (H) {
                case 0:
                    if ((i & i4) == 0) {
                        break;
                    } else {
                        n = PK.n(i6);
                        i3 += n;
                        break;
                    }
                case 1:
                    if ((i & i4) == 0) {
                        break;
                    } else {
                        n = PK.r(i6);
                        i3 += n;
                        break;
                    }
                case 2:
                    if ((i & i4) == 0) {
                        break;
                    } else {
                        n = PK.v(i6, unsafe.getLong(obj, j));
                        i3 += n;
                        break;
                    }
                case 3:
                    if ((i & i4) == 0) {
                        break;
                    } else {
                        n = PK.F(i6, unsafe.getLong(obj, j));
                        i3 += n;
                        break;
                    }
                case 4:
                    if ((i & i4) == 0) {
                        break;
                    } else {
                        n = PK.t(i6, unsafe.getInt(obj, j));
                        i3 += n;
                        break;
                    }
                case 5:
                    if ((i & i4) == 0) {
                        break;
                    } else {
                        n = PK.q(i6);
                        i3 += n;
                        break;
                    }
                case 6:
                    if ((i & i4) == 0) {
                        break;
                    } else {
                        n = PK.p(i6);
                        i3 += n;
                        break;
                    }
                case 7:
                    if ((i & i4) == 0) {
                        break;
                    } else {
                        n = PK.k(i6);
                        i3 += n;
                        break;
                    }
                case 8:
                    if ((i & i4) == 0) {
                        break;
                    } else {
                        Object object = unsafe.getObject(obj, j);
                        l = object instanceof C2573Yt ? PK.l(i6, (C2573Yt) object) : PK.A(i6, (String) object);
                        i3 = l + i3;
                        break;
                    }
                case 9:
                    if ((i & i4) == 0) {
                        break;
                    } else {
                        n = OO1.o(i6, unsafe.getObject(obj, j), g(i2));
                        i3 += n;
                        break;
                    }
                case 10:
                    if ((i & i4) == 0) {
                        break;
                    } else {
                        n = PK.l(i6, (C2573Yt) unsafe.getObject(obj, j));
                        i3 += n;
                        break;
                    }
                case 11:
                    if ((i & i4) == 0) {
                        break;
                    } else {
                        n = PK.D(i6, unsafe.getInt(obj, j));
                        i3 += n;
                        break;
                    }
                case 12:
                    if ((i & i4) == 0) {
                        break;
                    } else {
                        n = PK.o(i6, unsafe.getInt(obj, j));
                        i3 += n;
                        break;
                    }
                case TYPE_UINT32_VALUE:
                    if ((i & i4) == 0) {
                        break;
                    } else {
                        n = PK.w(i6);
                        i3 += n;
                        break;
                    }
                case TYPE_ENUM_VALUE:
                    if ((i & i4) == 0) {
                        break;
                    } else {
                        n = PK.x(i6);
                        i3 += n;
                        break;
                    }
                case 15:
                    if ((i & i4) == 0) {
                        break;
                    } else {
                        n = PK.y(i6, unsafe.getInt(obj, j));
                        i3 += n;
                        break;
                    }
                case 16:
                    if ((i & i4) == 0) {
                        break;
                    } else {
                        n = PK.z(i6, unsafe.getLong(obj, j));
                        i3 += n;
                        break;
                    }
                case TYPE_SINT32_VALUE:
                    if ((i & i4) == 0) {
                        break;
                    } else {
                        n = PK.s(i6, (AbstractC4461h0) unsafe.getObject(obj, j), g(i2));
                        i3 += n;
                        break;
                    }
                case TYPE_SINT64_VALUE:
                    n = OO1.h(i6, (List) unsafe.getObject(obj, j));
                    i3 += n;
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    n = OO1.f(i6, (List) unsafe.getObject(obj, j));
                    i3 += n;
                    break;
                case 20:
                    n = OO1.m(i6, (List) unsafe.getObject(obj, j));
                    i3 += n;
                    break;
                case 21:
                    n = OO1.x(i6, (List) unsafe.getObject(obj, j));
                    i3 += n;
                    break;
                case 22:
                    n = OO1.k(i6, (List) unsafe.getObject(obj, j));
                    i3 += n;
                    break;
                case 23:
                    n = OO1.h(i6, (List) unsafe.getObject(obj, j));
                    i3 += n;
                    break;
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                    n = OO1.f(i6, (List) unsafe.getObject(obj, j));
                    i3 += n;
                    break;
                case 25:
                    n = OO1.a(i6, (List) unsafe.getObject(obj, j));
                    i3 += n;
                    break;
                case 26:
                    n = OO1.u(i6, (List) unsafe.getObject(obj, j));
                    i3 += n;
                    break;
                case 27:
                    n = OO1.p(i6, (List) unsafe.getObject(obj, j), g(i2));
                    i3 += n;
                    break;
                case 28:
                    n = OO1.c(i6, (List) unsafe.getObject(obj, j));
                    i3 += n;
                    break;
                case 29:
                    n = OO1.v(i6, (List) unsafe.getObject(obj, j));
                    i3 += n;
                    break;
                case 30:
                    n = OO1.d(i6, (List) unsafe.getObject(obj, j));
                    i3 += n;
                    break;
                case 31:
                    n = OO1.f(i6, (List) unsafe.getObject(obj, j));
                    i3 += n;
                    break;
                case 32:
                    n = OO1.h(i6, (List) unsafe.getObject(obj, j));
                    i3 += n;
                    break;
                case 33:
                    n = OO1.q(i6, (List) unsafe.getObject(obj, j));
                    i3 += n;
                    break;
                case 34:
                    n = OO1.s(i6, (List) unsafe.getObject(obj, j));
                    i3 += n;
                    break;
                case 35:
                    int i9 = OO1.i((List) unsafe.getObject(obj, j));
                    if (i9 <= 0) {
                        break;
                    } else {
                        i3 = IB0.e(i9, PK.C(i6), i9, i3);
                        break;
                    }
                case 36:
                    int g = OO1.g((List) unsafe.getObject(obj, j));
                    if (g <= 0) {
                        break;
                    } else {
                        i3 = IB0.e(g, PK.C(i6), g, i3);
                        break;
                    }
                case 37:
                    int n2 = OO1.n((List) unsafe.getObject(obj, j));
                    if (n2 <= 0) {
                        break;
                    } else {
                        i3 = IB0.e(n2, PK.C(i6), n2, i3);
                        break;
                    }
                case 38:
                    int y = OO1.y((List) unsafe.getObject(obj, j));
                    if (y <= 0) {
                        break;
                    } else {
                        i3 = IB0.e(y, PK.C(i6), y, i3);
                        break;
                    }
                case 39:
                    int l2 = OO1.l((List) unsafe.getObject(obj, j));
                    if (l2 <= 0) {
                        break;
                    } else {
                        i3 = IB0.e(l2, PK.C(i6), l2, i3);
                        break;
                    }
                case 40:
                    int i10 = OO1.i((List) unsafe.getObject(obj, j));
                    if (i10 <= 0) {
                        break;
                    } else {
                        i3 = IB0.e(i10, PK.C(i6), i10, i3);
                        break;
                    }
                case 41:
                    int g2 = OO1.g((List) unsafe.getObject(obj, j));
                    if (g2 <= 0) {
                        break;
                    } else {
                        i3 = IB0.e(g2, PK.C(i6), g2, i3);
                        break;
                    }
                case 42:
                    int b = OO1.b((List) unsafe.getObject(obj, j));
                    if (b <= 0) {
                        break;
                    } else {
                        i3 = IB0.e(b, PK.C(i6), b, i3);
                        break;
                    }
                case 43:
                    int w = OO1.w((List) unsafe.getObject(obj, j));
                    if (w <= 0) {
                        break;
                    } else {
                        i3 = IB0.e(w, PK.C(i6), w, i3);
                        break;
                    }
                case 44:
                    int e = OO1.e((List) unsafe.getObject(obj, j));
                    if (e <= 0) {
                        break;
                    } else {
                        i3 = IB0.e(e, PK.C(i6), e, i3);
                        break;
                    }
                case 45:
                    int g3 = OO1.g((List) unsafe.getObject(obj, j));
                    if (g3 <= 0) {
                        break;
                    } else {
                        i3 = IB0.e(g3, PK.C(i6), g3, i3);
                        break;
                    }
                case 46:
                    int i11 = OO1.i((List) unsafe.getObject(obj, j));
                    if (i11 <= 0) {
                        break;
                    } else {
                        i3 = IB0.e(i11, PK.C(i6), i11, i3);
                        break;
                    }
                case 47:
                    int r = OO1.r((List) unsafe.getObject(obj, j));
                    if (r <= 0) {
                        break;
                    } else {
                        i3 = IB0.e(r, PK.C(i6), r, i3);
                        break;
                    }
                case ZT2.f /* 48 */:
                    int t = OO1.t((List) unsafe.getObject(obj, j));
                    if (t <= 0) {
                        break;
                    } else {
                        i3 = IB0.e(t, PK.C(i6), t, i3);
                        break;
                    }
                case 49:
                    n = OO1.j(i6, (List) unsafe.getObject(obj, j), g(i2));
                    i3 += n;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j);
                    Object f = f(i2);
                    this.n.getClass();
                    n = C9064zP0.a(i6, object2, f);
                    i3 += n;
                    break;
                case 51:
                    if (!l(obj, i6, i2)) {
                        break;
                    } else {
                        n = PK.n(i6);
                        i3 += n;
                        break;
                    }
                case 52:
                    if (!l(obj, i6, i2)) {
                        break;
                    } else {
                        n = PK.r(i6);
                        i3 += n;
                        break;
                    }
                case 53:
                    if (!l(obj, i6, i2)) {
                        break;
                    } else {
                        n = PK.v(i6, w(obj, j));
                        i3 += n;
                        break;
                    }
                case 54:
                    if (!l(obj, i6, i2)) {
                        break;
                    } else {
                        n = PK.F(i6, w(obj, j));
                        i3 += n;
                        break;
                    }
                case 55:
                    if (!l(obj, i6, i2)) {
                        break;
                    } else {
                        n = PK.t(i6, v(obj, j));
                        i3 += n;
                        break;
                    }
                case 56:
                    if (!l(obj, i6, i2)) {
                        break;
                    } else {
                        n = PK.q(i6);
                        i3 += n;
                        break;
                    }
                case 57:
                    if (!l(obj, i6, i2)) {
                        break;
                    } else {
                        n = PK.p(i6);
                        i3 += n;
                        break;
                    }
                case 58:
                    if (!l(obj, i6, i2)) {
                        break;
                    } else {
                        n = PK.k(i6);
                        i3 += n;
                        break;
                    }
                case 59:
                    if (!l(obj, i6, i2)) {
                        break;
                    } else {
                        Object object3 = unsafe.getObject(obj, j);
                        l = object3 instanceof C2573Yt ? PK.l(i6, (C2573Yt) object3) : PK.A(i6, (String) object3);
                        i3 = l + i3;
                        break;
                    }
                case 60:
                    if (!l(obj, i6, i2)) {
                        break;
                    } else {
                        n = OO1.o(i6, unsafe.getObject(obj, j), g(i2));
                        i3 += n;
                        break;
                    }
                case 61:
                    if (!l(obj, i6, i2)) {
                        break;
                    } else {
                        n = PK.l(i6, (C2573Yt) unsafe.getObject(obj, j));
                        i3 += n;
                        break;
                    }
                case 62:
                    if (!l(obj, i6, i2)) {
                        break;
                    } else {
                        n = PK.D(i6, v(obj, j));
                        i3 += n;
                        break;
                    }
                case 63:
                    if (!l(obj, i6, i2)) {
                        break;
                    } else {
                        n = PK.o(i6, v(obj, j));
                        i3 += n;
                        break;
                    }
                case 64:
                    if (!l(obj, i6, i2)) {
                        break;
                    } else {
                        n = PK.w(i6);
                        i3 += n;
                        break;
                    }
                case 65:
                    if (!l(obj, i6, i2)) {
                        break;
                    } else {
                        n = PK.x(i6);
                        i3 += n;
                        break;
                    }
                case 66:
                    if (!l(obj, i6, i2)) {
                        break;
                    } else {
                        n = PK.y(i6, v(obj, j));
                        i3 += n;
                        break;
                    }
                case 67:
                    if (!l(obj, i6, i2)) {
                        break;
                    } else {
                        n = PK.z(i6, w(obj, j));
                        i3 += n;
                        break;
                    }
                case 68:
                    if (!l(obj, i6, i2)) {
                        break;
                    } else {
                        n = PK.s(i6, (AbstractC4461h0) unsafe.getObject(obj, j), g(i2));
                        i3 += n;
                        break;
                    }
            }
            i2 += 3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0216, code lost:
    
        if (r4 != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00df, code lost:
    
        if (r4 != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e1, code lost:
    
        r8 = 1231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e2, code lost:
    
        r3 = r8 + r3;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x001c. Please report as an issue. */
    @Override // defpackage.KO1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int hashCode(Object obj) {
        int i;
        int b;
        int i2;
        int[] iArr = this.a;
        int length = iArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int I = I(i4);
            int i5 = iArr[i4];
            long j = 1048575 & I;
            int i6 = 1237;
            int i7 = 37;
            switch (H(I)) {
                case 0:
                    i = i3 * 53;
                    b = AbstractC1866Ry0.b(Double.doubleToLongBits(AbstractC9178zr2.c.e(obj, j)));
                    i3 = b + i;
                    break;
                case 1:
                    i = i3 * 53;
                    b = Float.floatToIntBits(AbstractC9178zr2.c.f(obj, j));
                    i3 = b + i;
                    break;
                case 2:
                    i = i3 * 53;
                    b = AbstractC1866Ry0.b(AbstractC9178zr2.c.h(obj, j));
                    i3 = b + i;
                    break;
                case 3:
                    i = i3 * 53;
                    b = AbstractC1866Ry0.b(AbstractC9178zr2.c.h(obj, j));
                    i3 = b + i;
                    break;
                case 4:
                    i = i3 * 53;
                    b = AbstractC9178zr2.c.g(obj, j);
                    i3 = b + i;
                    break;
                case 5:
                    i = i3 * 53;
                    b = AbstractC1866Ry0.b(AbstractC9178zr2.c.h(obj, j));
                    i3 = b + i;
                    break;
                case 6:
                    i = i3 * 53;
                    b = AbstractC9178zr2.c.g(obj, j);
                    i3 = b + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    boolean c = AbstractC9178zr2.c.c(obj, j);
                    Charset charset = AbstractC1866Ry0.a;
                    break;
                case 8:
                    i = i3 * 53;
                    b = ((String) AbstractC9178zr2.c.i(obj, j)).hashCode();
                    i3 = b + i;
                    break;
                case 9:
                    Object i8 = AbstractC9178zr2.c.i(obj, j);
                    if (i8 != null) {
                        i7 = i8.hashCode();
                    }
                    i3 = (i3 * 53) + i7;
                    break;
                case 10:
                    i = i3 * 53;
                    b = AbstractC9178zr2.c.i(obj, j).hashCode();
                    i3 = b + i;
                    break;
                case 11:
                    i = i3 * 53;
                    b = AbstractC9178zr2.c.g(obj, j);
                    i3 = b + i;
                    break;
                case 12:
                    i = i3 * 53;
                    b = AbstractC9178zr2.c.g(obj, j);
                    i3 = b + i;
                    break;
                case TYPE_UINT32_VALUE:
                    i = i3 * 53;
                    b = AbstractC9178zr2.c.g(obj, j);
                    i3 = b + i;
                    break;
                case TYPE_ENUM_VALUE:
                    i = i3 * 53;
                    b = AbstractC1866Ry0.b(AbstractC9178zr2.c.h(obj, j));
                    i3 = b + i;
                    break;
                case 15:
                    i = i3 * 53;
                    b = AbstractC9178zr2.c.g(obj, j);
                    i3 = b + i;
                    break;
                case 16:
                    i = i3 * 53;
                    b = AbstractC1866Ry0.b(AbstractC9178zr2.c.h(obj, j));
                    i3 = b + i;
                    break;
                case TYPE_SINT32_VALUE:
                    Object i9 = AbstractC9178zr2.c.i(obj, j);
                    if (i9 != null) {
                        i7 = i9.hashCode();
                    }
                    i3 = (i3 * 53) + i7;
                    break;
                case TYPE_SINT64_VALUE:
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                case 20:
                case 21:
                case 22:
                case 23:
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case ZT2.f /* 48 */:
                case 49:
                    i = i3 * 53;
                    b = AbstractC9178zr2.c.i(obj, j).hashCode();
                    i3 = b + i;
                    break;
                case 50:
                    i = i3 * 53;
                    b = AbstractC9178zr2.c.i(obj, j).hashCode();
                    i3 = b + i;
                    break;
                case 51:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        b = AbstractC1866Ry0.b(Double.doubleToLongBits(((Double) AbstractC9178zr2.c.i(obj, j)).doubleValue()));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        b = Float.floatToIntBits(((Float) AbstractC9178zr2.c.i(obj, j)).floatValue());
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        b = AbstractC1866Ry0.b(w(obj, j));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        b = AbstractC1866Ry0.b(w(obj, j));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        b = v(obj, j);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        b = AbstractC1866Ry0.b(w(obj, j));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        b = v(obj, j);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (l(obj, i5, i4)) {
                        i2 = i3 * 53;
                        boolean booleanValue = ((Boolean) AbstractC9178zr2.c.i(obj, j)).booleanValue();
                        Charset charset2 = AbstractC1866Ry0.a;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        b = ((String) AbstractC9178zr2.c.i(obj, j)).hashCode();
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        b = AbstractC9178zr2.c.i(obj, j).hashCode();
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        b = AbstractC9178zr2.c.i(obj, j).hashCode();
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        b = v(obj, j);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        b = v(obj, j);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        b = v(obj, j);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        b = AbstractC1866Ry0.b(w(obj, j));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        b = v(obj, j);
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        b = AbstractC1866Ry0.b(w(obj, j));
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (l(obj, i5, i4)) {
                        i = i3 * 53;
                        b = AbstractC9178zr2.c.i(obj, j).hashCode();
                        i3 = b + i;
                        break;
                    } else {
                        break;
                    }
            }
        }
        this.m.getClass();
        return ((AbstractC1382Nh0) obj).unknownFields.hashCode() + (i3 * 53);
    }

    public final int i(Object obj) {
        int n;
        Unsafe unsafe = p;
        int i = 0;
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                this.m.getClass();
                return ((AbstractC1382Nh0) obj).unknownFields.b() + i2;
            }
            int I = I(i);
            int H = H(I);
            int i3 = iArr[i];
            long j = I & 1048575;
            if (H >= EnumC5108ja0.O.a() && H <= EnumC5108ja0.P.a()) {
                int i4 = iArr[i + 2];
            }
            switch (H) {
                case 0:
                    if (!j(obj, i)) {
                        break;
                    } else {
                        n = PK.n(i3);
                        break;
                    }
                case 1:
                    if (!j(obj, i)) {
                        break;
                    } else {
                        n = PK.r(i3);
                        break;
                    }
                case 2:
                    if (!j(obj, i)) {
                        break;
                    } else {
                        n = PK.v(i3, AbstractC9178zr2.k(obj, j));
                        break;
                    }
                case 3:
                    if (!j(obj, i)) {
                        break;
                    } else {
                        n = PK.F(i3, AbstractC9178zr2.k(obj, j));
                        break;
                    }
                case 4:
                    if (!j(obj, i)) {
                        break;
                    } else {
                        n = PK.t(i3, AbstractC9178zr2.j(obj, j));
                        break;
                    }
                case 5:
                    if (!j(obj, i)) {
                        break;
                    } else {
                        n = PK.q(i3);
                        break;
                    }
                case 6:
                    if (!j(obj, i)) {
                        break;
                    } else {
                        n = PK.p(i3);
                        break;
                    }
                case 7:
                    if (!j(obj, i)) {
                        break;
                    } else {
                        n = PK.k(i3);
                        break;
                    }
                case 8:
                    if (!j(obj, i)) {
                        break;
                    } else {
                        Object l = AbstractC9178zr2.l(obj, j);
                        if (!(l instanceof C2573Yt)) {
                            n = PK.A(i3, (String) l);
                            break;
                        } else {
                            n = PK.l(i3, (C2573Yt) l);
                            break;
                        }
                    }
                case 9:
                    if (!j(obj, i)) {
                        break;
                    } else {
                        n = OO1.o(i3, AbstractC9178zr2.l(obj, j), g(i));
                        break;
                    }
                case 10:
                    if (!j(obj, i)) {
                        break;
                    } else {
                        n = PK.l(i3, (C2573Yt) AbstractC9178zr2.l(obj, j));
                        break;
                    }
                case 11:
                    if (!j(obj, i)) {
                        break;
                    } else {
                        n = PK.D(i3, AbstractC9178zr2.j(obj, j));
                        break;
                    }
                case 12:
                    if (!j(obj, i)) {
                        break;
                    } else {
                        n = PK.o(i3, AbstractC9178zr2.j(obj, j));
                        break;
                    }
                case TYPE_UINT32_VALUE:
                    if (!j(obj, i)) {
                        break;
                    } else {
                        n = PK.w(i3);
                        break;
                    }
                case TYPE_ENUM_VALUE:
                    if (!j(obj, i)) {
                        break;
                    } else {
                        n = PK.x(i3);
                        break;
                    }
                case 15:
                    if (!j(obj, i)) {
                        break;
                    } else {
                        n = PK.y(i3, AbstractC9178zr2.j(obj, j));
                        break;
                    }
                case 16:
                    if (!j(obj, i)) {
                        break;
                    } else {
                        n = PK.z(i3, AbstractC9178zr2.k(obj, j));
                        break;
                    }
                case TYPE_SINT32_VALUE:
                    if (!j(obj, i)) {
                        break;
                    } else {
                        n = PK.s(i3, (AbstractC4461h0) AbstractC9178zr2.l(obj, j), g(i));
                        break;
                    }
                case TYPE_SINT64_VALUE:
                    n = OO1.h(i3, m(obj, j));
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    n = OO1.f(i3, m(obj, j));
                    break;
                case 20:
                    n = OO1.m(i3, m(obj, j));
                    break;
                case 21:
                    n = OO1.x(i3, m(obj, j));
                    break;
                case 22:
                    n = OO1.k(i3, m(obj, j));
                    break;
                case 23:
                    n = OO1.h(i3, m(obj, j));
                    break;
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                    n = OO1.f(i3, m(obj, j));
                    break;
                case 25:
                    n = OO1.a(i3, m(obj, j));
                    break;
                case 26:
                    n = OO1.u(i3, m(obj, j));
                    break;
                case 27:
                    n = OO1.p(i3, m(obj, j), g(i));
                    break;
                case 28:
                    n = OO1.c(i3, m(obj, j));
                    break;
                case 29:
                    n = OO1.v(i3, m(obj, j));
                    break;
                case 30:
                    n = OO1.d(i3, m(obj, j));
                    break;
                case 31:
                    n = OO1.f(i3, m(obj, j));
                    break;
                case 32:
                    n = OO1.h(i3, m(obj, j));
                    break;
                case 33:
                    n = OO1.q(i3, m(obj, j));
                    break;
                case 34:
                    n = OO1.s(i3, m(obj, j));
                    break;
                case 35:
                    int i5 = OO1.i((List) unsafe.getObject(obj, j));
                    if (i5 > 0) {
                        i2 = IB0.e(i5, PK.C(i3), i5, i2);
                        break;
                    } else {
                        continue;
                    }
                case 36:
                    int g = OO1.g((List) unsafe.getObject(obj, j));
                    if (g > 0) {
                        i2 = IB0.e(g, PK.C(i3), g, i2);
                        break;
                    } else {
                        continue;
                    }
                case 37:
                    int n2 = OO1.n((List) unsafe.getObject(obj, j));
                    if (n2 > 0) {
                        i2 = IB0.e(n2, PK.C(i3), n2, i2);
                        break;
                    } else {
                        continue;
                    }
                case 38:
                    int y = OO1.y((List) unsafe.getObject(obj, j));
                    if (y > 0) {
                        i2 = IB0.e(y, PK.C(i3), y, i2);
                        break;
                    } else {
                        continue;
                    }
                case 39:
                    int l2 = OO1.l((List) unsafe.getObject(obj, j));
                    if (l2 > 0) {
                        i2 = IB0.e(l2, PK.C(i3), l2, i2);
                        break;
                    } else {
                        continue;
                    }
                case 40:
                    int i6 = OO1.i((List) unsafe.getObject(obj, j));
                    if (i6 > 0) {
                        i2 = IB0.e(i6, PK.C(i3), i6, i2);
                        break;
                    } else {
                        continue;
                    }
                case 41:
                    int g2 = OO1.g((List) unsafe.getObject(obj, j));
                    if (g2 > 0) {
                        i2 = IB0.e(g2, PK.C(i3), g2, i2);
                        break;
                    } else {
                        continue;
                    }
                case 42:
                    int b = OO1.b((List) unsafe.getObject(obj, j));
                    if (b > 0) {
                        i2 = IB0.e(b, PK.C(i3), b, i2);
                        break;
                    } else {
                        continue;
                    }
                case 43:
                    int w = OO1.w((List) unsafe.getObject(obj, j));
                    if (w > 0) {
                        i2 = IB0.e(w, PK.C(i3), w, i2);
                        break;
                    } else {
                        continue;
                    }
                case 44:
                    int e = OO1.e((List) unsafe.getObject(obj, j));
                    if (e > 0) {
                        i2 = IB0.e(e, PK.C(i3), e, i2);
                        break;
                    } else {
                        continue;
                    }
                case 45:
                    int g3 = OO1.g((List) unsafe.getObject(obj, j));
                    if (g3 > 0) {
                        i2 = IB0.e(g3, PK.C(i3), g3, i2);
                        break;
                    } else {
                        continue;
                    }
                case 46:
                    int i7 = OO1.i((List) unsafe.getObject(obj, j));
                    if (i7 > 0) {
                        i2 = IB0.e(i7, PK.C(i3), i7, i2);
                        break;
                    } else {
                        continue;
                    }
                case 47:
                    int r = OO1.r((List) unsafe.getObject(obj, j));
                    if (r > 0) {
                        i2 = IB0.e(r, PK.C(i3), r, i2);
                        break;
                    } else {
                        continue;
                    }
                case ZT2.f /* 48 */:
                    int t = OO1.t((List) unsafe.getObject(obj, j));
                    if (t > 0) {
                        i2 = IB0.e(t, PK.C(i3), t, i2);
                        break;
                    } else {
                        continue;
                    }
                case 49:
                    n = OO1.j(i3, m(obj, j), g(i));
                    break;
                case 50:
                    Object l3 = AbstractC9178zr2.l(obj, j);
                    Object f = f(i);
                    this.n.getClass();
                    n = C9064zP0.a(i3, l3, f);
                    break;
                case 51:
                    if (!l(obj, i3, i)) {
                        break;
                    } else {
                        n = PK.n(i3);
                        break;
                    }
                case 52:
                    if (!l(obj, i3, i)) {
                        break;
                    } else {
                        n = PK.r(i3);
                        break;
                    }
                case 53:
                    if (!l(obj, i3, i)) {
                        break;
                    } else {
                        n = PK.v(i3, w(obj, j));
                        break;
                    }
                case 54:
                    if (!l(obj, i3, i)) {
                        break;
                    } else {
                        n = PK.F(i3, w(obj, j));
                        break;
                    }
                case 55:
                    if (!l(obj, i3, i)) {
                        break;
                    } else {
                        n = PK.t(i3, v(obj, j));
                        break;
                    }
                case 56:
                    if (!l(obj, i3, i)) {
                        break;
                    } else {
                        n = PK.q(i3);
                        break;
                    }
                case 57:
                    if (!l(obj, i3, i)) {
                        break;
                    } else {
                        n = PK.p(i3);
                        break;
                    }
                case 58:
                    if (!l(obj, i3, i)) {
                        break;
                    } else {
                        n = PK.k(i3);
                        break;
                    }
                case 59:
                    if (!l(obj, i3, i)) {
                        break;
                    } else {
                        Object l4 = AbstractC9178zr2.l(obj, j);
                        if (!(l4 instanceof C2573Yt)) {
                            n = PK.A(i3, (String) l4);
                            break;
                        } else {
                            n = PK.l(i3, (C2573Yt) l4);
                            break;
                        }
                    }
                case 60:
                    if (!l(obj, i3, i)) {
                        break;
                    } else {
                        n = OO1.o(i3, AbstractC9178zr2.l(obj, j), g(i));
                        break;
                    }
                case 61:
                    if (!l(obj, i3, i)) {
                        break;
                    } else {
                        n = PK.l(i3, (C2573Yt) AbstractC9178zr2.l(obj, j));
                        break;
                    }
                case 62:
                    if (!l(obj, i3, i)) {
                        break;
                    } else {
                        n = PK.D(i3, v(obj, j));
                        break;
                    }
                case 63:
                    if (!l(obj, i3, i)) {
                        break;
                    } else {
                        n = PK.o(i3, v(obj, j));
                        break;
                    }
                case 64:
                    if (!l(obj, i3, i)) {
                        break;
                    } else {
                        n = PK.w(i3);
                        break;
                    }
                case 65:
                    if (!l(obj, i3, i)) {
                        break;
                    } else {
                        n = PK.x(i3);
                        break;
                    }
                case 66:
                    if (!l(obj, i3, i)) {
                        break;
                    } else {
                        n = PK.y(i3, v(obj, j));
                        break;
                    }
                case 67:
                    if (!l(obj, i3, i)) {
                        break;
                    } else {
                        n = PK.z(i3, w(obj, j));
                        break;
                    }
                case 68:
                    if (!l(obj, i3, i)) {
                        break;
                    } else {
                        n = PK.s(i3, (AbstractC4461h0) AbstractC9178zr2.l(obj, j), g(i));
                        break;
                    }
            }
            i2 = n + i2;
            i += 3;
        }
    }

    @Override // defpackage.KO1
    public final boolean isInitialized(Object obj) {
        int i = 1048575;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            boolean z = true;
            if (i2 >= this.i) {
                return true;
            }
            int i4 = this.h[i2];
            int[] iArr = this.a;
            int i5 = iArr[i4];
            int I = I(i4);
            int i6 = iArr[i4 + 2];
            int i7 = i6 & 1048575;
            int i8 = 1 << (i6 >>> 20);
            if (i7 != i) {
                if (i7 != 1048575) {
                    i3 = p.getInt(obj, i7);
                }
                i = i7;
            }
            if ((268435456 & I) != 0) {
                if (!(i == 1048575 ? j(obj, i4) : (i3 & i8) != 0)) {
                    return false;
                }
            }
            int H = H(I);
            if (H == 9 || H == 17) {
                if (i == 1048575) {
                    z = j(obj, i4);
                } else if ((i8 & i3) == 0) {
                    z = false;
                }
                if (z) {
                    if (!g(i4).isInitialized(AbstractC9178zr2.c.i(obj, I & 1048575))) {
                        return false;
                    }
                } else {
                    continue;
                }
            } else {
                if (H != 27) {
                    if (H == 60 || H == 68) {
                        if (l(obj, i5, i4)) {
                            if (!g(i4).isInitialized(AbstractC9178zr2.c.i(obj, I & 1048575))) {
                                return false;
                            }
                        } else {
                            continue;
                        }
                    } else if (H != 49) {
                        if (H != 50) {
                            continue;
                        } else {
                            Object i9 = AbstractC9178zr2.c.i(obj, I & 1048575);
                            this.n.getClass();
                            C8814yP0 c8814yP0 = (C8814yP0) i9;
                            if (!c8814yP0.isEmpty() && ((EE2) ((C8564xP0) f(i4)).a.Q).N == FE2.MESSAGE) {
                                KO1 ko1 = null;
                                for (Object obj2 : c8814yP0.values()) {
                                    if (ko1 == null) {
                                        ko1 = MD1.c.a(obj2.getClass());
                                    }
                                    if (!ko1.isInitialized(obj2)) {
                                        return false;
                                    }
                                }
                            }
                        }
                    }
                }
                List list = (List) AbstractC9178zr2.c.i(obj, I & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    KO1 g = g(i4);
                    for (int i10 = 0; i10 < list.size(); i10++) {
                        if (!g.isInitialized(list.get(i10))) {
                            return false;
                        }
                    }
                }
            }
            i2++;
        }
    }

    public final boolean j(Object obj, int i) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            return (AbstractC9178zr2.c.g(obj, j) & (1 << (i2 >>> 20))) != 0;
        }
        int I = I(i);
        long j2 = I & 1048575;
        switch (H(I)) {
            case 0:
                return Double.doubleToRawLongBits(AbstractC9178zr2.c.e(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(AbstractC9178zr2.c.f(obj, j2)) != 0;
            case 2:
                return AbstractC9178zr2.c.h(obj, j2) != 0;
            case 3:
                return AbstractC9178zr2.c.h(obj, j2) != 0;
            case 4:
                return AbstractC9178zr2.c.g(obj, j2) != 0;
            case 5:
                return AbstractC9178zr2.c.h(obj, j2) != 0;
            case 6:
                return AbstractC9178zr2.c.g(obj, j2) != 0;
            case 7:
                return AbstractC9178zr2.c.c(obj, j2);
            case 8:
                Object i3 = AbstractC9178zr2.c.i(obj, j2);
                if (i3 instanceof String) {
                    return !((String) i3).isEmpty();
                }
                if (i3 instanceof C2573Yt) {
                    return !C2573Yt.P.equals(i3);
                }
                throw new IllegalArgumentException();
            case 9:
                return AbstractC9178zr2.c.i(obj, j2) != null;
            case 10:
                return !C2573Yt.P.equals(AbstractC9178zr2.c.i(obj, j2));
            case 11:
                return AbstractC9178zr2.c.g(obj, j2) != 0;
            case 12:
                return AbstractC9178zr2.c.g(obj, j2) != 0;
            case TYPE_UINT32_VALUE:
                return AbstractC9178zr2.c.g(obj, j2) != 0;
            case TYPE_ENUM_VALUE:
                return AbstractC9178zr2.c.h(obj, j2) != 0;
            case 15:
                return AbstractC9178zr2.c.g(obj, j2) != 0;
            case 16:
                return AbstractC9178zr2.c.h(obj, j2) != 0;
            case TYPE_SINT32_VALUE:
                return AbstractC9178zr2.c.i(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    public final boolean l(Object obj, int i, int i2) {
        return AbstractC9178zr2.c.g(obj, (long) (this.a[i2 + 2] & 1048575)) == i;
    }

    @Override // defpackage.KO1
    public final void makeImmutable(Object obj) {
        if (k(obj)) {
            if (obj instanceof AbstractC1382Nh0) {
                AbstractC1382Nh0 abstractC1382Nh0 = (AbstractC1382Nh0) obj;
                abstractC1382Nh0.e();
                abstractC1382Nh0.d();
                abstractC1382Nh0.k();
            }
            int[] iArr = this.a;
            int length = iArr.length;
            for (int i = 0; i < length; i += 3) {
                int I = I(i);
                long j = 1048575 & I;
                int H = H(I);
                if (H != 9) {
                    if (H != 60 && H != 68) {
                        switch (H) {
                            case TYPE_SINT64_VALUE:
                            case Base64.Encoder.LINE_GROUPS /* 19 */:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case ZT2.f /* 48 */:
                            case 49:
                                this.l.a(obj, j);
                                break;
                            case 50:
                                Unsafe unsafe = p;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.n.getClass();
                                    C9064zP0.c(object);
                                    unsafe.putObject(obj, j, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (l(obj, iArr[i], i)) {
                        g(i).makeImmutable(p.getObject(obj, j));
                    }
                }
                if (j(obj, i)) {
                    g(i).makeImmutable(p.getObject(obj, j));
                }
            }
            this.m.getClass();
            C0797Hq2.b(obj);
        }
    }

    @Override // defpackage.KO1
    public final void mergeFrom(Object obj, Object obj2) {
        if (!k(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: " + obj);
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                OO1.B(this.m, obj, obj2);
                return;
            }
            int I = I(i);
            long j = 1048575 & I;
            int i2 = iArr[i];
            switch (H(I)) {
                case 0:
                    if (!j(obj2, i)) {
                        break;
                    } else {
                        AbstractC8928yr2 abstractC8928yr2 = AbstractC9178zr2.c;
                        abstractC8928yr2.m(obj, j, abstractC8928yr2.e(obj2, j));
                        D(obj, i);
                        break;
                    }
                case 1:
                    if (!j(obj2, i)) {
                        break;
                    } else {
                        AbstractC8928yr2 abstractC8928yr22 = AbstractC9178zr2.c;
                        abstractC8928yr22.n(obj, j, abstractC8928yr22.f(obj2, j));
                        D(obj, i);
                        break;
                    }
                case 2:
                    if (!j(obj2, i)) {
                        break;
                    } else {
                        AbstractC9178zr2.r(obj, j, AbstractC9178zr2.c.h(obj2, j));
                        D(obj, i);
                        break;
                    }
                case 3:
                    if (!j(obj2, i)) {
                        break;
                    } else {
                        AbstractC9178zr2.r(obj, j, AbstractC9178zr2.c.h(obj2, j));
                        D(obj, i);
                        break;
                    }
                case 4:
                    if (!j(obj2, i)) {
                        break;
                    } else {
                        AbstractC9178zr2.q(obj, j, AbstractC9178zr2.c.g(obj2, j));
                        D(obj, i);
                        break;
                    }
                case 5:
                    if (!j(obj2, i)) {
                        break;
                    } else {
                        AbstractC9178zr2.r(obj, j, AbstractC9178zr2.c.h(obj2, j));
                        D(obj, i);
                        break;
                    }
                case 6:
                    if (!j(obj2, i)) {
                        break;
                    } else {
                        AbstractC9178zr2.q(obj, j, AbstractC9178zr2.c.g(obj2, j));
                        D(obj, i);
                        break;
                    }
                case 7:
                    if (!j(obj2, i)) {
                        break;
                    } else {
                        AbstractC8928yr2 abstractC8928yr23 = AbstractC9178zr2.c;
                        abstractC8928yr23.k(obj, j, abstractC8928yr23.c(obj2, j));
                        D(obj, i);
                        break;
                    }
                case 8:
                    if (!j(obj2, i)) {
                        break;
                    } else {
                        AbstractC9178zr2.s(obj, j, AbstractC9178zr2.c.i(obj2, j));
                        D(obj, i);
                        break;
                    }
                case 9:
                    o(obj, obj2, i);
                    break;
                case 10:
                    if (!j(obj2, i)) {
                        break;
                    } else {
                        AbstractC9178zr2.s(obj, j, AbstractC9178zr2.c.i(obj2, j));
                        D(obj, i);
                        break;
                    }
                case 11:
                    if (!j(obj2, i)) {
                        break;
                    } else {
                        AbstractC9178zr2.q(obj, j, AbstractC9178zr2.c.g(obj2, j));
                        D(obj, i);
                        break;
                    }
                case 12:
                    if (!j(obj2, i)) {
                        break;
                    } else {
                        AbstractC9178zr2.q(obj, j, AbstractC9178zr2.c.g(obj2, j));
                        D(obj, i);
                        break;
                    }
                case TYPE_UINT32_VALUE:
                    if (!j(obj2, i)) {
                        break;
                    } else {
                        AbstractC9178zr2.q(obj, j, AbstractC9178zr2.c.g(obj2, j));
                        D(obj, i);
                        break;
                    }
                case TYPE_ENUM_VALUE:
                    if (!j(obj2, i)) {
                        break;
                    } else {
                        AbstractC9178zr2.r(obj, j, AbstractC9178zr2.c.h(obj2, j));
                        D(obj, i);
                        break;
                    }
                case 15:
                    if (!j(obj2, i)) {
                        break;
                    } else {
                        AbstractC9178zr2.q(obj, j, AbstractC9178zr2.c.g(obj2, j));
                        D(obj, i);
                        break;
                    }
                case 16:
                    if (!j(obj2, i)) {
                        break;
                    } else {
                        AbstractC9178zr2.r(obj, j, AbstractC9178zr2.c.h(obj2, j));
                        D(obj, i);
                        break;
                    }
                case TYPE_SINT32_VALUE:
                    o(obj, obj2, i);
                    break;
                case TYPE_SINT64_VALUE:
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                case 20:
                case 21:
                case 22:
                case 23:
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case ZT2.f /* 48 */:
                case 49:
                    this.l.b(obj, obj2, j);
                    break;
                case 50:
                    Class cls = OO1.a;
                    AbstractC8928yr2 abstractC8928yr24 = AbstractC9178zr2.c;
                    Object i3 = abstractC8928yr24.i(obj, j);
                    Object i4 = abstractC8928yr24.i(obj2, j);
                    this.n.getClass();
                    AbstractC9178zr2.s(obj, j, C9064zP0.b(i3, i4));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (!l(obj2, i2, i)) {
                        break;
                    } else {
                        AbstractC9178zr2.s(obj, j, AbstractC9178zr2.c.i(obj2, j));
                        E(obj, i2, i);
                        break;
                    }
                case 60:
                    p(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (!l(obj2, i2, i)) {
                        break;
                    } else {
                        AbstractC9178zr2.s(obj, j, AbstractC9178zr2.c.i(obj2, j));
                        E(obj, i2, i);
                        break;
                    }
                case 68:
                    p(obj, obj2, i);
                    break;
            }
            i += 3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a0, code lost:
    
        r11.put(r3, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a3, code lost:
    
        r0.h(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a6, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(Object obj, int i, Object obj2, F60 f60, NK nk) {
        long I = I(i) & 1048575;
        Object i2 = AbstractC9178zr2.c.i(obj, I);
        C9064zP0 c9064zP0 = this.n;
        if (i2 == null) {
            c9064zP0.getClass();
            i2 = C8814yP0.O.b();
            AbstractC9178zr2.s(obj, I, i2);
        } else {
            c9064zP0.getClass();
            if (!((C8814yP0) i2).N) {
                C8814yP0 b = C8814yP0.O.b();
                C9064zP0.b(b, i2);
                AbstractC9178zr2.s(obj, I, b);
                i2 = b;
            }
        }
        c9064zP0.getClass();
        C8814yP0 c8814yP0 = (C8814yP0) i2;
        C1476Oe2 c1476Oe2 = ((C8564xP0) obj2).a;
        nk.C(2);
        MK mk = (MK) nk.e;
        int i3 = mk.i(mk.z());
        Object obj3 = c1476Oe2.P;
        Object obj4 = c1476Oe2.R;
        Object obj5 = obj4;
        while (true) {
            try {
                int b2 = nk.b();
                if (b2 == Integer.MAX_VALUE || mk.f()) {
                    break;
                }
                if (b2 == 1) {
                    obj3 = nk.o((EE2) c1476Oe2.O, null, null);
                } else if (b2 != 2) {
                    try {
                        if (!nk.D()) {
                            throw new IOException("Unable to parse map entry.");
                            break;
                        }
                    } catch (C8708xz0 unused) {
                        if (!nk.D()) {
                            throw new IOException("Unable to parse map entry.");
                        }
                    }
                } else {
                    obj5 = nk.o((EE2) c1476Oe2.Q, obj4.getClass(), f60);
                }
            } catch (Throwable th) {
                mk.h(i3);
                throw th;
            }
        }
    }

    @Override // defpackage.KO1
    public final AbstractC1382Nh0 newInstance() {
        this.k.getClass();
        return ((AbstractC1382Nh0) this.e).l();
    }

    public final void o(Object obj, Object obj2, int i) {
        if (j(obj2, i)) {
            long I = I(i) & 1048575;
            Unsafe unsafe = p;
            Object object = unsafe.getObject(obj2, I);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.a[i] + " is present but null: " + obj2);
            }
            KO1 g = g(i);
            if (!j(obj, i)) {
                if (k(object)) {
                    AbstractC1382Nh0 newInstance = g.newInstance();
                    g.mergeFrom(newInstance, object);
                    unsafe.putObject(obj, I, newInstance);
                } else {
                    unsafe.putObject(obj, I, object);
                }
                D(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, I);
            if (!k(object2)) {
                AbstractC1382Nh0 newInstance2 = g.newInstance();
                g.mergeFrom(newInstance2, object2);
                unsafe.putObject(obj, I, newInstance2);
                object2 = newInstance2;
            }
            g.mergeFrom(object2, object);
        }
    }

    public final void p(Object obj, Object obj2, int i) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (l(obj2, i2, i)) {
            long I = I(i) & 1048575;
            Unsafe unsafe = p;
            Object object = unsafe.getObject(obj2, I);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i] + " is present but null: " + obj2);
            }
            KO1 g = g(i);
            if (!l(obj, i2, i)) {
                if (k(object)) {
                    AbstractC1382Nh0 newInstance = g.newInstance();
                    g.mergeFrom(newInstance, object);
                    unsafe.putObject(obj, I, newInstance);
                } else {
                    unsafe.putObject(obj, I, object);
                }
                E(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, I);
            if (!k(object2)) {
                AbstractC1382Nh0 newInstance2 = g.newInstance();
                g.mergeFrom(newInstance2, object2);
                unsafe.putObject(obj, I, newInstance2);
                object2 = newInstance2;
            }
            g.mergeFrom(object2, object);
        }
    }

    public final Object q(Object obj, int i) {
        KO1 g = g(i);
        long I = I(i) & 1048575;
        if (!j(obj, i)) {
            return g.newInstance();
        }
        Object object = p.getObject(obj, I);
        if (k(object)) {
            return object;
        }
        AbstractC1382Nh0 newInstance = g.newInstance();
        if (object != null) {
            g.mergeFrom(newInstance, object);
        }
        return newInstance;
    }

    public final Object r(Object obj, int i, int i2) {
        KO1 g = g(i2);
        if (!l(obj, i, i2)) {
            return g.newInstance();
        }
        Object object = p.getObject(obj, I(i2) & 1048575);
        if (k(object)) {
            return object;
        }
        AbstractC1382Nh0 newInstance = g.newInstance();
        if (object != null) {
            g.mergeFrom(newInstance, object);
        }
        return newInstance;
    }

    public final int x(int i) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        int i2 = 0;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    public final void y(Object obj, long j, NK nk, KO1 ko1, F60 f60) {
        int y;
        List c = this.l.c(obj, j);
        int i = nk.b;
        if ((i & 7) != 3) {
            throw C8958yz0.b();
        }
        do {
            AbstractC1382Nh0 newInstance = ko1.newInstance();
            nk.e(newInstance, ko1, f60);
            ko1.makeImmutable(newInstance);
            c.add(newInstance);
            MK mk = (MK) nk.e;
            if (mk.f() || nk.d != 0) {
                return;
            } else {
                y = mk.y();
            }
        } while (y == i);
        nk.d = y;
    }

    public final void z(Object obj, int i, NK nk, KO1 ko1, F60 f60) {
        int y;
        List c = this.l.c(obj, i & 1048575);
        int i2 = nk.b;
        if ((i2 & 7) != 2) {
            throw C8958yz0.b();
        }
        do {
            AbstractC1382Nh0 newInstance = ko1.newInstance();
            nk.f(newInstance, ko1, f60);
            ko1.makeImmutable(newInstance);
            c.add(newInstance);
            MK mk = (MK) nk.e;
            if (mk.f() || nk.d != 0) {
                return;
            } else {
                y = mk.y();
            }
        } while (y == i2);
        nk.d = y;
    }
}
