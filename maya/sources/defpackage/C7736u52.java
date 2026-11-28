package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* renamed from: u52, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7736u52 {
    public final InterfaceC0543Ff0 a;
    public Object b;
    public C8871yd1 c;
    public int j;
    public int d = -1;
    public final C2258Vs0 e = new C2258Vs0(18);
    public final C0640Gd1 f = new C0640Gd1();
    public final C1056Kd1 g = new C1056Kd1();
    public final C2199Vd1 h = new C2199Vd1(new C2840aX[16]);
    public final SO i = new SO(this, 1);
    public final C2258Vs0 k = new C2258Vs0(18);
    public final HashMap l = new HashMap();

    public C7736u52(InterfaceC0543Ff0 interfaceC0543Ff0) {
        this.a = interfaceC0543Ff0;
    }

    public final void a(Object obj, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0439Ef0 interfaceC0439Ef0) {
        long[] jArr;
        long[] jArr2;
        int i;
        Object obj2 = this.b;
        C8871yd1 c8871yd1 = this.c;
        int i2 = this.d;
        this.b = obj;
        this.c = (C8871yd1) this.f.e(obj);
        if (this.d == -1) {
            this.d = AbstractC2731a52.k().d();
        }
        SO so = this.i;
        C2199Vd1 d = AbstractC6217o03.d();
        try {
            d.c(so);
            AbstractC4965j03.e(interfaceC0543Ff0, interfaceC0439Ef0);
            d.o(d.P - 1);
            Object obj3 = this.b;
            int i3 = this.d;
            C8871yd1 c8871yd12 = this.c;
            if (c8871yd12 != null) {
                long[] jArr3 = c8871yd12.a;
                int length = jArr3.length - 2;
                if (length >= 0) {
                    int i4 = 0;
                    while (true) {
                        long j = jArr3[i4];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i5 = 8;
                            int i6 = 8 - ((~(i4 - length)) >>> 31);
                            int i7 = 0;
                            while (i7 < i6) {
                                if ((j & 255) < 128) {
                                    int i8 = (i4 << 3) + i7;
                                    Object obj4 = c8871yd12.b[i8];
                                    jArr2 = jArr3;
                                    boolean z = c8871yd12.c[i8] != i3;
                                    if (z) {
                                        d(obj3, obj4);
                                    }
                                    if (z) {
                                        c8871yd12.e(i8);
                                    }
                                    i = 8;
                                } else {
                                    jArr2 = jArr3;
                                    i = i5;
                                }
                                j >>= i;
                                i7++;
                                i5 = i;
                                jArr3 = jArr2;
                            }
                            jArr = jArr3;
                            if (i6 != i5) {
                                break;
                            }
                        } else {
                            jArr = jArr3;
                        }
                        if (i4 == length) {
                            break;
                        }
                        i4++;
                        jArr3 = jArr;
                    }
                }
            }
            this.b = obj2;
            this.c = c8871yd1;
            this.d = i2;
        } catch (Throwable th) {
            d.o(d.P - 1);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0064, code lost:
    
        if (((defpackage.T92) r13).c(2) == false) goto L127;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(Set set) {
        boolean z;
        Iterator it;
        Object obj;
        C2258Vs0 c2258Vs0;
        C2258Vs0 c2258Vs02;
        int i;
        char c;
        Object e;
        char c2;
        C2258Vs0 c2258Vs03;
        long[] jArr;
        Object[] objArr;
        Iterator it2;
        Object obj2;
        C2258Vs0 c2258Vs04;
        long[] jArr2;
        C2258Vs0 c2258Vs05;
        Object[] objArr2;
        int i2;
        C2258Vs0 c2258Vs06;
        char c3;
        C2258Vs0 c2258Vs07;
        Object[] objArr3;
        C2258Vs0 c2258Vs08;
        Object[] objArr4;
        C8871yd1 c8871yd1;
        long[] jArr3;
        HashMap hashMap;
        C7562tO2 c7562tO2;
        C2258Vs0 c2258Vs09;
        Object[] objArr5;
        int i3;
        long[] jArr4;
        HashMap hashMap2;
        C7562tO2 c7562tO22;
        int i4;
        int i5;
        int i6;
        int i7;
        long j;
        C2258Vs0 c2258Vs010;
        Object[] objArr6;
        char c4;
        Object e2;
        char c5;
        HashMap hashMap3;
        long[] jArr5;
        Object[] objArr7;
        long[] jArr6;
        HashMap hashMap4;
        Object[] objArr8;
        int i8;
        int i9;
        int i10;
        long j2;
        int i11;
        char c6;
        HashMap hashMap5 = this.l;
        boolean z2 = set instanceof ZN1;
        C7562tO2 c7562tO23 = C7562tO2.d0;
        C2199Vd1 c2199Vd1 = this.h;
        char c7 = 7;
        C2258Vs0 c2258Vs011 = this.k;
        C2258Vs0 c2258Vs012 = this.e;
        C1056Kd1 c1056Kd1 = this.g;
        if (z2) {
            C1056Kd1 c1056Kd12 = ((ZN1) set).N;
            Object[] objArr9 = c1056Kd12.b;
            long[] jArr7 = c1056Kd12.a;
            int length = jArr7.length - 2;
            if (length >= 0) {
                C2258Vs0 c2258Vs013 = c2258Vs011;
                int i12 = 0;
                z = false;
                while (true) {
                    long j3 = jArr7[i12];
                    if ((((~j3) << c7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i13 = 8 - ((~(i12 - length)) >>> 31);
                        int i14 = 0;
                        while (i14 < i13) {
                            if ((j3 & 255) < 128) {
                                Object obj3 = objArr9[(i12 << 3) + i14];
                                if (obj3 instanceof T92) {
                                    jArr4 = jArr7;
                                } else {
                                    jArr4 = jArr7;
                                }
                                C2258Vs0 c2258Vs014 = c2258Vs013;
                                if (!((C0640Gd1) c2258Vs014.O).b(obj3) || (e2 = ((C0640Gd1) c2258Vs014.O).e(obj3)) == null) {
                                    hashMap2 = hashMap5;
                                    objArr6 = objArr9;
                                    c7562tO22 = c7562tO23;
                                    i4 = length;
                                    i5 = i12;
                                    c2258Vs010 = c2258Vs014;
                                    i6 = i13;
                                    i7 = i14;
                                    j = j3;
                                } else {
                                    objArr6 = objArr9;
                                    if (e2 instanceof C1056Kd1) {
                                        C1056Kd1 c1056Kd13 = (C1056Kd1) e2;
                                        Object[] objArr10 = c1056Kd13.b;
                                        long[] jArr8 = c1056Kd13.a;
                                        c7562tO22 = c7562tO23;
                                        int length2 = jArr8.length - 2;
                                        if (length2 >= 0) {
                                            i4 = length;
                                            i5 = i12;
                                            int i15 = 0;
                                            while (true) {
                                                long j4 = jArr8[i15];
                                                c2258Vs010 = c2258Vs014;
                                                i6 = i13;
                                                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i16 = 8 - ((~(i15 - length2)) >>> 31);
                                                    int i17 = 0;
                                                    while (i17 < i16) {
                                                        if ((j4 & 255) < 128) {
                                                            jArr6 = jArr8;
                                                            C2840aX c2840aX = (C2840aX) objArr10[(i15 << 3) + i17];
                                                            objArr8 = objArr10;
                                                            Object obj4 = hashMap5.get(c2840aX);
                                                            i10 = i14;
                                                            InterfaceC4486h52 interfaceC4486h52 = c2840aX.P;
                                                            j2 = j3;
                                                            if (interfaceC4486h52 == null) {
                                                                interfaceC4486h52 = c7562tO22;
                                                            }
                                                            if (interfaceC4486h52.f(c2840aX.i().f, obj4)) {
                                                                hashMap4 = hashMap5;
                                                                i8 = i16;
                                                                i9 = i17;
                                                                c2199Vd1.c(c2840aX);
                                                            } else {
                                                                Object e3 = ((C0640Gd1) c2258Vs012.O).e(c2840aX);
                                                                if (e3 != null) {
                                                                    if (e3 instanceof C1056Kd1) {
                                                                        C1056Kd1 c1056Kd14 = (C1056Kd1) e3;
                                                                        Object[] objArr11 = c1056Kd14.b;
                                                                        long[] jArr9 = c1056Kd14.a;
                                                                        int length3 = jArr9.length - 2;
                                                                        if (length3 >= 0) {
                                                                            int i18 = i16;
                                                                            i9 = i17;
                                                                            int i19 = 0;
                                                                            while (true) {
                                                                                long j5 = jArr9[i19];
                                                                                long[] jArr10 = jArr9;
                                                                                hashMap4 = hashMap5;
                                                                                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                                    int i20 = 8 - ((~(i19 - length3)) >>> 31);
                                                                                    int i21 = 0;
                                                                                    while (i21 < i20) {
                                                                                        if ((j5 & 255) < 128) {
                                                                                            i11 = i18;
                                                                                            c1056Kd1.a(objArr11[(i19 << 3) + i21]);
                                                                                            c6 = '\b';
                                                                                            z = true;
                                                                                        } else {
                                                                                            i11 = i18;
                                                                                            c6 = '\b';
                                                                                        }
                                                                                        j5 >>= c6;
                                                                                        i21++;
                                                                                        i18 = i11;
                                                                                    }
                                                                                    i8 = i18;
                                                                                    if (i20 != 8) {
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    i8 = i18;
                                                                                }
                                                                                if (i19 == length3) {
                                                                                    break;
                                                                                }
                                                                                i19++;
                                                                                hashMap5 = hashMap4;
                                                                                jArr9 = jArr10;
                                                                                i18 = i8;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        hashMap4 = hashMap5;
                                                                        i8 = i16;
                                                                        i9 = i17;
                                                                        c1056Kd1.a(e3);
                                                                        z = true;
                                                                    }
                                                                }
                                                                hashMap4 = hashMap5;
                                                                i8 = i16;
                                                                i9 = i17;
                                                            }
                                                        } else {
                                                            jArr6 = jArr8;
                                                            hashMap4 = hashMap5;
                                                            objArr8 = objArr10;
                                                            i8 = i16;
                                                            i9 = i17;
                                                            i10 = i14;
                                                            j2 = j3;
                                                        }
                                                        j4 >>= 8;
                                                        i17 = i9 + 1;
                                                        objArr10 = objArr8;
                                                        jArr8 = jArr6;
                                                        i14 = i10;
                                                        j3 = j2;
                                                        hashMap5 = hashMap4;
                                                        i16 = i8;
                                                    }
                                                    jArr5 = jArr8;
                                                    hashMap3 = hashMap5;
                                                    objArr7 = objArr10;
                                                    i7 = i14;
                                                    j = j3;
                                                    if (i16 != 8) {
                                                        break;
                                                    }
                                                } else {
                                                    jArr5 = jArr8;
                                                    hashMap3 = hashMap5;
                                                    objArr7 = objArr10;
                                                    i7 = i14;
                                                    j = j3;
                                                }
                                                if (i15 == length2) {
                                                    break;
                                                }
                                                i15++;
                                                i13 = i6;
                                                c2258Vs014 = c2258Vs010;
                                                objArr10 = objArr7;
                                                jArr8 = jArr5;
                                                i14 = i7;
                                                j3 = j;
                                                hashMap5 = hashMap3;
                                            }
                                        } else {
                                            hashMap3 = hashMap5;
                                            i4 = length;
                                            i5 = i12;
                                            c2258Vs010 = c2258Vs014;
                                            i6 = i13;
                                            i7 = i14;
                                            j = j3;
                                        }
                                        hashMap2 = hashMap3;
                                    } else {
                                        c7562tO22 = c7562tO23;
                                        i4 = length;
                                        i5 = i12;
                                        c2258Vs010 = c2258Vs014;
                                        i6 = i13;
                                        i7 = i14;
                                        j = j3;
                                        C2840aX c2840aX2 = (C2840aX) e2;
                                        hashMap2 = hashMap5;
                                        Object obj5 = hashMap2.get(c2840aX2);
                                        InterfaceC4486h52 interfaceC4486h522 = c2840aX2.P;
                                        if (interfaceC4486h522 == null) {
                                            interfaceC4486h522 = c7562tO22;
                                        }
                                        if (interfaceC4486h522.f(c2840aX2.i().f, obj5)) {
                                            c2199Vd1.c(c2840aX2);
                                        } else {
                                            Object e4 = ((C0640Gd1) c2258Vs012.O).e(c2840aX2);
                                            if (e4 != null) {
                                                if (e4 instanceof C1056Kd1) {
                                                    C1056Kd1 c1056Kd15 = (C1056Kd1) e4;
                                                    Object[] objArr12 = c1056Kd15.b;
                                                    long[] jArr11 = c1056Kd15.a;
                                                    int length4 = jArr11.length - 2;
                                                    if (length4 >= 0) {
                                                        int i22 = 0;
                                                        while (true) {
                                                            long j6 = jArr11[i22];
                                                            if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                int i23 = 8 - ((~(i22 - length4)) >>> 31);
                                                                for (int i24 = 0; i24 < i23; i24++) {
                                                                    if ((j6 & 255) < 128) {
                                                                        c1056Kd1.a(objArr12[(i22 << 3) + i24]);
                                                                        c5 = '\b';
                                                                        z = true;
                                                                    } else {
                                                                        c5 = '\b';
                                                                    }
                                                                    j6 >>= c5;
                                                                }
                                                                if (i23 != 8) {
                                                                    break;
                                                                }
                                                            }
                                                            if (i22 == length4) {
                                                                break;
                                                            }
                                                            i22++;
                                                        }
                                                    }
                                                } else {
                                                    c1056Kd1.a(e4);
                                                    z = true;
                                                }
                                            }
                                        }
                                    }
                                }
                                Object e5 = ((C0640Gd1) c2258Vs012.O).e(obj3);
                                if (e5 != null) {
                                    if (e5 instanceof C1056Kd1) {
                                        C1056Kd1 c1056Kd16 = (C1056Kd1) e5;
                                        Object[] objArr13 = c1056Kd16.b;
                                        long[] jArr12 = c1056Kd16.a;
                                        int length5 = jArr12.length - 2;
                                        if (length5 >= 0) {
                                            int i25 = 0;
                                            while (true) {
                                                long j7 = jArr12[i25];
                                                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i26 = 8 - ((~(i25 - length5)) >>> 31);
                                                    for (int i27 = 0; i27 < i26; i27++) {
                                                        if ((j7 & 255) < 128) {
                                                            c1056Kd1.a(objArr13[(i25 << 3) + i27]);
                                                            c4 = '\b';
                                                            z = true;
                                                        } else {
                                                            c4 = '\b';
                                                        }
                                                        j7 >>= c4;
                                                    }
                                                    if (i26 != 8) {
                                                        break;
                                                    }
                                                }
                                                if (i25 == length5) {
                                                    break;
                                                }
                                                i25++;
                                            }
                                        }
                                    } else {
                                        c1056Kd1.a(e5);
                                        z = true;
                                    }
                                }
                                j3 = j >> 8;
                                i14 = i7 + 1;
                                length = i4;
                                hashMap5 = hashMap2;
                                objArr9 = objArr6;
                                jArr7 = jArr4;
                                c7562tO23 = c7562tO22;
                                i12 = i5;
                                i13 = i6;
                                c2258Vs013 = c2258Vs010;
                            } else {
                                jArr4 = jArr7;
                            }
                            hashMap2 = hashMap5;
                            c7562tO22 = c7562tO23;
                            i4 = length;
                            i5 = i12;
                            i6 = i13;
                            i7 = i14;
                            j = j3;
                            c2258Vs010 = c2258Vs013;
                            objArr6 = objArr9;
                            j3 = j >> 8;
                            i14 = i7 + 1;
                            length = i4;
                            hashMap5 = hashMap2;
                            objArr9 = objArr6;
                            jArr7 = jArr4;
                            c7562tO23 = c7562tO22;
                            i12 = i5;
                            i13 = i6;
                            c2258Vs013 = c2258Vs010;
                        }
                        jArr3 = jArr7;
                        hashMap = hashMap5;
                        c7562tO2 = c7562tO23;
                        int i28 = length;
                        int i29 = i12;
                        c2258Vs09 = c2258Vs013;
                        objArr5 = objArr9;
                        if (i13 != 8) {
                            break;
                        }
                        length = i28;
                        i3 = i29;
                    } else {
                        jArr3 = jArr7;
                        hashMap = hashMap5;
                        c7562tO2 = c7562tO23;
                        c2258Vs09 = c2258Vs013;
                        objArr5 = objArr9;
                        i3 = i12;
                    }
                    if (i3 == length) {
                        break;
                    }
                    i12 = i3 + 1;
                    hashMap5 = hashMap;
                    objArr9 = objArr5;
                    jArr7 = jArr3;
                    c7562tO23 = c7562tO2;
                    c2258Vs013 = c2258Vs09;
                    c7 = 7;
                }
            } else {
                z = false;
            }
        } else {
            C2258Vs0 c2258Vs015 = c2258Vs011;
            Iterator it3 = set.iterator();
            z = false;
            while (it3.hasNext()) {
                Object next = it3.next();
                if (!(next instanceof T92) || ((T92) next).c(2)) {
                    C2258Vs0 c2258Vs016 = c2258Vs015;
                    if (!((C0640Gd1) c2258Vs016.O).b(next) || (e = ((C0640Gd1) c2258Vs016.O).e(next)) == null) {
                        it = it3;
                        obj = next;
                        c2258Vs0 = c2258Vs016;
                        c2258Vs02 = c2258Vs012;
                    } else if (e instanceof C1056Kd1) {
                        C1056Kd1 c1056Kd17 = (C1056Kd1) e;
                        Object[] objArr14 = c1056Kd17.b;
                        long[] jArr13 = c1056Kd17.a;
                        int length6 = jArr13.length - 2;
                        if (length6 >= 0) {
                            int i30 = 0;
                            while (true) {
                                long j8 = jArr13[i30];
                                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i31 = 8 - ((~(i30 - length6)) >>> 31);
                                    int i32 = 0;
                                    while (i32 < i31) {
                                        if ((j8 & 255) < 128) {
                                            C2840aX c2840aX3 = (C2840aX) objArr14[(i30 << 3) + i32];
                                            it2 = it3;
                                            Object obj6 = hashMap5.get(c2840aX3);
                                            c2258Vs04 = c2258Vs016;
                                            InterfaceC4486h52 interfaceC4486h523 = c2840aX3.P;
                                            jArr2 = jArr13;
                                            if (interfaceC4486h523 == null) {
                                                interfaceC4486h523 = c7562tO23;
                                            }
                                            if (interfaceC4486h523.f(c2840aX3.i().f, obj6)) {
                                                obj2 = next;
                                                c2258Vs05 = c2258Vs012;
                                                objArr2 = objArr14;
                                                i2 = length6;
                                                c2199Vd1.c(c2840aX3);
                                            } else {
                                                Object e6 = ((C0640Gd1) c2258Vs012.O).e(c2840aX3);
                                                if (e6 != null) {
                                                    if (e6 instanceof C1056Kd1) {
                                                        C1056Kd1 c1056Kd18 = (C1056Kd1) e6;
                                                        Object[] objArr15 = c1056Kd18.b;
                                                        long[] jArr14 = c1056Kd18.a;
                                                        int length7 = jArr14.length - 2;
                                                        if (length7 >= 0) {
                                                            objArr2 = objArr14;
                                                            i2 = length6;
                                                            int i33 = 0;
                                                            while (true) {
                                                                long j9 = jArr14[i33];
                                                                long[] jArr15 = jArr14;
                                                                obj2 = next;
                                                                if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                    int i34 = 8 - ((~(i33 - length7)) >>> 31);
                                                                    int i35 = 0;
                                                                    while (i35 < i34) {
                                                                        if ((j9 & 255) < 128) {
                                                                            c2258Vs06 = c2258Vs012;
                                                                            c1056Kd1.a(objArr15[(i33 << 3) + i35]);
                                                                            c3 = '\b';
                                                                            z = true;
                                                                        } else {
                                                                            c2258Vs06 = c2258Vs012;
                                                                            c3 = '\b';
                                                                        }
                                                                        j9 >>= c3;
                                                                        i35++;
                                                                        c2258Vs012 = c2258Vs06;
                                                                    }
                                                                    c2258Vs05 = c2258Vs012;
                                                                    if (i34 != 8) {
                                                                        break;
                                                                    }
                                                                } else {
                                                                    c2258Vs05 = c2258Vs012;
                                                                }
                                                                if (i33 == length7) {
                                                                    break;
                                                                }
                                                                i33++;
                                                                next = obj2;
                                                                jArr14 = jArr15;
                                                                c2258Vs012 = c2258Vs05;
                                                            }
                                                        }
                                                    } else {
                                                        obj2 = next;
                                                        c2258Vs05 = c2258Vs012;
                                                        objArr2 = objArr14;
                                                        i2 = length6;
                                                        c1056Kd1.a(e6);
                                                        z = true;
                                                    }
                                                }
                                                obj2 = next;
                                            }
                                            j8 >>= 8;
                                            i32++;
                                            it3 = it2;
                                            c2258Vs016 = c2258Vs04;
                                            jArr13 = jArr2;
                                            objArr14 = objArr2;
                                            length6 = i2;
                                            next = obj2;
                                            c2258Vs012 = c2258Vs05;
                                        } else {
                                            it2 = it3;
                                            obj2 = next;
                                            c2258Vs04 = c2258Vs016;
                                            jArr2 = jArr13;
                                        }
                                        c2258Vs05 = c2258Vs012;
                                        objArr2 = objArr14;
                                        i2 = length6;
                                        j8 >>= 8;
                                        i32++;
                                        it3 = it2;
                                        c2258Vs016 = c2258Vs04;
                                        jArr13 = jArr2;
                                        objArr14 = objArr2;
                                        length6 = i2;
                                        next = obj2;
                                        c2258Vs012 = c2258Vs05;
                                    }
                                    it = it3;
                                    obj = next;
                                    c2258Vs0 = c2258Vs016;
                                    jArr = jArr13;
                                    c2258Vs03 = c2258Vs012;
                                    objArr = objArr14;
                                    int i36 = length6;
                                    if (i31 != 8) {
                                        break;
                                    }
                                    length6 = i36;
                                } else {
                                    it = it3;
                                    obj = next;
                                    c2258Vs0 = c2258Vs016;
                                    jArr = jArr13;
                                    c2258Vs03 = c2258Vs012;
                                    objArr = objArr14;
                                }
                                if (i30 == length6) {
                                    break;
                                }
                                i30++;
                                it3 = it;
                                c2258Vs016 = c2258Vs0;
                                jArr13 = jArr;
                                objArr14 = objArr;
                                next = obj;
                                c2258Vs012 = c2258Vs03;
                            }
                        } else {
                            it = it3;
                            obj = next;
                            c2258Vs0 = c2258Vs016;
                            c2258Vs03 = c2258Vs012;
                        }
                        c2258Vs02 = c2258Vs03;
                    } else {
                        it = it3;
                        obj = next;
                        c2258Vs0 = c2258Vs016;
                        C2258Vs0 c2258Vs017 = c2258Vs012;
                        C2840aX c2840aX4 = (C2840aX) e;
                        Object obj7 = hashMap5.get(c2840aX4);
                        InterfaceC4486h52 interfaceC4486h524 = c2840aX4.P;
                        if (interfaceC4486h524 == null) {
                            interfaceC4486h524 = c7562tO23;
                        }
                        if (interfaceC4486h524.f(c2840aX4.i().f, obj7)) {
                            c2258Vs02 = c2258Vs017;
                            c2199Vd1.c(c2840aX4);
                        } else {
                            c2258Vs02 = c2258Vs017;
                            Object e7 = ((C0640Gd1) c2258Vs02.O).e(c2840aX4);
                            if (e7 != null) {
                                if (e7 instanceof C1056Kd1) {
                                    C1056Kd1 c1056Kd19 = (C1056Kd1) e7;
                                    Object[] objArr16 = c1056Kd19.b;
                                    long[] jArr16 = c1056Kd19.a;
                                    int length8 = jArr16.length - 2;
                                    if (length8 >= 0) {
                                        int i37 = 0;
                                        while (true) {
                                            long j10 = jArr16[i37];
                                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                int i38 = 8 - ((~(i37 - length8)) >>> 31);
                                                for (int i39 = 0; i39 < i38; i39++) {
                                                    if ((j10 & 255) < 128) {
                                                        c1056Kd1.a(objArr16[(i37 << 3) + i39]);
                                                        c2 = '\b';
                                                        z = true;
                                                    } else {
                                                        c2 = '\b';
                                                    }
                                                    j10 >>= c2;
                                                }
                                                if (i38 != 8) {
                                                    break;
                                                }
                                            }
                                            if (i37 == length8) {
                                                break;
                                            }
                                            i37++;
                                        }
                                    }
                                } else {
                                    c1056Kd1.a(e7);
                                    z = true;
                                }
                            }
                        }
                    }
                    Object e8 = ((C0640Gd1) c2258Vs02.O).e(obj);
                    if (e8 != null) {
                        if (e8 instanceof C1056Kd1) {
                            C1056Kd1 c1056Kd110 = (C1056Kd1) e8;
                            Object[] objArr17 = c1056Kd110.b;
                            long[] jArr17 = c1056Kd110.a;
                            int length9 = jArr17.length - 2;
                            if (length9 >= 0) {
                                while (true) {
                                    long j11 = jArr17[i];
                                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i40 = 8 - ((~(i - length9)) >>> 31);
                                        for (int i41 = 0; i41 < i40; i41++) {
                                            if ((j11 & 255) < 128) {
                                                c1056Kd1.a(objArr17[(i << 3) + i41]);
                                                c = '\b';
                                                z = true;
                                            } else {
                                                c = '\b';
                                            }
                                            j11 >>= c;
                                        }
                                        if (i40 != 8) {
                                            break;
                                        }
                                    }
                                    i = i != length9 ? i + 1 : 0;
                                }
                            }
                        } else {
                            c1056Kd1.a(e8);
                            z = true;
                        }
                    }
                } else {
                    it = it3;
                    c2258Vs02 = c2258Vs012;
                    c2258Vs0 = c2258Vs015;
                }
                c2258Vs012 = c2258Vs02;
                c2258Vs015 = c2258Vs0;
                it3 = it;
            }
        }
        C2258Vs0 c2258Vs018 = c2258Vs012;
        if (c2199Vd1.m()) {
            int i42 = c2199Vd1.P;
            if (i42 > 0) {
                Object[] objArr18 = c2199Vd1.N;
                int i43 = 0;
                while (true) {
                    C2840aX c2840aX5 = (C2840aX) objArr18[i43];
                    int d = AbstractC2731a52.k().d();
                    Object e9 = ((C0640Gd1) c2258Vs018.O).e(c2840aX5);
                    if (e9 != null) {
                        boolean z3 = e9 instanceof C1056Kd1;
                        C0640Gd1 c0640Gd1 = this.f;
                        if (z3) {
                            C1056Kd1 c1056Kd111 = (C1056Kd1) e9;
                            Object[] objArr19 = c1056Kd111.b;
                            long[] jArr18 = c1056Kd111.a;
                            int length10 = jArr18.length - 2;
                            if (length10 >= 0) {
                                int i44 = 0;
                                while (true) {
                                    long j12 = jArr18[i44];
                                    int i45 = i44;
                                    if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i46 = 8 - ((~(i45 - length10)) >>> 31);
                                        int i47 = 0;
                                        while (i47 < i46) {
                                            if ((j12 & 255) < 128) {
                                                c2258Vs08 = c2258Vs018;
                                                Object obj8 = objArr19[(i45 << 3) + i47];
                                                C8871yd1 c8871yd12 = (C8871yd1) c0640Gd1.e(obj8);
                                                objArr4 = objArr18;
                                                if (c8871yd12 == null) {
                                                    c8871yd1 = new C8871yd1();
                                                    c0640Gd1.i(obj8, c8871yd1);
                                                } else {
                                                    c8871yd1 = c8871yd12;
                                                }
                                                c(c2840aX5, d, obj8, c8871yd1);
                                            } else {
                                                c2258Vs08 = c2258Vs018;
                                                objArr4 = objArr18;
                                            }
                                            j12 >>= 8;
                                            i47++;
                                            objArr18 = objArr4;
                                            c2258Vs018 = c2258Vs08;
                                        }
                                        c2258Vs07 = c2258Vs018;
                                        objArr3 = objArr18;
                                        if (i46 != 8) {
                                            break;
                                        }
                                    } else {
                                        c2258Vs07 = c2258Vs018;
                                        objArr3 = objArr18;
                                    }
                                    if (i45 == length10) {
                                        break;
                                    }
                                    i44 = i45 + 1;
                                    objArr18 = objArr3;
                                    c2258Vs018 = c2258Vs07;
                                }
                            } else {
                                c2258Vs07 = c2258Vs018;
                                objArr3 = objArr18;
                            }
                        } else {
                            c2258Vs07 = c2258Vs018;
                            objArr3 = objArr18;
                            C8871yd1 c8871yd13 = (C8871yd1) c0640Gd1.e(e9);
                            if (c8871yd13 == null) {
                                c8871yd13 = new C8871yd1();
                                c0640Gd1.i(e9, c8871yd13);
                            }
                            c(c2840aX5, d, e9, c8871yd13);
                        }
                    } else {
                        c2258Vs07 = c2258Vs018;
                        objArr3 = objArr18;
                    }
                    i43++;
                    if (i43 >= i42) {
                        break;
                    }
                    objArr18 = objArr3;
                    c2258Vs018 = c2258Vs07;
                }
            }
            c2199Vd1.h();
        }
        return z;
    }

    public final void c(Object obj, int i, Object obj2, C8871yd1 c8871yd1) {
        int i2;
        if (this.j > 0) {
            return;
        }
        int b = c8871yd1.b(obj);
        if (b < 0) {
            b = ~b;
            i2 = -1;
        } else {
            i2 = c8871yd1.c[b];
        }
        c8871yd1.b[b] = obj;
        c8871yd1.c[b] = i;
        if ((obj instanceof C2840aX) && i2 != i) {
            YW i3 = ((C2840aX) obj).i();
            this.l.put(obj, i3.f);
            C8871yd1 c8871yd12 = i3.e;
            C2258Vs0 c2258Vs0 = this.k;
            c2258Vs0.z(obj);
            Object[] objArr = c8871yd12.b;
            long[] jArr = c8871yd12.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i4 = 0;
                while (true) {
                    long j = jArr[i4];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        for (int i6 = 0; i6 < i5; i6++) {
                            if ((j & 255) < 128) {
                                S92 s92 = (S92) objArr[(i4 << 3) + i6];
                                if (s92 instanceof T92) {
                                    ((T92) s92).g(2);
                                }
                                c2258Vs0.m(s92, obj);
                            }
                            j >>= 8;
                        }
                        if (i5 != 8) {
                            break;
                        }
                    }
                    if (i4 == length) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
        }
        if (i2 == -1) {
            if (obj instanceof T92) {
                ((T92) obj).g(2);
            }
            this.e.m(obj, obj2);
        }
    }

    public final void d(Object obj, Object obj2) {
        C2258Vs0 c2258Vs0 = this.e;
        c2258Vs0.y(obj2, obj);
        if (!(obj2 instanceof C2840aX) || ((C0640Gd1) c2258Vs0.O).b(obj2)) {
            return;
        }
        this.k.z(obj2);
        this.l.remove(obj2);
    }

    public final void e() {
        long[] jArr;
        int i;
        long[] jArr2;
        int i2;
        int i3;
        char c;
        long j;
        int i4;
        int i5;
        int i6;
        C0640Gd1 c0640Gd1 = this.f;
        long[] jArr3 = c0640Gd1.a;
        int length = jArr3.length - 2;
        if (length < 0) {
            return;
        }
        int i7 = 0;
        while (true) {
            long j2 = jArr3[i7];
            char c2 = 7;
            long j3 = -9187201950435737472L;
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i8 = 8;
                int i9 = 8 - ((~(i7 - length)) >>> 31);
                int i10 = 0;
                while (i10 < i9) {
                    if ((j2 & 255) < 128) {
                        int i11 = (i7 << 3) + i10;
                        Object obj = c0640Gd1.b[i11];
                        C8871yd1 c8871yd1 = (C8871yd1) c0640Gd1.c[i11];
                        Boolean valueOf = Boolean.valueOf(!((InterfaceC2659Zo1) obj).C());
                        if (valueOf.booleanValue()) {
                            Object[] objArr = c8871yd1.b;
                            int[] iArr = c8871yd1.c;
                            long[] jArr4 = c8871yd1.a;
                            int length2 = jArr4.length - 2;
                            jArr2 = jArr3;
                            i2 = length;
                            if (length2 >= 0) {
                                int i12 = 0;
                                while (true) {
                                    long j4 = jArr4[i12];
                                    long[] jArr5 = jArr4;
                                    i4 = i10;
                                    c = 7;
                                    j = -9187201950435737472L;
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i13 = 8 - ((~(i12 - length2)) >>> 31);
                                        int i14 = 0;
                                        while (i14 < i13) {
                                            if ((j4 & 255) < 128) {
                                                int i15 = (i12 << 3) + i14;
                                                i6 = i7;
                                                Object obj2 = objArr[i15];
                                                int i16 = iArr[i15];
                                                d(obj, obj2);
                                            } else {
                                                i6 = i7;
                                            }
                                            j4 >>= 8;
                                            i14++;
                                            i7 = i6;
                                        }
                                        i3 = i7;
                                        if (i13 != 8) {
                                            break;
                                        }
                                    } else {
                                        i3 = i7;
                                    }
                                    if (i12 == length2) {
                                        break;
                                    }
                                    i12++;
                                    i10 = i4;
                                    jArr4 = jArr5;
                                    i7 = i3;
                                }
                            } else {
                                i3 = i7;
                                c = c2;
                                i4 = i10;
                                j = -9187201950435737472L;
                            }
                        } else {
                            jArr2 = jArr3;
                            i2 = length;
                            i3 = i7;
                            c = c2;
                            j = j3;
                            i4 = i10;
                        }
                        if (valueOf.booleanValue()) {
                            c0640Gd1.h(i11);
                        }
                        i5 = 8;
                    } else {
                        jArr2 = jArr3;
                        i2 = length;
                        i3 = i7;
                        c = c2;
                        j = j3;
                        i4 = i10;
                        i5 = i8;
                    }
                    j2 >>= i5;
                    i10 = i4 + 1;
                    i8 = i5;
                    j3 = j;
                    c2 = c;
                    jArr3 = jArr2;
                    length = i2;
                    i7 = i3;
                }
                jArr = jArr3;
                int i17 = length;
                int i18 = i7;
                if (i9 != i8) {
                    return;
                }
                length = i17;
                i = i18;
            } else {
                jArr = jArr3;
                i = i7;
            }
            if (i == length) {
                return;
            }
            i7 = i + 1;
            jArr3 = jArr;
        }
    }
}
