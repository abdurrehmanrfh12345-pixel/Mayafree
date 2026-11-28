package defpackage;

import java.util.Map;

/* renamed from: vM0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8052vM0 extends AbstractC8693xv1 implements InterfaceC2503Yb1, K61 {
    public boolean S;
    public boolean T;
    public boolean U;
    public final C8302wM0 V = new C8302wM0(this, 0);
    public C8621xd1 W;
    public C8621xd1 X;

    public static void L0(AbstractC8883yg1 abstractC8883yg1) {
        VD0 vd0;
        AbstractC8883yg1 abstractC8883yg12 = abstractC8883yg1.a0;
        UD0 ud0 = abstractC8883yg12 != null ? abstractC8883yg12.Y : null;
        UD0 ud02 = abstractC8883yg1.Y;
        if (!TX2.b(ud0, ud02)) {
            ud02.k0.r.h0.g();
            return;
        }
        T8 m = ud02.k0.r.m();
        if (m == null || (vd0 = ((C2765aE0) m).h0) == null) {
            return;
        }
        vd0.g();
    }

    @Override // defpackage.K61
    public final J61 D0(int i, int i2, Map map, InterfaceC0543Ff0 interfaceC0543Ff0) {
        if ((i & (-16777216)) == 0 && ((-16777216) & i2) == 0) {
            return new C1797Rh(i, i2, map, interfaceC0543Ff0, this, 1);
        }
        EX2.e("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }

    public abstract AbstractC8052vM0 E0();

    public abstract GD0 F0();

    public abstract boolean G0();

    public abstract UD0 H0();

    public abstract J61 I0();

    public abstract AbstractC8052vM0 J0();

    public abstract long K0();

    public abstract void M0();

    @Override // defpackage.InterfaceC2503Yb1
    public final void Q(boolean z) {
        this.S = z;
    }

    @Override // defpackage.AbstractC8693xv1
    public final int j0(C0683Go0 c0683Go0) {
        int t0;
        if (G0() && (t0 = t0(c0683Go0)) != Integer.MIN_VALUE) {
            return t0 + ((int) (this.R & 4294967295L));
        }
        return Integer.MIN_VALUE;
    }

    public abstract int t0(C0683Go0 c0683Go0);

    @Override // defpackage.InterfaceC5459kz0
    public boolean u() {
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x02c6, code lost:
    
        r12 = r3[r11];
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x02c8, code lost:
    
        if (r12 == null) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x02ca, code lost:
    
        r13 = r12.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x02d0, code lost:
    
        r13 = r13 * (-862048943);
        r13 = r13 ^ (r13 << 16);
        r15 = r1.b(r13 >>> 7);
        r24 = r8;
        r7 = r13 & 127;
        r13 = r15 >> 3;
        r29 = (r15 & 7) << 3;
        r36 = r2;
        r39 = r3;
        r2 = (r0[r13] & (~(255 << r29))) | (r7 << r29);
        r0[r13] = r2;
        r0[(((r15 - 7) & r10) + (r10 & 7)) >> 3] = r2;
        r6[r15] = r12;
        r24[r15] = r4[r11];
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0310, code lost:
    
        r11 = r11 + 1;
        r8 = r24;
        r2 = r36;
        r3 = r39;
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x02cf, code lost:
    
        r13 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x030a, code lost:
    
        r36 = r2;
        r39 = r3;
        r24 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x011e, code lost:
    
        r49 = r0;
        r1 = r2;
        r37 = r3;
        r42 = r7;
        r14 = r10;
        r47 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0462, code lost:
    
        if (r9 == null) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0464, code lost:
    
        r10 = r9.W;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0466, code lost:
    
        if (r10 == null) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x046c, code lost:
    
        if (r10.c(null) < 0) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x046f, code lost:
    
        r9 = r9.J0();
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0473, code lost:
    
        if (r9 != null) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f1, code lost:
    
        r36 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ff, code lost:
    
        if (((r5 & ((~r5) << 6)) & (-9187201950435737472L)) == 0) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0101, code lost:
    
        r4 = r2.b(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0107, code lost:
    
        if (r2.f != 0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x011c, code lost:
    
        if (((r2.a[r4 >> 3] >> ((r4 & 7) << 3)) & 255) != 254) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x012a, code lost:
    
        r4 = r2.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x012e, code lost:
    
        if (r4 <= 8) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0140, code lost:
    
        if (java.lang.Long.compareUnsigned(r2.e * 32, r4 * 25) > 0) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0142, code lost:
    
        r4 = r2.a;
        r5 = r2.d;
        r6 = r2.b;
        r13 = r2.c;
        defpackage.VN1.a(r4, r5);
        r37 = r3;
        r3 = -1;
        r15 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0151, code lost:
    
        if (r15 == r5) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0153, code lost:
    
        r24 = r15 >> 3;
        r29 = (r15 & 7) << 3;
        r39 = (r4[r24] >> r29) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0165, code lost:
    
        if (r39 != 128) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0173, code lost:
    
        if (r39 == 254) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0178, code lost:
    
        r36 = r6[r15];
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x017a, code lost:
    
        if (r36 == null) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x017c, code lost:
    
        r36 = r36.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0183, code lost:
    
        r36 = r36 * (-862048943);
        r14 = (r36 ^ (r36 << 16)) >>> 7;
        r40 = r2.b(r14);
        r14 = r14 & r5;
        r42 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01a6, code lost:
    
        if ((((r40 - r14) & r5) / 8) != (((r15 - r14) & r5) / 8)) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01d5, code lost:
    
        r49 = r0;
        r14 = r10;
        r47 = r11;
        r0 = r40 >> 3;
        r10 = r4[r0];
        r1 = (r40 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01ec, code lost:
    
        if (((r10 >> r1) & 255) != 128) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01ee, code lost:
    
        r41 = r2;
        r4[r0] = ((~(255 << r1)) & r10) | ((r36 & 127) << r1);
        r4[r24] = (r4[r24] & (~(255 << r29))) | (128 << r29);
        r6[r40] = r6[r15];
        r6[r15] = null;
        r13[r40] = r13[r15];
        r13[r15] = 0.0f;
        r51 = r8;
        r2 = r13;
        r3 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0254, code lost:
    
        r4[r4.length - 1] = (r4[0] & 72057594037927935L) | Long.MIN_VALUE;
        r15 = r15 + 1;
        r13 = r2;
        r10 = r14;
        r2 = r41;
        r7 = r42;
        r11 = r47;
        r0 = r49;
        r8 = r51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x021e, code lost:
    
        r41 = r2;
        r51 = r8;
        r2 = r13;
        r4[r0] = ((r36 & 127) << r1) | (r10 & (~(255 << r1)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0232, code lost:
    
        if (r3 != (-1)) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0234, code lost:
    
        r3 = defpackage.VN1.b(r4, r15 + 1, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x023a, code lost:
    
        r6[r3] = r6[r40];
        r6[r40] = r6[r15];
        r6[r15] = r6[r3];
        r2[r3] = r2[r40];
        r2[r40] = r2[r15];
        r2[r15] = r2[r3];
        r15 = r15 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01a8, code lost:
    
        r4[r24] = (r4[r24] & (~(255 << r29))) | ((r36 & 127) << r29);
        r4[r4.length - 1] = (r4[0] & 72057594037927935L) | Long.MIN_VALUE;
        r15 = r15 + 1;
        r10 = r10;
        r7 = r42;
        r11 = r11;
        r0 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0181, code lost:
    
        r36 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0175, code lost:
    
        r15 = r15 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0167, code lost:
    
        r53 = r15;
        r15 = r15 + 1;
        r3 = r53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0270, code lost:
    
        r49 = r0;
        r1 = r2;
        r42 = r7;
        r51 = r8;
        r14 = r10;
        r47 = r11;
        r1.f = defpackage.VN1.c(r1.d) - r1.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x031a, code lost:
    
        r4 = r1.b(r51);
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x031e, code lost:
    
        r1.e++;
        r0 = r1.f;
        r2 = r1.a;
        r3 = r4 >> 3;
        r5 = r2[r3];
        r7 = (r4 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0339, code lost:
    
        if (((r5 >> r7) & 255) != 128) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x033c, code lost:
    
        r32 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x033e, code lost:
    
        r1.f = r0 - r32;
        r0 = r1.d;
        r5 = (r5 & (~(255 << r7))) | (r49 << r7);
        r2[r3] = r5;
        r2[(((r4 - 7) & r0) + (r0 & 7)) >> 3] = r5;
        r0 = ~r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x028a, code lost:
    
        r49 = r0;
        r1 = r2;
        r37 = r3;
        r42 = r7;
        r51 = r8;
        r14 = r10;
        r47 = r11;
        r7 = 0;
        r0 = defpackage.VN1.d(r1.d);
        r2 = r1.a;
        r3 = r1.b;
        r4 = r1.c;
        r5 = r1.d;
        r1.d(r0);
        r0 = r1.a;
        r6 = r1.b;
        r8 = r1.c;
        r10 = r1.d;
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x02b1, code lost:
    
        if (r11 >= r5) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x02c4, code lost:
    
        if (((r2[r11 >> 3] >> ((r11 & 7) << 3)) & 255) >= 128) goto L80;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x0(C9193zv1 c9193zv1) {
        C8621xd1 c8621xd1;
        C8621xd1 c8621xd12;
        C2914ap1 snapshotObserver;
        Object[] objArr;
        float[] fArr;
        long[] jArr;
        C8621xd1 c8621xd13;
        C8621xd1 c8621xd14;
        Object[] objArr2;
        float[] fArr2;
        long[] jArr2;
        int i;
        int i2;
        long j;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if (!this.U && c9193zv1.N.e() != null) {
            C8621xd1 c8621xd15 = this.X;
            if (c8621xd15 == null) {
                c8621xd15 = new C8621xd1();
                this.X = c8621xd15;
            }
            C8621xd1 c8621xd16 = this.W;
            if (c8621xd16 == null) {
                c8621xd16 = new C8621xd1();
                this.W = c8621xd16;
            }
            Object[] objArr3 = c8621xd16.b;
            float[] fArr3 = c8621xd16.c;
            long[] jArr3 = c8621xd16.a;
            int length = jArr3.length - 2;
            char c = 7;
            long j2 = -9187201950435737472L;
            int i8 = 8;
            if (length >= 0) {
                int i9 = 0;
                while (true) {
                    long j3 = jArr3[i9];
                    if ((((~j3) << c) & j3 & j2) != j2) {
                        int i10 = 8 - ((~(i9 - length)) >>> 31);
                        int i11 = 0;
                        while (i11 < i10) {
                            if ((j3 & 255) < 128) {
                                int i12 = (i9 << 3) + i11;
                                Object obj = objArr3[i12];
                                float f = fArr3[i12];
                                int hashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                                int i13 = hashCode ^ (hashCode << 16);
                                int i14 = i13 >>> 7;
                                int i15 = i13 & 127;
                                objArr2 = objArr3;
                                int i16 = c8621xd15.d;
                                int i17 = i14 & i16;
                                fArr2 = fArr3;
                                int i18 = 0;
                                while (true) {
                                    long[] jArr4 = c8621xd15.a;
                                    int i19 = i17 >> 3;
                                    jArr2 = jArr3;
                                    int i20 = (i17 & 7) << 3;
                                    int i21 = 1;
                                    long j4 = (jArr4[i19] >>> i20) | ((jArr4[i19 + 1] << (64 - i20)) & ((-i20) >> 63));
                                    long j5 = i15;
                                    i3 = i10;
                                    i4 = i11;
                                    long j6 = j4 ^ (j5 * 72340172838076673L);
                                    long j7 = (j6 - 72340172838076673L) & (~j6) & (-9187201950435737472L);
                                    while (true) {
                                        if (j7 == 0) {
                                            break;
                                        }
                                        int numberOfTrailingZeros = (i17 + (Long.numberOfTrailingZeros(j7) >> 3)) & i16;
                                        int i22 = i15;
                                        if (TX2.b(c8621xd15.b[numberOfTrailingZeros], obj)) {
                                            c8621xd13 = c8621xd15;
                                            c8621xd14 = c8621xd16;
                                            i = length;
                                            i5 = i9;
                                            j = j3;
                                            i7 = numberOfTrailingZeros;
                                            break;
                                        }
                                        j7 &= j7 - 1;
                                        i15 = i22;
                                    }
                                    i18 += 8;
                                    i17 = (i17 + i18) & i16;
                                    c8621xd15 = c8621xd15;
                                    i10 = i3;
                                    jArr3 = jArr2;
                                    i15 = i6;
                                    i11 = i4;
                                }
                                if (i7 < 0) {
                                    i7 = ~i7;
                                }
                                c8621xd13.b[i7] = obj;
                                c8621xd13.c[i7] = f;
                                i2 = 8;
                            } else {
                                c8621xd13 = c8621xd15;
                                c8621xd14 = c8621xd16;
                                objArr2 = objArr3;
                                fArr2 = fArr3;
                                jArr2 = jArr3;
                                i = length;
                                i2 = i8;
                                j = j3;
                                i3 = i10;
                                i4 = i11;
                                i5 = i9;
                            }
                            j3 = j >> i2;
                            i8 = i2;
                            i9 = i5;
                            objArr3 = objArr2;
                            fArr3 = fArr2;
                            i10 = i3;
                            jArr3 = jArr2;
                            c8621xd16 = c8621xd14;
                            length = i;
                            i11 = i4 + 1;
                            c8621xd15 = c8621xd13;
                        }
                        c8621xd1 = c8621xd15;
                        c8621xd12 = c8621xd16;
                        objArr = objArr3;
                        fArr = fArr3;
                        jArr = jArr3;
                        int i23 = length;
                        int i24 = i9;
                        if (i10 != i8) {
                            break;
                        }
                        i9 = i24;
                        length = i23;
                    } else {
                        c8621xd1 = c8621xd15;
                        c8621xd12 = c8621xd16;
                        objArr = objArr3;
                        fArr = fArr3;
                        jArr = jArr3;
                    }
                    if (i9 == length) {
                        break;
                    }
                    i9++;
                    c8621xd15 = c8621xd1;
                    objArr3 = objArr;
                    fArr3 = fArr;
                    jArr3 = jArr;
                    c8621xd16 = c8621xd12;
                    i8 = 8;
                    c = 7;
                    j2 = -9187201950435737472L;
                }
            } else {
                c8621xd1 = c8621xd15;
                c8621xd12 = c8621xd16;
            }
            c8621xd12.a();
            InterfaceC1723Qo1 interfaceC1723Qo1 = H0().V;
            if (interfaceC1723Qo1 != null && (snapshotObserver = ((C4105fa) interfaceC1723Qo1).getSnapshotObserver()) != null) {
                snapshotObserver.a(c9193zv1, YG0.Y, new B80(16, c9193zv1, this));
            }
            C8621xd1 c8621xd17 = c8621xd12;
            Object[] objArr4 = c8621xd17.b;
            long[] jArr5 = c8621xd17.a;
            int length2 = jArr5.length - 2;
            if (length2 >= 0) {
                int i25 = 0;
                while (true) {
                    long j8 = jArr5[i25];
                    if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i26 = 8 - ((~(i25 - length2)) >>> 31);
                        long j9 = j8;
                        for (int i27 = 0; i27 < i26; i27++) {
                            if ((j9 & 255) < 128) {
                                AbstractC8232w42.l(objArr4[(i25 << 3) + i27]);
                                if (c8621xd1.c(null) < 0) {
                                    AbstractC8052vM0 J0 = J0();
                                }
                            }
                            j9 >>= 8;
                        }
                        if (i26 != 8) {
                            break;
                        }
                    }
                    if (i25 == length2) {
                        break;
                    } else {
                        i25++;
                    }
                }
            }
            c8621xd1.a();
        }
    }
}
