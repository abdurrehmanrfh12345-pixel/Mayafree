package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.List;

/* loaded from: classes.dex */
public abstract class UX2 {
    /* JADX WARN: Multi-variable type inference failed */
    public static CS a(CS cs, InterfaceC0959Jf0 interfaceC0959Jf0, Object obj) {
        if (interfaceC0959Jf0 instanceof AbstractC8163vo) {
            return ((AbstractC8163vo) interfaceC0959Jf0).r(cs, obj);
        }
        InterfaceC5580lT h = cs.h();
        return h == F30.N ? new C6459oz0(cs, interfaceC0959Jf0, obj) : new C6709pz0(cs, h, interfaceC0959Jf0, obj);
    }

    public static CS b(CS cs) {
        DS ds = cs instanceof DS ? (DS) cs : null;
        if (ds == null) {
            return cs;
        }
        CS cs2 = ds.P;
        if (cs2 != null) {
            return cs2;
        }
        ES es = (ES) ds.h().P(C7363sb1.f0);
        CS c6350oY = es != null ? new C6350oY((AbstractC5830mT) es, ds) : ds;
        ds.P = c6350oY;
        return c6350oY;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v40, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r1v41 */
    public static final J61 c(InterfaceC8053vM1 interfaceC8053vM1, int i, int i2, int i3, int i4, int i5, K61 k61, List list, AbstractC8693xv1[] abstractC8693xv1Arr, int i6, int i7, int[] iArr, int i8) {
        int[] iArr2;
        String str;
        float f;
        String str2;
        String str3;
        long j;
        long j2;
        int i9;
        int i10;
        int l;
        int i11;
        String str4;
        int i12;
        String str5;
        int i13;
        String str6;
        float f2;
        long j3;
        String str7;
        String str8;
        String str9;
        int i14;
        int i15;
        long j4;
        String str10;
        long j5;
        int i16;
        int i17;
        float f3;
        int i18;
        boolean z;
        int i19;
        boolean z2;
        int i20;
        long j6;
        int i21;
        int i22;
        ?? r1;
        int i23 = i3;
        List list2 = list;
        int i24 = i7;
        long j7 = i5;
        int i25 = i24 - i6;
        int[] iArr3 = new int[i25];
        int i26 = i6;
        float f4 = 0.0f;
        int i27 = 0;
        int i28 = 0;
        int i29 = 0;
        int i30 = 0;
        while (i26 < i24) {
            F61 f61 = (F61) list2.get(i26);
            float f5 = TX2.f(TX2.e(f61));
            if (f5 > 0.0f) {
                f4 += f5;
                i27++;
                j6 = j7;
                i21 = i25;
            } else {
                int i31 = i23 - i28;
                AbstractC8693xv1 abstractC8693xv1 = abstractC8693xv1Arr[i26];
                if (abstractC8693xv1 == null) {
                    i21 = i25;
                    if (i23 == Integer.MAX_VALUE) {
                        j6 = j7;
                        r1 = 0;
                        i22 = Reader.READ_DONE;
                    } else {
                        i22 = i31 < 0 ? 0 : i31;
                        j6 = j7;
                        r1 = 0;
                    }
                    abstractC8693xv1 = f61.b(interfaceC8053vM1.d(r1, i22, i4, r1));
                } else {
                    j6 = j7;
                    i21 = i25;
                }
                AbstractC8693xv1 abstractC8693xv12 = abstractC8693xv1;
                int h = interfaceC8053vM1.h(abstractC8693xv12);
                int e = interfaceC8053vM1.e(abstractC8693xv12);
                iArr3[i26 - i6] = h;
                int i32 = i31 - h;
                if (i32 < 0) {
                    i32 = 0;
                }
                i29 = Math.min(i5, i32);
                i28 += h + i29;
                int max = Math.max(i30, e);
                abstractC8693xv1Arr[i26] = abstractC8693xv12;
                i30 = max;
            }
            i26++;
            list2 = list;
            i25 = i21;
            j7 = j6;
        }
        long j8 = j7;
        int i33 = i25;
        int i34 = i30;
        if (i27 == 0) {
            i11 = i28 - i29;
            i9 = i;
            iArr2 = iArr3;
            l = 0;
            i10 = 0;
        } else {
            int i35 = i23 != Integer.MAX_VALUE ? i23 : i;
            long j9 = (i27 - 1) * j8;
            int[] iArr4 = iArr3;
            long f6 = BU2.f((i35 - i28) - j9, 0L);
            float f7 = ((float) f6) / f4;
            int i36 = i6;
            long j10 = f6;
            while (true) {
                iArr2 = iArr4;
                str = "weightedSize ";
                f = f4;
                str2 = "totalWeight ";
                str3 = "weightChildrenCount ";
                j = f6;
                j2 = j9;
                if (i36 >= i24) {
                    break;
                }
                float f8 = TX2.f(TX2.e((F61) list.get(i36)));
                float f9 = f7 * f8;
                try {
                    j10 -= Math.round(f9);
                    i36++;
                    i24 = i7;
                    iArr4 = iArr2;
                    f4 = f;
                    f6 = j;
                    j9 = j2;
                } catch (IllegalArgumentException e2) {
                    StringBuilder p = AbstractC5894mj.p(i23, i, "This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/297974033 mainAxisMax ", "mainAxisMin ", "targetSpace ");
                    p.append(i35);
                    p.append("arrangementSpacingPx ");
                    p.append(j8);
                    p.append("weightChildrenCount ");
                    p.append(i27);
                    p.append("fixedSpace ");
                    p.append(i28);
                    YK1.f(p, "arrangementSpacingTotal ", j2, "remainingToTarget ");
                    p.append(j);
                    p.append(str2);
                    p.append(f);
                    p.append("weightUnitSpace ");
                    p.append(f7);
                    p.append("itemWeight ");
                    p.append(f8);
                    p.append(str);
                    p.append(f9);
                    throw new IllegalArgumentException(p.toString()).initCause(e2);
                }
            }
            i9 = i;
            String str11 = "weightUnitSpace ";
            long j11 = j8;
            float f10 = f;
            long j12 = j;
            long j13 = j2;
            String str12 = "remainingToTarget ";
            String str13 = "fixedSpace ";
            int i37 = i28;
            int i38 = 0;
            int i39 = i6;
            int i40 = i7;
            int i41 = i34;
            String str14 = "arrangementSpacingTotal ";
            while (i39 < i40) {
                if (abstractC8693xv1Arr[i39] == null) {
                    F61 f612 = (F61) list.get(i39);
                    int i42 = i27;
                    C8303wM1 e3 = TX2.e(f612);
                    String str15 = str3;
                    float f11 = TX2.f(e3);
                    if (f11 <= 0.0f) {
                        throw new IllegalStateException("All weights <= 0 should have placeables".toString());
                    }
                    long j14 = j11;
                    if (j10 < 0) {
                        i17 = -1;
                        i16 = i35;
                    } else if (j10 > 0) {
                        i16 = i35;
                        i17 = 1;
                    } else {
                        i16 = i35;
                        i17 = 0;
                    }
                    j10 -= i17;
                    float f12 = f7 * f11;
                    int max2 = Math.max(0, Math.round(f12) + i17);
                    if (e3 != null) {
                        try {
                            z = e3.b;
                        } catch (IllegalArgumentException e4) {
                            e = e4;
                            f3 = f12;
                            String str16 = str2;
                            i18 = i17;
                            str10 = str16;
                            StringBuilder p2 = AbstractC5894mj.p(i3, i9, "This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax ", "mainAxisMin ", "targetSpace ");
                            p2.append(i16);
                            p2.append("arrangementSpacingPx ");
                            p2.append(j14);
                            p2.append(str15);
                            p2.append(i42);
                            p2.append(str13);
                            p2.append(i37);
                            YK1.f(p2, str14, j13, str12);
                            p2.append(j12);
                            p2.append(str10);
                            p2.append(f10);
                            p2.append(str11);
                            p2.append(f7);
                            p2.append("weight ");
                            p2.append(f11);
                            p2.append(str);
                            p2.append(f3);
                            p2.append("crossAxisDesiredSize nullremainderUnit ");
                            p2.append(i18);
                            p2.append("childMainAxisSize ");
                            p2.append(max2);
                            throw new IllegalArgumentException(p2.toString()).initCause(e);
                        }
                    } else {
                        z = true;
                    }
                    try {
                        if (z && max2 != Integer.MAX_VALUE) {
                            i19 = i4;
                            f3 = f12;
                            i20 = max2;
                            z2 = true;
                            String str17 = str2;
                            i18 = i17;
                            str10 = str17;
                            AbstractC8693xv1 b = f612.b(interfaceC8053vM1.d(i20, max2, i19, z2));
                            int h2 = interfaceC8053vM1.h(b);
                            int e5 = interfaceC8053vM1.e(b);
                            iArr2[i39 - i6] = h2;
                            i38 += h2;
                            int max3 = Math.max(i41, e5);
                            abstractC8693xv1Arr[i39] = b;
                            i15 = i3;
                            i41 = max3;
                            str9 = str;
                            str6 = str13;
                            i14 = i42;
                            i12 = i16;
                            j4 = j14;
                            j5 = j13;
                            str7 = str11;
                            str4 = str14;
                            str5 = str12;
                            i13 = i37;
                            f2 = f10;
                            str8 = str15;
                            j3 = j12;
                        }
                        AbstractC8693xv1 b2 = f612.b(interfaceC8053vM1.d(i20, max2, i19, z2));
                        int h22 = interfaceC8053vM1.h(b2);
                        int e52 = interfaceC8053vM1.e(b2);
                        iArr2[i39 - i6] = h22;
                        i38 += h22;
                        int max32 = Math.max(i41, e52);
                        abstractC8693xv1Arr[i39] = b2;
                        i15 = i3;
                        i41 = max32;
                        str9 = str;
                        str6 = str13;
                        i14 = i42;
                        i12 = i16;
                        j4 = j14;
                        j5 = j13;
                        str7 = str11;
                        str4 = str14;
                        str5 = str12;
                        i13 = i37;
                        f2 = f10;
                        str8 = str15;
                        j3 = j12;
                    } catch (IllegalArgumentException e6) {
                        e = e6;
                        StringBuilder p22 = AbstractC5894mj.p(i3, i9, "This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax ", "mainAxisMin ", "targetSpace ");
                        p22.append(i16);
                        p22.append("arrangementSpacingPx ");
                        p22.append(j14);
                        p22.append(str15);
                        p22.append(i42);
                        p22.append(str13);
                        p22.append(i37);
                        YK1.f(p22, str14, j13, str12);
                        p22.append(j12);
                        p22.append(str10);
                        p22.append(f10);
                        p22.append(str11);
                        p22.append(f7);
                        p22.append("weight ");
                        p22.append(f11);
                        p22.append(str);
                        p22.append(f3);
                        p22.append("crossAxisDesiredSize nullremainderUnit ");
                        p22.append(i18);
                        p22.append("childMainAxisSize ");
                        p22.append(max2);
                        throw new IllegalArgumentException(p22.toString()).initCause(e);
                    }
                    i19 = i4;
                    f3 = f12;
                    z2 = true;
                    i20 = 0;
                    String str172 = str2;
                    i18 = i17;
                    str10 = str172;
                } else {
                    str4 = str14;
                    i12 = i35;
                    str5 = str12;
                    i13 = i37;
                    str6 = str13;
                    f2 = f10;
                    j3 = j12;
                    str7 = str11;
                    str8 = str3;
                    str9 = str;
                    i14 = i27;
                    i15 = i23;
                    j4 = j11;
                    str10 = str2;
                    j5 = j13;
                }
                i39++;
                str11 = str7;
                j13 = j5;
                j12 = j3;
                str14 = str4;
                str13 = str6;
                str2 = str10;
                j11 = j4;
                i23 = i15;
                i35 = i12;
                i27 = i14;
                i40 = i7;
                str = str9;
                str3 = str8;
                f10 = f2;
                i37 = i13;
                str12 = str5;
            }
            int i43 = i37;
            i10 = 0;
            l = BU2.l((int) (i38 + j13), 0, i23 - i43);
            i34 = i41;
            i11 = i43;
        }
        int i44 = l + i11;
        if (i44 < 0) {
            i44 = i10;
        }
        int max4 = Math.max(i44, i9);
        int max5 = Math.max(i34, Math.max(i2, i10));
        int[] iArr5 = new int[i33];
        for (int i45 = i10; i45 < i33; i45++) {
            iArr5[i45] = i10;
        }
        interfaceC8053vM1.c(max4, iArr2, iArr5, k61);
        return interfaceC8053vM1.j(abstractC8693xv1Arr, k61, iArr5, max4, max5, iArr, i8, i6, i7);
    }

    public static Object d(CS cs, InterfaceC0959Jf0 interfaceC0959Jf0, Object obj) {
        InterfaceC5580lT h = cs.h();
        Object pk1 = h == F30.N ? new PK1(cs) : new DS(cs, h);
        AbstractC1416Np2.h(2, interfaceC0959Jf0);
        return interfaceC0959Jf0.j(obj, pk1);
    }
}
