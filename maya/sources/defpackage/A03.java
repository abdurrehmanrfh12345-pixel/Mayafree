package defpackage;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class A03 implements Parcelable.Creator {
    public final /* synthetic */ int a;

    /* JADX WARN: Type inference failed for: r0v10, types: [sU2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v2, types: [d03, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v36, types: [uV2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4, types: [aS2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, qT2] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                int o = WX2.o(parcel);
                double d = 0.0d;
                int i = 0;
                boolean z = false;
                String str = null;
                String str2 = null;
                Point[] pointArr = null;
                C5345kW2 c5345kW2 = null;
                YX2 yx2 = null;
                C8352wY2 c8352wY2 = null;
                BZ2 bz2 = null;
                byte[] bArr = null;
                PW2 pw2 = null;
                WY2 wy2 = null;
                C6833qT2 c6833qT2 = null;
                C7336sU2 c7336sU2 = null;
                C7840uV2 c7840uV2 = null;
                int i2 = 0;
                while (parcel.dataPosition() < o) {
                    int readInt = parcel.readInt();
                    BZ2 bz22 = bz2;
                    switch ((char) readInt) {
                        case 2:
                            i = WX2.k(parcel, readInt);
                            break;
                        case 3:
                            str = WX2.c(parcel, readInt);
                            break;
                        case 4:
                            str2 = WX2.c(parcel, readInt);
                            break;
                        case 5:
                            i2 = WX2.k(parcel, readInt);
                            break;
                        case 6:
                            pointArr = (Point[]) WX2.e(parcel, readInt, Point.CREATOR);
                            break;
                        case 7:
                            c5345kW2 = (C5345kW2) WX2.b(parcel, readInt, C5345kW2.CREATOR);
                            break;
                        case '\b':
                            yx2 = (YX2) WX2.b(parcel, readInt, YX2.CREATOR);
                            break;
                        case '\t':
                            c8352wY2 = (C8352wY2) WX2.b(parcel, readInt, C8352wY2.CREATOR);
                            break;
                        case '\n':
                            bz2 = (BZ2) WX2.b(parcel, readInt, BZ2.CREATOR);
                            continue;
                        case 11:
                            wy2 = (WY2) WX2.b(parcel, readInt, WY2.CREATOR);
                            break;
                        case '\f':
                            pw2 = (PW2) WX2.b(parcel, readInt, PW2.CREATOR);
                            break;
                        case TYPE_UINT32_VALUE:
                            c6833qT2 = (C6833qT2) WX2.b(parcel, readInt, C6833qT2.CREATOR);
                            break;
                        case TYPE_ENUM_VALUE:
                            c7336sU2 = (C7336sU2) WX2.b(parcel, readInt, C7336sU2.CREATOR);
                            break;
                        case 15:
                            c7840uV2 = (C7840uV2) WX2.b(parcel, readInt, C7840uV2.CREATOR);
                            break;
                        case 16:
                            bArr = WX2.a(parcel, readInt);
                            break;
                        case TYPE_SINT32_VALUE:
                            z = WX2.i(parcel, readInt);
                            break;
                        case TYPE_SINT64_VALUE:
                            d = WX2.j(parcel, readInt);
                            break;
                        default:
                            WX2.n(parcel, readInt);
                            break;
                    }
                    bz2 = bz22;
                }
                WX2.g(parcel, o);
                ?? obj = new Object();
                obj.N = i;
                obj.O = str;
                obj.b0 = bArr;
                obj.P = str2;
                obj.Q = i2;
                obj.R = pointArr;
                obj.c0 = z;
                obj.d0 = d;
                obj.S = c5345kW2;
                obj.T = yx2;
                obj.U = c8352wY2;
                obj.V = bz2;
                obj.W = wy2;
                obj.X = pw2;
                obj.Y = c6833qT2;
                obj.Z = c7336sU2;
                obj.a0 = c7840uV2;
                return obj;
            case 1:
                int o2 = WX2.o(parcel);
                String str3 = null;
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                boolean z2 = false;
                while (parcel.dataPosition() < o2) {
                    int readInt2 = parcel.readInt();
                    switch ((char) readInt2) {
                        case 2:
                            i3 = WX2.k(parcel, readInt2);
                            break;
                        case 3:
                            i4 = WX2.k(parcel, readInt2);
                            break;
                        case 4:
                            i5 = WX2.k(parcel, readInt2);
                            break;
                        case 5:
                            i6 = WX2.k(parcel, readInt2);
                            break;
                        case 6:
                            i7 = WX2.k(parcel, readInt2);
                            break;
                        case 7:
                            i8 = WX2.k(parcel, readInt2);
                            break;
                        case '\b':
                            z2 = WX2.i(parcel, readInt2);
                            break;
                        case '\t':
                            str3 = WX2.c(parcel, readInt2);
                            break;
                        default:
                            WX2.n(parcel, readInt2);
                            break;
                    }
                }
                WX2.g(parcel, o2);
                ?? obj2 = new Object();
                obj2.N = i3;
                obj2.O = i4;
                obj2.P = i5;
                obj2.Q = i6;
                obj2.R = i7;
                obj2.S = i8;
                obj2.T = z2;
                obj2.U = str3;
                return obj2;
            case 2:
                int o3 = WX2.o(parcel);
                String str4 = null;
                String str5 = null;
                String str6 = null;
                String str7 = null;
                String str8 = null;
                C2823aS2 c2823aS2 = null;
                C2823aS2 c2823aS22 = null;
                while (parcel.dataPosition() < o3) {
                    int readInt3 = parcel.readInt();
                    switch ((char) readInt3) {
                        case 2:
                            str4 = WX2.c(parcel, readInt3);
                            break;
                        case 3:
                            str5 = WX2.c(parcel, readInt3);
                            break;
                        case 4:
                            str6 = WX2.c(parcel, readInt3);
                            break;
                        case 5:
                            str7 = WX2.c(parcel, readInt3);
                            break;
                        case 6:
                            str8 = WX2.c(parcel, readInt3);
                            break;
                        case 7:
                            c2823aS2 = (C2823aS2) WX2.b(parcel, readInt3, C2823aS2.CREATOR);
                            break;
                        case '\b':
                            c2823aS22 = (C2823aS2) WX2.b(parcel, readInt3, C2823aS2.CREATOR);
                            break;
                        default:
                            WX2.n(parcel, readInt3);
                            break;
                    }
                }
                WX2.g(parcel, o3);
                ?? obj3 = new Object();
                obj3.N = str4;
                obj3.O = str5;
                obj3.P = str6;
                obj3.Q = str7;
                obj3.R = str8;
                obj3.S = c2823aS2;
                obj3.T = c2823aS22;
                return obj3;
            case 3:
                int o4 = WX2.o(parcel);
                String[] strArr = null;
                int i9 = 0;
                while (parcel.dataPosition() < o4) {
                    int readInt4 = parcel.readInt();
                    char c = (char) readInt4;
                    if (c == 1) {
                        i9 = WX2.k(parcel, readInt4);
                    } else if (c != 2) {
                        WX2.n(parcel, readInt4);
                    } else {
                        strArr = WX2.d(parcel, readInt4);
                    }
                }
                WX2.g(parcel, o4);
                return new r13(i9, strArr);
            case 4:
                int o5 = WX2.o(parcel);
                C7598tX2 c7598tX2 = null;
                String str9 = null;
                String str10 = null;
                YX2[] yx2Arr = null;
                C5345kW2[] c5345kW2Arr = null;
                String[] strArr2 = null;
                UQ2[] uq2Arr = null;
                while (parcel.dataPosition() < o5) {
                    int readInt5 = parcel.readInt();
                    switch ((char) readInt5) {
                        case 2:
                            c7598tX2 = (C7598tX2) WX2.b(parcel, readInt5, C7598tX2.CREATOR);
                            break;
                        case 3:
                            str9 = WX2.c(parcel, readInt5);
                            break;
                        case 4:
                            str10 = WX2.c(parcel, readInt5);
                            break;
                        case 5:
                            yx2Arr = (YX2[]) WX2.e(parcel, readInt5, YX2.CREATOR);
                            break;
                        case 6:
                            c5345kW2Arr = (C5345kW2[]) WX2.e(parcel, readInt5, C5345kW2.CREATOR);
                            break;
                        case 7:
                            strArr2 = WX2.d(parcel, readInt5);
                            break;
                        case '\b':
                            uq2Arr = (UQ2[]) WX2.e(parcel, readInt5, UQ2.CREATOR);
                            break;
                        default:
                            WX2.n(parcel, readInt5);
                            break;
                    }
                }
                WX2.g(parcel, o5);
                ?? obj4 = new Object();
                obj4.N = c7598tX2;
                obj4.O = str9;
                obj4.P = str10;
                obj4.Q = yx2Arr;
                obj4.R = c5345kW2Arr;
                obj4.S = strArr2;
                obj4.T = uq2Arr;
                return obj4;
            case 5:
                int o6 = WX2.o(parcel);
                String str11 = null;
                String str12 = null;
                byte[] bArr2 = null;
                Point[] pointArr2 = null;
                w13 w13Var = null;
                z13 z13Var = null;
                A13 a13 = null;
                D13 d13 = null;
                B13 b13 = null;
                x13 x13Var = null;
                t13 t13Var = null;
                u13 u13Var = null;
                v13 v13Var = null;
                int i10 = 0;
                int i11 = 0;
                while (parcel.dataPosition() < o6) {
                    int readInt6 = parcel.readInt();
                    switch ((char) readInt6) {
                        case 1:
                            i10 = WX2.k(parcel, readInt6);
                            break;
                        case 2:
                            str11 = WX2.c(parcel, readInt6);
                            break;
                        case 3:
                            str12 = WX2.c(parcel, readInt6);
                            break;
                        case 4:
                            bArr2 = WX2.a(parcel, readInt6);
                            break;
                        case 5:
                            pointArr2 = (Point[]) WX2.e(parcel, readInt6, Point.CREATOR);
                            break;
                        case 6:
                            i11 = WX2.k(parcel, readInt6);
                            break;
                        case 7:
                            w13Var = (w13) WX2.b(parcel, readInt6, w13.CREATOR);
                            break;
                        case '\b':
                            z13Var = (z13) WX2.b(parcel, readInt6, z13.CREATOR);
                            break;
                        case '\t':
                            a13 = (A13) WX2.b(parcel, readInt6, A13.CREATOR);
                            break;
                        case '\n':
                            d13 = (D13) WX2.b(parcel, readInt6, D13.CREATOR);
                            break;
                        case 11:
                            b13 = (B13) WX2.b(parcel, readInt6, B13.CREATOR);
                            break;
                        case '\f':
                            x13Var = (x13) WX2.b(parcel, readInt6, x13.CREATOR);
                            break;
                        case TYPE_UINT32_VALUE:
                            t13Var = (t13) WX2.b(parcel, readInt6, t13.CREATOR);
                            break;
                        case TYPE_ENUM_VALUE:
                            u13Var = (u13) WX2.b(parcel, readInt6, u13.CREATOR);
                            break;
                        case 15:
                            v13Var = (v13) WX2.b(parcel, readInt6, v13.CREATOR);
                            break;
                        default:
                            WX2.n(parcel, readInt6);
                            break;
                    }
                }
                WX2.g(parcel, o6);
                return new E13(i10, str11, str12, bArr2, pointArr2, i11, w13Var, z13Var, a13, d13, b13, x13Var, t13Var, u13Var, v13Var);
            case 6:
                int o7 = WX2.o(parcel);
                String str13 = null;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                int i17 = 0;
                boolean z3 = false;
                while (parcel.dataPosition() < o7) {
                    int readInt7 = parcel.readInt();
                    switch ((char) readInt7) {
                        case 1:
                            i12 = WX2.k(parcel, readInt7);
                            break;
                        case 2:
                            i13 = WX2.k(parcel, readInt7);
                            break;
                        case 3:
                            i14 = WX2.k(parcel, readInt7);
                            break;
                        case 4:
                            i15 = WX2.k(parcel, readInt7);
                            break;
                        case 5:
                            i16 = WX2.k(parcel, readInt7);
                            break;
                        case 6:
                            i17 = WX2.k(parcel, readInt7);
                            break;
                        case 7:
                            z3 = WX2.i(parcel, readInt7);
                            break;
                        case '\b':
                            str13 = WX2.c(parcel, readInt7);
                            break;
                        default:
                            WX2.n(parcel, readInt7);
                            break;
                    }
                }
                WX2.g(parcel, o7);
                return new s13(i12, i13, i14, i15, i16, i17, z3, str13);
            case 7:
                int o8 = WX2.o(parcel);
                String str14 = null;
                String str15 = null;
                String str16 = null;
                String str17 = null;
                String str18 = null;
                s13 s13Var = null;
                s13 s13Var2 = null;
                while (parcel.dataPosition() < o8) {
                    int readInt8 = parcel.readInt();
                    switch ((char) readInt8) {
                        case 1:
                            str14 = WX2.c(parcel, readInt8);
                            break;
                        case 2:
                            str15 = WX2.c(parcel, readInt8);
                            break;
                        case 3:
                            str16 = WX2.c(parcel, readInt8);
                            break;
                        case 4:
                            str17 = WX2.c(parcel, readInt8);
                            break;
                        case 5:
                            str18 = WX2.c(parcel, readInt8);
                            break;
                        case 6:
                            s13Var = (s13) WX2.b(parcel, readInt8, s13.CREATOR);
                            break;
                        case 7:
                            s13Var2 = (s13) WX2.b(parcel, readInt8, s13.CREATOR);
                            break;
                        default:
                            WX2.n(parcel, readInt8);
                            break;
                    }
                }
                WX2.g(parcel, o8);
                return new t13(str14, str15, str16, str17, str18, s13Var, s13Var2);
            case 8:
                int o9 = WX2.o(parcel);
                y13 y13Var = null;
                String str19 = null;
                String str20 = null;
                z13[] z13VarArr = null;
                w13[] w13VarArr = null;
                String[] strArr3 = null;
                r13[] r13VarArr = null;
                while (parcel.dataPosition() < o9) {
                    int readInt9 = parcel.readInt();
                    switch ((char) readInt9) {
                        case 1:
                            y13Var = (y13) WX2.b(parcel, readInt9, y13.CREATOR);
                            break;
                        case 2:
                            str19 = WX2.c(parcel, readInt9);
                            break;
                        case 3:
                            str20 = WX2.c(parcel, readInt9);
                            break;
                        case 4:
                            z13VarArr = (z13[]) WX2.e(parcel, readInt9, z13.CREATOR);
                            break;
                        case 5:
                            w13VarArr = (w13[]) WX2.e(parcel, readInt9, w13.CREATOR);
                            break;
                        case 6:
                            strArr3 = WX2.d(parcel, readInt9);
                            break;
                        case 7:
                            r13VarArr = (r13[]) WX2.e(parcel, readInt9, r13.CREATOR);
                            break;
                        default:
                            WX2.n(parcel, readInt9);
                            break;
                    }
                }
                WX2.g(parcel, o9);
                return new u13(y13Var, str19, str20, z13VarArr, w13VarArr, strArr3, r13VarArr);
            case 9:
                int o10 = WX2.o(parcel);
                String str21 = null;
                String str22 = null;
                String str23 = null;
                String str24 = null;
                String str25 = null;
                String str26 = null;
                String str27 = null;
                String str28 = null;
                String str29 = null;
                String str30 = null;
                String str31 = null;
                String str32 = null;
                String str33 = null;
                String str34 = null;
                while (parcel.dataPosition() < o10) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 1:
                            str21 = WX2.c(parcel, readInt10);
                            break;
                        case 2:
                            str22 = WX2.c(parcel, readInt10);
                            break;
                        case 3:
                            str23 = WX2.c(parcel, readInt10);
                            break;
                        case 4:
                            str24 = WX2.c(parcel, readInt10);
                            break;
                        case 5:
                            str25 = WX2.c(parcel, readInt10);
                            break;
                        case 6:
                            str26 = WX2.c(parcel, readInt10);
                            break;
                        case 7:
                            str27 = WX2.c(parcel, readInt10);
                            break;
                        case '\b':
                            str28 = WX2.c(parcel, readInt10);
                            break;
                        case '\t':
                            str29 = WX2.c(parcel, readInt10);
                            break;
                        case '\n':
                            str30 = WX2.c(parcel, readInt10);
                            break;
                        case 11:
                            str31 = WX2.c(parcel, readInt10);
                            break;
                        case '\f':
                            str32 = WX2.c(parcel, readInt10);
                            break;
                        case TYPE_UINT32_VALUE:
                            str33 = WX2.c(parcel, readInt10);
                            break;
                        case TYPE_ENUM_VALUE:
                            str34 = WX2.c(parcel, readInt10);
                            break;
                        default:
                            WX2.n(parcel, readInt10);
                            break;
                    }
                }
                WX2.g(parcel, o10);
                return new v13(str21, str22, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, str34);
            case 10:
                int o11 = WX2.o(parcel);
                String str35 = null;
                String str36 = null;
                int i18 = 0;
                String str37 = null;
                while (parcel.dataPosition() < o11) {
                    int readInt11 = parcel.readInt();
                    char c2 = (char) readInt11;
                    if (c2 == 1) {
                        i18 = WX2.k(parcel, readInt11);
                    } else if (c2 == 2) {
                        str35 = WX2.c(parcel, readInt11);
                    } else if (c2 == 3) {
                        str37 = WX2.c(parcel, readInt11);
                    } else if (c2 != 4) {
                        WX2.n(parcel, readInt11);
                    } else {
                        str36 = WX2.c(parcel, readInt11);
                    }
                }
                WX2.g(parcel, o11);
                return new w13(i18, str35, str37, str36);
            case 11:
                int o12 = WX2.o(parcel);
                double d2 = 0.0d;
                double d3 = 0.0d;
                while (parcel.dataPosition() < o12) {
                    int readInt12 = parcel.readInt();
                    char c3 = (char) readInt12;
                    if (c3 == 1) {
                        d2 = WX2.j(parcel, readInt12);
                    } else if (c3 != 2) {
                        WX2.n(parcel, readInt12);
                    } else {
                        d3 = WX2.j(parcel, readInt12);
                    }
                }
                WX2.g(parcel, o12);
                return new x13(d2, d3);
            case 12:
                int o13 = WX2.o(parcel);
                String str38 = null;
                String str39 = null;
                String str40 = null;
                String str41 = null;
                String str42 = null;
                String str43 = null;
                String str44 = null;
                while (parcel.dataPosition() < o13) {
                    int readInt13 = parcel.readInt();
                    switch ((char) readInt13) {
                        case 1:
                            str38 = WX2.c(parcel, readInt13);
                            break;
                        case 2:
                            str39 = WX2.c(parcel, readInt13);
                            break;
                        case 3:
                            str40 = WX2.c(parcel, readInt13);
                            break;
                        case 4:
                            str41 = WX2.c(parcel, readInt13);
                            break;
                        case 5:
                            str42 = WX2.c(parcel, readInt13);
                            break;
                        case 6:
                            str43 = WX2.c(parcel, readInt13);
                            break;
                        case 7:
                            str44 = WX2.c(parcel, readInt13);
                            break;
                        default:
                            WX2.n(parcel, readInt13);
                            break;
                    }
                }
                WX2.g(parcel, o13);
                return new y13(str38, str39, str40, str41, str42, str43, str44);
            case TYPE_UINT32_VALUE:
                int o14 = WX2.o(parcel);
                String str45 = null;
                int i19 = 0;
                while (parcel.dataPosition() < o14) {
                    int readInt14 = parcel.readInt();
                    char c4 = (char) readInt14;
                    if (c4 == 1) {
                        i19 = WX2.k(parcel, readInt14);
                    } else if (c4 != 2) {
                        WX2.n(parcel, readInt14);
                    } else {
                        str45 = WX2.c(parcel, readInt14);
                    }
                }
                WX2.g(parcel, o14);
                return new z13(i19, str45);
            case TYPE_ENUM_VALUE:
                int o15 = WX2.o(parcel);
                String str46 = null;
                String str47 = null;
                while (parcel.dataPosition() < o15) {
                    int readInt15 = parcel.readInt();
                    char c5 = (char) readInt15;
                    if (c5 == 1) {
                        str46 = WX2.c(parcel, readInt15);
                    } else if (c5 != 2) {
                        WX2.n(parcel, readInt15);
                    } else {
                        str47 = WX2.c(parcel, readInt15);
                    }
                }
                WX2.g(parcel, o15);
                return new A13(str46, str47);
            case 15:
                int o16 = WX2.o(parcel);
                String str48 = null;
                String str49 = null;
                while (parcel.dataPosition() < o16) {
                    int readInt16 = parcel.readInt();
                    char c6 = (char) readInt16;
                    if (c6 == 1) {
                        str48 = WX2.c(parcel, readInt16);
                    } else if (c6 != 2) {
                        WX2.n(parcel, readInt16);
                    } else {
                        str49 = WX2.c(parcel, readInt16);
                    }
                }
                WX2.g(parcel, o16);
                return new B13(str48, str49);
            case 16:
                int o17 = WX2.o(parcel);
                int i20 = 0;
                String str50 = null;
                String str51 = null;
                while (parcel.dataPosition() < o17) {
                    int readInt17 = parcel.readInt();
                    char c7 = (char) readInt17;
                    if (c7 == 1) {
                        str50 = WX2.c(parcel, readInt17);
                    } else if (c7 == 2) {
                        str51 = WX2.c(parcel, readInt17);
                    } else if (c7 != 3) {
                        WX2.n(parcel, readInt17);
                    } else {
                        i20 = WX2.k(parcel, readInt17);
                    }
                }
                WX2.g(parcel, o17);
                return new D13(str50, i20, str51);
            default:
                int o18 = WX2.o(parcel);
                String str52 = null;
                String str53 = null;
                String str54 = null;
                String str55 = null;
                String str56 = null;
                String str57 = null;
                String str58 = null;
                String str59 = null;
                String str60 = null;
                String str61 = null;
                String str62 = null;
                String str63 = null;
                String str64 = null;
                String str65 = null;
                while (parcel.dataPosition() < o18) {
                    int readInt18 = parcel.readInt();
                    String str66 = str64;
                    switch ((char) readInt18) {
                        case 2:
                            str52 = WX2.c(parcel, readInt18);
                            break;
                        case 3:
                            str53 = WX2.c(parcel, readInt18);
                            break;
                        case 4:
                            str54 = WX2.c(parcel, readInt18);
                            break;
                        case 5:
                            str55 = WX2.c(parcel, readInt18);
                            break;
                        case 6:
                            str56 = WX2.c(parcel, readInt18);
                            break;
                        case 7:
                            str57 = WX2.c(parcel, readInt18);
                            break;
                        case '\b':
                            str58 = WX2.c(parcel, readInt18);
                            break;
                        case '\t':
                            str59 = WX2.c(parcel, readInt18);
                            break;
                        case '\n':
                            str60 = WX2.c(parcel, readInt18);
                            break;
                        case 11:
                            str61 = WX2.c(parcel, readInt18);
                            break;
                        case '\f':
                            str62 = WX2.c(parcel, readInt18);
                            break;
                        case TYPE_UINT32_VALUE:
                            str63 = WX2.c(parcel, readInt18);
                            break;
                        case TYPE_ENUM_VALUE:
                            str64 = WX2.c(parcel, readInt18);
                            continue;
                        case 15:
                            str65 = WX2.c(parcel, readInt18);
                            break;
                        default:
                            WX2.n(parcel, readInt18);
                            break;
                    }
                    str64 = str66;
                }
                WX2.g(parcel, o18);
                ?? obj5 = new Object();
                obj5.N = str52;
                obj5.O = str53;
                obj5.P = str54;
                obj5.Q = str55;
                obj5.R = str56;
                obj5.S = str57;
                obj5.T = str58;
                obj5.U = str59;
                obj5.V = str60;
                obj5.W = str61;
                obj5.X = str62;
                obj5.Y = str63;
                obj5.Z = str64;
                obj5.a0 = str65;
                return obj5;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new C3462d03[i];
            case 1:
                return new C2823aS2[i];
            case 2:
                return new C6833qT2[i];
            case 3:
                return new r13[i];
            case 4:
                return new C7336sU2[i];
            case 5:
                return new E13[i];
            case 6:
                return new s13[i];
            case 7:
                return new t13[i];
            case 8:
                return new u13[i];
            case 9:
                return new v13[i];
            case 10:
                return new w13[i];
            case 11:
                return new x13[i];
            case 12:
                return new y13[i];
            case TYPE_UINT32_VALUE:
                return new z13[i];
            case TYPE_ENUM_VALUE:
                return new A13[i];
            case 15:
                return new B13[i];
            case 16:
                return new D13[i];
            default:
                return new C7840uV2[i];
        }
    }
}
