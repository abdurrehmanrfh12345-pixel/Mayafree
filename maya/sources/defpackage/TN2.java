package defpackage;

import androidx.security.crypto.MasterKey;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class TN2 implements FO2 {
    public static final int[] l = new int[0];
    public static final Unsafe m = FP2.j();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final AbstractC4299gL2 e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final q13 j;
    public final C7562tO2 k;

    public TN2(int[] iArr, Object[] objArr, int i, int i2, AbstractC4299gL2 abstractC4299gL2, int[] iArr2, int i3, int i4, q13 q13Var, C7562tO2 c7562tO2) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        boolean z = false;
        if (c7562tO2 != null && (abstractC4299gL2 instanceof BM2)) {
            z = true;
        }
        this.f = z;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = q13Var;
        this.k = c7562tO2;
        this.e = abstractC4299gL2;
    }

    public static long A(long j, Object obj) {
        return ((Long) FP2.i(j, obj)).longValue();
    }

    public static Field F(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String arrays = Arrays.toString(declaredFields);
            StringBuilder o = AbstractC8195vw.o("Field ", str, " for ", name, " not found. Known fields are ");
            o.append(arrays);
            throw new RuntimeException(o.toString());
        }
    }

    public static boolean r(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof IM2) {
            return ((IM2) obj).k();
        }
        return true;
    }

    public static C6317oP2 u(Object obj) {
        IM2 im2 = (IM2) obj;
        C6317oP2 c6317oP2 = im2.zzc;
        if (c6317oP2 != C6317oP2.f) {
            return c6317oP2;
        }
        C6317oP2 b = C6317oP2.b();
        im2.zzc = b;
        return b;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x026a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static TN2 v(C4813iO2 c4813iO2, q13 q13Var, C7562tO2 c7562tO2) {
        int i;
        int charAt;
        int charAt2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr;
        int i7;
        char charAt3;
        int i8;
        char charAt4;
        int i9;
        char charAt5;
        int i10;
        char charAt6;
        int i11;
        char charAt7;
        int i12;
        char charAt8;
        int i13;
        char charAt9;
        int i14;
        char charAt10;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        String str;
        int i22;
        int i23;
        int i24;
        Field F;
        int i25;
        char charAt11;
        int i26;
        int i27;
        int i28;
        int i29;
        Object obj;
        Field F2;
        Object obj2;
        Field F3;
        int i30;
        char charAt12;
        int i31;
        char charAt13;
        int i32;
        char charAt14;
        int i33;
        char charAt15;
        if (!(c4813iO2 instanceof C4813iO2)) {
            AbstractC8232w42.l(c4813iO2);
            throw null;
        }
        String c = c4813iO2.c();
        int length = c.length();
        char c2 = 55296;
        if (c.charAt(0) >= 55296) {
            int i34 = 1;
            while (true) {
                i = i34 + 1;
                if (c.charAt(i34) < 55296) {
                    break;
                }
                i34 = i;
            }
        } else {
            i = 1;
        }
        int i35 = i + 1;
        int charAt16 = c.charAt(i);
        if (charAt16 >= 55296) {
            int i36 = charAt16 & 8191;
            int i37 = 13;
            while (true) {
                i33 = i35 + 1;
                charAt15 = c.charAt(i35);
                if (charAt15 < 55296) {
                    break;
                }
                i36 |= (charAt15 & 8191) << i37;
                i37 += 13;
                i35 = i33;
            }
            charAt16 = i36 | (charAt15 << i37);
            i35 = i33;
        }
        if (charAt16 == 0) {
            i3 = 0;
            charAt = 0;
            charAt2 = 0;
            i2 = 0;
            i5 = 0;
            i4 = 0;
            iArr = l;
            i6 = 0;
        } else {
            int i38 = i35 + 1;
            int charAt17 = c.charAt(i35);
            if (charAt17 >= 55296) {
                int i39 = charAt17 & 8191;
                int i40 = 13;
                while (true) {
                    i14 = i38 + 1;
                    charAt10 = c.charAt(i38);
                    if (charAt10 < 55296) {
                        break;
                    }
                    i39 |= (charAt10 & 8191) << i40;
                    i40 += 13;
                    i38 = i14;
                }
                charAt17 = i39 | (charAt10 << i40);
                i38 = i14;
            }
            int i41 = i38 + 1;
            int charAt18 = c.charAt(i38);
            if (charAt18 >= 55296) {
                int i42 = charAt18 & 8191;
                int i43 = 13;
                while (true) {
                    i13 = i41 + 1;
                    charAt9 = c.charAt(i41);
                    if (charAt9 < 55296) {
                        break;
                    }
                    i42 |= (charAt9 & 8191) << i43;
                    i43 += 13;
                    i41 = i13;
                }
                charAt18 = i42 | (charAt9 << i43);
                i41 = i13;
            }
            int i44 = i41 + 1;
            int charAt19 = c.charAt(i41);
            if (charAt19 >= 55296) {
                int i45 = charAt19 & 8191;
                int i46 = 13;
                while (true) {
                    i12 = i44 + 1;
                    charAt8 = c.charAt(i44);
                    if (charAt8 < 55296) {
                        break;
                    }
                    i45 |= (charAt8 & 8191) << i46;
                    i46 += 13;
                    i44 = i12;
                }
                charAt19 = i45 | (charAt8 << i46);
                i44 = i12;
            }
            int i47 = i44 + 1;
            int charAt20 = c.charAt(i44);
            if (charAt20 >= 55296) {
                int i48 = charAt20 & 8191;
                int i49 = 13;
                while (true) {
                    i11 = i47 + 1;
                    charAt7 = c.charAt(i47);
                    if (charAt7 < 55296) {
                        break;
                    }
                    i48 |= (charAt7 & 8191) << i49;
                    i49 += 13;
                    i47 = i11;
                }
                charAt20 = i48 | (charAt7 << i49);
                i47 = i11;
            }
            int i50 = i47 + 1;
            charAt = c.charAt(i47);
            if (charAt >= 55296) {
                int i51 = charAt & 8191;
                int i52 = 13;
                while (true) {
                    i10 = i50 + 1;
                    charAt6 = c.charAt(i50);
                    if (charAt6 < 55296) {
                        break;
                    }
                    i51 |= (charAt6 & 8191) << i52;
                    i52 += 13;
                    i50 = i10;
                }
                charAt = i51 | (charAt6 << i52);
                i50 = i10;
            }
            int i53 = i50 + 1;
            charAt2 = c.charAt(i50);
            if (charAt2 >= 55296) {
                int i54 = charAt2 & 8191;
                int i55 = 13;
                while (true) {
                    i9 = i53 + 1;
                    charAt5 = c.charAt(i53);
                    if (charAt5 < 55296) {
                        break;
                    }
                    i54 |= (charAt5 & 8191) << i55;
                    i55 += 13;
                    i53 = i9;
                }
                charAt2 = i54 | (charAt5 << i55);
                i53 = i9;
            }
            int i56 = i53 + 1;
            int charAt21 = c.charAt(i53);
            if (charAt21 >= 55296) {
                int i57 = charAt21 & 8191;
                int i58 = 13;
                while (true) {
                    i8 = i56 + 1;
                    charAt4 = c.charAt(i56);
                    if (charAt4 < 55296) {
                        break;
                    }
                    i57 |= (charAt4 & 8191) << i58;
                    i58 += 13;
                    i56 = i8;
                }
                charAt21 = i57 | (charAt4 << i58);
                i56 = i8;
            }
            int i59 = i56 + 1;
            int charAt22 = c.charAt(i56);
            if (charAt22 >= 55296) {
                int i60 = charAt22 & 8191;
                int i61 = 13;
                while (true) {
                    i7 = i59 + 1;
                    charAt3 = c.charAt(i59);
                    if (charAt3 < 55296) {
                        break;
                    }
                    i60 |= (charAt3 & 8191) << i61;
                    i61 += 13;
                    i59 = i7;
                }
                charAt22 = i60 | (charAt3 << i61);
                i59 = i7;
            }
            int i62 = charAt17 + charAt17 + charAt18;
            int[] iArr2 = new int[charAt22 + charAt2 + charAt21];
            i2 = charAt19;
            i3 = i62;
            i4 = charAt22;
            i5 = charAt20;
            i6 = charAt17;
            i35 = i59;
            iArr = iArr2;
        }
        Unsafe unsafe = m;
        Object[] d = c4813iO2.d();
        Class<?> cls = c4813iO2.a().getClass();
        int i63 = i4 + charAt2;
        int i64 = charAt + charAt;
        int[] iArr3 = new int[charAt * 3];
        Object[] objArr = new Object[i64];
        int i65 = i4;
        int i66 = i63;
        int i67 = 0;
        int i68 = 0;
        while (i35 < length) {
            int i69 = i35 + 1;
            int charAt23 = c.charAt(i35);
            if (charAt23 >= c2) {
                int i70 = charAt23 & 8191;
                int i71 = i69;
                int i72 = 13;
                while (true) {
                    i32 = i71 + 1;
                    charAt14 = c.charAt(i71);
                    if (charAt14 < c2) {
                        break;
                    }
                    i70 |= (charAt14 & 8191) << i72;
                    i72 += 13;
                    i71 = i32;
                }
                charAt23 = i70 | (charAt14 << i72);
                i15 = i32;
            } else {
                i15 = i69;
            }
            int i73 = i15 + 1;
            int charAt24 = c.charAt(i15);
            if (charAt24 >= c2) {
                int i74 = charAt24 & 8191;
                int i75 = i73;
                int i76 = 13;
                while (true) {
                    i31 = i75 + 1;
                    charAt13 = c.charAt(i75);
                    if (charAt13 < c2) {
                        break;
                    }
                    i74 |= (charAt13 & 8191) << i76;
                    i76 += 13;
                    i75 = i31;
                }
                charAt24 = i74 | (charAt13 << i76);
                i16 = i31;
            } else {
                i16 = i73;
            }
            if ((charAt24 & 1024) != 0) {
                iArr[i67] = i68;
                i67++;
            }
            int i77 = charAt24 & 255;
            int i78 = charAt24 & 2048;
            int i79 = length;
            if (i77 >= 51) {
                int i80 = i16 + 1;
                int charAt25 = c.charAt(i16);
                char c3 = 55296;
                if (charAt25 >= 55296) {
                    int i81 = 13;
                    int i82 = charAt25 & 8191;
                    int i83 = i80;
                    while (true) {
                        i30 = i83 + 1;
                        charAt12 = c.charAt(i83);
                        if (charAt12 < c3) {
                            break;
                        }
                        i82 |= (charAt12 & 8191) << i81;
                        i81 += 13;
                        i83 = i30;
                        c3 = 55296;
                    }
                    charAt25 = i82 | (charAt12 << i81);
                    i28 = i30;
                } else {
                    i28 = i80;
                }
                int i84 = i28;
                int i85 = i77 - 51;
                i18 = i5;
                if (i85 == 9 || i85 == 17) {
                    i29 = i3 + 1;
                    int i86 = i68 / 3;
                    objArr[i86 + i86 + 1] = d[i3];
                } else {
                    if (i85 == 12) {
                        if (c4813iO2.b() == 1 || i78 != 0) {
                            i29 = i3 + 1;
                            int i87 = i68 / 3;
                            objArr[i87 + i87 + 1] = d[i3];
                        } else {
                            i78 = 0;
                        }
                    }
                    int i88 = charAt25 + charAt25;
                    obj = d[i88];
                    if (obj instanceof Field) {
                        F2 = F(cls, (String) obj);
                        d[i88] = F2;
                    } else {
                        F2 = (Field) obj;
                    }
                    i17 = i2;
                    i24 = (int) unsafe.objectFieldOffset(F2);
                    int i89 = i88 + 1;
                    obj2 = d[i89];
                    if (obj2 instanceof Field) {
                        F3 = F(cls, (String) obj2);
                        d[i89] = F3;
                    } else {
                        F3 = (Field) obj2;
                    }
                    i21 = i78;
                    str = c;
                    i19 = charAt23;
                    i20 = (int) unsafe.objectFieldOffset(F3);
                    i35 = i84;
                    i23 = 0;
                }
                i3 = i29;
                int i882 = charAt25 + charAt25;
                obj = d[i882];
                if (obj instanceof Field) {
                }
                i17 = i2;
                i24 = (int) unsafe.objectFieldOffset(F2);
                int i892 = i882 + 1;
                obj2 = d[i892];
                if (obj2 instanceof Field) {
                }
                i21 = i78;
                str = c;
                i19 = charAt23;
                i20 = (int) unsafe.objectFieldOffset(F3);
                i35 = i84;
                i23 = 0;
            } else {
                i17 = i2;
                i18 = i5;
                int i90 = i3 + 1;
                Field F4 = F(cls, (String) d[i3]);
                if (i77 == 9 || i77 == 17) {
                    i19 = charAt23;
                    int i91 = i68 / 3;
                    objArr[i91 + i91 + 1] = F4.getType();
                } else {
                    if (i77 == 27) {
                        i19 = charAt23;
                        i26 = 1;
                        i27 = i3 + 2;
                    } else if (i77 == 49) {
                        i27 = i3 + 2;
                        i19 = charAt23;
                        i26 = 1;
                    } else if (i77 == 12 || i77 == 30 || i77 == 44) {
                        i19 = charAt23;
                        if (c4813iO2.b() == 1 || i78 != 0) {
                            i27 = i3 + 2;
                            int i92 = i68 / 3;
                            objArr[i92 + i92 + 1] = d[i90];
                            i90 = i27;
                        } else {
                            i78 = 0;
                        }
                    } else {
                        if (i77 == 50) {
                            int i93 = i3 + 2;
                            int i94 = i65 + 1;
                            iArr[i65] = i68;
                            int i95 = i68 / 3;
                            int i96 = i95 + i95;
                            objArr[i96] = d[i90];
                            if (i78 != 0) {
                                i90 = i3 + 3;
                                objArr[i96 + 1] = d[i93];
                                i65 = i94;
                            } else {
                                i90 = i93;
                                i65 = i94;
                                i78 = 0;
                            }
                        }
                        i19 = charAt23;
                    }
                    int i97 = i68 / 3;
                    objArr[i97 + i97 + i26] = d[i90];
                    i90 = i27;
                }
                int objectFieldOffset = (int) unsafe.objectFieldOffset(F4);
                i20 = 1048575;
                if ((charAt24 & 4096) == 0 || i77 > 17) {
                    i21 = i78;
                    str = c;
                    i22 = i16;
                    i23 = 0;
                } else {
                    i22 = i16 + 1;
                    int charAt26 = c.charAt(i16);
                    if (charAt26 >= 55296) {
                        int i98 = charAt26 & 8191;
                        int i99 = 13;
                        while (true) {
                            i25 = i22 + 1;
                            charAt11 = c.charAt(i22);
                            if (charAt11 < 55296) {
                                break;
                            }
                            i98 |= (charAt11 & 8191) << i99;
                            i99 += 13;
                            i22 = i25;
                        }
                        charAt26 = i98 | (charAt11 << i99);
                        i22 = i25;
                    }
                    int i100 = (charAt26 / 32) + i6 + i6;
                    Object obj3 = d[i100];
                    if (obj3 instanceof Field) {
                        F = (Field) obj3;
                    } else {
                        F = F(cls, (String) obj3);
                        d[i100] = F;
                    }
                    i21 = i78;
                    str = c;
                    i23 = charAt26 % 32;
                    i20 = (int) unsafe.objectFieldOffset(F);
                }
                if (i77 >= 18 && i77 <= 49) {
                    iArr[i66] = objectFieldOffset;
                    i66++;
                }
                i35 = i22;
                i3 = i90;
                i24 = objectFieldOffset;
            }
            int i101 = i68 + 1;
            iArr3[i68] = i19;
            int i102 = i68 + 2;
            iArr3[i101] = ((charAt24 & 512) != 0 ? 536870912 : 0) | ((charAt24 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? 268435456 : 0) | (i21 != 0 ? Integer.MIN_VALUE : 0) | (i77 << 20) | i24;
            i68 += 3;
            iArr3[i102] = (i23 << 20) | i20;
            c = str;
            length = i79;
            i5 = i18;
            i2 = i17;
            c2 = 55296;
        }
        return new TN2(iArr3, objArr, i2, i5, c4813iO2.a(), iArr, i4, i63, q13Var, c7562tO2);
    }

    public static int w(long j, Object obj) {
        return ((Integer) FP2.i(j, obj)).intValue();
    }

    public static int y(int i) {
        return (i >>> 20) & 255;
    }

    public final PM2 B(int i) {
        int i2 = i / 3;
        return (PM2) this.b[i2 + i2 + 1];
    }

    public final FO2 C(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        Object[] objArr = this.b;
        FO2 fo2 = (FO2) objArr[i3];
        if (fo2 != null) {
            return fo2;
        }
        FO2 a = C3809eO2.c.a((Class) objArr[i3 + 1]);
        objArr[i3] = a;
        return a;
    }

    public final Object D(int i, Object obj) {
        FO2 C = C(i);
        int z = z(i) & 1048575;
        if (!p(i, obj)) {
            return C.e();
        }
        Object object = m.getObject(obj, z);
        if (r(object)) {
            return object;
        }
        Object e = C.e();
        if (object != null) {
            C.d(e, object);
        }
        return e;
    }

    public final Object E(Object obj, int i, int i2) {
        FO2 C = C(i2);
        if (!s(obj, i, i2)) {
            return C.e();
        }
        Object object = m.getObject(obj, z(i2) & 1048575);
        if (r(object)) {
            return object;
        }
        Object e = C.e();
        if (object != null) {
            C.d(e, object);
        }
        return e;
    }

    @Override // defpackage.FO2
    public final void a(Object obj) {
        if (!r(obj)) {
            return;
        }
        int i = 0;
        if (obj instanceof IM2) {
            IM2 im2 = (IM2) obj;
            im2.i();
            im2.zza = 0;
            im2.g();
        }
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                this.j.getClass();
                q13.Q(obj);
                if (this.f) {
                    this.k.getClass();
                    C7562tO2.R(obj);
                    return;
                }
                return;
            }
            int z = z(i);
            int i2 = 1048575 & z;
            int y = y(z);
            long j = i2;
            if (y != 9) {
                if (y != 60 && y != 68) {
                    switch (y) {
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
                            ((AbstractC5551lL2) ((VM2) FP2.i(j, obj))).e();
                            break;
                        case 50:
                            Unsafe unsafe = m;
                            Object object = unsafe.getObject(obj, j);
                            if (object == null) {
                                break;
                            } else {
                                ((AN2) object).c();
                                unsafe.putObject(obj, j, object);
                                break;
                            }
                    }
                } else if (s(obj, iArr[i], i)) {
                    C(i).a(m.getObject(obj, j));
                }
                i += 3;
            }
            if (p(i, obj)) {
                C(i).a(m.getObject(obj, j));
            }
            i += 3;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x009d. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x05da  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0601  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0624  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0647  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x068d  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x06af  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x06d1  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x06fe A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0034  */
    @Override // defpackage.FO2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Object obj, C1121Kt2 c1121Kt2) {
        Map.Entry entry;
        Iterator it;
        int i;
        int i2;
        int i3;
        int i4;
        int length;
        int i5;
        int i6;
        int i7;
        Map.Entry entry2;
        int i8;
        int i9;
        boolean z;
        boolean z2;
        boolean z3;
        TN2 tn2 = this;
        C1121Kt2 c1121Kt22 = c1121Kt2;
        if (tn2.f) {
            C6305oM2 c6305oM2 = ((BM2) obj).zzb;
            if (!c6305oM2.a.isEmpty()) {
                Iterator c = c6305oM2.c();
                entry = (Map.Entry) c.next();
                it = c;
                Unsafe unsafe = m;
                i = 1048575;
                i2 = 1048575;
                i3 = 0;
                i4 = 0;
                while (true) {
                    int[] iArr = tn2.a;
                    length = iArr.length;
                    C7562tO2 c7562tO2 = tn2.k;
                    if (i4 < length) {
                        while (entry != null) {
                            c7562tO2.getClass();
                            C7562tO2.S(c1121Kt22, entry);
                            entry = it.hasNext() ? (Map.Entry) it.next() : null;
                        }
                        ((IM2) obj).zzc.d(c1121Kt22);
                        return;
                    }
                    int z4 = tn2.z(i4);
                    int y = y(z4);
                    int i10 = iArr[i4];
                    if (y <= 17) {
                        int i11 = iArr[i4 + 2];
                        Map.Entry entry3 = entry;
                        int i12 = i11 & i;
                        if (i12 != i2) {
                            if (i12 == i) {
                                i5 = y;
                                i3 = 0;
                            } else {
                                i5 = y;
                                i3 = unsafe.getInt(obj, i12);
                            }
                            i2 = i12;
                        } else {
                            i5 = y;
                        }
                        int i13 = 1 << (i11 >>> 20);
                        i6 = i2;
                        i7 = i3;
                        entry2 = entry3;
                        i8 = i13;
                    } else {
                        i5 = y;
                        i6 = i2;
                        i7 = i3;
                        entry2 = entry;
                        i8 = 0;
                    }
                    while (entry2 != null) {
                        ((DM2) entry2.getKey()).getClass();
                        if (i10 >= 0) {
                            c7562tO2.getClass();
                            C7562tO2.S(c1121Kt22, entry2);
                            entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
                        } else {
                            long j = z4 & 1048575;
                            switch (i5) {
                                case 0:
                                    i9 = i6;
                                    if (q(obj, i4, i9, i7, i8)) {
                                        c1121Kt22.A(i10, FP2.d(j, obj));
                                    }
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 1:
                                    i9 = i6;
                                    if (q(obj, i4, i9, i7, i8)) {
                                        c1121Kt22.E(FP2.e(j, obj), i10);
                                    }
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 2:
                                    i9 = i6;
                                    if (q(obj, i4, i9, i7, i8)) {
                                        c1121Kt22.H(i10, unsafe.getLong(obj, j));
                                    }
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 3:
                                    i9 = i6;
                                    if (q(obj, i4, i9, i7, i8)) {
                                        c1121Kt22.w(i10, unsafe.getLong(obj, j));
                                    }
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 4:
                                    i9 = i6;
                                    if (q(obj, i4, i9, i7, i8)) {
                                        c1121Kt22.G(i10, unsafe.getInt(obj, j));
                                    }
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 5:
                                    i9 = i6;
                                    if (q(obj, i4, i9, i7, i8)) {
                                        c1121Kt22.D(i10, unsafe.getLong(obj, j));
                                    }
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 6:
                                    i9 = i6;
                                    if (q(obj, i4, i9, i7, i8)) {
                                        c1121Kt22.C(i10, unsafe.getInt(obj, j));
                                    }
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 7:
                                    i9 = i6;
                                    if (q(obj, i4, i9, i7, i8)) {
                                        c1121Kt22.x(i10, FP2.t(j, obj));
                                    }
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 8:
                                    i9 = i6;
                                    if (q(obj, i4, i9, i7, i8)) {
                                        Object object = unsafe.getObject(obj, j);
                                        if (object instanceof String) {
                                            ((PL2) c1121Kt22.N).w(i10, (String) object);
                                        } else {
                                            c1121Kt22.y(i10, (JL2) object);
                                        }
                                    }
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 9:
                                    i9 = i6;
                                    if (q(obj, i4, i9, i7, i8)) {
                                        c1121Kt22 = c1121Kt2;
                                        c1121Kt22.I(i10, unsafe.getObject(obj, j), tn2.C(i4));
                                        i4 += 3;
                                        tn2 = this;
                                        entry = entry2;
                                        i3 = i7;
                                        i = 1048575;
                                        i2 = i9;
                                    }
                                    c1121Kt22 = c1121Kt2;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 10:
                                    i9 = i6;
                                    if (q(obj, i4, i9, i7, i8)) {
                                        c1121Kt22 = c1121Kt2;
                                        c1121Kt22.y(i10, (JL2) unsafe.getObject(obj, j));
                                        i4 += 3;
                                        tn2 = this;
                                        entry = entry2;
                                        i3 = i7;
                                        i = 1048575;
                                        i2 = i9;
                                    }
                                    c1121Kt22 = c1121Kt2;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 11:
                                    i9 = i6;
                                    if (q(obj, i4, i9, i7, i8)) {
                                        c1121Kt22 = c1121Kt2;
                                        c1121Kt22.v(i10, unsafe.getInt(obj, j));
                                        i4 += 3;
                                        tn2 = this;
                                        entry = entry2;
                                        i3 = i7;
                                        i = 1048575;
                                        i2 = i9;
                                    }
                                    c1121Kt22 = c1121Kt2;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 12:
                                    i9 = i6;
                                    if (q(obj, i4, i9, i7, i8)) {
                                        c1121Kt22 = c1121Kt2;
                                        c1121Kt22.B(i10, unsafe.getInt(obj, j));
                                        i4 += 3;
                                        tn2 = this;
                                        entry = entry2;
                                        i3 = i7;
                                        i = 1048575;
                                        i2 = i9;
                                    }
                                    c1121Kt22 = c1121Kt2;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case TYPE_UINT32_VALUE:
                                    i9 = i6;
                                    if (q(obj, i4, i9, i7, i8)) {
                                        c1121Kt22 = c1121Kt2;
                                        c1121Kt22.K(i10, unsafe.getInt(obj, j));
                                        i4 += 3;
                                        tn2 = this;
                                        entry = entry2;
                                        i3 = i7;
                                        i = 1048575;
                                        i2 = i9;
                                    }
                                    c1121Kt22 = c1121Kt2;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case TYPE_ENUM_VALUE:
                                    i9 = i6;
                                    if (q(obj, i4, i9, i7, i8)) {
                                        c1121Kt22 = c1121Kt2;
                                        c1121Kt22.L(i10, unsafe.getLong(obj, j));
                                        i4 += 3;
                                        tn2 = this;
                                        entry = entry2;
                                        i3 = i7;
                                        i = 1048575;
                                        i2 = i9;
                                    }
                                    c1121Kt22 = c1121Kt2;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 15:
                                    i9 = i6;
                                    if (q(obj, i4, i9, i7, i8)) {
                                        c1121Kt22 = c1121Kt2;
                                        c1121Kt22.s(i10, unsafe.getInt(obj, j));
                                        i4 += 3;
                                        tn2 = this;
                                        entry = entry2;
                                        i3 = i7;
                                        i = 1048575;
                                        i2 = i9;
                                    }
                                    c1121Kt22 = c1121Kt2;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 16:
                                    i9 = i6;
                                    if (q(obj, i4, i9, i7, i8)) {
                                        c1121Kt22 = c1121Kt2;
                                        c1121Kt22.t(i10, unsafe.getLong(obj, j));
                                        i4 += 3;
                                        tn2 = this;
                                        entry = entry2;
                                        i3 = i7;
                                        i = 1048575;
                                        i2 = i9;
                                    }
                                    c1121Kt22 = c1121Kt2;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case TYPE_SINT32_VALUE:
                                    i9 = i6;
                                    if (q(obj, i4, i6, i7, i8)) {
                                        c1121Kt22 = c1121Kt2;
                                        c1121Kt22.F(i10, unsafe.getObject(obj, j), tn2.C(i4));
                                        i4 += 3;
                                        tn2 = this;
                                        entry = entry2;
                                        i3 = i7;
                                        i = 1048575;
                                        i2 = i9;
                                    }
                                    c1121Kt22 = c1121Kt2;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case TYPE_SINT64_VALUE:
                                    z = false;
                                    KO2.v(iArr[i4], (List) unsafe.getObject(obj, j), c1121Kt22, false);
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case Base64.Encoder.LINE_GROUPS /* 19 */:
                                    z = false;
                                    KO2.z(iArr[i4], (List) unsafe.getObject(obj, j), c1121Kt22, false);
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 20:
                                    z = false;
                                    KO2.B(iArr[i4], (List) unsafe.getObject(obj, j), c1121Kt22, false);
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 21:
                                    z = false;
                                    KO2.d(iArr[i4], (List) unsafe.getObject(obj, j), c1121Kt22, false);
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 22:
                                    z = false;
                                    KO2.A(iArr[i4], (List) unsafe.getObject(obj, j), c1121Kt22, false);
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 23:
                                    z = false;
                                    KO2.y(iArr[i4], (List) unsafe.getObject(obj, j), c1121Kt22, false);
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                                    z = false;
                                    KO2.x(iArr[i4], (List) unsafe.getObject(obj, j), c1121Kt22, false);
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 25:
                                    z = false;
                                    KO2.u(iArr[i4], (List) unsafe.getObject(obj, j), c1121Kt22, false);
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 26:
                                    int i14 = iArr[i4];
                                    List list = (List) unsafe.getObject(obj, j);
                                    q13 q13Var = KO2.a;
                                    if (list != null && !list.isEmpty()) {
                                        c1121Kt22.u(i14, list);
                                    }
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                    break;
                                case 27:
                                    int i15 = iArr[i4];
                                    List list2 = (List) unsafe.getObject(obj, j);
                                    FO2 C = tn2.C(i4);
                                    q13 q13Var2 = KO2.a;
                                    if (list2 != null && !list2.isEmpty()) {
                                        for (int i16 = 0; i16 < list2.size(); i16++) {
                                            c1121Kt22.I(i15, list2.get(i16), C);
                                        }
                                    }
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                    break;
                                case 28:
                                    int i17 = iArr[i4];
                                    List list3 = (List) unsafe.getObject(obj, j);
                                    q13 q13Var3 = KO2.a;
                                    if (list3 != null && !list3.isEmpty()) {
                                        c1121Kt22.z(i17, list3);
                                    }
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                    break;
                                case 29:
                                    z2 = false;
                                    KO2.c(iArr[i4], (List) unsafe.getObject(obj, j), c1121Kt22, false);
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 30:
                                    z2 = false;
                                    KO2.w(iArr[i4], (List) unsafe.getObject(obj, j), c1121Kt22, false);
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 31:
                                    z2 = false;
                                    KO2.C(iArr[i4], (List) unsafe.getObject(obj, j), c1121Kt22, false);
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 32:
                                    z2 = false;
                                    KO2.D(iArr[i4], (List) unsafe.getObject(obj, j), c1121Kt22, false);
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 33:
                                    z2 = false;
                                    KO2.a(iArr[i4], (List) unsafe.getObject(obj, j), c1121Kt22, false);
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 34:
                                    z2 = false;
                                    KO2.b(iArr[i4], (List) unsafe.getObject(obj, j), c1121Kt22, false);
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 35:
                                    z3 = true;
                                    KO2.v(iArr[i4], (List) unsafe.getObject(obj, j), c1121Kt22, true);
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 36:
                                    z3 = true;
                                    KO2.z(iArr[i4], (List) unsafe.getObject(obj, j), c1121Kt22, true);
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 37:
                                    z3 = true;
                                    KO2.B(iArr[i4], (List) unsafe.getObject(obj, j), c1121Kt22, true);
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 38:
                                    z3 = true;
                                    KO2.d(iArr[i4], (List) unsafe.getObject(obj, j), c1121Kt22, true);
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 39:
                                    z3 = true;
                                    KO2.A(iArr[i4], (List) unsafe.getObject(obj, j), c1121Kt22, true);
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 40:
                                    z3 = true;
                                    KO2.y(iArr[i4], (List) unsafe.getObject(obj, j), c1121Kt22, true);
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 41:
                                    z3 = true;
                                    KO2.x(iArr[i4], (List) unsafe.getObject(obj, j), c1121Kt22, true);
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 42:
                                    z3 = true;
                                    KO2.u(iArr[i4], (List) unsafe.getObject(obj, j), c1121Kt22, true);
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 43:
                                    z3 = true;
                                    KO2.c(iArr[i4], (List) unsafe.getObject(obj, j), c1121Kt22, true);
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 44:
                                    z3 = true;
                                    KO2.w(iArr[i4], (List) unsafe.getObject(obj, j), c1121Kt22, true);
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 45:
                                    z3 = true;
                                    KO2.C(iArr[i4], (List) unsafe.getObject(obj, j), c1121Kt22, true);
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 46:
                                    z3 = true;
                                    KO2.D(iArr[i4], (List) unsafe.getObject(obj, j), c1121Kt22, true);
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 47:
                                    z3 = true;
                                    KO2.a(iArr[i4], (List) unsafe.getObject(obj, j), c1121Kt22, true);
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case ZT2.f /* 48 */:
                                    z3 = true;
                                    KO2.b(iArr[i4], (List) unsafe.getObject(obj, j), c1121Kt22, true);
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 49:
                                    int i18 = iArr[i4];
                                    List list4 = (List) unsafe.getObject(obj, j);
                                    FO2 C2 = tn2.C(i4);
                                    q13 q13Var4 = KO2.a;
                                    if (list4 != null && !list4.isEmpty()) {
                                        for (int i19 = 0; i19 < list4.size(); i19++) {
                                            c1121Kt22.F(i18, list4.get(i19), C2);
                                        }
                                    }
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                    break;
                                case 50:
                                    if (unsafe.getObject(obj, j) != null) {
                                        int i20 = i4 / 3;
                                        AbstractC8232w42.l(tn2.b[i20 + i20]);
                                        throw null;
                                    }
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 51:
                                    if (tn2.s(obj, i10, i4)) {
                                        c1121Kt22.A(i10, ((Double) FP2.i(j, obj)).doubleValue());
                                    }
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 52:
                                    if (tn2.s(obj, i10, i4)) {
                                        c1121Kt22.E(((Float) FP2.i(j, obj)).floatValue(), i10);
                                    }
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 53:
                                    if (tn2.s(obj, i10, i4)) {
                                        c1121Kt22.H(i10, A(j, obj));
                                    }
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 54:
                                    if (tn2.s(obj, i10, i4)) {
                                        c1121Kt22.w(i10, A(j, obj));
                                    }
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 55:
                                    if (tn2.s(obj, i10, i4)) {
                                        c1121Kt22.G(i10, w(j, obj));
                                    }
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 56:
                                    if (tn2.s(obj, i10, i4)) {
                                        c1121Kt22.D(i10, A(j, obj));
                                    }
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 57:
                                    if (tn2.s(obj, i10, i4)) {
                                        c1121Kt22.C(i10, w(j, obj));
                                    }
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 58:
                                    if (tn2.s(obj, i10, i4)) {
                                        c1121Kt22.x(i10, ((Boolean) FP2.i(j, obj)).booleanValue());
                                    }
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 59:
                                    if (tn2.s(obj, i10, i4)) {
                                        Object object2 = unsafe.getObject(obj, j);
                                        if (object2 instanceof String) {
                                            ((PL2) c1121Kt22.N).w(i10, (String) object2);
                                        } else {
                                            c1121Kt22.y(i10, (JL2) object2);
                                        }
                                    }
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 60:
                                    if (tn2.s(obj, i10, i4)) {
                                        c1121Kt22.I(i10, unsafe.getObject(obj, j), tn2.C(i4));
                                    }
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 61:
                                    if (tn2.s(obj, i10, i4)) {
                                        c1121Kt22.y(i10, (JL2) unsafe.getObject(obj, j));
                                    }
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 62:
                                    if (tn2.s(obj, i10, i4)) {
                                        c1121Kt22.v(i10, w(j, obj));
                                    }
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 63:
                                    if (tn2.s(obj, i10, i4)) {
                                        c1121Kt22.B(i10, w(j, obj));
                                    }
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 64:
                                    if (tn2.s(obj, i10, i4)) {
                                        c1121Kt22.K(i10, w(j, obj));
                                    }
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 65:
                                    if (tn2.s(obj, i10, i4)) {
                                        c1121Kt22.L(i10, A(j, obj));
                                    }
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 66:
                                    if (tn2.s(obj, i10, i4)) {
                                        c1121Kt22.s(i10, w(j, obj));
                                    }
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 67:
                                    if (tn2.s(obj, i10, i4)) {
                                        c1121Kt22.t(i10, A(j, obj));
                                    }
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                case 68:
                                    if (tn2.s(obj, i10, i4)) {
                                        c1121Kt22.F(i10, unsafe.getObject(obj, j), tn2.C(i4));
                                    }
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                                default:
                                    i9 = i6;
                                    i4 += 3;
                                    tn2 = this;
                                    entry = entry2;
                                    i3 = i7;
                                    i = 1048575;
                                    i2 = i9;
                            }
                        }
                    }
                    long j2 = z4 & 1048575;
                    switch (i5) {
                    }
                }
            }
        }
        entry = null;
        it = null;
        Unsafe unsafe2 = m;
        i = 1048575;
        i2 = 1048575;
        i3 = 0;
        i4 = 0;
        while (true) {
            int[] iArr2 = tn2.a;
            length = iArr2.length;
            C7562tO2 c7562tO22 = tn2.k;
            if (i4 < length) {
            }
            i4 += 3;
            tn2 = this;
            entry = entry2;
            i3 = i7;
            i = 1048575;
            i2 = i9;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x0056. Please report as an issue. */
    @Override // defpackage.FO2
    public final int c(Object obj) {
        int i;
        int i2;
        int i3;
        int l2;
        int m2;
        int l3;
        int g;
        int l4;
        int m3;
        int l5;
        int size;
        int q;
        int l6;
        int l7;
        int l8;
        int i4;
        Unsafe unsafe = m;
        int i5 = 1048575;
        int i6 = 1048575;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i8 < iArr.length) {
                int z = z(i8);
                int y = y(z);
                int i10 = iArr[i8];
                int i11 = iArr[i8 + 2];
                int i12 = i11 & i5;
                if (y <= 17) {
                    if (i12 != i6) {
                        i7 = i12 == i5 ? 0 : unsafe.getInt(obj, i12);
                        i6 = i12;
                    }
                    i = i6;
                    i2 = i7;
                    i3 = 1 << (i11 >>> 20);
                } else {
                    i = i6;
                    i2 = i7;
                    i3 = 0;
                }
                int i13 = z & i5;
                if (y >= EnumC6805qM2.O.a()) {
                    EnumC6805qM2.P.getClass();
                }
                long j = i13;
                switch (y) {
                    case 0:
                        if (q(obj, i8, i, i2, i3)) {
                            i9 = AbstractC8452wx2.c(i10 << 3, 8, i9);
                        }
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 1:
                        if (q(obj, i8, i, i2, i3)) {
                            i9 = AbstractC8452wx2.c(i10 << 3, 4, i9);
                        }
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 2:
                        if (q(obj, i8, i, i2, i3)) {
                            long j2 = unsafe.getLong(obj, j);
                            l2 = PL2.l(i10 << 3);
                            m2 = PL2.m(j2);
                            i9 += m2 + l2;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        } else {
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                    case 3:
                        if (q(obj, i8, i, i2, i3)) {
                            long j3 = unsafe.getLong(obj, j);
                            l2 = PL2.l(i10 << 3);
                            m2 = PL2.m(j3);
                            i9 += m2 + l2;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        } else {
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                    case 4:
                        if (q(obj, i8, i, i2, i3)) {
                            long j4 = unsafe.getInt(obj, j);
                            l2 = PL2.l(i10 << 3);
                            m2 = PL2.m(j4);
                            i9 += m2 + l2;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        } else {
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                    case 5:
                        if (q(obj, i8, i, i2, i3)) {
                            i9 = AbstractC8452wx2.c(i10 << 3, 8, i9);
                        }
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 6:
                        if (q(obj, i8, i, i2, i3)) {
                            i9 = AbstractC8452wx2.c(i10 << 3, 4, i9);
                        }
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 7:
                        if (q(obj, i8, i, i2, i3)) {
                            i9 = AbstractC8452wx2.c(i10 << 3, 1, i9);
                        }
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 8:
                        if (q(obj, i8, i, i2, i3)) {
                            int i14 = i10 << 3;
                            Object object = unsafe.getObject(obj, j);
                            if (object instanceof JL2) {
                                l3 = PL2.l(i14);
                                g = ((JL2) object).g();
                                l4 = PL2.l(g);
                                i9 += l4 + g + l3;
                                i8 += 3;
                                i6 = i;
                                i7 = i2;
                                i5 = 1048575;
                            } else {
                                l2 = PL2.l(i14);
                                m2 = PL2.E((String) object);
                                i9 += m2 + l2;
                                i8 += 3;
                                i6 = i;
                                i7 = i2;
                                i5 = 1048575;
                            }
                        } else {
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                    case 9:
                        if (q(obj, i8, i, i2, i3)) {
                            m3 = KO2.m(i10, unsafe.getObject(obj, j), C(i8));
                            i9 += m3;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        } else {
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                    case 10:
                        if (q(obj, i8, i, i2, i3)) {
                            JL2 jl2 = (JL2) unsafe.getObject(obj, j);
                            l3 = PL2.l(i10 << 3);
                            g = jl2.g();
                            l4 = PL2.l(g);
                            i9 += l4 + g + l3;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        } else {
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                    case 11:
                        if (q(obj, i8, i, i2, i3)) {
                            i9 = AbstractC8452wx2.c(unsafe.getInt(obj, j), PL2.l(i10 << 3), i9);
                        }
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 12:
                        if (q(obj, i8, i, i2, i3)) {
                            long j5 = unsafe.getInt(obj, j);
                            l2 = PL2.l(i10 << 3);
                            m2 = PL2.m(j5);
                            i9 += m2 + l2;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        } else {
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                    case TYPE_UINT32_VALUE:
                        if (q(obj, i8, i, i2, i3)) {
                            i9 = AbstractC8452wx2.c(i10 << 3, 4, i9);
                        }
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case TYPE_ENUM_VALUE:
                        if (q(obj, i8, i, i2, i3)) {
                            i9 = AbstractC8452wx2.c(i10 << 3, 8, i9);
                        }
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 15:
                        if (q(obj, i8, i, i2, i3)) {
                            int i15 = unsafe.getInt(obj, j);
                            i9 = AbstractC8452wx2.c((i15 >> 31) ^ (i15 + i15), PL2.l(i10 << 3), i9);
                        }
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 16:
                        if (q(obj, i8, i, i2, i3)) {
                            long j6 = unsafe.getLong(obj, j);
                            l2 = PL2.l(i10 << 3);
                            m2 = PL2.m((j6 >> 63) ^ (j6 + j6));
                            i9 += m2 + l2;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        } else {
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                    case TYPE_SINT32_VALUE:
                        if (q(obj, i8, i, i2, i3)) {
                            m3 = PL2.C(i10, (AbstractC4299gL2) unsafe.getObject(obj, j), C(i8));
                            i9 += m3;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        } else {
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                    case TYPE_SINT64_VALUE:
                        m3 = KO2.i(i10, (List) unsafe.getObject(obj, j));
                        i9 += m3;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                        m3 = KO2.g(i10, (List) unsafe.getObject(obj, j));
                        i9 += m3;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 20:
                        List list = (List) unsafe.getObject(obj, j);
                        q13 q13Var = KO2.a;
                        if (list.size() != 0) {
                            l5 = (PL2.l(i10 << 3) * list.size()) + KO2.l(list);
                            i9 += l5;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                        l5 = 0;
                        i9 += l5;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 21:
                        List list2 = (List) unsafe.getObject(obj, j);
                        q13 q13Var2 = KO2.a;
                        size = list2.size();
                        if (size != 0) {
                            q = KO2.q(list2);
                            l6 = PL2.l(i10 << 3);
                            l7 = (l6 * size) + q;
                            i9 += l7;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                        l7 = 0;
                        i9 += l7;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 22:
                        List list3 = (List) unsafe.getObject(obj, j);
                        q13 q13Var3 = KO2.a;
                        size = list3.size();
                        if (size != 0) {
                            q = KO2.k(list3);
                            l6 = PL2.l(i10 << 3);
                            l7 = (l6 * size) + q;
                            i9 += l7;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                        l7 = 0;
                        i9 += l7;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 23:
                        m3 = KO2.i(i10, (List) unsafe.getObject(obj, j));
                        i9 += m3;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                        m3 = KO2.g(i10, (List) unsafe.getObject(obj, j));
                        i9 += m3;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 25:
                        List list4 = (List) unsafe.getObject(obj, j);
                        q13 q13Var4 = KO2.a;
                        int size2 = list4.size();
                        if (size2 != 0) {
                            l5 = (PL2.l(i10 << 3) + 1) * size2;
                            i9 += l5;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                        l5 = 0;
                        i9 += l5;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 26:
                        List list5 = (List) unsafe.getObject(obj, j);
                        q13 q13Var5 = KO2.a;
                        int size3 = list5.size();
                        if (size3 != 0) {
                            l7 = PL2.l(i10 << 3) * size3;
                            for (int i16 = 0; i16 < size3; i16++) {
                                Object obj2 = list5.get(i16);
                                if (obj2 instanceof JL2) {
                                    int g2 = ((JL2) obj2).g();
                                    l7 = AbstractC8452wx2.c(g2, g2, l7);
                                } else {
                                    l7 = PL2.E((String) obj2) + l7;
                                }
                            }
                            i9 += l7;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                        l7 = 0;
                        i9 += l7;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 27:
                        List list6 = (List) unsafe.getObject(obj, j);
                        FO2 C = C(i8);
                        q13 q13Var6 = KO2.a;
                        int size4 = list6.size();
                        if (size4 == 0) {
                            l8 = 0;
                        } else {
                            l8 = PL2.l(i10 << 3) * size4;
                            for (int i17 = 0; i17 < size4; i17++) {
                                l8 += PL2.D((AbstractC4299gL2) list6.get(i17), C);
                            }
                        }
                        i9 += l8;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 28:
                        List list7 = (List) unsafe.getObject(obj, j);
                        q13 q13Var7 = KO2.a;
                        int size5 = list7.size();
                        if (size5 != 0) {
                            l7 = PL2.l(i10 << 3) * size5;
                            for (int i18 = 0; i18 < list7.size(); i18++) {
                                int g3 = ((JL2) list7.get(i18)).g();
                                l7 = AbstractC8452wx2.c(g3, g3, l7);
                            }
                            i9 += l7;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                        l7 = 0;
                        i9 += l7;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 29:
                        List list8 = (List) unsafe.getObject(obj, j);
                        q13 q13Var8 = KO2.a;
                        size = list8.size();
                        if (size != 0) {
                            q = KO2.p(list8);
                            l6 = PL2.l(i10 << 3);
                            l7 = (l6 * size) + q;
                            i9 += l7;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                        l7 = 0;
                        i9 += l7;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 30:
                        List list9 = (List) unsafe.getObject(obj, j);
                        q13 q13Var9 = KO2.a;
                        size = list9.size();
                        if (size != 0) {
                            q = KO2.f(list9);
                            l6 = PL2.l(i10 << 3);
                            l7 = (l6 * size) + q;
                            i9 += l7;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                        l7 = 0;
                        i9 += l7;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 31:
                        m3 = KO2.g(i10, (List) unsafe.getObject(obj, j));
                        i9 += m3;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 32:
                        m3 = KO2.i(i10, (List) unsafe.getObject(obj, j));
                        i9 += m3;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 33:
                        List list10 = (List) unsafe.getObject(obj, j);
                        q13 q13Var10 = KO2.a;
                        size = list10.size();
                        if (size != 0) {
                            q = KO2.n(list10);
                            l6 = PL2.l(i10 << 3);
                            l7 = (l6 * size) + q;
                            i9 += l7;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                        l7 = 0;
                        i9 += l7;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 34:
                        List list11 = (List) unsafe.getObject(obj, j);
                        q13 q13Var11 = KO2.a;
                        size = list11.size();
                        if (size != 0) {
                            q = KO2.o(list11);
                            l6 = PL2.l(i10 << 3);
                            l7 = (l6 * size) + q;
                            i9 += l7;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                        l7 = 0;
                        i9 += l7;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 35:
                        l3 = KO2.j((List) unsafe.getObject(obj, j));
                        if (l3 > 0) {
                            g = PL2.l(i10 << 3);
                            l4 = PL2.l(l3);
                            i9 += l4 + g + l3;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        } else {
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                    case 36:
                        l3 = KO2.h((List) unsafe.getObject(obj, j));
                        if (l3 > 0) {
                            g = PL2.l(i10 << 3);
                            l4 = PL2.l(l3);
                            i9 += l4 + g + l3;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        } else {
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                    case 37:
                        l3 = KO2.l((List) unsafe.getObject(obj, j));
                        if (l3 > 0) {
                            g = PL2.l(i10 << 3);
                            l4 = PL2.l(l3);
                            i9 += l4 + g + l3;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        } else {
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                    case 38:
                        l3 = KO2.q((List) unsafe.getObject(obj, j));
                        if (l3 > 0) {
                            g = PL2.l(i10 << 3);
                            l4 = PL2.l(l3);
                            i9 += l4 + g + l3;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        } else {
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                    case 39:
                        l3 = KO2.k((List) unsafe.getObject(obj, j));
                        if (l3 > 0) {
                            g = PL2.l(i10 << 3);
                            l4 = PL2.l(l3);
                            i9 += l4 + g + l3;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        } else {
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                    case 40:
                        l3 = KO2.j((List) unsafe.getObject(obj, j));
                        if (l3 > 0) {
                            g = PL2.l(i10 << 3);
                            l4 = PL2.l(l3);
                            i9 += l4 + g + l3;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        } else {
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                    case 41:
                        l3 = KO2.h((List) unsafe.getObject(obj, j));
                        if (l3 > 0) {
                            g = PL2.l(i10 << 3);
                            l4 = PL2.l(l3);
                            i9 += l4 + g + l3;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        } else {
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                    case 42:
                        List list12 = (List) unsafe.getObject(obj, j);
                        q13 q13Var12 = KO2.a;
                        l3 = list12.size();
                        if (l3 > 0) {
                            g = PL2.l(i10 << 3);
                            l4 = PL2.l(l3);
                            i9 += l4 + g + l3;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        } else {
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                    case 43:
                        l3 = KO2.p((List) unsafe.getObject(obj, j));
                        if (l3 > 0) {
                            g = PL2.l(i10 << 3);
                            l4 = PL2.l(l3);
                            i9 += l4 + g + l3;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        } else {
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                    case 44:
                        l3 = KO2.f((List) unsafe.getObject(obj, j));
                        if (l3 > 0) {
                            g = PL2.l(i10 << 3);
                            l4 = PL2.l(l3);
                            i9 += l4 + g + l3;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        } else {
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                    case 45:
                        l3 = KO2.h((List) unsafe.getObject(obj, j));
                        if (l3 > 0) {
                            g = PL2.l(i10 << 3);
                            l4 = PL2.l(l3);
                            i9 += l4 + g + l3;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        } else {
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                    case 46:
                        l3 = KO2.j((List) unsafe.getObject(obj, j));
                        if (l3 > 0) {
                            g = PL2.l(i10 << 3);
                            l4 = PL2.l(l3);
                            i9 += l4 + g + l3;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        } else {
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                    case 47:
                        l3 = KO2.n((List) unsafe.getObject(obj, j));
                        if (l3 > 0) {
                            g = PL2.l(i10 << 3);
                            l4 = PL2.l(l3);
                            i9 += l4 + g + l3;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        } else {
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                    case ZT2.f /* 48 */:
                        l3 = KO2.o((List) unsafe.getObject(obj, j));
                        if (l3 > 0) {
                            g = PL2.l(i10 << 3);
                            l4 = PL2.l(l3);
                            i9 += l4 + g + l3;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        } else {
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                    case 49:
                        List list13 = (List) unsafe.getObject(obj, j);
                        FO2 C2 = C(i8);
                        q13 q13Var13 = KO2.a;
                        int size6 = list13.size();
                        if (size6 == 0) {
                            i4 = 0;
                        } else {
                            i4 = 0;
                            for (int i19 = 0; i19 < size6; i19++) {
                                i4 += PL2.C(i10, (AbstractC4299gL2) list13.get(i19), C2);
                            }
                        }
                        i9 += i4;
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 50:
                        int i20 = i8 / 3;
                        AN2 an2 = (AN2) unsafe.getObject(obj, j);
                        AbstractC8232w42.l(this.b[i20 + i20]);
                        if (an2.isEmpty()) {
                            continue;
                        } else {
                            Iterator it = an2.entrySet().iterator();
                            if (it.hasNext()) {
                                Map.Entry entry = (Map.Entry) it.next();
                                entry.getKey();
                                entry.getValue();
                                throw null;
                            }
                        }
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 51:
                        if (s(obj, i10, i8)) {
                            i9 = AbstractC8452wx2.c(i10 << 3, 8, i9);
                        }
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 52:
                        if (s(obj, i10, i8)) {
                            i9 = AbstractC8452wx2.c(i10 << 3, 4, i9);
                        }
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 53:
                        if (s(obj, i10, i8)) {
                            long A = A(j, obj);
                            l2 = PL2.l(i10 << 3);
                            m2 = PL2.m(A);
                            i9 += m2 + l2;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        } else {
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                    case 54:
                        if (s(obj, i10, i8)) {
                            long A2 = A(j, obj);
                            l2 = PL2.l(i10 << 3);
                            m2 = PL2.m(A2);
                            i9 += m2 + l2;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        } else {
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                    case 55:
                        if (s(obj, i10, i8)) {
                            long w = w(j, obj);
                            l2 = PL2.l(i10 << 3);
                            m2 = PL2.m(w);
                            i9 += m2 + l2;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        } else {
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                    case 56:
                        if (s(obj, i10, i8)) {
                            i9 = AbstractC8452wx2.c(i10 << 3, 8, i9);
                        }
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 57:
                        if (s(obj, i10, i8)) {
                            i9 = AbstractC8452wx2.c(i10 << 3, 4, i9);
                        }
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 58:
                        if (s(obj, i10, i8)) {
                            i9 = AbstractC8452wx2.c(i10 << 3, 1, i9);
                        }
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 59:
                        if (s(obj, i10, i8)) {
                            int i21 = i10 << 3;
                            Object object2 = unsafe.getObject(obj, j);
                            if (object2 instanceof JL2) {
                                l3 = PL2.l(i21);
                                g = ((JL2) object2).g();
                                l4 = PL2.l(g);
                                i9 += l4 + g + l3;
                                i8 += 3;
                                i6 = i;
                                i7 = i2;
                                i5 = 1048575;
                            } else {
                                l2 = PL2.l(i21);
                                m2 = PL2.E((String) object2);
                                i9 += m2 + l2;
                                i8 += 3;
                                i6 = i;
                                i7 = i2;
                                i5 = 1048575;
                            }
                        } else {
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                    case 60:
                        if (s(obj, i10, i8)) {
                            m3 = KO2.m(i10, unsafe.getObject(obj, j), C(i8));
                            i9 += m3;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        } else {
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                    case 61:
                        if (s(obj, i10, i8)) {
                            JL2 jl22 = (JL2) unsafe.getObject(obj, j);
                            l3 = PL2.l(i10 << 3);
                            g = jl22.g();
                            l4 = PL2.l(g);
                            i9 += l4 + g + l3;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        } else {
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                    case 62:
                        if (s(obj, i10, i8)) {
                            i9 = AbstractC8452wx2.c(w(j, obj), PL2.l(i10 << 3), i9);
                        }
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 63:
                        if (s(obj, i10, i8)) {
                            long w2 = w(j, obj);
                            l2 = PL2.l(i10 << 3);
                            m2 = PL2.m(w2);
                            i9 += m2 + l2;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        } else {
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                    case 64:
                        if (s(obj, i10, i8)) {
                            i9 = AbstractC8452wx2.c(i10 << 3, 4, i9);
                        }
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 65:
                        if (s(obj, i10, i8)) {
                            i9 = AbstractC8452wx2.c(i10 << 3, 8, i9);
                        }
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 66:
                        if (s(obj, i10, i8)) {
                            int w3 = w(j, obj);
                            i9 = AbstractC8452wx2.c((w3 >> 31) ^ (w3 + w3), PL2.l(i10 << 3), i9);
                        }
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                    case 67:
                        if (s(obj, i10, i8)) {
                            long A3 = A(j, obj);
                            l2 = PL2.l(i10 << 3);
                            m2 = PL2.m((A3 >> 63) ^ (A3 + A3));
                            i9 += m2 + l2;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        } else {
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                    case 68:
                        if (s(obj, i10, i8)) {
                            m3 = PL2.C(i10, (AbstractC4299gL2) unsafe.getObject(obj, j), C(i8));
                            i9 += m3;
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        } else {
                            i8 += 3;
                            i6 = i;
                            i7 = i2;
                            i5 = 1048575;
                        }
                    default:
                        i8 += 3;
                        i6 = i;
                        i7 = i2;
                        i5 = 1048575;
                }
            } else {
                int a = ((IM2) obj).zzc.a() + i9;
                if (!this.f) {
                    return a;
                }
                C6305oM2 c6305oM2 = ((BM2) obj).zzb;
                int a2 = c6305oM2.a.a();
                int i22 = 0;
                int i23 = 0;
                while (true) {
                    NO2 no2 = c6305oM2.a;
                    if (i22 >= a2) {
                        for (Map.Entry entry2 : no2.b()) {
                            i23 = C6305oM2.a((DM2) entry2.getKey(), entry2.getValue()) + i23;
                        }
                        return a + i23;
                    }
                    QO2 d = no2.d(i22);
                    i23 = C6305oM2.a((DM2) d.a(), d.getValue()) + i23;
                    i22++;
                }
            }
        }
    }

    @Override // defpackage.FO2
    public final void d(Object obj, Object obj2) {
        if (!r(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                KO2.t(obj, obj2);
                if (this.f) {
                    KO2.s(obj, obj2);
                    return;
                }
                return;
            }
            int z = z(i);
            int i2 = z & 1048575;
            int y = y(z);
            int i3 = iArr[i];
            long j = i2;
            switch (y) {
                case 0:
                    if (!p(i, obj2)) {
                        break;
                    } else {
                        FP2.l(obj, j, FP2.c.r(j, obj2));
                        l(i, obj);
                        break;
                    }
                case 1:
                    if (!p(i, obj2)) {
                        break;
                    } else {
                        FP2.m(obj, j, FP2.c.s(j, obj2));
                        l(i, obj);
                        break;
                    }
                case 2:
                    if (!p(i, obj2)) {
                        break;
                    } else {
                        FP2.o(obj, j, FP2.g(j, obj2));
                        l(i, obj);
                        break;
                    }
                case 3:
                    if (!p(i, obj2)) {
                        break;
                    } else {
                        FP2.o(obj, j, FP2.g(j, obj2));
                        l(i, obj);
                        break;
                    }
                case 4:
                    if (!p(i, obj2)) {
                        break;
                    } else {
                        FP2.n(j, obj, FP2.f(j, obj2));
                        l(i, obj);
                        break;
                    }
                case 5:
                    if (!p(i, obj2)) {
                        break;
                    } else {
                        FP2.o(obj, j, FP2.g(j, obj2));
                        l(i, obj);
                        break;
                    }
                case 6:
                    if (!p(i, obj2)) {
                        break;
                    } else {
                        FP2.n(j, obj, FP2.f(j, obj2));
                        l(i, obj);
                        break;
                    }
                case 7:
                    if (!p(i, obj2)) {
                        break;
                    } else {
                        FP2.k(obj, j, FP2.c.x(j, obj2));
                        l(i, obj);
                        break;
                    }
                case 8:
                    if (!p(i, obj2)) {
                        break;
                    } else {
                        FP2.p(obj, j, FP2.i(j, obj2));
                        l(i, obj);
                        break;
                    }
                case 9:
                    j(i, obj, obj2);
                    break;
                case 10:
                    if (!p(i, obj2)) {
                        break;
                    } else {
                        FP2.p(obj, j, FP2.i(j, obj2));
                        l(i, obj);
                        break;
                    }
                case 11:
                    if (!p(i, obj2)) {
                        break;
                    } else {
                        FP2.n(j, obj, FP2.f(j, obj2));
                        l(i, obj);
                        break;
                    }
                case 12:
                    if (!p(i, obj2)) {
                        break;
                    } else {
                        FP2.n(j, obj, FP2.f(j, obj2));
                        l(i, obj);
                        break;
                    }
                case TYPE_UINT32_VALUE:
                    if (!p(i, obj2)) {
                        break;
                    } else {
                        FP2.n(j, obj, FP2.f(j, obj2));
                        l(i, obj);
                        break;
                    }
                case TYPE_ENUM_VALUE:
                    if (!p(i, obj2)) {
                        break;
                    } else {
                        FP2.o(obj, j, FP2.g(j, obj2));
                        l(i, obj);
                        break;
                    }
                case 15:
                    if (!p(i, obj2)) {
                        break;
                    } else {
                        FP2.n(j, obj, FP2.f(j, obj2));
                        l(i, obj);
                        break;
                    }
                case 16:
                    if (!p(i, obj2)) {
                        break;
                    } else {
                        FP2.o(obj, j, FP2.g(j, obj2));
                        l(i, obj);
                        break;
                    }
                case TYPE_SINT32_VALUE:
                    j(i, obj, obj2);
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
                    VM2 vm2 = (VM2) FP2.i(j, obj);
                    VM2 vm22 = (VM2) FP2.i(j, obj2);
                    int size = vm2.size();
                    int size2 = vm22.size();
                    if (size > 0 && size2 > 0) {
                        if (!((AbstractC5551lL2) vm2).N) {
                            vm2 = vm2.b(size2 + size);
                        }
                        vm2.addAll(vm22);
                    }
                    if (size > 0) {
                        vm22 = vm2;
                    }
                    FP2.p(obj, j, vm22);
                    break;
                case 50:
                    q13 q13Var = KO2.a;
                    FP2.p(obj, j, C2366Wt0.q(FP2.i(j, obj), FP2.i(j, obj2)));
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
                    if (!s(obj2, i3, i)) {
                        break;
                    } else {
                        FP2.p(obj, j, FP2.i(j, obj2));
                        FP2.n(iArr[i + 2] & 1048575, obj, i3);
                        break;
                    }
                case 60:
                    k(i, obj, obj2);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (!s(obj2, i3, i)) {
                        break;
                    } else {
                        FP2.p(obj, j, FP2.i(j, obj2));
                        FP2.n(iArr[i + 2] & 1048575, obj, i3);
                        break;
                    }
                case 68:
                    k(i, obj, obj2);
                    break;
            }
            i += 3;
        }
    }

    @Override // defpackage.FO2
    public final Object e() {
        return (IM2) ((IM2) this.e).m(4, null);
    }

    @Override // defpackage.FO2
    public final void f(Object obj, byte[] bArr, int i, int i2, C7050rL2 c7050rL2) {
        t(obj, bArr, i, i2, 0, c7050rL2);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0015. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01cb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x01c7 A[SYNTHETIC] */
    @Override // defpackage.FO2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(Object obj, Object obj2) {
        boolean e;
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                if (!((IM2) obj).zzc.equals(((IM2) obj2).zzc)) {
                    return false;
                }
                if (this.f) {
                    return ((BM2) obj).zzb.equals(((BM2) obj2).zzb);
                }
                return true;
            }
            int z = z(i);
            long j = z & 1048575;
            switch (y(z)) {
                case 0:
                    if (!o(i, obj, obj2)) {
                        break;
                    } else {
                        CP2 cp2 = FP2.c;
                        if (Double.doubleToLongBits(cp2.r(j, obj)) != Double.doubleToLongBits(cp2.r(j, obj2))) {
                            break;
                        } else {
                            i += 3;
                        }
                    }
                case 1:
                    if (!o(i, obj, obj2)) {
                        break;
                    } else {
                        CP2 cp22 = FP2.c;
                        if (Float.floatToIntBits(cp22.s(j, obj)) != Float.floatToIntBits(cp22.s(j, obj2))) {
                            break;
                        } else {
                            i += 3;
                        }
                    }
                case 2:
                    if (o(i, obj, obj2) && FP2.g(j, obj) == FP2.g(j, obj2)) {
                        i += 3;
                    }
                    break;
                case 3:
                    if (o(i, obj, obj2) && FP2.g(j, obj) == FP2.g(j, obj2)) {
                        i += 3;
                    }
                    break;
                case 4:
                    if (o(i, obj, obj2) && FP2.f(j, obj) == FP2.f(j, obj2)) {
                        i += 3;
                    }
                    break;
                case 5:
                    if (o(i, obj, obj2) && FP2.g(j, obj) == FP2.g(j, obj2)) {
                        i += 3;
                    }
                    break;
                case 6:
                    if (o(i, obj, obj2) && FP2.f(j, obj) == FP2.f(j, obj2)) {
                        i += 3;
                    }
                    break;
                case 7:
                    if (!o(i, obj, obj2)) {
                        break;
                    } else {
                        CP2 cp23 = FP2.c;
                        if (cp23.x(j, obj) != cp23.x(j, obj2)) {
                            break;
                        } else {
                            i += 3;
                        }
                    }
                case 8:
                    if (o(i, obj, obj2) && KO2.e(FP2.i(j, obj), FP2.i(j, obj2))) {
                        i += 3;
                    }
                    break;
                case 9:
                    if (o(i, obj, obj2) && KO2.e(FP2.i(j, obj), FP2.i(j, obj2))) {
                        i += 3;
                    }
                    break;
                case 10:
                    if (o(i, obj, obj2) && KO2.e(FP2.i(j, obj), FP2.i(j, obj2))) {
                        i += 3;
                    }
                    break;
                case 11:
                    if (o(i, obj, obj2) && FP2.f(j, obj) == FP2.f(j, obj2)) {
                        i += 3;
                    }
                    break;
                case 12:
                    if (o(i, obj, obj2) && FP2.f(j, obj) == FP2.f(j, obj2)) {
                        i += 3;
                    }
                    break;
                case TYPE_UINT32_VALUE:
                    if (o(i, obj, obj2) && FP2.f(j, obj) == FP2.f(j, obj2)) {
                        i += 3;
                    }
                    break;
                case TYPE_ENUM_VALUE:
                    if (o(i, obj, obj2) && FP2.g(j, obj) == FP2.g(j, obj2)) {
                        i += 3;
                    }
                    break;
                case 15:
                    if (o(i, obj, obj2) && FP2.f(j, obj) == FP2.f(j, obj2)) {
                        i += 3;
                    }
                    break;
                case 16:
                    if (o(i, obj, obj2) && FP2.g(j, obj) == FP2.g(j, obj2)) {
                        i += 3;
                    }
                    break;
                case TYPE_SINT32_VALUE:
                    if (o(i, obj, obj2) && KO2.e(FP2.i(j, obj), FP2.i(j, obj2))) {
                        i += 3;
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
                    e = KO2.e(FP2.i(j, obj), FP2.i(j, obj2));
                    if (e) {
                        break;
                    } else {
                        i += 3;
                    }
                case 50:
                    e = KO2.e(FP2.i(j, obj), FP2.i(j, obj2));
                    if (e) {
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
                    if (FP2.f(j2, obj) == FP2.f(j2, obj2) && KO2.e(FP2.i(j, obj), FP2.i(j, obj2))) {
                        i += 3;
                    }
                    break;
                default:
                    i += 3;
            }
        }
        return false;
    }

    @Override // defpackage.FO2
    public final boolean h(Object obj) {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (i4 < this.h) {
            int i6 = this.g[i4];
            int[] iArr = this.a;
            int i7 = iArr[i6];
            int z = z(i6);
            int i8 = iArr[i6 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i5) {
                if (i9 != 1048575) {
                    i3 = m.getInt(obj, i9);
                }
                i2 = i3;
                i = i9;
            } else {
                i = i5;
                i2 = i3;
            }
            if ((268435456 & z) != 0 && !q(obj, i6, i, i2, i10)) {
                return false;
            }
            int y = y(z);
            if (y != 9 && y != 17) {
                if (y != 27) {
                    if (y == 60 || y == 68) {
                        if (s(obj, i7, i6) && !C(i6).h(FP2.i(z & 1048575, obj))) {
                            return false;
                        }
                    } else if (y != 49) {
                        if (y == 50 && !((AN2) FP2.i(z & 1048575, obj)).isEmpty()) {
                            int i11 = i6 / 3;
                            AbstractC8232w42.l(this.b[i11 + i11]);
                            throw null;
                        }
                    }
                }
                List list = (List) FP2.i(z & 1048575, obj);
                if (list.isEmpty()) {
                    continue;
                } else {
                    FO2 C = C(i6);
                    for (int i12 = 0; i12 < list.size(); i12++) {
                        if (!C.h(list.get(i12))) {
                            return false;
                        }
                    }
                }
            } else if (q(obj, i6, i, i2, i10) && !C(i6).h(FP2.i(z & 1048575, obj))) {
                return false;
            }
            i4++;
            i5 = i;
            i3 = i2;
        }
        return !this.f || ((BM2) obj).zzb.f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x01ea, code lost:
    
        if (r2 != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d9, code lost:
    
        if (r2 != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00db, code lost:
    
        r6 = 1231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00dc, code lost:
    
        r1 = r6 + r1;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x001e. Please report as an issue. */
    @Override // defpackage.FO2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int i(Object obj) {
        int i;
        long doubleToLongBits;
        int i2;
        int floatToIntBits;
        int i3;
        int i4;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i5 >= iArr.length) {
                int hashCode = ((IM2) obj).zzc.hashCode() + (i6 * 53);
                if (!this.f) {
                    return hashCode;
                }
                return ((BM2) obj).zzb.a.hashCode() + (hashCode * 53);
            }
            int z = z(i5);
            int i7 = 1048575 & z;
            int y = y(z);
            int i8 = iArr[i5];
            long j = i7;
            int i9 = 1237;
            int i10 = 37;
            switch (y) {
                case 0:
                    i = i6 * 53;
                    doubleToLongBits = Double.doubleToLongBits(FP2.c.r(j, obj));
                    Charset charset = XM2.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 1:
                    i2 = i6 * 53;
                    floatToIntBits = Float.floatToIntBits(FP2.c.s(j, obj));
                    i6 = floatToIntBits + i2;
                    break;
                case 2:
                    i = i6 * 53;
                    doubleToLongBits = FP2.g(j, obj);
                    Charset charset2 = XM2.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 3:
                    i = i6 * 53;
                    doubleToLongBits = FP2.g(j, obj);
                    Charset charset3 = XM2.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 4:
                    i2 = i6 * 53;
                    floatToIntBits = FP2.f(j, obj);
                    i6 = floatToIntBits + i2;
                    break;
                case 5:
                    i = i6 * 53;
                    doubleToLongBits = FP2.g(j, obj);
                    Charset charset4 = XM2.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 6:
                    i2 = i6 * 53;
                    floatToIntBits = FP2.f(j, obj);
                    i6 = floatToIntBits + i2;
                    break;
                case 7:
                    i3 = i6 * 53;
                    boolean x = FP2.c.x(j, obj);
                    Charset charset5 = XM2.a;
                    break;
                case 8:
                    i2 = i6 * 53;
                    floatToIntBits = ((String) FP2.i(j, obj)).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case 9:
                    i4 = i6 * 53;
                    Object i11 = FP2.i(j, obj);
                    if (i11 != null) {
                        i10 = i11.hashCode();
                    }
                    i6 = i4 + i10;
                    break;
                case 10:
                    i2 = i6 * 53;
                    floatToIntBits = FP2.i(j, obj).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case 11:
                    i2 = i6 * 53;
                    floatToIntBits = FP2.f(j, obj);
                    i6 = floatToIntBits + i2;
                    break;
                case 12:
                    i2 = i6 * 53;
                    floatToIntBits = FP2.f(j, obj);
                    i6 = floatToIntBits + i2;
                    break;
                case TYPE_UINT32_VALUE:
                    i2 = i6 * 53;
                    floatToIntBits = FP2.f(j, obj);
                    i6 = floatToIntBits + i2;
                    break;
                case TYPE_ENUM_VALUE:
                    i = i6 * 53;
                    doubleToLongBits = FP2.g(j, obj);
                    Charset charset6 = XM2.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 15:
                    i2 = i6 * 53;
                    floatToIntBits = FP2.f(j, obj);
                    i6 = floatToIntBits + i2;
                    break;
                case 16:
                    i = i6 * 53;
                    doubleToLongBits = FP2.g(j, obj);
                    Charset charset7 = XM2.a;
                    i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case TYPE_SINT32_VALUE:
                    i4 = i6 * 53;
                    Object i12 = FP2.i(j, obj);
                    if (i12 != null) {
                        i10 = i12.hashCode();
                    }
                    i6 = i4 + i10;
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
                    i2 = i6 * 53;
                    floatToIntBits = FP2.i(j, obj).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case 50:
                    i2 = i6 * 53;
                    floatToIntBits = FP2.i(j, obj).hashCode();
                    i6 = floatToIntBits + i2;
                    break;
                case 51:
                    if (!s(obj, i8, i5)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = Double.doubleToLongBits(((Double) FP2.i(j, obj)).doubleValue());
                        Charset charset8 = XM2.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case 52:
                    if (!s(obj, i8, i5)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = Float.floatToIntBits(((Float) FP2.i(j, obj)).floatValue());
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 53:
                    if (!s(obj, i8, i5)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = A(j, obj);
                        Charset charset9 = XM2.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case 54:
                    if (!s(obj, i8, i5)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = A(j, obj);
                        Charset charset10 = XM2.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case 55:
                    if (!s(obj, i8, i5)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = w(j, obj);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 56:
                    if (!s(obj, i8, i5)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = A(j, obj);
                        Charset charset11 = XM2.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case 57:
                    if (!s(obj, i8, i5)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = w(j, obj);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 58:
                    if (!s(obj, i8, i5)) {
                        break;
                    } else {
                        i3 = i6 * 53;
                        boolean booleanValue = ((Boolean) FP2.i(j, obj)).booleanValue();
                        Charset charset12 = XM2.a;
                        break;
                    }
                case 59:
                    if (!s(obj, i8, i5)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = ((String) FP2.i(j, obj)).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 60:
                    if (!s(obj, i8, i5)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = FP2.i(j, obj).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 61:
                    if (!s(obj, i8, i5)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = FP2.i(j, obj).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 62:
                    if (!s(obj, i8, i5)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = w(j, obj);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 63:
                    if (!s(obj, i8, i5)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = w(j, obj);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 64:
                    if (!s(obj, i8, i5)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = w(j, obj);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 65:
                    if (!s(obj, i8, i5)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = A(j, obj);
                        Charset charset13 = XM2.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case 66:
                    if (!s(obj, i8, i5)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = w(j, obj);
                        i6 = floatToIntBits + i2;
                        break;
                    }
                case 67:
                    if (!s(obj, i8, i5)) {
                        break;
                    } else {
                        i = i6 * 53;
                        doubleToLongBits = A(j, obj);
                        Charset charset14 = XM2.a;
                        i6 = i + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    }
                case 68:
                    if (!s(obj, i8, i5)) {
                        break;
                    } else {
                        i2 = i6 * 53;
                        floatToIntBits = FP2.i(j, obj).hashCode();
                        i6 = floatToIntBits + i2;
                        break;
                    }
            }
            i5 += 3;
        }
    }

    public final void j(int i, Object obj, Object obj2) {
        if (p(i, obj2)) {
            int z = z(i) & 1048575;
            Unsafe unsafe = m;
            long j = z;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException(AT0.d(this.a[i], "Source subfield ", " is present but null: ", obj2.toString()));
            }
            FO2 C = C(i);
            if (!p(i, obj)) {
                if (r(object)) {
                    Object e = C.e();
                    C.d(e, object);
                    unsafe.putObject(obj, j, e);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                l(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!r(object2)) {
                Object e2 = C.e();
                C.d(e2, object2);
                unsafe.putObject(obj, j, e2);
                object2 = e2;
            }
            C.d(object2, object);
        }
    }

    public final void k(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (s(obj2, i2, i)) {
            int z = z(i) & 1048575;
            Unsafe unsafe = m;
            long j = z;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException(AT0.d(iArr[i], "Source subfield ", " is present but null: ", obj2.toString()));
            }
            FO2 C = C(i);
            if (!s(obj, i2, i)) {
                if (r(object)) {
                    Object e = C.e();
                    C.d(e, object);
                    unsafe.putObject(obj, j, e);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                FP2.n(iArr[i + 2] & 1048575, obj, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!r(object2)) {
                Object e2 = C.e();
                C.d(e2, object2);
                unsafe.putObject(obj, j, e2);
                object2 = e2;
            }
            C.d(object2, object);
        }
    }

    public final void l(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        FP2.n(j, obj, (1 << (i2 >>> 20)) | FP2.f(j, obj));
    }

    public final void m(int i, Object obj, Object obj2) {
        m.putObject(obj, z(i) & 1048575, obj2);
        l(i, obj);
    }

    public final void n(Object obj, int i, int i2, Object obj2) {
        m.putObject(obj, z(i2) & 1048575, obj2);
        FP2.n(this.a[i2 + 2] & 1048575, obj, i);
    }

    public final boolean o(int i, Object obj, Object obj2) {
        return p(i, obj) == p(i, obj2);
    }

    public final boolean p(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            return ((1 << (i2 >>> 20)) & FP2.f(j, obj)) != 0;
        }
        int z = z(i);
        long j2 = z & 1048575;
        switch (y(z)) {
            case 0:
                return Double.doubleToRawLongBits(FP2.c.r(j2, obj)) != 0;
            case 1:
                return Float.floatToRawIntBits(FP2.c.s(j2, obj)) != 0;
            case 2:
                return FP2.g(j2, obj) != 0;
            case 3:
                return FP2.g(j2, obj) != 0;
            case 4:
                return FP2.f(j2, obj) != 0;
            case 5:
                return FP2.g(j2, obj) != 0;
            case 6:
                return FP2.f(j2, obj) != 0;
            case 7:
                return FP2.c.x(j2, obj);
            case 8:
                Object i3 = FP2.i(j2, obj);
                if (i3 instanceof String) {
                    return !((String) i3).isEmpty();
                }
                if (i3 instanceof JL2) {
                    return !JL2.O.equals(i3);
                }
                throw new IllegalArgumentException();
            case 9:
                return FP2.i(j2, obj) != null;
            case 10:
                return !JL2.O.equals(FP2.i(j2, obj));
            case 11:
                return FP2.f(j2, obj) != 0;
            case 12:
                return FP2.f(j2, obj) != 0;
            case TYPE_UINT32_VALUE:
                return FP2.f(j2, obj) != 0;
            case TYPE_ENUM_VALUE:
                return FP2.g(j2, obj) != 0;
            case 15:
                return FP2.f(j2, obj) != 0;
            case 16:
                return FP2.g(j2, obj) != 0;
            case TYPE_SINT32_VALUE:
                return FP2.i(j2, obj) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    public final boolean q(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? p(i, obj) : (i3 & i4) != 0;
    }

    public final boolean s(Object obj, int i, int i2) {
        return FP2.f((long) (this.a[i2 + 2] & 1048575), obj) == i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0e06, code lost:
    
        if (r0 == r2) goto L528;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0e08, code lost:
    
        r34.putInt(r7, r0, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0e0e, code lost:
    
        r0 = r11.h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0e12, code lost:
    
        if (r0 >= r11.i) goto L660;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0e14, code lost:
    
        r1 = r11.g[r0];
        r2 = r16[r1];
        r2 = defpackage.FP2.i(r11.z(r1) & 1048575, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0e27, code lost:
    
        if (r2 != null) goto L534;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0e32, code lost:
    
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0e2f, code lost:
    
        if (r11.B(r1) != null) goto L661;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0e34, code lost:
    
        r2 = (defpackage.AN2) r2;
        r1 = r1 / 3;
        defpackage.AbstractC8232w42.l(r24[r1 + r1]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0e3e, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0e41, code lost:
    
        if (r9 != 0) goto L547;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0e45, code lost:
    
        if (r8 != r40) goto L545;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0e4d, code lost:
    
        throw new defpackage.C3054bN2("Failed to parse the message.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0e54, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0e50, code lost:
    
        if (r8 > r40) goto L551;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0e52, code lost:
    
        if (r15 != r9) goto L551;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0e5a, code lost:
    
        throw new defpackage.C3054bN2("Failed to parse the message.");
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:168:0x05a7. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x0b4e. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:504:0x00cc. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0ace A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0ae1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0d7f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0d95 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:578:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:685:0x005e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0db0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int t(Object obj, byte[] bArr, int i, int i2, int i3, C7050rL2 c7050rL2) {
        Object[] objArr;
        int i4;
        Unsafe unsafe;
        int[] iArr;
        TN2 tn2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        C7050rL2 c7050rL22;
        int i15;
        int l2;
        int i16;
        int i17;
        C7050rL2 c7050rL23;
        Unsafe unsafe2;
        int i18;
        int i19;
        int i20;
        boolean z;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int m2;
        int i26;
        int i27;
        int i28;
        int i29;
        int e;
        int i30;
        int i31;
        int i32;
        C7050rL2 c7050rL24;
        Object obj2;
        int i33;
        int i34;
        boolean z2;
        byte[] bArr2;
        int m3;
        byte[] bArr3;
        int i35;
        Object obj3;
        int i36;
        C7050rL2 c7050rL25;
        int i37;
        boolean z3;
        int o;
        int i38;
        byte[] bArr4;
        byte[] bArr5;
        byte[] bArr6;
        int i39;
        int i40;
        int p;
        int i41;
        int i42;
        TN2 tn22 = this;
        Object obj4 = obj;
        byte[] bArr7 = bArr;
        int i43 = i2;
        int i44 = i3;
        C7050rL2 c7050rL26 = c7050rL2;
        int i45 = 3;
        if (!r(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
        Unsafe unsafe3 = m;
        int i46 = i;
        int i47 = -1;
        int i48 = 0;
        int i49 = 1048575;
        int i50 = 0;
        int i51 = 0;
        while (true) {
            Object[] objArr2 = tn22.b;
            int[] iArr2 = tn22.a;
            if (i46 < i43) {
                int i52 = i46 + 1;
                int i53 = bArr7[i46];
                if (i53 < 0) {
                    i52 = AbstractC4570hQ2.n(i53, bArr7, i52, c7050rL26);
                    i53 = c7050rL26.a;
                }
                int i54 = i53 >>> 3;
                int i55 = tn22.d;
                int i56 = tn22.c;
                if (i54 > i47) {
                    i11 = (i54 < i56 || i54 > i55) ? -1 : tn22.x(i54, i48 / i45);
                    i9 = 0;
                } else if (i54 < i56 || i54 > i55) {
                    i9 = 0;
                    i10 = -1;
                    i11 = -1;
                    if (i11 != i10) {
                        objArr = objArr2;
                        i12 = i9;
                        i4 = i44;
                        unsafe = unsafe3;
                        i13 = i54;
                        i14 = i49;
                        c7050rL22 = c7050rL26;
                        i15 = i52;
                        iArr = iArr2;
                        i6 = i53;
                    } else {
                        int i57 = i53 & 7;
                        int i58 = iArr2[i11 + 1];
                        int y = y(i58);
                        long j = i58 & 1048575;
                        int i59 = i53;
                        String str = "Protocol message had invalid UTF-8.";
                        if (y <= 17) {
                            int i60 = iArr2[i11 + 2];
                            int i61 = 1 << (i60 >>> 20);
                            int i62 = 1048575;
                            int i63 = i60 & 1048575;
                            int i64 = i49;
                            if (i63 != i64) {
                                if (i64 != 1048575) {
                                    unsafe3.putInt(obj4, i64, i50);
                                    i62 = 1048575;
                                }
                                i16 = i63 == i62 ? 0 : unsafe3.getInt(obj4, i63);
                                i17 = i63;
                            } else {
                                i16 = i50;
                                i17 = i64;
                            }
                            switch (y) {
                                case 0:
                                    c7050rL23 = c7050rL2;
                                    unsafe2 = unsafe3;
                                    i18 = i54;
                                    i19 = i59;
                                    i20 = i11;
                                    z = false;
                                    if (i57 != 1) {
                                        objArr = objArr2;
                                        i4 = i3;
                                        i15 = i52;
                                        unsafe = unsafe2;
                                        i12 = i20;
                                        i13 = i18;
                                        i14 = i17;
                                        i6 = i19;
                                        iArr = iArr2;
                                        i50 = i16;
                                        c7050rL22 = c7050rL23;
                                        break;
                                    } else {
                                        i21 = i52 + 8;
                                        int i65 = i16 | i61;
                                        FP2.l(obj4, j, Double.longBitsToDouble(AbstractC4570hQ2.t(i52, bArr7)));
                                        i43 = i2;
                                        i44 = i3;
                                        i45 = 3;
                                        i47 = i18;
                                        i49 = i17;
                                        i51 = i19;
                                        i50 = i65;
                                        unsafe3 = unsafe2;
                                        i48 = i20;
                                        C7050rL2 c7050rL27 = c7050rL23;
                                        i46 = i21;
                                        c7050rL26 = c7050rL27;
                                    }
                                case 1:
                                    c7050rL23 = c7050rL2;
                                    unsafe2 = unsafe3;
                                    i18 = i54;
                                    i19 = i59;
                                    i22 = 3;
                                    i20 = i11;
                                    z = false;
                                    if (i57 != 5) {
                                        objArr = objArr2;
                                        i4 = i3;
                                        i15 = i52;
                                        unsafe = unsafe2;
                                        i12 = i20;
                                        i13 = i18;
                                        i14 = i17;
                                        i6 = i19;
                                        iArr = iArr2;
                                        i50 = i16;
                                        c7050rL22 = c7050rL23;
                                        break;
                                    } else {
                                        i23 = i52 + 4;
                                        i24 = i16 | i61;
                                        FP2.m(obj4, j, Float.intBitsToFloat(AbstractC4570hQ2.g(i52, bArr7)));
                                        i43 = i2;
                                        i44 = i3;
                                        c7050rL26 = c7050rL23;
                                        i47 = i18;
                                        i49 = i17;
                                        i51 = i19;
                                        i46 = i23;
                                        i50 = i24;
                                        i45 = i22;
                                        unsafe3 = unsafe2;
                                        i48 = i20;
                                    }
                                case 2:
                                case 3:
                                    c7050rL23 = c7050rL2;
                                    unsafe2 = unsafe3;
                                    i18 = i54;
                                    i19 = i59;
                                    i20 = i11;
                                    z = false;
                                    if (i57 != 0) {
                                        objArr = objArr2;
                                        i4 = i3;
                                        i15 = i52;
                                        unsafe = unsafe2;
                                        i12 = i20;
                                        i13 = i18;
                                        i14 = i17;
                                        i6 = i19;
                                        iArr = iArr2;
                                        i50 = i16;
                                        c7050rL22 = c7050rL23;
                                        break;
                                    } else {
                                        int i66 = i16 | i61;
                                        int p2 = AbstractC4570hQ2.p(bArr7, i52, c7050rL23);
                                        unsafe2.putLong(obj, j, c7050rL23.b);
                                        i43 = i2;
                                        i44 = i3;
                                        c7050rL26 = c7050rL23;
                                        i46 = p2;
                                        i45 = 3;
                                        i51 = i19;
                                        unsafe3 = unsafe2;
                                        i48 = i20;
                                        int i67 = i17;
                                        i50 = i66;
                                        i47 = i18;
                                        i49 = i67;
                                    }
                                case 4:
                                case 11:
                                    c7050rL23 = c7050rL2;
                                    unsafe2 = unsafe3;
                                    i18 = i54;
                                    i19 = i59;
                                    i22 = 3;
                                    i20 = i11;
                                    z = false;
                                    if (i57 != 0) {
                                        objArr = objArr2;
                                        i4 = i3;
                                        i15 = i52;
                                        unsafe = unsafe2;
                                        i12 = i20;
                                        i13 = i18;
                                        i14 = i17;
                                        i6 = i19;
                                        iArr = iArr2;
                                        i50 = i16;
                                        c7050rL22 = c7050rL23;
                                        break;
                                    } else {
                                        i25 = i16 | i61;
                                        m2 = AbstractC4570hQ2.m(bArr7, i52, c7050rL23);
                                        unsafe2.putInt(obj4, j, c7050rL23.a);
                                        i43 = i2;
                                        i44 = i3;
                                        c7050rL26 = c7050rL23;
                                        i47 = i18;
                                        i49 = i17;
                                        i51 = i19;
                                        i50 = i25;
                                        i46 = m2;
                                        i45 = i22;
                                        unsafe3 = unsafe2;
                                        i48 = i20;
                                    }
                                case 5:
                                case TYPE_ENUM_VALUE:
                                    c7050rL23 = c7050rL2;
                                    unsafe2 = unsafe3;
                                    i18 = i54;
                                    i19 = i59;
                                    i20 = i11;
                                    z = false;
                                    if (i57 != 1) {
                                        objArr = objArr2;
                                        i4 = i3;
                                        i15 = i52;
                                        unsafe = unsafe2;
                                        i12 = i20;
                                        i13 = i18;
                                        i14 = i17;
                                        i6 = i19;
                                        iArr = iArr2;
                                        i50 = i16;
                                        c7050rL22 = c7050rL23;
                                        break;
                                    } else {
                                        int i68 = i16 | i61;
                                        unsafe2.putLong(obj, j, AbstractC4570hQ2.t(i52, bArr7));
                                        i43 = i2;
                                        i44 = i3;
                                        c7050rL26 = c7050rL23;
                                        i46 = i52 + 8;
                                        i45 = 3;
                                        i47 = i18;
                                        i49 = i17;
                                        i51 = i19;
                                        unsafe3 = unsafe2;
                                        i50 = i68;
                                        i48 = i20;
                                    }
                                case 6:
                                case TYPE_UINT32_VALUE:
                                    c7050rL23 = c7050rL2;
                                    unsafe2 = unsafe3;
                                    i18 = i54;
                                    i19 = i59;
                                    i22 = 3;
                                    i20 = i11;
                                    z = false;
                                    if (i57 != 5) {
                                        objArr = objArr2;
                                        i4 = i3;
                                        i15 = i52;
                                        unsafe = unsafe2;
                                        i12 = i20;
                                        i13 = i18;
                                        i14 = i17;
                                        i6 = i19;
                                        iArr = iArr2;
                                        i50 = i16;
                                        c7050rL22 = c7050rL23;
                                        break;
                                    } else {
                                        i23 = i52 + 4;
                                        i24 = i16 | i61;
                                        unsafe2.putInt(obj4, j, AbstractC4570hQ2.g(i52, bArr7));
                                        i43 = i2;
                                        i44 = i3;
                                        c7050rL26 = c7050rL23;
                                        i47 = i18;
                                        i49 = i17;
                                        i51 = i19;
                                        i46 = i23;
                                        i50 = i24;
                                        i45 = i22;
                                        unsafe3 = unsafe2;
                                        i48 = i20;
                                    }
                                case 7:
                                    c7050rL23 = c7050rL2;
                                    unsafe2 = unsafe3;
                                    i18 = i54;
                                    i19 = i59;
                                    i22 = 3;
                                    i20 = i11;
                                    z = false;
                                    if (i57 != 0) {
                                        objArr = objArr2;
                                        i4 = i3;
                                        i15 = i52;
                                        unsafe = unsafe2;
                                        i12 = i20;
                                        i13 = i18;
                                        i14 = i17;
                                        i6 = i19;
                                        iArr = iArr2;
                                        i50 = i16;
                                        c7050rL22 = c7050rL23;
                                        break;
                                    } else {
                                        i25 = i16 | i61;
                                        m2 = AbstractC4570hQ2.p(bArr7, i52, c7050rL23);
                                        FP2.k(obj4, j, c7050rL23.b != 0);
                                        i43 = i2;
                                        i44 = i3;
                                        c7050rL26 = c7050rL23;
                                        i47 = i18;
                                        i49 = i17;
                                        i51 = i19;
                                        i50 = i25;
                                        i46 = m2;
                                        i45 = i22;
                                        unsafe3 = unsafe2;
                                        i48 = i20;
                                    }
                                case 8:
                                    c7050rL23 = c7050rL2;
                                    unsafe2 = unsafe3;
                                    i26 = i59;
                                    i20 = i11;
                                    i27 = i54;
                                    if (i57 != 2) {
                                        i18 = i27;
                                        i19 = i26;
                                        z = false;
                                        objArr = objArr2;
                                        i4 = i3;
                                        i15 = i52;
                                        unsafe = unsafe2;
                                        i12 = i20;
                                        i13 = i18;
                                        i14 = i17;
                                        i6 = i19;
                                        iArr = iArr2;
                                        i50 = i16;
                                        c7050rL22 = c7050rL23;
                                        break;
                                    } else {
                                        if ((i58 & 536870912) != 0) {
                                            i23 = AbstractC4570hQ2.m(bArr7, i52, c7050rL23);
                                            int i69 = c7050rL23.a;
                                            if (i69 < 0) {
                                                throw new C3054bN2("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                            }
                                            int i70 = i16 | i61;
                                            if (i69 == 0) {
                                                c7050rL23.c = "";
                                                i28 = i70;
                                                i18 = i27;
                                                i19 = i26;
                                                i22 = 3;
                                            } else {
                                                int length = bArr7.length;
                                                C2566Yr0 c2566Yr0 = VP2.a;
                                                if ((i23 | i69 | ((length - i23) - i69)) < 0) {
                                                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(i23), Integer.valueOf(i69)));
                                                }
                                                int i71 = i23 + i69;
                                                char[] cArr = new char[i69];
                                                int i72 = 0;
                                                while (i23 < i71) {
                                                    byte b = bArr7[i23];
                                                    if (AbstractC7348sX2.e(b)) {
                                                        i23++;
                                                        cArr[i72] = (char) b;
                                                        i27 = i27;
                                                        i72++;
                                                    } else {
                                                        i18 = i27;
                                                        while (i23 < i71) {
                                                            int i73 = i23 + 1;
                                                            byte b2 = bArr7[i23];
                                                            if (AbstractC7348sX2.e(b2)) {
                                                                cArr[i72] = (char) b2;
                                                                i72++;
                                                                i23 = i73;
                                                                while (i23 < i71) {
                                                                    byte b3 = bArr7[i23];
                                                                    if (AbstractC7348sX2.e(b3)) {
                                                                        i23++;
                                                                        cArr[i72] = (char) b3;
                                                                        i72++;
                                                                    }
                                                                }
                                                            } else {
                                                                int i74 = i70;
                                                                if (b2 >= -32) {
                                                                    int i75 = i26;
                                                                    String str2 = str;
                                                                    if (b2 < -16) {
                                                                        if (i73 >= i71 - 1) {
                                                                            throw new C3054bN2(str2);
                                                                        }
                                                                        int i76 = i23 + 2;
                                                                        i23 += 3;
                                                                        AbstractC7348sX2.c(b2, bArr7[i73], bArr7[i76], cArr, i72);
                                                                        str = str2;
                                                                        i72++;
                                                                    } else {
                                                                        if (i73 >= i71 - 2) {
                                                                            throw new C3054bN2(str2);
                                                                        }
                                                                        byte b4 = bArr7[i73];
                                                                        int i77 = i23 + 3;
                                                                        byte b5 = bArr7[i23 + 2];
                                                                        i23 += 4;
                                                                        AbstractC7348sX2.b(b2, b4, b5, bArr7[i77], cArr, i72);
                                                                        i72 += 2;
                                                                        str = str2;
                                                                    }
                                                                    i26 = i75;
                                                                } else {
                                                                    if (i73 >= i71) {
                                                                        throw new C3054bN2(str);
                                                                    }
                                                                    i23 += 2;
                                                                    AbstractC7348sX2.d(b2, bArr7[i73], cArr, i72);
                                                                    i72++;
                                                                }
                                                                i70 = i74;
                                                            }
                                                        }
                                                        i28 = i70;
                                                        i19 = i26;
                                                        i22 = 3;
                                                        c7050rL23.c = new String(cArr, 0, i72);
                                                        i23 = i71;
                                                    }
                                                }
                                                i18 = i27;
                                                while (i23 < i71) {
                                                }
                                                i28 = i70;
                                                i19 = i26;
                                                i22 = 3;
                                                c7050rL23.c = new String(cArr, 0, i72);
                                                i23 = i71;
                                            }
                                            i24 = i28;
                                        } else {
                                            i18 = i27;
                                            i19 = i26;
                                            i22 = 3;
                                            i24 = i16 | i61;
                                            i23 = AbstractC4570hQ2.k(bArr7, i52, c7050rL23);
                                        }
                                        unsafe2.putObject(obj4, j, c7050rL23.c);
                                        i43 = i2;
                                        i44 = i3;
                                        c7050rL26 = c7050rL23;
                                        i47 = i18;
                                        i49 = i17;
                                        i51 = i19;
                                        i46 = i23;
                                        i50 = i24;
                                        i45 = i22;
                                        unsafe3 = unsafe2;
                                        i48 = i20;
                                    }
                                case 9:
                                    c7050rL23 = c7050rL2;
                                    unsafe2 = unsafe3;
                                    i26 = i59;
                                    i20 = i11;
                                    i27 = i54;
                                    if (i57 != 2) {
                                        i18 = i27;
                                        i19 = i26;
                                        z = false;
                                        objArr = objArr2;
                                        i4 = i3;
                                        i15 = i52;
                                        unsafe = unsafe2;
                                        i12 = i20;
                                        i13 = i18;
                                        i14 = i17;
                                        i6 = i19;
                                        iArr = iArr2;
                                        i50 = i16;
                                        c7050rL22 = c7050rL23;
                                        break;
                                    } else {
                                        int i78 = i16 | i61;
                                        Object D = tn22.D(i20, obj4);
                                        i43 = i2;
                                        int r = AbstractC4570hQ2.r(D, tn22.C(i20), bArr, i52, i43, c7050rL2);
                                        tn22.m(i20, obj4, D);
                                        i44 = i3;
                                        c7050rL26 = c7050rL23;
                                        i51 = i26;
                                        i49 = i17;
                                        i45 = 3;
                                        i46 = r;
                                        i50 = i78;
                                        unsafe3 = unsafe2;
                                        i47 = i27;
                                        i48 = i20;
                                    }
                                case 10:
                                    c7050rL23 = c7050rL2;
                                    unsafe2 = unsafe3;
                                    i26 = i59;
                                    i20 = i11;
                                    i27 = i54;
                                    if (i57 != 2) {
                                        i18 = i27;
                                        i19 = i26;
                                        z = false;
                                        objArr = objArr2;
                                        i4 = i3;
                                        i15 = i52;
                                        unsafe = unsafe2;
                                        i12 = i20;
                                        i13 = i18;
                                        i14 = i17;
                                        i6 = i19;
                                        iArr = iArr2;
                                        i50 = i16;
                                        c7050rL22 = c7050rL23;
                                        break;
                                    } else {
                                        i29 = i16 | i61;
                                        e = AbstractC4570hQ2.e(bArr7, i52, c7050rL23);
                                        unsafe2.putObject(obj4, j, c7050rL23.c);
                                        i43 = i2;
                                        i44 = i3;
                                        c7050rL26 = c7050rL23;
                                        i47 = i27;
                                        i51 = i26;
                                        i49 = i17;
                                        i50 = i29;
                                        i46 = e;
                                        unsafe3 = unsafe2;
                                        i48 = i20;
                                        i45 = 3;
                                    }
                                case 12:
                                    c7050rL23 = c7050rL2;
                                    unsafe2 = unsafe3;
                                    i26 = i59;
                                    i20 = i11;
                                    i27 = i54;
                                    if (i57 != 0) {
                                        i18 = i27;
                                        i19 = i26;
                                        z = false;
                                        objArr = objArr2;
                                        i4 = i3;
                                        i15 = i52;
                                        unsafe = unsafe2;
                                        i12 = i20;
                                        i13 = i18;
                                        i14 = i17;
                                        i6 = i19;
                                        iArr = iArr2;
                                        i50 = i16;
                                        c7050rL22 = c7050rL23;
                                        break;
                                    } else {
                                        i21 = AbstractC4570hQ2.m(bArr7, i52, c7050rL23);
                                        int i79 = c7050rL23.a;
                                        PM2 B = tn22.B(i20);
                                        if ((i58 & Integer.MIN_VALUE) == 0 || B == null || B.a(i79)) {
                                            int i80 = i16 | i61;
                                            unsafe2.putInt(obj4, j, i79);
                                            i43 = i2;
                                            i44 = i3;
                                            i47 = i27;
                                            i51 = i26;
                                            i49 = i17;
                                            i45 = 3;
                                            i50 = i80;
                                            unsafe3 = unsafe2;
                                            i48 = i20;
                                            C7050rL2 c7050rL272 = c7050rL23;
                                            i46 = i21;
                                            c7050rL26 = c7050rL272;
                                        } else {
                                            u(obj).c(i26, Long.valueOf(i79));
                                            i43 = i2;
                                            i44 = i3;
                                            i47 = i27;
                                            i51 = i26;
                                            i49 = i17;
                                            i50 = i16;
                                            unsafe3 = unsafe2;
                                            i48 = i20;
                                            i45 = 3;
                                            C7050rL2 c7050rL2722 = c7050rL23;
                                            i46 = i21;
                                            c7050rL26 = c7050rL2722;
                                        }
                                    }
                                case 15:
                                    c7050rL23 = c7050rL2;
                                    Unsafe unsafe4 = unsafe3;
                                    i26 = i59;
                                    i20 = i11;
                                    i27 = i54;
                                    if (i57 != 0) {
                                        unsafe2 = unsafe4;
                                        i18 = i27;
                                        i19 = i26;
                                        z = false;
                                        objArr = objArr2;
                                        i4 = i3;
                                        i15 = i52;
                                        unsafe = unsafe2;
                                        i12 = i20;
                                        i13 = i18;
                                        i14 = i17;
                                        i6 = i19;
                                        iArr = iArr2;
                                        i50 = i16;
                                        c7050rL22 = c7050rL23;
                                        break;
                                    } else {
                                        i29 = i16 | i61;
                                        e = AbstractC4570hQ2.m(bArr7, i52, c7050rL23);
                                        unsafe2 = unsafe4;
                                        unsafe2.putInt(obj4, j, AbstractC3086bV2.b(c7050rL23.a));
                                        i43 = i2;
                                        i44 = i3;
                                        c7050rL26 = c7050rL23;
                                        i47 = i27;
                                        i51 = i26;
                                        i49 = i17;
                                        i50 = i29;
                                        i46 = e;
                                        unsafe3 = unsafe2;
                                        i48 = i20;
                                        i45 = 3;
                                    }
                                case 16:
                                    int i81 = i11;
                                    Unsafe unsafe5 = unsafe3;
                                    if (i57 != 0) {
                                        i20 = i81;
                                        c7050rL23 = c7050rL2;
                                        i19 = i59;
                                        unsafe2 = unsafe5;
                                        i18 = i54;
                                        z = false;
                                        objArr = objArr2;
                                        i4 = i3;
                                        i15 = i52;
                                        unsafe = unsafe2;
                                        i12 = i20;
                                        i13 = i18;
                                        i14 = i17;
                                        i6 = i19;
                                        iArr = iArr2;
                                        i50 = i16;
                                        c7050rL22 = c7050rL23;
                                        break;
                                    } else {
                                        int i82 = i16 | i61;
                                        int p3 = AbstractC4570hQ2.p(bArr7, i52, c7050rL2);
                                        i20 = i81;
                                        unsafe5.putLong(obj, j, AbstractC3086bV2.c(c7050rL2.b));
                                        i43 = i2;
                                        i44 = i3;
                                        c7050rL26 = c7050rL2;
                                        i47 = i54;
                                        i51 = i59;
                                        unsafe3 = unsafe5;
                                        i49 = i17;
                                        i45 = 3;
                                        i50 = i82;
                                        i46 = p3;
                                        i48 = i20;
                                    }
                                default:
                                    if (i57 != 3) {
                                        c7050rL23 = c7050rL2;
                                        unsafe2 = unsafe3;
                                        i18 = i54;
                                        i19 = i59;
                                        i20 = i11;
                                        z = false;
                                        objArr = objArr2;
                                        i4 = i3;
                                        i15 = i52;
                                        unsafe = unsafe2;
                                        i12 = i20;
                                        i13 = i18;
                                        i14 = i17;
                                        i6 = i19;
                                        iArr = iArr2;
                                        i50 = i16;
                                        c7050rL22 = c7050rL23;
                                        break;
                                    } else {
                                        int i83 = i16 | i61;
                                        Object D2 = tn22.D(i11, obj4);
                                        int i84 = i11;
                                        i46 = AbstractC4570hQ2.q(D2, tn22.C(i11), bArr, i52, i2, (i54 << 3) | 4, c7050rL2);
                                        tn22.m(i84, obj4, D2);
                                        i48 = i84;
                                        i47 = i54;
                                        i51 = i59;
                                        unsafe3 = unsafe3;
                                        i49 = i17;
                                        i45 = 3;
                                        i43 = i2;
                                        i44 = i3;
                                        c7050rL26 = c7050rL2;
                                        i50 = i83;
                                    }
                            }
                        } else {
                            Unsafe unsafe6 = unsafe3;
                            int i85 = i49;
                            int i86 = i11;
                            if (y != 27) {
                                i14 = i85;
                                Unsafe unsafe7 = unsafe6;
                                if (y > 49) {
                                    objArr = objArr2;
                                    i30 = i52;
                                    i12 = i86;
                                    i32 = i54;
                                    i31 = i59;
                                    unsafe3 = unsafe7;
                                    iArr = iArr2;
                                    byte[] bArr8 = bArr;
                                    c7050rL24 = c7050rL2;
                                    if (y != 50) {
                                        Unsafe unsafe8 = m;
                                        int i87 = i12;
                                        long j2 = iArr[i12 + 2] & 1048575;
                                        switch (y) {
                                            case 51:
                                                i6 = i31;
                                                unsafe = unsafe3;
                                                c7050rL22 = c7050rL24;
                                                i39 = i30;
                                                i13 = i32;
                                                if (i57 == 1) {
                                                    i40 = i39 + 8;
                                                    unsafe8.putObject(obj4, j, Double.valueOf(Double.longBitsToDouble(AbstractC4570hQ2.t(i39, bArr8))));
                                                    unsafe8.putInt(obj4, j2, i13);
                                                    p = i40;
                                                    if (p != i39) {
                                                        i12 = i87;
                                                        i15 = p;
                                                        i4 = i3;
                                                        break;
                                                    } else {
                                                        tn22 = this;
                                                        i43 = i2;
                                                        i44 = i3;
                                                        i46 = p;
                                                        c7050rL26 = c7050rL22;
                                                        i47 = i13;
                                                        i51 = i6;
                                                        i49 = i14;
                                                        unsafe3 = unsafe;
                                                        i45 = 3;
                                                        i48 = i87;
                                                        bArr7 = bArr8;
                                                        break;
                                                    }
                                                }
                                                p = i39;
                                                if (p != i39) {
                                                }
                                            case 52:
                                                i6 = i31;
                                                unsafe = unsafe3;
                                                c7050rL22 = c7050rL24;
                                                i39 = i30;
                                                i13 = i32;
                                                if (i57 == 5) {
                                                    i40 = i39 + 4;
                                                    unsafe8.putObject(obj4, j, Float.valueOf(Float.intBitsToFloat(AbstractC4570hQ2.g(i39, bArr8))));
                                                    unsafe8.putInt(obj4, j2, i13);
                                                    p = i40;
                                                    if (p != i39) {
                                                    }
                                                }
                                                p = i39;
                                                if (p != i39) {
                                                }
                                                break;
                                            case 53:
                                            case 54:
                                                i6 = i31;
                                                unsafe = unsafe3;
                                                c7050rL22 = c7050rL24;
                                                i39 = i30;
                                                i13 = i32;
                                                if (i57 == 0) {
                                                    p = AbstractC4570hQ2.p(bArr8, i39, c7050rL22);
                                                    unsafe8.putObject(obj4, j, Long.valueOf(c7050rL22.b));
                                                    unsafe8.putInt(obj4, j2, i13);
                                                    if (p != i39) {
                                                    }
                                                }
                                                p = i39;
                                                if (p != i39) {
                                                }
                                                break;
                                            case 55:
                                            case 62:
                                                i6 = i31;
                                                unsafe = unsafe3;
                                                c7050rL22 = c7050rL24;
                                                i39 = i30;
                                                i13 = i32;
                                                if (i57 == 0) {
                                                    i40 = AbstractC4570hQ2.m(bArr8, i39, c7050rL22);
                                                    unsafe8.putObject(obj4, j, Integer.valueOf(c7050rL22.a));
                                                    unsafe8.putInt(obj4, j2, i13);
                                                    p = i40;
                                                    if (p != i39) {
                                                    }
                                                }
                                                p = i39;
                                                if (p != i39) {
                                                }
                                                break;
                                            case 56:
                                            case 65:
                                                i6 = i31;
                                                unsafe = unsafe3;
                                                c7050rL22 = c7050rL24;
                                                i39 = i30;
                                                i13 = i32;
                                                if (i57 == 1) {
                                                    i40 = i39 + 8;
                                                    unsafe8.putObject(obj4, j, Long.valueOf(AbstractC4570hQ2.t(i39, bArr8)));
                                                    unsafe8.putInt(obj4, j2, i13);
                                                    p = i40;
                                                    if (p != i39) {
                                                    }
                                                }
                                                p = i39;
                                                if (p != i39) {
                                                }
                                                break;
                                            case 57:
                                            case 64:
                                                i6 = i31;
                                                unsafe = unsafe3;
                                                c7050rL22 = c7050rL24;
                                                i39 = i30;
                                                i13 = i32;
                                                if (i57 == 5) {
                                                    i40 = i39 + 4;
                                                    unsafe8.putObject(obj4, j, Integer.valueOf(AbstractC4570hQ2.g(i39, bArr8)));
                                                    unsafe8.putInt(obj4, j2, i13);
                                                    p = i40;
                                                    if (p != i39) {
                                                    }
                                                }
                                                p = i39;
                                                if (p != i39) {
                                                }
                                                break;
                                            case 58:
                                                i6 = i31;
                                                unsafe = unsafe3;
                                                c7050rL22 = c7050rL24;
                                                i39 = i30;
                                                i13 = i32;
                                                if (i57 == 0) {
                                                    p = AbstractC4570hQ2.p(bArr8, i39, c7050rL22);
                                                    unsafe8.putObject(obj4, j, Boolean.valueOf(c7050rL22.b != 0));
                                                    unsafe8.putInt(obj4, j2, i13);
                                                    if (p != i39) {
                                                    }
                                                }
                                                p = i39;
                                                if (p != i39) {
                                                }
                                                break;
                                            case 59:
                                                i6 = i31;
                                                unsafe = unsafe3;
                                                c7050rL22 = c7050rL24;
                                                i39 = i30;
                                                i13 = i32;
                                                if (i57 == 2) {
                                                    p = AbstractC4570hQ2.m(bArr8, i39, c7050rL22);
                                                    int i88 = c7050rL22.a;
                                                    if (i88 == 0) {
                                                        unsafe8.putObject(obj4, j, "");
                                                    } else {
                                                        int i89 = p + i88;
                                                        if ((i58 & 536870912) != 0 && !VP2.d(bArr8, p, i89)) {
                                                            throw new C3054bN2(str);
                                                        }
                                                        unsafe8.putObject(obj4, j, new String(bArr8, p, i88, XM2.a));
                                                        p = i89;
                                                    }
                                                    unsafe8.putInt(obj4, j2, i13);
                                                    if (p != i39) {
                                                    }
                                                }
                                                p = i39;
                                                if (p != i39) {
                                                }
                                                break;
                                            case 60:
                                                i6 = i31;
                                                unsafe = unsafe3;
                                                c7050rL22 = c7050rL24;
                                                i39 = i30;
                                                i41 = i87;
                                                if (i57 == 2) {
                                                    Object E = E(obj4, i32, i41);
                                                    i13 = i32;
                                                    int r2 = AbstractC4570hQ2.r(E, C(i41), bArr, i39, i2, c7050rL2);
                                                    n(obj4, i13, i41, E);
                                                    bArr8 = bArr8;
                                                    i87 = i41;
                                                    p = r2;
                                                    if (p != i39) {
                                                    }
                                                } else {
                                                    i13 = i32;
                                                    i87 = i41;
                                                    p = i39;
                                                    if (p != i39) {
                                                    }
                                                }
                                                break;
                                            case 61:
                                                i6 = i31;
                                                unsafe = unsafe3;
                                                c7050rL22 = c7050rL24;
                                                i39 = i30;
                                                i42 = i32;
                                                i41 = i87;
                                                if (i57 == 2) {
                                                    p = AbstractC4570hQ2.e(bArr8, i39, c7050rL22);
                                                    unsafe8.putObject(obj4, j, c7050rL22.c);
                                                    unsafe8.putInt(obj4, j2, i42);
                                                    i13 = i42;
                                                    i87 = i41;
                                                    if (p != i39) {
                                                    }
                                                }
                                                i13 = i42;
                                                i87 = i41;
                                                p = i39;
                                                if (p != i39) {
                                                }
                                                break;
                                            case 63:
                                                i6 = i31;
                                                unsafe = unsafe3;
                                                c7050rL22 = c7050rL24;
                                                i39 = i30;
                                                i42 = i32;
                                                i41 = i87;
                                                if (i57 == 0) {
                                                    p = AbstractC4570hQ2.m(bArr8, i39, c7050rL22);
                                                    int i90 = c7050rL22.a;
                                                    PM2 B2 = B(i41);
                                                    if (B2 == null || B2.a(i90)) {
                                                        unsafe8.putObject(obj4, j, Integer.valueOf(i90));
                                                        unsafe8.putInt(obj4, j2, i42);
                                                    } else {
                                                        u(obj).c(i6, Long.valueOf(i90));
                                                    }
                                                    i13 = i42;
                                                    i87 = i41;
                                                    if (p != i39) {
                                                    }
                                                }
                                                i13 = i42;
                                                i87 = i41;
                                                p = i39;
                                                if (p != i39) {
                                                }
                                                break;
                                            case 66:
                                                i6 = i31;
                                                unsafe = unsafe3;
                                                c7050rL22 = c7050rL24;
                                                i39 = i30;
                                                i42 = i32;
                                                i41 = i87;
                                                if (i57 == 0) {
                                                    p = AbstractC4570hQ2.m(bArr8, i39, c7050rL22);
                                                    unsafe8.putObject(obj4, j, Integer.valueOf(AbstractC3086bV2.b(c7050rL22.a)));
                                                    unsafe8.putInt(obj4, j2, i42);
                                                    i13 = i42;
                                                    i87 = i41;
                                                    if (p != i39) {
                                                    }
                                                }
                                                i13 = i42;
                                                i87 = i41;
                                                p = i39;
                                                if (p != i39) {
                                                }
                                                break;
                                            case 67:
                                                i6 = i31;
                                                unsafe = unsafe3;
                                                c7050rL22 = c7050rL24;
                                                i39 = i30;
                                                i42 = i32;
                                                i41 = i87;
                                                if (i57 == 0) {
                                                    p = AbstractC4570hQ2.p(bArr8, i39, c7050rL22);
                                                    unsafe8.putObject(obj4, j, Long.valueOf(AbstractC3086bV2.c(c7050rL22.b)));
                                                    unsafe8.putInt(obj4, j2, i42);
                                                    i13 = i42;
                                                    i87 = i41;
                                                    if (p != i39) {
                                                    }
                                                }
                                                i13 = i42;
                                                i87 = i41;
                                                p = i39;
                                                if (p != i39) {
                                                }
                                                break;
                                            case 68:
                                                if (i57 == 3) {
                                                    Object E2 = E(obj4, i32, i87);
                                                    i6 = i31;
                                                    unsafe = unsafe3;
                                                    int q = AbstractC4570hQ2.q(E2, C(i87), bArr, i30, i2, (i31 & (-8)) | 4, c7050rL2);
                                                    n(obj4, i32, i87, E2);
                                                    c7050rL22 = c7050rL24;
                                                    i13 = i32;
                                                    p = q;
                                                    i39 = i30;
                                                    if (p != i39) {
                                                    }
                                                }
                                                break;
                                            default:
                                                i6 = i31;
                                                unsafe = unsafe3;
                                                c7050rL22 = c7050rL24;
                                                i39 = i30;
                                                i13 = i32;
                                                p = i39;
                                                if (p != i39) {
                                                }
                                                break;
                                        }
                                    } else {
                                        if (i57 == 2) {
                                            Unsafe unsafe9 = m;
                                            int i91 = i12 / 3;
                                            Object obj5 = objArr[i91 + i91];
                                            Object object = unsafe9.getObject(obj4, j);
                                            if (!((AN2) object).d()) {
                                                AN2 b6 = AN2.a().b();
                                                C2366Wt0.q(b6, object);
                                                unsafe9.putObject(obj4, j, b6);
                                            }
                                            AbstractC8232w42.l(obj5);
                                            throw null;
                                        }
                                        i4 = i3;
                                        i15 = i30;
                                    }
                                } else {
                                    long j3 = i58;
                                    Unsafe unsafe10 = m;
                                    AbstractC5551lL2 abstractC5551lL2 = (AbstractC5551lL2) ((VM2) unsafe10.getObject(obj4, j));
                                    if (abstractC5551lL2.f()) {
                                        obj2 = "";
                                    } else {
                                        int size = abstractC5551lL2.size();
                                        obj2 = "";
                                        VM2 b7 = abstractC5551lL2.b(size != 0 ? size + size : 10);
                                        unsafe10.putObject(obj4, j, b7);
                                        abstractC5551lL2 = b7;
                                    }
                                    switch (y) {
                                        case TYPE_SINT64_VALUE:
                                        case 35:
                                            objArr = objArr2;
                                            i33 = i2;
                                            i34 = i52;
                                            i12 = i86;
                                            i32 = i54;
                                            i31 = i59;
                                            unsafe3 = unsafe7;
                                            iArr = iArr2;
                                            z2 = true;
                                            bArr2 = bArr;
                                            c7050rL24 = c7050rL2;
                                            if (i57 == 2) {
                                                AbstractC8452wx2.m(abstractC5551lL2);
                                                m3 = AbstractC4570hQ2.m(bArr2, i34, c7050rL24);
                                                int i92 = c7050rL24.a + m3;
                                                if (m3 < i92) {
                                                    Double.longBitsToDouble(AbstractC4570hQ2.t(m3, bArr2));
                                                    throw null;
                                                }
                                                if (m3 != i92) {
                                                    throw new C3054bN2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                if (m3 == i34) {
                                                    i4 = i3;
                                                    i15 = m3;
                                                    break;
                                                } else {
                                                    i44 = i3;
                                                    i46 = m3;
                                                    bArr7 = bArr2;
                                                    i43 = i33;
                                                    i51 = i31;
                                                    c7050rL26 = c7050rL24;
                                                    i49 = i14;
                                                    i47 = i32;
                                                    i45 = 3;
                                                    i48 = i12;
                                                    tn22 = this;
                                                    break;
                                                }
                                            } else {
                                                if (i57 == 1) {
                                                    AbstractC8452wx2.m(abstractC5551lL2);
                                                    Double.longBitsToDouble(AbstractC4570hQ2.t(i34, bArr2));
                                                    throw null;
                                                }
                                                m3 = i34;
                                                if (m3 == i34) {
                                                }
                                            }
                                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                                        case 36:
                                            objArr = objArr2;
                                            i33 = i2;
                                            i34 = i52;
                                            i12 = i86;
                                            i32 = i54;
                                            i31 = i59;
                                            unsafe3 = unsafe7;
                                            iArr = iArr2;
                                            z2 = true;
                                            bArr2 = bArr;
                                            c7050rL24 = c7050rL2;
                                            if (i57 == 2) {
                                                C7304sM2 c7304sM2 = (C7304sM2) abstractC5551lL2;
                                                m3 = AbstractC4570hQ2.m(bArr2, i34, c7050rL24);
                                                int i93 = c7050rL24.a + m3;
                                                while (m3 < i93) {
                                                    c7304sM2.g(Float.intBitsToFloat(AbstractC4570hQ2.g(m3, bArr2)));
                                                    m3 += 4;
                                                }
                                                if (m3 != i93) {
                                                    throw new C3054bN2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else {
                                                if (i57 == 5) {
                                                    m3 = i34 + 4;
                                                    C7304sM2 c7304sM22 = (C7304sM2) abstractC5551lL2;
                                                    c7304sM22.g(Float.intBitsToFloat(AbstractC4570hQ2.g(i34, bArr2)));
                                                    while (m3 < i33) {
                                                        int m4 = AbstractC4570hQ2.m(bArr2, m3, c7050rL24);
                                                        if (i31 == c7050rL24.a) {
                                                            c7304sM22.g(Float.intBitsToFloat(AbstractC4570hQ2.g(m4, bArr2)));
                                                            m3 = m4 + 4;
                                                        }
                                                    }
                                                }
                                                m3 = i34;
                                            }
                                            if (m3 == i34) {
                                            }
                                            break;
                                        case 20:
                                        case 21:
                                        case 37:
                                        case 38:
                                            objArr = objArr2;
                                            i33 = i2;
                                            i34 = i52;
                                            i12 = i86;
                                            i32 = i54;
                                            i31 = i59;
                                            unsafe3 = unsafe7;
                                            iArr = iArr2;
                                            z2 = true;
                                            bArr2 = bArr;
                                            c7050rL24 = c7050rL2;
                                            if (i57 == 2) {
                                                AbstractC8452wx2.m(abstractC5551lL2);
                                                m3 = AbstractC4570hQ2.m(bArr2, i34, c7050rL24);
                                                int i94 = c7050rL24.a + m3;
                                                if (m3 < i94) {
                                                    AbstractC4570hQ2.p(bArr2, m3, c7050rL24);
                                                    throw null;
                                                }
                                                if (m3 != i94) {
                                                    throw new C3054bN2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                if (m3 == i34) {
                                                }
                                            } else {
                                                if (i57 == 0) {
                                                    AbstractC8452wx2.m(abstractC5551lL2);
                                                    AbstractC4570hQ2.p(bArr2, i34, c7050rL24);
                                                    throw null;
                                                }
                                                m3 = i34;
                                                if (m3 == i34) {
                                                }
                                            }
                                            break;
                                        case 22:
                                        case 29:
                                        case 39:
                                        case 43:
                                            bArr3 = bArr;
                                            objArr = objArr2;
                                            i34 = i52;
                                            i12 = i86;
                                            i32 = i54;
                                            i31 = i59;
                                            unsafe3 = unsafe7;
                                            iArr = iArr2;
                                            z2 = true;
                                            i35 = i2;
                                            c7050rL24 = c7050rL2;
                                            if (i57 == 2) {
                                                m3 = AbstractC4570hQ2.j(bArr3, i34, abstractC5551lL2, c7050rL24);
                                                i33 = i35;
                                                bArr2 = bArr3;
                                                if (m3 == i34) {
                                                }
                                            } else {
                                                if (i57 == 0) {
                                                    i33 = i35;
                                                    m3 = AbstractC4570hQ2.o(i31, bArr, i34, i2, abstractC5551lL2, c7050rL2);
                                                    bArr2 = bArr3;
                                                    if (m3 == i34) {
                                                    }
                                                }
                                                i33 = i35;
                                                bArr2 = bArr3;
                                                m3 = i34;
                                                if (m3 == i34) {
                                                }
                                            }
                                            break;
                                        case 23:
                                        case 32:
                                        case 40:
                                        case 46:
                                            bArr3 = bArr;
                                            objArr = objArr2;
                                            i34 = i52;
                                            i12 = i86;
                                            i32 = i54;
                                            i31 = i59;
                                            unsafe3 = unsafe7;
                                            iArr = iArr2;
                                            z2 = true;
                                            i35 = i2;
                                            c7050rL24 = c7050rL2;
                                            if (i57 == 2) {
                                                AbstractC8452wx2.m(abstractC5551lL2);
                                                m3 = AbstractC4570hQ2.m(bArr3, i34, c7050rL24);
                                                int i95 = c7050rL24.a + m3;
                                                if (m3 < i95) {
                                                    AbstractC4570hQ2.t(m3, bArr3);
                                                    throw null;
                                                }
                                                if (m3 != i95) {
                                                    throw new C3054bN2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i33 = i35;
                                                bArr2 = bArr3;
                                                if (m3 == i34) {
                                                }
                                            } else {
                                                if (i57 == 1) {
                                                    AbstractC8452wx2.m(abstractC5551lL2);
                                                    AbstractC4570hQ2.t(i34, bArr3);
                                                    throw null;
                                                }
                                                i33 = i35;
                                                bArr2 = bArr3;
                                                m3 = i34;
                                                if (m3 == i34) {
                                                }
                                            }
                                            break;
                                        case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                                        case 31:
                                        case 41:
                                        case 45:
                                            bArr3 = bArr;
                                            objArr = objArr2;
                                            i34 = i52;
                                            i12 = i86;
                                            i32 = i54;
                                            i31 = i59;
                                            unsafe3 = unsafe7;
                                            iArr = iArr2;
                                            z2 = true;
                                            i35 = i2;
                                            c7050rL24 = c7050rL2;
                                            if (i57 == 2) {
                                                KM2 km2 = (KM2) abstractC5551lL2;
                                                m3 = AbstractC4570hQ2.m(bArr3, i34, c7050rL24);
                                                int i96 = c7050rL24.a + m3;
                                                while (m3 < i96) {
                                                    km2.h(AbstractC4570hQ2.g(m3, bArr3));
                                                    m3 += 4;
                                                }
                                                if (m3 != i96) {
                                                    throw new C3054bN2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else {
                                                if (i57 == 5) {
                                                    m3 = i34 + 4;
                                                    KM2 km22 = (KM2) abstractC5551lL2;
                                                    km22.h(AbstractC4570hQ2.g(i34, bArr3));
                                                    while (m3 < i35) {
                                                        int m5 = AbstractC4570hQ2.m(bArr3, m3, c7050rL24);
                                                        if (i31 == c7050rL24.a) {
                                                            km22.h(AbstractC4570hQ2.g(m5, bArr3));
                                                            m3 = m5 + 4;
                                                        }
                                                    }
                                                }
                                                i33 = i35;
                                                bArr2 = bArr3;
                                                m3 = i34;
                                                if (m3 == i34) {
                                                }
                                            }
                                            i33 = i35;
                                            bArr2 = bArr3;
                                            if (m3 == i34) {
                                            }
                                            break;
                                        case 25:
                                        case 42:
                                            bArr3 = bArr;
                                            objArr = objArr2;
                                            i34 = i52;
                                            i12 = i86;
                                            i32 = i54;
                                            i31 = i59;
                                            unsafe3 = unsafe7;
                                            iArr = iArr2;
                                            z2 = true;
                                            i35 = i2;
                                            c7050rL24 = c7050rL2;
                                            if (i57 == 2) {
                                                AbstractC8452wx2.m(abstractC5551lL2);
                                                m3 = AbstractC4570hQ2.m(bArr3, i34, c7050rL24);
                                                int i97 = c7050rL24.a + m3;
                                                if (m3 < i97) {
                                                    AbstractC4570hQ2.p(bArr3, m3, c7050rL24);
                                                    throw null;
                                                }
                                                if (m3 != i97) {
                                                    throw new C3054bN2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                i33 = i35;
                                                bArr2 = bArr3;
                                                if (m3 == i34) {
                                                }
                                            } else {
                                                if (i57 == 0) {
                                                    AbstractC8452wx2.m(abstractC5551lL2);
                                                    AbstractC4570hQ2.p(bArr3, i34, c7050rL24);
                                                    throw null;
                                                }
                                                i33 = i35;
                                                bArr2 = bArr3;
                                                m3 = i34;
                                                if (m3 == i34) {
                                                }
                                            }
                                            break;
                                        case 26:
                                            bArr3 = bArr;
                                            objArr = objArr2;
                                            int i98 = i52;
                                            i12 = i86;
                                            i32 = i54;
                                            i31 = i59;
                                            unsafe3 = unsafe7;
                                            iArr = iArr2;
                                            c7050rL24 = c7050rL2;
                                            if (i57 == 2) {
                                                if ((j3 & 536870912) == 0) {
                                                    i34 = i98;
                                                    m3 = AbstractC4570hQ2.m(bArr3, i34, c7050rL24);
                                                    int i99 = c7050rL24.a;
                                                    if (i99 < 0) {
                                                        throw new C3054bN2("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i99 == 0) {
                                                        obj3 = obj2;
                                                        abstractC5551lL2.add(obj3);
                                                    } else {
                                                        obj3 = obj2;
                                                        abstractC5551lL2.add(new String(bArr3, m3, i99, XM2.a));
                                                        m3 += i99;
                                                    }
                                                    while (m3 < i2) {
                                                        int m6 = AbstractC4570hQ2.m(bArr3, m3, c7050rL24);
                                                        if (i31 == c7050rL24.a) {
                                                            m3 = AbstractC4570hQ2.m(bArr3, m6, c7050rL24);
                                                            int i100 = c7050rL24.a;
                                                            if (i100 < 0) {
                                                                throw new C3054bN2("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            }
                                                            if (i100 == 0) {
                                                                abstractC5551lL2.add(obj3);
                                                            } else {
                                                                abstractC5551lL2.add(new String(bArr3, m3, i100, XM2.a));
                                                                m3 += i100;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    i34 = i98;
                                                    Object obj6 = obj2;
                                                    m3 = AbstractC4570hQ2.m(bArr3, i34, c7050rL24);
                                                    int i101 = c7050rL24.a;
                                                    if (i101 < 0) {
                                                        throw new C3054bN2("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                    }
                                                    if (i101 == 0) {
                                                        abstractC5551lL2.add(obj6);
                                                    } else {
                                                        int i102 = m3 + i101;
                                                        if (!VP2.d(bArr3, m3, i102)) {
                                                            throw new C3054bN2(str);
                                                        }
                                                        abstractC5551lL2.add(new String(bArr3, m3, i101, XM2.a));
                                                        m3 = i102;
                                                    }
                                                    while (m3 < i2) {
                                                        int m7 = AbstractC4570hQ2.m(bArr3, m3, c7050rL24);
                                                        if (i31 == c7050rL24.a) {
                                                            m3 = AbstractC4570hQ2.m(bArr3, m7, c7050rL24);
                                                            int i103 = c7050rL24.a;
                                                            if (i103 < 0) {
                                                                throw new C3054bN2("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                            }
                                                            if (i103 == 0) {
                                                                abstractC5551lL2.add(obj6);
                                                            } else {
                                                                int i104 = m3 + i103;
                                                                if (!VP2.d(bArr3, m3, i104)) {
                                                                    throw new C3054bN2(str);
                                                                }
                                                                abstractC5551lL2.add(new String(bArr3, m3, i103, XM2.a));
                                                                m3 = i104;
                                                            }
                                                        }
                                                    }
                                                }
                                                i33 = i2;
                                                bArr2 = bArr3;
                                                z2 = true;
                                                if (m3 == i34) {
                                                }
                                            } else {
                                                i34 = i98;
                                                i33 = i2;
                                                z2 = true;
                                                bArr2 = bArr3;
                                                m3 = i34;
                                                if (m3 == i34) {
                                                }
                                            }
                                            break;
                                        case 27:
                                            objArr = objArr2;
                                            i36 = i2;
                                            c7050rL25 = c7050rL2;
                                            i37 = i52;
                                            z3 = true;
                                            if (i57 == 2) {
                                                FO2 C = tn22.C(i86);
                                                iArr = iArr2;
                                                i12 = i86;
                                                i32 = i54;
                                                int i105 = AbstractC4570hQ2.i(C, i59, bArr, i37, i2, abstractC5551lL2, c7050rL2);
                                                c7050rL24 = c7050rL25;
                                                unsafe3 = unsafe7;
                                                i33 = i36;
                                                z2 = true;
                                                bArr2 = bArr;
                                                m3 = i105;
                                                i31 = i59;
                                                i34 = i37;
                                                if (m3 == i34) {
                                                }
                                            } else {
                                                i12 = i86;
                                                i32 = i54;
                                                iArr = iArr2;
                                                unsafe3 = unsafe7;
                                                bArr2 = bArr;
                                                i31 = i59;
                                                c7050rL24 = c7050rL25;
                                                i33 = i36;
                                                i34 = i37;
                                                z2 = z3;
                                                m3 = i34;
                                                if (m3 == i34) {
                                                }
                                            }
                                            break;
                                        case 28:
                                            objArr = objArr2;
                                            i36 = i2;
                                            c7050rL25 = c7050rL2;
                                            i37 = i52;
                                            z3 = true;
                                            if (i57 == 2) {
                                                m3 = AbstractC4570hQ2.m(bArr, i37, c7050rL25);
                                                int i106 = c7050rL25.a;
                                                if (i106 < 0) {
                                                    throw new C3054bN2("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                }
                                                if (i106 > bArr.length - m3) {
                                                    throw new C3054bN2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                if (i106 == 0) {
                                                    abstractC5551lL2.add(JL2.O);
                                                } else {
                                                    abstractC5551lL2.add(JL2.s(bArr, m3, i106));
                                                    m3 += i106;
                                                }
                                                while (m3 < i36) {
                                                    int m8 = AbstractC4570hQ2.m(bArr, m3, c7050rL25);
                                                    if (i59 == c7050rL25.a) {
                                                        m3 = AbstractC4570hQ2.m(bArr, m8, c7050rL25);
                                                        int i107 = c7050rL25.a;
                                                        if (i107 < 0) {
                                                            throw new C3054bN2("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                                                        }
                                                        if (i107 > bArr.length - m3) {
                                                            throw new C3054bN2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                        }
                                                        if (i107 == 0) {
                                                            abstractC5551lL2.add(JL2.O);
                                                        } else {
                                                            abstractC5551lL2.add(JL2.s(bArr, m3, i107));
                                                            m3 += i107;
                                                        }
                                                    } else {
                                                        bArr2 = bArr;
                                                        i12 = i86;
                                                        i32 = i54;
                                                        i31 = i59;
                                                        unsafe3 = unsafe7;
                                                        iArr = iArr2;
                                                        c7050rL24 = c7050rL25;
                                                        i33 = i36;
                                                        i34 = i37;
                                                        z2 = z3;
                                                        if (m3 == i34) {
                                                        }
                                                    }
                                                }
                                                bArr2 = bArr;
                                                i12 = i86;
                                                i32 = i54;
                                                i31 = i59;
                                                unsafe3 = unsafe7;
                                                iArr = iArr2;
                                                c7050rL24 = c7050rL25;
                                                i33 = i36;
                                                i34 = i37;
                                                z2 = z3;
                                                if (m3 == i34) {
                                                }
                                            } else {
                                                bArr2 = bArr;
                                                i12 = i86;
                                                i32 = i54;
                                                i31 = i59;
                                                unsafe3 = unsafe7;
                                                iArr = iArr2;
                                                c7050rL24 = c7050rL25;
                                                i33 = i36;
                                                i34 = i37;
                                                z2 = z3;
                                                m3 = i34;
                                                if (m3 == i34) {
                                                }
                                            }
                                            break;
                                        case 30:
                                        case 44:
                                            byte[] bArr9 = bArr;
                                            objArr = objArr2;
                                            i36 = i2;
                                            c7050rL25 = c7050rL2;
                                            i37 = i52;
                                            if (i57 == 2) {
                                                o = AbstractC4570hQ2.j(bArr9, i37, abstractC5551lL2, c7050rL25);
                                            } else if (i57 == 0) {
                                                o = AbstractC4570hQ2.o(i59, bArr, i37, i2, abstractC5551lL2, c7050rL2);
                                            } else {
                                                obj4 = obj;
                                                bArr2 = bArr9;
                                                i12 = i86;
                                                i32 = i54;
                                                i31 = i59;
                                                unsafe3 = unsafe7;
                                                iArr = iArr2;
                                                c7050rL24 = c7050rL25;
                                                i33 = i36;
                                                i34 = i37;
                                                z2 = true;
                                                m3 = i34;
                                                if (m3 == i34) {
                                                }
                                            }
                                            PM2 B3 = tn22.B(i86);
                                            q13 q13Var = KO2.a;
                                            if (B3 != null) {
                                                int size2 = abstractC5551lL2.size();
                                                int i108 = 0;
                                                int i109 = 0;
                                                Object obj7 = null;
                                                while (i108 < size2) {
                                                    Integer num = (Integer) abstractC5551lL2.get(i108);
                                                    int i110 = o;
                                                    int intValue = num.intValue();
                                                    if (B3.a(intValue)) {
                                                        if (i108 != i109) {
                                                            abstractC5551lL2.set(i109, num);
                                                        }
                                                        i109++;
                                                        bArr5 = bArr9;
                                                    } else {
                                                        bArr5 = bArr9;
                                                        obj7 = KO2.r(obj, i54, intValue, obj7);
                                                    }
                                                    i108++;
                                                    o = i110;
                                                    bArr9 = bArr5;
                                                }
                                                i38 = o;
                                                bArr4 = bArr9;
                                                z3 = true;
                                                obj4 = obj;
                                                if (i109 != size2) {
                                                    abstractC5551lL2.subList(i109, size2).clear();
                                                }
                                            } else {
                                                i38 = o;
                                                bArr4 = bArr9;
                                                z3 = true;
                                                obj4 = obj;
                                            }
                                            m3 = i38;
                                            bArr2 = bArr4;
                                            i12 = i86;
                                            i32 = i54;
                                            i31 = i59;
                                            unsafe3 = unsafe7;
                                            iArr = iArr2;
                                            c7050rL24 = c7050rL25;
                                            i33 = i36;
                                            i34 = i37;
                                            z2 = z3;
                                            if (m3 == i34) {
                                            }
                                            break;
                                        case 33:
                                        case 47:
                                            bArr6 = bArr;
                                            objArr = objArr2;
                                            i36 = i2;
                                            c7050rL25 = c7050rL2;
                                            i37 = i52;
                                            if (i57 == 2) {
                                                KM2 km23 = (KM2) abstractC5551lL2;
                                                m3 = AbstractC4570hQ2.m(bArr6, i37, c7050rL25);
                                                int i111 = c7050rL25.a + m3;
                                                while (m3 < i111) {
                                                    m3 = AbstractC4570hQ2.m(bArr6, m3, c7050rL25);
                                                    km23.h(AbstractC3086bV2.b(c7050rL25.a));
                                                }
                                                if (m3 != i111) {
                                                    throw new C3054bN2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                            } else {
                                                if (i57 == 0) {
                                                    KM2 km24 = (KM2) abstractC5551lL2;
                                                    m3 = AbstractC4570hQ2.m(bArr6, i37, c7050rL25);
                                                    km24.h(AbstractC3086bV2.b(c7050rL25.a));
                                                    while (m3 < i36) {
                                                        int m9 = AbstractC4570hQ2.m(bArr6, m3, c7050rL25);
                                                        if (i59 == c7050rL25.a) {
                                                            m3 = AbstractC4570hQ2.m(bArr6, m9, c7050rL25);
                                                            km24.h(AbstractC3086bV2.b(c7050rL25.a));
                                                        }
                                                    }
                                                }
                                                bArr2 = bArr6;
                                                i12 = i86;
                                                i32 = i54;
                                                i31 = i59;
                                                unsafe3 = unsafe7;
                                                iArr = iArr2;
                                                obj4 = obj;
                                                c7050rL24 = c7050rL25;
                                                i33 = i36;
                                                i34 = i37;
                                                z2 = true;
                                                m3 = i34;
                                                if (m3 == i34) {
                                                }
                                            }
                                            bArr2 = bArr6;
                                            i12 = i86;
                                            i32 = i54;
                                            i31 = i59;
                                            unsafe3 = unsafe7;
                                            iArr = iArr2;
                                            obj4 = obj;
                                            c7050rL24 = c7050rL25;
                                            i33 = i36;
                                            i34 = i37;
                                            z2 = true;
                                            if (m3 == i34) {
                                            }
                                            break;
                                        case 34:
                                        case ZT2.f /* 48 */:
                                            bArr6 = bArr;
                                            objArr = objArr2;
                                            i36 = i2;
                                            c7050rL25 = c7050rL2;
                                            i37 = i52;
                                            if (i57 == 2) {
                                                AbstractC8452wx2.m(abstractC5551lL2);
                                                m3 = AbstractC4570hQ2.m(bArr6, i37, c7050rL25);
                                                int i112 = c7050rL25.a + m3;
                                                if (m3 < i112) {
                                                    AbstractC4570hQ2.p(bArr6, m3, c7050rL25);
                                                    throw null;
                                                }
                                                if (m3 != i112) {
                                                    throw new C3054bN2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                                                }
                                                bArr2 = bArr6;
                                                i12 = i86;
                                                i32 = i54;
                                                i31 = i59;
                                                unsafe3 = unsafe7;
                                                iArr = iArr2;
                                                obj4 = obj;
                                                c7050rL24 = c7050rL25;
                                                i33 = i36;
                                                i34 = i37;
                                                z2 = true;
                                                if (m3 == i34) {
                                                }
                                            } else {
                                                if (i57 == 0) {
                                                    AbstractC8452wx2.m(abstractC5551lL2);
                                                    AbstractC4570hQ2.p(bArr6, i37, c7050rL25);
                                                    throw null;
                                                }
                                                bArr2 = bArr6;
                                                i12 = i86;
                                                i32 = i54;
                                                i31 = i59;
                                                unsafe3 = unsafe7;
                                                iArr = iArr2;
                                                obj4 = obj;
                                                c7050rL24 = c7050rL25;
                                                i33 = i36;
                                                i34 = i37;
                                                z2 = true;
                                                m3 = i34;
                                                if (m3 == i34) {
                                                }
                                            }
                                            break;
                                        default:
                                            if (i57 == 3) {
                                                int i113 = (i59 & (-8)) | 4;
                                                FO2 C2 = tn22.C(i86);
                                                objArr = objArr2;
                                                i37 = i52;
                                                m3 = AbstractC4570hQ2.h(C2, bArr, i52, i2, i113, c7050rL2);
                                                C7050rL2 c7050rL28 = c7050rL2;
                                                Unsafe unsafe11 = unsafe7;
                                                abstractC5551lL2.add(c7050rL28.c);
                                                int i114 = i2;
                                                while (true) {
                                                    if (m3 < i114) {
                                                        C7050rL2 c7050rL29 = c7050rL28;
                                                        int m10 = AbstractC4570hQ2.m(bArr, m3, c7050rL29);
                                                        if (i59 == c7050rL29.a) {
                                                            m3 = AbstractC4570hQ2.h(C2, bArr, m10, i2, i113, c7050rL2);
                                                            abstractC5551lL2.add(c7050rL29.c);
                                                            i114 = i114;
                                                            c7050rL28 = c7050rL29;
                                                            unsafe11 = unsafe11;
                                                            i113 = i113;
                                                        } else {
                                                            bArr6 = bArr;
                                                            i36 = i114;
                                                            unsafe7 = unsafe11;
                                                            c7050rL25 = c7050rL29;
                                                        }
                                                    } else {
                                                        bArr6 = bArr;
                                                        i36 = i114;
                                                        unsafe7 = unsafe11;
                                                        c7050rL25 = c7050rL28;
                                                    }
                                                }
                                                bArr2 = bArr6;
                                                i12 = i86;
                                                i32 = i54;
                                                i31 = i59;
                                                unsafe3 = unsafe7;
                                                iArr = iArr2;
                                                obj4 = obj;
                                                c7050rL24 = c7050rL25;
                                                i33 = i36;
                                                i34 = i37;
                                                z2 = true;
                                                if (m3 == i34) {
                                                }
                                            } else {
                                                objArr = objArr2;
                                                obj4 = obj;
                                                i33 = i2;
                                                i34 = i52;
                                                i12 = i86;
                                                i32 = i54;
                                                i31 = i59;
                                                unsafe3 = unsafe7;
                                                iArr = iArr2;
                                                z2 = true;
                                                bArr2 = bArr;
                                                c7050rL24 = c7050rL2;
                                                m3 = i34;
                                                if (m3 == i34) {
                                                }
                                            }
                                            break;
                                    }
                                }
                            } else if (i57 == 2) {
                                AbstractC5551lL2 abstractC5551lL22 = (AbstractC5551lL2) ((VM2) unsafe6.getObject(obj4, j));
                                boolean f = abstractC5551lL22.f();
                                VM2 vm2 = abstractC5551lL22;
                                if (!f) {
                                    int size3 = abstractC5551lL22.size();
                                    VM2 b8 = abstractC5551lL22.b(size3 != 0 ? size3 + size3 : 10);
                                    unsafe6.putObject(obj4, j, b8);
                                    vm2 = b8;
                                }
                                i46 = AbstractC4570hQ2.i(tn22.C(i86), i59, bArr, i52, i2, vm2, c7050rL2);
                                c7050rL26 = c7050rL2;
                                i48 = i86;
                                i51 = i59;
                                i47 = i54;
                                i45 = 3;
                                unsafe3 = unsafe6;
                                i49 = i85;
                                bArr7 = bArr;
                                i43 = i2;
                                i44 = i3;
                            } else {
                                i14 = i85;
                                objArr = objArr2;
                                i12 = i86;
                                i30 = i52;
                                i31 = i59;
                                unsafe3 = unsafe6;
                                i32 = i54;
                                iArr = iArr2;
                                c7050rL24 = c7050rL2;
                                i4 = i3;
                                i15 = i30;
                            }
                            i6 = i31;
                            unsafe = unsafe3;
                            c7050rL22 = c7050rL24;
                            i13 = i32;
                        }
                    }
                    if (i6 == i4 || i4 == 0) {
                        if (this.f) {
                            C4303gM2 c4303gM2 = C4303gM2.b;
                            C3809eO2 c3809eO2 = C3809eO2.c;
                            C4303gM2 c4303gM22 = C4303gM2.b;
                            C4303gM2 c4303gM23 = c7050rL22.d;
                            if (c4303gM23 != c4303gM22) {
                                c4303gM23.a(this.e, i13);
                                l2 = AbstractC4570hQ2.l(i6, bArr, i15, i2, u(obj), c7050rL2);
                                i46 = l2;
                                i43 = i2;
                                i44 = i4;
                                c7050rL26 = c7050rL22;
                                i47 = i13;
                                i51 = i6;
                                i49 = i14;
                                unsafe3 = unsafe;
                                i45 = 3;
                                bArr7 = bArr;
                                i48 = i12;
                                tn22 = this;
                            }
                        }
                        l2 = AbstractC4570hQ2.l(i6, bArr, i15, i2, u(obj), c7050rL2);
                        i46 = l2;
                        i43 = i2;
                        i44 = i4;
                        c7050rL26 = c7050rL22;
                        i47 = i13;
                        i51 = i6;
                        i49 = i14;
                        unsafe3 = unsafe;
                        i45 = 3;
                        bArr7 = bArr;
                        i48 = i12;
                        tn22 = this;
                    } else {
                        i8 = 1048575;
                        tn2 = this;
                        i46 = i15;
                        i5 = i50;
                        i7 = i14;
                    }
                } else {
                    i9 = 0;
                    i11 = tn22.x(i54, 0);
                }
                i10 = -1;
                if (i11 != i10) {
                }
                if (i6 == i4) {
                }
                if (this.f) {
                }
                l2 = AbstractC4570hQ2.l(i6, bArr, i15, i2, u(obj), c7050rL2);
                i46 = l2;
                i43 = i2;
                i44 = i4;
                c7050rL26 = c7050rL22;
                i47 = i13;
                i51 = i6;
                i49 = i14;
                unsafe3 = unsafe;
                i45 = 3;
                bArr7 = bArr;
                i48 = i12;
                tn22 = this;
            } else {
                objArr = objArr2;
                i4 = i44;
                unsafe = unsafe3;
                int i115 = i49;
                iArr = iArr2;
                tn2 = tn22;
                i5 = i50;
                i6 = i51;
                i7 = i115;
                i8 = 1048575;
            }
        }
    }

    public final int x(int i, int i2) {
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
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

    public final int z(int i) {
        return this.a[i + 1];
    }
}
