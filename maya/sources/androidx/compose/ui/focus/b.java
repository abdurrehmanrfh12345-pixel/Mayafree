package androidx.compose.ui.focus;

import android.view.KeyEvent;
import defpackage.A1;
import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.AbstractC4508hB0;
import defpackage.AbstractC4793iJ2;
import defpackage.AbstractC5321kQ2;
import defpackage.AbstractC6103nY2;
import defpackage.AbstractC8195vw;
import defpackage.AbstractC9091zW;
import defpackage.C0531Fc0;
import defpackage.C1051Kc0;
import defpackage.C1155Lc0;
import defpackage.C1466Oc0;
import defpackage.C1882Sc0;
import defpackage.C2199Vd1;
import defpackage.C2852aa;
import defpackage.C3309cP;
import defpackage.C4862ib;
import defpackage.C8121vd1;
import defpackage.C8630xf2;
import defpackage.C8866yc0;
import defpackage.DB0;
import defpackage.EX2;
import defpackage.HD0;
import defpackage.InterfaceC0216Cb1;
import defpackage.InterfaceC0439Ef0;
import defpackage.InterfaceC0543Ff0;
import defpackage.InterfaceC0843Ic0;
import defpackage.InterfaceC0959Jf0;
import defpackage.InterfaceC8341wW;
import defpackage.NQ2;
import defpackage.PQ2;
import defpackage.T9;
import defpackage.TX2;
import defpackage.U9;
import defpackage.UD0;
import defpackage.V6;
import defpackage.V9;
import defpackage.W9;
import defpackage.WF1;
import defpackage.WO2;
import defpackage.XO;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class b implements InterfaceC0843Ic0 {
    public final InterfaceC0959Jf0 a;
    public final InterfaceC0543Ff0 b;
    public final InterfaceC0439Ef0 c;
    public final InterfaceC0439Ef0 d;
    public final InterfaceC0439Ef0 e;
    public final C0531Fc0 g;
    public C8121vd1 j;
    public final C1882Sc0 f = new AbstractC0112Bb1();
    public final C4862ib h = new C4862ib(4);
    public final InterfaceC0216Cb1 i = new FocusPropertiesElement(new C1155Lc0()).k(new AbstractC0840Ib1() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$2
        public final boolean equals(Object obj) {
            return obj == this;
        }

        public final int hashCode() {
            return b.this.f.hashCode();
        }

        @Override // defpackage.AbstractC0840Ib1
        public final AbstractC0112Bb1 m() {
            return b.this.f;
        }

        @Override // defpackage.AbstractC0840Ib1
        public final /* bridge */ /* synthetic */ void n(AbstractC0112Bb1 abstractC0112Bb1) {
        }
    });

    /* JADX WARN: Type inference failed for: r10v1, types: [Bb1, Sc0] */
    public b(U9 u9, V9 v9, U9 u92, T9 t9, T9 t92, W9 w9) {
        this.a = v9;
        this.b = u92;
        this.c = t9;
        this.d = t92;
        this.e = w9;
        this.g = new C0531Fc0(u9, new T9(0, this, b.class, "invalidateOwnerFocusState", "invalidateOwnerFocusState()V", 0, 4));
    }

    public final boolean a(int i, boolean z, boolean z2) {
        boolean b;
        int C;
        C4862ib c4862ib = this.h;
        C3309cP c3309cP = C3309cP.q0;
        try {
            if (c4862ib.O) {
                C4862ib.c(c4862ib);
            }
            c4862ib.O = true;
            ((C2199Vd1) c4862ib.Q).c(c3309cP);
            C1882Sc0 c1882Sc0 = this.f;
            if (!z && ((C = AbstractC8195vw.C(NQ2.e(c1882Sc0, i))) == 1 || C == 2 || C == 3)) {
                b = false;
                if (b && z2) {
                    this.c.a();
                }
                return b;
            }
            b = NQ2.b(c1882Sc0, z, true);
            if (b) {
                this.c.a();
            }
            return b;
        } finally {
            C4862ib.d(c4862ib);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x038c, code lost:
    
        if (r7 == null) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x00a0, code lost:
    
        if (((((~r10) << 6) & r10) & (-9187201950435737472L)) == 0) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x00a2, code lost:
    
        r2 = r6.b(r7);
        r4 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x00aa, code lost:
    
        if (r6.e != 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x00bd, code lost:
    
        if (((r6.a[r2 >> 3] >> ((r2 & 7) << r8)) & 255) != 254) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x00c3, code lost:
    
        r2 = r6.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x00c7, code lost:
    
        if (r2 <= 8) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x00d7, code lost:
    
        if (java.lang.Long.compareUnsigned(r6.d * 32, r2 * 25) > 0) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:375:0x00d9, code lost:
    
        r2 = r6.a;
        r3 = r6.c;
        r9 = r6.b;
        defpackage.VN1.a(r2, r3);
        r10 = 0;
        r11 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x00e4, code lost:
    
        if (r10 == r3) goto L447;
     */
    /* JADX WARN: Code restructure failed: missing block: B:377:0x00e6, code lost:
    
        r15 = r10 >> 3;
        r20 = (r10 & 7) << 3;
        r16 = (r2[r15] >> r20) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x00f6, code lost:
    
        if (r16 != r4) goto L448;
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x0104, code lost:
    
        if (r16 == 254) goto L449;
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x0109, code lost:
    
        r14 = java.lang.Long.hashCode(r9[r10]) * (-862048943);
        r14 = (r14 ^ (r14 << 16)) >>> 7;
        r17 = r6.b(r14);
        r14 = r14 & r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x0130, code lost:
    
        if ((((r17 - r14) & r3) / 8) != (((r10 - r14) & r3) / 8)) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x0132, code lost:
    
        r2[r15] = ((r16 & 127) << r20) | (r2[r15] & (~(255 << r20)));
        r2[r2.length - 1] = (r2[0] & 72057594037927935L) | Long.MIN_VALUE;
        r10 = r10 + 1;
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:386:0x0155, code lost:
    
        r4 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:389:0x0159, code lost:
    
        r35 = r9;
        r4 = r17 >> 3;
        r8 = r2[r4];
        r5 = (r17 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:390:0x016f, code lost:
    
        if (((r8 >> r5) & 255) != 128) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x0171, code lost:
    
        r2[r4] = ((~(255 << r5)) & r8) | ((r16 & 127) << r5);
        r2[r15] = (r2[r15] & (~(255 << r20))) | (128 << r20);
        r35[r17] = r35[r10];
        r35[r10] = 0;
        r11 = r10;
        r36 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x01bc, code lost:
    
        r2[r2.length - 1] = (r2[0] & 72057594037927935L) | Long.MIN_VALUE;
        r10 = r10 + 1;
        r9 = r35;
        r12 = r36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:393:0x0196, code lost:
    
        r36 = r12;
        r2[r4] = ((r16 & 127) << r5) | (r8 & (~(255 << r5)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:394:0x01a6, code lost:
    
        if (r11 != (-1)) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:395:0x01a8, code lost:
    
        r11 = defpackage.VN1.b(r2, r10 + 1, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:396:0x01ae, code lost:
    
        r35[r11] = r35[r17];
        r35[r17] = r35[r10];
        r35[r10] = r35[r11];
        r10 = r10 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:398:0x0106, code lost:
    
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:401:0x00f8, code lost:
    
        r11 = r10;
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:404:0x01d2, code lost:
    
        r36 = r12;
        r6.e = defpackage.VN1.c(r6.c) - r6.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:405:0x0253, code lost:
    
        r5 = r6.b(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:406:0x025a, code lost:
    
        r6.d++;
        r0 = r6.e;
        r1 = r6.a;
        r2 = r5 >> 3;
        r3 = r1[r2];
        r7 = (r5 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:407:0x0275, code lost:
    
        if (((r3 >> r7) & 255) != 128) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:408:0x0277, code lost:
    
        r8 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:409:0x027a, code lost:
    
        r6.e = r0 - r8;
        r0 = r6.c;
        r3 = (r3 & (~(255 << r7))) | (r36 << r7);
        r1[r2] = r3;
        r1[(((r5 - 7) & r0) + (r0 & 7)) >> 3] = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:410:0x0279, code lost:
    
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:411:0x01e1, code lost:
    
        r36 = r12;
        r0 = defpackage.VN1.d(r6.c);
        r1 = r6.a;
        r2 = r6.b;
        r3 = r6.c;
        r6.c(r0);
        r0 = r6.a;
        r4 = r6.b;
        r5 = r6.c;
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:412:0x01f9, code lost:
    
        if (r8 >= r3) goto L456;
     */
    /* JADX WARN: Code restructure failed: missing block: B:414:0x020b, code lost:
    
        if (((r1[r8 >> 3] >> ((r8 & 7) << 3)) & 255) >= 128) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:415:0x020d, code lost:
    
        r9 = r2[r8];
        r11 = java.lang.Long.hashCode(r9) * (-862048943);
        r11 = r11 ^ (r11 << 16);
        r12 = r6.b(r11 >>> 7);
        r14 = r11 & 127;
        r11 = r12 >> 3;
        r13 = (r12 & 7) << 3;
        r20 = r1;
        r21 = r2;
        r1 = (r0[r11] & (~(255 << r13))) | (r14 << r13);
        r0[r11] = r1;
        r0[(((r12 - 7) & r5) + (r5 & 7)) >> 3] = r1;
        r4[r12] = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:417:0x024c, code lost:
    
        r8 = r8 + 1;
        r1 = r20;
        r2 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:418:0x0248, code lost:
    
        r20 = r1;
        r21 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:421:0x00bf, code lost:
    
        r36 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:422:0x0259, code lost:
    
        r5 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:443:0x031d, code lost:
    
        if (((r8 & ((~r8) << 6)) & (-9187201950435737472L)) == 0) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:446:0x031f, code lost:
    
        r12 = -1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x063b A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0648  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x04bd  */
    /* JADX WARN: Type inference failed for: r0v106 */
    /* JADX WARN: Type inference failed for: r0v107 */
    /* JADX WARN: Type inference failed for: r0v20, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r0v21, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v46, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r0v47, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r2v42, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r2v48, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v50, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v59, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r2v84 */
    /* JADX WARN: Type inference failed for: r2v85 */
    /* JADX WARN: Type inference failed for: r2v86 */
    /* JADX WARN: Type inference failed for: r2v87 */
    /* JADX WARN: Type inference failed for: r2v88 */
    /* JADX WARN: Type inference failed for: r2v89 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v39, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r8v92 */
    /* JADX WARN: Type inference failed for: r8v93 */
    /* JADX WARN: Type inference failed for: r8v94 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(KeyEvent keyEvent, InterfaceC0439Ef0 interfaceC0439Ef0) {
        b bVar;
        int i;
        C1882Sc0 a;
        AbstractC0112Bb1 abstractC0112Bb1;
        AbstractC9091zW abstractC9091zW;
        AbstractC0112Bb1 abstractC0112Bb12;
        XO xo;
        AbstractC9091zW abstractC9091zW2;
        XO xo2;
        KeyEvent keyEvent2;
        int size;
        XO xo3;
        long j;
        int i2;
        if (!(!this.g.a())) {
            throw new IllegalStateException("Dispatching key event while focus system is invalidated.".toString());
        }
        long k = AbstractC4508hB0.k(keyEvent);
        int l = AbstractC4508hB0.l(keyEvent);
        int i3 = 3;
        if (AbstractC6103nY2.a(l, 2)) {
            C8121vd1 c8121vd1 = this.j;
            if (c8121vd1 == null) {
                c8121vd1 = new C8121vd1(3);
                this.j = c8121vd1;
            }
            C8121vd1 c8121vd12 = c8121vd1;
            int hashCode = Long.hashCode(k) * (-862048943);
            int i4 = hashCode ^ (hashCode << 16);
            int i5 = i4 >>> 7;
            int i6 = i4 & 127;
            int i7 = c8121vd12.c;
            int i8 = i5 & i7;
            int i9 = 0;
            loop0: while (true) {
                long[] jArr = c8121vd12.a;
                int i10 = i8 >> 3;
                int i11 = (i8 & 7) << 3;
                long j2 = (jArr[i10] >>> i11) | ((jArr[i10 + 1] << (64 - i11)) & ((-i11) >> 63));
                long j3 = i6;
                j = k;
                long j4 = j2 ^ (j3 * 72340172838076673L);
                long j5 = (j4 - 72340172838076673L) & (~j4) & (-9187201950435737472L);
                while (true) {
                    if (j5 == 0) {
                        break;
                    }
                    i2 = (i8 + (Long.numberOfTrailingZeros(j5) >> i3)) & i7;
                    if (c8121vd12.b[i2] == j) {
                        break loop0;
                    }
                    j5 &= j5 - 1;
                }
                i9 += 8;
                i8 = (i8 + i9) & i7;
                k = j;
                i3 = 3;
            }
            c8121vd12.b[i2] = j;
        } else if (AbstractC6103nY2.a(l, 1)) {
            bVar = this;
            C8121vd1 c8121vd13 = bVar.j;
            if (c8121vd13 == null || !c8121vd13.a(k)) {
                return false;
            }
            C8121vd1 c8121vd14 = bVar.j;
            if (c8121vd14 != null) {
                int hashCode2 = Long.hashCode(k) * (-862048943);
                int i12 = hashCode2 ^ (hashCode2 << 16);
                int i13 = i12 & 127;
                int i14 = c8121vd14.c;
                int i15 = (i12 >>> 7) & i14;
                int i16 = 0;
                loop23: while (true) {
                    long[] jArr2 = c8121vd14.a;
                    int i17 = i15 >> 3;
                    int i18 = (i15 & 7) << 3;
                    long j6 = ((jArr2[i17 + 1] << (64 - i18)) & ((-i18) >> 63)) | (jArr2[i17] >>> i18);
                    long j7 = (i13 * 72340172838076673L) ^ j6;
                    long j8 = (~j7) & (j7 - 72340172838076673L) & (-9187201950435737472L);
                    while (true) {
                        if (j8 == 0) {
                            break;
                        }
                        i = ((Long.numberOfTrailingZeros(j8) >> 3) + i15) & i14;
                        if (c8121vd14.b[i] == k) {
                            break loop23;
                        }
                        j8 &= j8 - 1;
                    }
                    i16 += 8;
                    i15 = (i15 + i16) & i14;
                }
                if (i >= 0) {
                    c8121vd14.d--;
                    long[] jArr3 = c8121vd14.a;
                    int i19 = c8121vd14.c;
                    int i20 = i >> 3;
                    int i21 = (i & 7) << 3;
                    long j9 = (jArr3[i20] & (~(255 << i21))) | (254 << i21);
                    jArr3[i20] = j9;
                    jArr3[(((i - 7) & i19) + (i19 & 7)) >> 3] = j9;
                }
            }
            C1882Sc0 c1882Sc0 = bVar.f;
            a = PQ2.a(c1882Sc0);
            if (a != null) {
                AbstractC0112Bb1 abstractC0112Bb13 = a.N;
                if (!abstractC0112Bb13.Z) {
                    EX2.e("visitLocalDescendants called on an unattached node");
                    throw null;
                }
                if ((abstractC0112Bb13.Q & 9216) != 0) {
                    abstractC0112Bb12 = null;
                    for (AbstractC0112Bb1 abstractC0112Bb14 = abstractC0112Bb13.S; abstractC0112Bb14 != null; abstractC0112Bb14 = abstractC0112Bb14.S) {
                        int i22 = abstractC0112Bb14.P;
                        if ((i22 & 9216) != 0) {
                            if ((i22 & 1024) != 0) {
                                break;
                            }
                            abstractC0112Bb12 = abstractC0112Bb14;
                        }
                    }
                } else {
                    abstractC0112Bb12 = null;
                }
            }
            if (a != null) {
                AbstractC0112Bb1 abstractC0112Bb15 = a.N;
                if (!abstractC0112Bb15.Z) {
                    throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                }
                UD0 g = AbstractC4793iJ2.g(a);
                loop13: while (true) {
                    if (g == null) {
                        abstractC9091zW2 = 0;
                        break;
                    }
                    if ((((AbstractC0112Bb1) g.j0.f).Q & 8192) != 0) {
                        while (abstractC0112Bb15 != null) {
                            if ((abstractC0112Bb15.P & 8192) != 0) {
                                C2199Vd1 c2199Vd1 = null;
                                abstractC9091zW2 = abstractC0112Bb15;
                                while (abstractC9091zW2 != 0) {
                                    if (abstractC9091zW2 instanceof DB0) {
                                        break loop13;
                                    }
                                    if ((abstractC9091zW2.P & 8192) != 0 && (abstractC9091zW2 instanceof AbstractC9091zW)) {
                                        C2199Vd1 c2199Vd12 = c2199Vd1;
                                        AbstractC0112Bb1 abstractC0112Bb16 = abstractC9091zW2;
                                        int i23 = 0;
                                        for (AbstractC0112Bb1 abstractC0112Bb17 = abstractC9091zW2.b0; abstractC0112Bb17 != null; abstractC0112Bb17 = abstractC0112Bb17.S) {
                                            if ((abstractC0112Bb17.P & 8192) != 0) {
                                                i23++;
                                                if (i23 == 1) {
                                                    abstractC0112Bb16 = abstractC0112Bb17;
                                                } else {
                                                    if (c2199Vd12 == null) {
                                                        c2199Vd12 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                                    }
                                                    if (abstractC0112Bb16 != null) {
                                                        c2199Vd12.c(abstractC0112Bb16);
                                                        abstractC0112Bb16 = null;
                                                    }
                                                    c2199Vd12.c(abstractC0112Bb17);
                                                }
                                            }
                                        }
                                        if (i23 == 1) {
                                            abstractC9091zW2 = abstractC0112Bb16;
                                            c2199Vd1 = c2199Vd12;
                                        } else {
                                            c2199Vd1 = c2199Vd12;
                                        }
                                    }
                                    abstractC9091zW2 = AbstractC4793iJ2.b(c2199Vd1);
                                }
                            }
                            abstractC0112Bb15 = abstractC0112Bb15.R;
                        }
                    }
                    g = g.s();
                    abstractC0112Bb15 = (g == null || (xo2 = g.j0) == null) ? null : (C8630xf2) xo2.e;
                }
                InterfaceC8341wW interfaceC8341wW = (DB0) abstractC9091zW2;
                if (interfaceC8341wW != null) {
                    abstractC0112Bb12 = ((AbstractC0112Bb1) interfaceC8341wW).N;
                    if (abstractC0112Bb12 != null) {
                        return false;
                    }
                    AbstractC0112Bb1 abstractC0112Bb18 = abstractC0112Bb12.N;
                    if (!abstractC0112Bb18.Z) {
                        throw new IllegalStateException("visitAncestors called on an unattached node".toString());
                    }
                    AbstractC0112Bb1 abstractC0112Bb19 = abstractC0112Bb18.R;
                    UD0 g2 = AbstractC4793iJ2.g(abstractC0112Bb12);
                    ArrayList arrayList = null;
                    while (g2 != null) {
                        if ((((AbstractC0112Bb1) g2.j0.f).Q & 8192) != 0) {
                            while (abstractC0112Bb19 != null) {
                                if ((abstractC0112Bb19.P & 8192) != 0) {
                                    AbstractC0112Bb1 abstractC0112Bb110 = abstractC0112Bb19;
                                    C2199Vd1 c2199Vd13 = null;
                                    while (abstractC0112Bb110 != null) {
                                        if (abstractC0112Bb110 instanceof DB0) {
                                            if (arrayList == null) {
                                                arrayList = new ArrayList();
                                            }
                                            arrayList.add(abstractC0112Bb110);
                                        } else if ((abstractC0112Bb110.P & 8192) != 0 && (abstractC0112Bb110 instanceof AbstractC9091zW)) {
                                            C2199Vd1 c2199Vd14 = c2199Vd13;
                                            AbstractC0112Bb1 abstractC0112Bb111 = abstractC0112Bb110;
                                            int i24 = 0;
                                            for (AbstractC0112Bb1 abstractC0112Bb112 = ((AbstractC9091zW) abstractC0112Bb110).b0; abstractC0112Bb112 != null; abstractC0112Bb112 = abstractC0112Bb112.S) {
                                                if ((abstractC0112Bb112.P & 8192) != 0) {
                                                    i24++;
                                                    if (i24 == 1) {
                                                        abstractC0112Bb111 = abstractC0112Bb112;
                                                    } else {
                                                        if (c2199Vd14 == null) {
                                                            c2199Vd14 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                                        }
                                                        if (abstractC0112Bb111 != null) {
                                                            c2199Vd14.c(abstractC0112Bb111);
                                                            abstractC0112Bb111 = null;
                                                        }
                                                        c2199Vd14.c(abstractC0112Bb112);
                                                    }
                                                }
                                            }
                                            if (i24 == 1) {
                                                abstractC0112Bb110 = abstractC0112Bb111;
                                                c2199Vd13 = c2199Vd14;
                                            } else {
                                                c2199Vd13 = c2199Vd14;
                                            }
                                        }
                                        abstractC0112Bb110 = AbstractC4793iJ2.b(c2199Vd13);
                                    }
                                }
                                abstractC0112Bb19 = abstractC0112Bb19.R;
                            }
                        }
                        g2 = g2.s();
                        abstractC0112Bb19 = (g2 == null || (xo3 = g2.j0) == null) ? null : (C8630xf2) xo3.e;
                    }
                    if (arrayList == null || arrayList.size() - 1 < 0) {
                        keyEvent2 = keyEvent;
                    } else {
                        while (true) {
                            int i25 = size - 1;
                            keyEvent2 = keyEvent;
                            if (((DB0) arrayList.get(size)).m(keyEvent2)) {
                                return true;
                            }
                            if (i25 < 0) {
                                break;
                            }
                            size = i25;
                        }
                    }
                    AbstractC9091zW abstractC9091zW3 = abstractC0112Bb12.N;
                    ?? r2 = 0;
                    while (abstractC9091zW3 != 0) {
                        if (abstractC9091zW3 instanceof DB0) {
                            if (((DB0) abstractC9091zW3).m(keyEvent2)) {
                                return true;
                            }
                        } else if ((abstractC9091zW3.P & 8192) != 0 && (abstractC9091zW3 instanceof AbstractC9091zW)) {
                            AbstractC0112Bb1 abstractC0112Bb113 = abstractC9091zW3.b0;
                            int i26 = 0;
                            abstractC9091zW3 = abstractC9091zW3;
                            r2 = r2;
                            while (abstractC0112Bb113 != null) {
                                if ((abstractC0112Bb113.P & 8192) != 0) {
                                    i26++;
                                    r2 = r2;
                                    if (i26 == 1) {
                                        abstractC9091zW3 = abstractC0112Bb113;
                                    } else {
                                        if (r2 == 0) {
                                            r2 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                        }
                                        if (abstractC9091zW3 != 0) {
                                            r2.c(abstractC9091zW3);
                                            abstractC9091zW3 = 0;
                                        }
                                        r2.c(abstractC0112Bb113);
                                    }
                                }
                                abstractC0112Bb113 = abstractC0112Bb113.S;
                                abstractC9091zW3 = abstractC9091zW3;
                                r2 = r2;
                            }
                            if (i26 == 1) {
                            }
                        }
                        abstractC9091zW3 = AbstractC4793iJ2.b(r2);
                    }
                    if (((Boolean) interfaceC0439Ef0.a()).booleanValue()) {
                        return true;
                    }
                    boolean z = true;
                    AbstractC9091zW abstractC9091zW4 = abstractC0112Bb12.N;
                    C2199Vd1 c2199Vd15 = null;
                    while (abstractC9091zW4 != 0) {
                        if (abstractC9091zW4 instanceof DB0) {
                            if (((DB0) abstractC9091zW4).W(keyEvent2)) {
                                return z;
                            }
                        } else if ((abstractC9091zW4.P & 8192) != 0 && (abstractC9091zW4 instanceof AbstractC9091zW)) {
                            AbstractC0112Bb1 abstractC0112Bb114 = abstractC9091zW4.b0;
                            ?? r8 = c2199Vd15;
                            int i27 = 0;
                            abstractC9091zW4 = abstractC9091zW4;
                            while (abstractC0112Bb114 != null) {
                                if ((abstractC0112Bb114.P & 8192) != 0) {
                                    i27++;
                                    r8 = r8;
                                    if (i27 == 1) {
                                        abstractC9091zW4 = abstractC0112Bb114;
                                    } else {
                                        if (r8 == 0) {
                                            r8 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                        }
                                        if (abstractC9091zW4 != 0) {
                                            r8.c(abstractC9091zW4);
                                            abstractC9091zW4 = 0;
                                        }
                                        r8.c(abstractC0112Bb114);
                                    }
                                }
                                abstractC0112Bb114 = abstractC0112Bb114.S;
                                abstractC9091zW4 = abstractC9091zW4;
                                r8 = r8;
                            }
                            z = true;
                            if (i27 == 1) {
                                c2199Vd15 = r8;
                            } else {
                                c2199Vd15 = r8;
                            }
                        }
                        abstractC9091zW4 = AbstractC4793iJ2.b(c2199Vd15);
                        z = true;
                    }
                    if (arrayList == null) {
                        return false;
                    }
                    int size2 = arrayList.size();
                    for (int i28 = 0; i28 < size2; i28++) {
                        if (((DB0) arrayList.get(i28)).W(keyEvent2)) {
                            return true;
                        }
                    }
                    return false;
                }
            }
            abstractC0112Bb1 = c1882Sc0.N;
            if (abstractC0112Bb1.Z) {
                throw new IllegalStateException("visitAncestors called on an unattached node".toString());
            }
            AbstractC0112Bb1 abstractC0112Bb115 = abstractC0112Bb1.R;
            UD0 g3 = AbstractC4793iJ2.g(c1882Sc0);
            loop17: while (true) {
                if (g3 == null) {
                    abstractC9091zW = 0;
                    break;
                }
                if ((((AbstractC0112Bb1) g3.j0.f).Q & 8192) != 0) {
                    while (abstractC0112Bb115 != null) {
                        if ((abstractC0112Bb115.P & 8192) != 0) {
                            abstractC9091zW = abstractC0112Bb115;
                            C2199Vd1 c2199Vd16 = null;
                            while (abstractC9091zW != 0) {
                                if (abstractC9091zW instanceof DB0) {
                                    break loop17;
                                }
                                if ((abstractC9091zW.P & 8192) != 0 && (abstractC9091zW instanceof AbstractC9091zW)) {
                                    C2199Vd1 c2199Vd17 = c2199Vd16;
                                    AbstractC0112Bb1 abstractC0112Bb116 = abstractC9091zW;
                                    int i29 = 0;
                                    for (AbstractC0112Bb1 abstractC0112Bb117 = abstractC9091zW.b0; abstractC0112Bb117 != null; abstractC0112Bb117 = abstractC0112Bb117.S) {
                                        if ((abstractC0112Bb117.P & 8192) != 0) {
                                            i29++;
                                            if (i29 == 1) {
                                                abstractC0112Bb116 = abstractC0112Bb117;
                                            } else {
                                                if (c2199Vd17 == null) {
                                                    c2199Vd17 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                                }
                                                if (abstractC0112Bb116 != null) {
                                                    c2199Vd17.c(abstractC0112Bb116);
                                                    abstractC0112Bb116 = null;
                                                }
                                                c2199Vd17.c(abstractC0112Bb117);
                                            }
                                        }
                                    }
                                    if (i29 == 1) {
                                        abstractC9091zW = abstractC0112Bb116;
                                        c2199Vd16 = c2199Vd17;
                                    } else {
                                        c2199Vd16 = c2199Vd17;
                                    }
                                }
                                abstractC9091zW = AbstractC4793iJ2.b(c2199Vd16);
                            }
                        }
                        abstractC0112Bb115 = abstractC0112Bb115.R;
                    }
                }
                g3 = g3.s();
                abstractC0112Bb115 = (g3 == null || (xo = g3.j0) == null) ? null : (C8630xf2) xo.e;
            }
            InterfaceC8341wW interfaceC8341wW2 = (DB0) abstractC9091zW;
            abstractC0112Bb12 = interfaceC8341wW2 != null ? ((AbstractC0112Bb1) interfaceC8341wW2).N : null;
            if (abstractC0112Bb12 != null) {
            }
        }
        bVar = this;
        C1882Sc0 c1882Sc02 = bVar.f;
        a = PQ2.a(c1882Sc02);
        if (a != null) {
        }
        if (a != null) {
        }
        abstractC0112Bb1 = c1882Sc02.N;
        if (abstractC0112Bb1.Z) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v5, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r6v9 */
    public final Boolean c(int i, WF1 wf1, InterfaceC0543Ff0 interfaceC0543Ff0) {
        C1882Sc0 c1882Sc0;
        C1882Sc0 c1882Sc02;
        XO xo;
        boolean a;
        C1466Oc0 c1466Oc0;
        C1466Oc0 c1466Oc02;
        C1882Sc0 c1882Sc03 = this.f;
        C1882Sc0 a2 = PQ2.a(c1882Sc03);
        int i2 = 4;
        InterfaceC0439Ef0 interfaceC0439Ef0 = this.e;
        if (a2 != null) {
            HD0 hd0 = (HD0) interfaceC0439Ef0.a();
            C1051Kc0 Q0 = a2.Q0();
            if (C8866yc0.a(i, 1)) {
                c1466Oc0 = Q0.b;
            } else if (C8866yc0.a(i, 2)) {
                c1466Oc0 = Q0.c;
            } else if (C8866yc0.a(i, 5)) {
                c1466Oc0 = Q0.d;
            } else if (C8866yc0.a(i, 6)) {
                c1466Oc0 = Q0.e;
            } else if (C8866yc0.a(i, 3)) {
                int ordinal = hd0.ordinal();
                if (ordinal == 0) {
                    c1466Oc02 = Q0.h;
                } else {
                    if (ordinal != 1) {
                        throw new RuntimeException();
                    }
                    c1466Oc02 = Q0.i;
                }
                if (c1466Oc02 == C1466Oc0.b) {
                    c1466Oc02 = null;
                }
                if (c1466Oc02 == null) {
                    c1466Oc0 = Q0.f;
                }
                c1466Oc0 = c1466Oc02;
            } else if (C8866yc0.a(i, 4)) {
                int ordinal2 = hd0.ordinal();
                if (ordinal2 == 0) {
                    c1466Oc02 = Q0.i;
                } else {
                    if (ordinal2 != 1) {
                        throw new RuntimeException();
                    }
                    c1466Oc02 = Q0.h;
                }
                if (c1466Oc02 == C1466Oc0.b) {
                    c1466Oc02 = null;
                }
                if (c1466Oc02 == null) {
                    c1466Oc0 = Q0.g;
                }
                c1466Oc0 = c1466Oc02;
            } else if (C8866yc0.a(i, 7)) {
                c1466Oc0 = (C1466Oc0) Q0.j.l(new C8866yc0(i));
            } else {
                if (!C8866yc0.a(i, 8)) {
                    throw new IllegalStateException("invalid FocusDirection".toString());
                }
                c1466Oc0 = (C1466Oc0) Q0.k.l(new C8866yc0(i));
            }
            if (TX2.b(c1466Oc0, C1466Oc0.c)) {
                return null;
            }
            c1882Sc0 = null;
            if (!TX2.b(c1466Oc0, C1466Oc0.b)) {
                return Boolean.valueOf(c1466Oc0.a(interfaceC0543Ff0));
            }
        } else {
            c1882Sc0 = null;
            a2 = null;
        }
        HD0 hd02 = (HD0) interfaceC0439Ef0.a();
        A1 a1 = new A1((Object) a2, (Object) this, interfaceC0543Ff0, 24);
        if (C8866yc0.a(i, 1) ? true : C8866yc0.a(i, 2)) {
            if (C8866yc0.a(i, 1)) {
                a = WO2.d(c1882Sc03, a1);
            } else {
                if (!C8866yc0.a(i, 2)) {
                    throw new IllegalStateException("This function should only be used for 1-D focus search".toString());
                }
                a = WO2.a(c1882Sc03, a1);
            }
            return Boolean.valueOf(a);
        }
        if (C8866yc0.a(i, 3) ? true : C8866yc0.a(i, 4) ? true : C8866yc0.a(i, 5) ? true : C8866yc0.a(i, 6)) {
            return AbstractC5321kQ2.l(i, a1, c1882Sc03, wf1);
        }
        if (C8866yc0.a(i, 7)) {
            int ordinal3 = hd02.ordinal();
            if (ordinal3 != 0) {
                if (ordinal3 != 1) {
                    throw new RuntimeException();
                }
                i2 = 3;
            }
            C1882Sc0 a3 = PQ2.a(c1882Sc03);
            return a3 != null ? AbstractC5321kQ2.l(i2, a1, a3, wf1) : c1882Sc0;
        }
        if (!C8866yc0.a(i, 8)) {
            throw new IllegalStateException(("Focus search invoked with invalid FocusDirection " + ((Object) C8866yc0.b(i))).toString());
        }
        C1882Sc0 a4 = PQ2.a(c1882Sc03);
        boolean z = false;
        if (a4 != null) {
            AbstractC0112Bb1 abstractC0112Bb1 = a4.N;
            if (!abstractC0112Bb1.Z) {
                throw new IllegalStateException("visitAncestors called on an unattached node".toString());
            }
            AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1.R;
            UD0 g = AbstractC4793iJ2.g(a4);
            loop0: while (g != null) {
                if ((((AbstractC0112Bb1) g.j0.f).Q & 1024) != 0) {
                    while (abstractC0112Bb12 != null) {
                        if ((abstractC0112Bb12.P & 1024) != 0) {
                            AbstractC0112Bb1 abstractC0112Bb13 = abstractC0112Bb12;
                            ?? r6 = c1882Sc0;
                            while (abstractC0112Bb13 != null) {
                                if (abstractC0112Bb13 instanceof C1882Sc0) {
                                    C1882Sc0 c1882Sc04 = (C1882Sc0) abstractC0112Bb13;
                                    if (c1882Sc04.Q0().a) {
                                        c1882Sc02 = c1882Sc04;
                                        break loop0;
                                    }
                                } else if ((abstractC0112Bb13.P & 1024) != 0 && (abstractC0112Bb13 instanceof AbstractC9091zW)) {
                                    AbstractC0112Bb1 abstractC0112Bb14 = ((AbstractC9091zW) abstractC0112Bb13).b0;
                                    int i3 = 0;
                                    r6 = r6;
                                    while (abstractC0112Bb14 != null) {
                                        if ((abstractC0112Bb14.P & 1024) != 0) {
                                            i3++;
                                            r6 = r6;
                                            if (i3 == 1) {
                                                abstractC0112Bb13 = abstractC0112Bb14;
                                            } else {
                                                if (r6 == 0) {
                                                    r6 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                                }
                                                if (abstractC0112Bb13 != null) {
                                                    r6.c(abstractC0112Bb13);
                                                    abstractC0112Bb13 = c1882Sc0;
                                                }
                                                r6.c(abstractC0112Bb14);
                                            }
                                        }
                                        abstractC0112Bb14 = abstractC0112Bb14.S;
                                        r6 = r6;
                                    }
                                    if (i3 == 1) {
                                    }
                                }
                                abstractC0112Bb13 = AbstractC4793iJ2.b(r6);
                            }
                        }
                        abstractC0112Bb12 = abstractC0112Bb12.R;
                    }
                }
                g = g.s();
                abstractC0112Bb12 = (g == null || (xo = g.j0) == null) ? c1882Sc0 : (C8630xf2) xo.e;
            }
        }
        c1882Sc02 = c1882Sc0;
        if (c1882Sc02 != null && !c1882Sc02.equals(c1882Sc03)) {
            z = ((Boolean) a1.l(c1882Sc02)).booleanValue();
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, UG1] */
    public final boolean d(int i) {
        ?? obj = new Object();
        obj.N = Boolean.FALSE;
        Boolean c = c(i, (WF1) this.d.a(), new V6(obj, i, 1));
        if (c == null || obj.N == null) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        if (c.equals(bool) && TX2.b(obj.N, bool)) {
            return true;
        }
        if (!(C8866yc0.a(i, 1) ? true : C8866yc0.a(i, 2))) {
            return ((Boolean) this.b.l(new C8866yc0(i))).booleanValue();
        }
        if (!a(i, false, false)) {
            return false;
        }
        Boolean c2 = c(i, null, new C2852aa(i, 3));
        return c2 != null ? c2.booleanValue() : false;
    }
}
