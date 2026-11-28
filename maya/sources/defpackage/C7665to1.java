package defpackage;

import androidx.compose.ui.layout.a;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: to1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7665to1 implements I61 {
    public final InterfaceC0543Ff0 a;
    public final boolean b;
    public final float c;
    public final InterfaceC8669xp1 d;

    public C7665to1(InterfaceC0543Ff0 interfaceC0543Ff0, boolean z, float f, InterfaceC8669xp1 interfaceC8669xp1) {
        this.a = interfaceC0543Ff0;
        this.b = z;
        this.c = f;
        this.d = interfaceC8669xp1;
    }

    @Override // defpackage.I61
    public final int a(InterfaceC5459kz0 interfaceC5459kz0, List list, int i) {
        return c(interfaceC5459kz0, list, i, MF0.V);
    }

    @Override // defpackage.I61
    public final int b(InterfaceC5459kz0 interfaceC5459kz0, List list, int i) {
        return d(interfaceC5459kz0, list, i, MF0.W);
    }

    public final int c(InterfaceC5459kz0 interfaceC5459kz0, List list, int i, InterfaceC0959Jf0 interfaceC0959Jf0) {
        Object obj;
        int i2;
        int i3;
        Object obj2;
        int i4;
        Object obj3;
        Object obj4;
        int i5;
        Object obj5;
        int i6;
        Object obj6;
        Object obj7;
        int size = list.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i7);
            if (TX2.b(AbstractC5401kk2.d((F61) obj), "Leading")) {
                break;
            }
            i7++;
        }
        F61 f61 = (F61) obj;
        if (f61 != null) {
            i2 = i == Integer.MAX_VALUE ? i : i - f61.d0(Reader.READ_DONE);
            i3 = ((Number) interfaceC0959Jf0.j(f61, Integer.valueOf(i))).intValue();
        } else {
            i2 = i;
            i3 = 0;
        }
        int size2 = list.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i8);
            if (TX2.b(AbstractC5401kk2.d((F61) obj2), "Trailing")) {
                break;
            }
            i8++;
        }
        F61 f612 = (F61) obj2;
        if (f612 != null) {
            int d0 = f612.d0(Reader.READ_DONE);
            if (i2 != Integer.MAX_VALUE) {
                i2 -= d0;
            }
            i4 = ((Number) interfaceC0959Jf0.j(f612, Integer.valueOf(i))).intValue();
        } else {
            i4 = 0;
        }
        int size3 = list.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i9);
            if (TX2.b(AbstractC5401kk2.d((F61) obj3), "Label")) {
                break;
            }
            i9++;
        }
        Object obj8 = (F61) obj3;
        int intValue = obj8 != null ? ((Number) interfaceC0959Jf0.j(obj8, Integer.valueOf(G03.l(this.c, i2, i)))).intValue() : 0;
        int size4 = list.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i10);
            if (TX2.b(AbstractC5401kk2.d((F61) obj4), "Prefix")) {
                break;
            }
            i10++;
        }
        F61 f613 = (F61) obj4;
        if (f613 != null) {
            i5 = ((Number) interfaceC0959Jf0.j(f613, Integer.valueOf(i2))).intValue();
            int d02 = f613.d0(Reader.READ_DONE);
            if (i2 != Integer.MAX_VALUE) {
                i2 -= d02;
            }
        } else {
            i5 = 0;
        }
        int size5 = list.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list.get(i11);
            if (TX2.b(AbstractC5401kk2.d((F61) obj5), "Suffix")) {
                break;
            }
            i11++;
        }
        F61 f614 = (F61) obj5;
        if (f614 != null) {
            int intValue2 = ((Number) interfaceC0959Jf0.j(f614, Integer.valueOf(i2))).intValue();
            int d03 = f614.d0(Reader.READ_DONE);
            if (i2 != Integer.MAX_VALUE) {
                i2 -= d03;
            }
            i6 = intValue2;
        } else {
            i6 = 0;
        }
        int size6 = list.size();
        for (int i12 = 0; i12 < size6; i12++) {
            Object obj9 = list.get(i12);
            if (TX2.b(AbstractC5401kk2.d((F61) obj9), "TextField")) {
                int intValue3 = ((Number) interfaceC0959Jf0.j(obj9, Integer.valueOf(i2))).intValue();
                int size7 = list.size();
                int i13 = 0;
                while (true) {
                    if (i13 >= size7) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i13);
                    if (TX2.b(AbstractC5401kk2.d((F61) obj6), "Hint")) {
                        break;
                    }
                    i13++;
                }
                Object obj10 = (F61) obj6;
                int intValue4 = obj10 != null ? ((Number) interfaceC0959Jf0.j(obj10, Integer.valueOf(i2))).intValue() : 0;
                int size8 = list.size();
                int i14 = 0;
                while (true) {
                    if (i14 >= size8) {
                        obj7 = null;
                        break;
                    }
                    Object obj11 = list.get(i14);
                    if (TX2.b(AbstractC5401kk2.d((F61) obj11), "Supporting")) {
                        obj7 = obj11;
                        break;
                    }
                    i14++;
                }
                Object obj12 = (F61) obj7;
                return AbstractC7165ro1.c(i3, i4, i5, i6, intValue3, intValue, intValue4, obj12 != null ? ((Number) interfaceC0959Jf0.j(obj12, Integer.valueOf(i))).intValue() : 0, this.c, AbstractC5401kk2.a, interfaceC5459kz0.a(), this.d);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final int d(InterfaceC5459kz0 interfaceC5459kz0, List list, int i, InterfaceC0959Jf0 interfaceC0959Jf0) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj7 = list.get(i2);
            if (TX2.b(AbstractC5401kk2.d((F61) obj7), "TextField")) {
                int intValue = ((Number) interfaceC0959Jf0.j(obj7, Integer.valueOf(i))).intValue();
                int size2 = list.size();
                int i3 = 0;
                while (true) {
                    obj = null;
                    if (i3 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i3);
                    if (TX2.b(AbstractC5401kk2.d((F61) obj2), "Label")) {
                        break;
                    }
                    i3++;
                }
                F61 f61 = (F61) obj2;
                int intValue2 = f61 != null ? ((Number) interfaceC0959Jf0.j(f61, Integer.valueOf(i))).intValue() : 0;
                int size3 = list.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size3) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list.get(i4);
                    if (TX2.b(AbstractC5401kk2.d((F61) obj3), "Trailing")) {
                        break;
                    }
                    i4++;
                }
                F61 f612 = (F61) obj3;
                int intValue3 = f612 != null ? ((Number) interfaceC0959Jf0.j(f612, Integer.valueOf(i))).intValue() : 0;
                int size4 = list.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size4) {
                        obj4 = null;
                        break;
                    }
                    obj4 = list.get(i5);
                    if (TX2.b(AbstractC5401kk2.d((F61) obj4), "Leading")) {
                        break;
                    }
                    i5++;
                }
                F61 f613 = (F61) obj4;
                int intValue4 = f613 != null ? ((Number) interfaceC0959Jf0.j(f613, Integer.valueOf(i))).intValue() : 0;
                int size5 = list.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size5) {
                        obj5 = null;
                        break;
                    }
                    obj5 = list.get(i6);
                    if (TX2.b(AbstractC5401kk2.d((F61) obj5), "Prefix")) {
                        break;
                    }
                    i6++;
                }
                F61 f614 = (F61) obj5;
                int intValue5 = f614 != null ? ((Number) interfaceC0959Jf0.j(f614, Integer.valueOf(i))).intValue() : 0;
                int size6 = list.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size6) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i7);
                    if (TX2.b(AbstractC5401kk2.d((F61) obj6), "Suffix")) {
                        break;
                    }
                    i7++;
                }
                F61 f615 = (F61) obj6;
                int intValue6 = f615 != null ? ((Number) interfaceC0959Jf0.j(f615, Integer.valueOf(i))).intValue() : 0;
                int size7 = list.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size7) {
                        break;
                    }
                    Object obj8 = list.get(i8);
                    if (TX2.b(AbstractC5401kk2.d((F61) obj8), "Hint")) {
                        obj = obj8;
                        break;
                    }
                    i8++;
                }
                F61 f616 = (F61) obj;
                return AbstractC7165ro1.d(intValue4, intValue3, intValue5, intValue6, intValue, intValue2, f616 != null ? ((Number) interfaceC0959Jf0.j(f616, Integer.valueOf(i))).intValue() : 0, this.c, AbstractC5401kk2.a, interfaceC5459kz0.a(), this.d);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // defpackage.I61
    public final J61 f(K61 k61, List list, long j) {
        Object obj;
        Object obj2;
        Object obj3;
        AbstractC8693xv1 abstractC8693xv1;
        AbstractC8693xv1 abstractC8693xv12;
        Object obj4;
        AbstractC8693xv1 abstractC8693xv13;
        Object obj5;
        Object obj6;
        Object obj7;
        InterfaceC8669xp1 interfaceC8669xp1 = this.d;
        int T = k61.T(interfaceC8669xp1.c());
        long b = JQ.b(j, 0, 0, 0, 0, 10);
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = list.get(i);
            if (TX2.b(a.a((F61) obj), "Leading")) {
                break;
            }
            i++;
        }
        F61 f61 = (F61) obj;
        AbstractC8693xv1 b2 = f61 != null ? f61.b(b) : null;
        int f = AbstractC5401kk2.f(b2);
        int max = Math.max(0, AbstractC5401kk2.e(b2));
        int size2 = list.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i2);
            if (TX2.b(a.a((F61) obj2), "Trailing")) {
                break;
            }
            i2++;
        }
        F61 f612 = (F61) obj2;
        AbstractC8693xv1 b3 = f612 != null ? f612.b(I03.n(-f, 0, 2, b)) : null;
        int f2 = AbstractC5401kk2.f(b3) + f;
        int max2 = Math.max(max, AbstractC5401kk2.e(b3));
        int size3 = list.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i3);
            if (TX2.b(a.a((F61) obj3), "Prefix")) {
                break;
            }
            i3++;
        }
        F61 f613 = (F61) obj3;
        if (f613 != null) {
            abstractC8693xv1 = b2;
            abstractC8693xv12 = f613.b(I03.n(-f2, 0, 2, b));
        } else {
            abstractC8693xv1 = b2;
            abstractC8693xv12 = null;
        }
        int f3 = AbstractC5401kk2.f(abstractC8693xv12) + f2;
        int max3 = Math.max(max2, AbstractC5401kk2.e(abstractC8693xv12));
        int size4 = list.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i4);
            int i5 = size4;
            if (TX2.b(a.a((F61) obj4), "Suffix")) {
                break;
            }
            i4++;
            size4 = i5;
        }
        F61 f614 = (F61) obj4;
        AbstractC8693xv1 b4 = f614 != null ? f614.b(I03.n(-f3, 0, 2, b)) : null;
        int f4 = AbstractC5401kk2.f(b4) + f3;
        int max4 = Math.max(max3, AbstractC5401kk2.e(b4));
        K61 k612 = k61;
        int T2 = k612.T(interfaceC8669xp1.b(k61.getLayoutDirection())) + k612.T(interfaceC8669xp1.a(k61.getLayoutDirection()));
        int i6 = -f4;
        C7665to1 c7665to1 = this;
        int l = G03.l(c7665to1.c, i6 - T2, -T2);
        int i7 = -T;
        AbstractC8693xv1 abstractC8693xv14 = b4;
        long m = I03.m(b, l, i7);
        int size5 = list.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size5) {
                abstractC8693xv13 = abstractC8693xv14;
                obj5 = null;
                break;
            }
            obj5 = list.get(i8);
            int i9 = size5;
            abstractC8693xv13 = abstractC8693xv14;
            if (TX2.b(a.a((F61) obj5), "Label")) {
                break;
            }
            i8++;
            abstractC8693xv14 = abstractC8693xv13;
            size5 = i9;
        }
        F61 f615 = (F61) obj5;
        AbstractC8693xv1 b5 = f615 != null ? f615.b(m) : null;
        c7665to1.a.l(new C5716m02(b5 != null ? KZ2.a(b5.N, b5.O) : 0L));
        int size6 = list.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size6) {
                obj6 = null;
                break;
            }
            obj6 = list.get(i10);
            int i11 = size6;
            if (TX2.b(a.a((F61) obj6), "Supporting")) {
                break;
            }
            i10++;
            size6 = i11;
        }
        F61 f616 = (F61) obj6;
        int i0 = f616 != null ? f616.i0(JQ.k(j)) : 0;
        int max5 = Math.max(AbstractC5401kk2.e(b5) / 2, k612.T(interfaceC8669xp1.d()));
        long b6 = JQ.b(I03.m(j, i6, (i7 - max5) - i0), 0, 0, 0, 0, 11);
        int size7 = list.size();
        int i12 = 0;
        while (i12 < size7) {
            int i13 = size7;
            F61 f617 = (F61) list.get(i12);
            int i14 = i12;
            if (TX2.b(a.a(f617), "TextField")) {
                AbstractC8693xv1 b7 = f617.b(b6);
                long b8 = JQ.b(b6, 0, 0, 0, 0, 14);
                int size8 = list.size();
                int i15 = 0;
                while (true) {
                    if (i15 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list.get(i15);
                    int i16 = size8;
                    if (TX2.b(a.a((F61) obj7), "Hint")) {
                        break;
                    }
                    i15++;
                    size8 = i16;
                }
                F61 f618 = (F61) obj7;
                AbstractC8693xv1 b9 = f618 != null ? f618.b(b8) : null;
                int max6 = Math.max(max4, Math.max(AbstractC5401kk2.e(b7), AbstractC5401kk2.e(b9)) + max5 + T);
                int d = AbstractC7165ro1.d(AbstractC5401kk2.f(abstractC8693xv1), AbstractC5401kk2.f(b3), AbstractC5401kk2.f(abstractC8693xv12), AbstractC5401kk2.f(abstractC8693xv13), b7.N, AbstractC5401kk2.f(b5), AbstractC5401kk2.f(b9), c7665to1.c, j, k61.a(), c7665to1.d);
                AbstractC8693xv1 b10 = f616 != null ? f616.b(JQ.b(I03.n(0, -max6, 1, b), 0, d, 0, 0, 9)) : null;
                int e = AbstractC5401kk2.e(b10);
                int c = AbstractC7165ro1.c(AbstractC5401kk2.e(abstractC8693xv1), AbstractC5401kk2.e(b3), AbstractC5401kk2.e(abstractC8693xv12), AbstractC5401kk2.e(abstractC8693xv13), b7.O, AbstractC5401kk2.e(b5), AbstractC5401kk2.e(b9), AbstractC5401kk2.e(b10), c7665to1.c, j, k61.a(), c7665to1.d);
                int i17 = c - e;
                int size9 = list.size();
                for (int i18 = 0; i18 < size9; i18++) {
                    F61 f619 = (F61) list.get(i18);
                    if (TX2.b(a.a(f619), "Container")) {
                        return k61.o(d, c, I30.N, new C7415so1(c, d, abstractC8693xv1, b3, abstractC8693xv12, abstractC8693xv13, b7, b5, b9, f619.b(I03.a(d != Integer.MAX_VALUE ? d : 0, d, i17 != Integer.MAX_VALUE ? i17 : 0, i17)), b10, this, k61));
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            i12 = i14 + 1;
            size7 = i13;
            c7665to1 = this;
            k612 = k612;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // defpackage.I61
    public final int g(InterfaceC5459kz0 interfaceC5459kz0, List list, int i) {
        return c(interfaceC5459kz0, list, i, MF0.X);
    }

    @Override // defpackage.I61
    public final int i(InterfaceC5459kz0 interfaceC5459kz0, List list, int i) {
        return d(interfaceC5459kz0, list, i, MF0.Y);
    }
}
