package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/* renamed from: dZ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3603dZ2 {
    public static C1854Rv0 a;

    public static final List a(InterfaceC4022fF0 interfaceC4022fF0, C5775mF0 c5775mF0, C0123Be0 c0123Be0) {
        C8704xy0 c8704xy0;
        if (!((C2199Vd1) c0123Be0.O).m() && c5775mF0.N.isEmpty()) {
            return H30.N;
        }
        ArrayList arrayList = new ArrayList();
        C2199Vd1 c2199Vd1 = (C2199Vd1) c0123Be0.O;
        if (!c2199Vd1.m()) {
            c8704xy0 = C9204zy0.Q;
        } else {
            if (c2199Vd1.l()) {
                throw new NoSuchElementException("MutableVector is empty.");
            }
            Object[] objArr = c2199Vd1.N;
            int i = ((UE0) objArr[0]).a;
            int i2 = c2199Vd1.P;
            if (i2 > 0) {
                int i3 = 0;
                do {
                    int i4 = ((UE0) objArr[i3]).a;
                    if (i4 < i) {
                        i = i4;
                    }
                    i3++;
                } while (i3 < i2);
            }
            if (i < 0) {
                throw new IllegalArgumentException("negative minIndex".toString());
            }
            if (c2199Vd1.l()) {
                throw new NoSuchElementException("MutableVector is empty.");
            }
            Object[] objArr2 = c2199Vd1.N;
            int i5 = ((UE0) objArr2[0]).b;
            int i6 = c2199Vd1.P;
            if (i6 > 0) {
                int i7 = 0;
                do {
                    int i8 = ((UE0) objArr2[i7]).b;
                    if (i8 > i5) {
                        i5 = i8;
                    }
                    i7++;
                } while (i7 < i6);
            }
            c8704xy0 = new C8704xy0(i, Math.min(i5, interfaceC4022fF0.b() - 1), 1);
        }
        int size = c5775mF0.N.size();
        for (int i9 = 0; i9 < size; i9++) {
            C5525lF0 c5525lF0 = (C5525lF0) c5775mF0.get(i9);
            int b = AbstractC7835uU1.b(c5525lF0.c.h(), interfaceC4022fF0, c5525lF0.a);
            int i10 = c8704xy0.N;
            if ((b > c8704xy0.O || i10 > b) && b >= 0 && b < interfaceC4022fF0.b()) {
                arrayList.add(Integer.valueOf(b));
            }
        }
        int i11 = c8704xy0.N;
        int i12 = c8704xy0.O;
        if (i11 <= i12) {
            while (true) {
                arrayList.add(Integer.valueOf(i11));
                if (i11 == i12) {
                    break;
                }
                i11++;
            }
        }
        return arrayList;
    }

    public static Integer b(String str) {
        String obj = str != null ? AbstractC1564Pa2.s0(str).toString() : null;
        if (TX2.b(obj, "0")) {
            return 0;
        }
        return TX2.b(obj, "1") ? 1 : null;
    }
}
