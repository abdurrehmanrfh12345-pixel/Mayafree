package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: cK2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3292cK2 {
    public static final int[] a = {63, 145, 34, 122, 196, 8, 94, 179, 17, 215, 108, 154, 64, 226, 133, 29};
    public static final int[] b = {15, 200, 18, 105, 194, 15, 116, 53, 89, 25, 81, 152, 65, 228, 141, 55, 185, 217, 236, 71, 199, 9, 89, 176, 83, 215, 104, 72, 249, 212, 90, 196, 87, 187, 91, 158, 241, 171, 63, 115, 252, 96, 135, 0, 124, 123, 77, 66, 1, 77, 90, 237, 107, 10, 18, 155, 16, 175, 220, 38, 54, 152, 69, 1, 106, 45, 121, 73, 8, 250, 71, 217, 159, 187, 117, 187, 41, 106, 66, 143, 71, 18, 170, 19, 218, 206, 149, 145, 0, 169, 11};
    public static final int[] c = new int[0];

    public static final boolean a(C4462h00 c4462h00, long j) {
        if (!c4462h00.N.Z) {
            return false;
        }
        C5451kx0 c5451kx0 = (C5451kx0) AbstractC4793iJ2.g(c4462h00).j0.c;
        if (!c5451kx0.Z0().Z) {
            return false;
        }
        long j2 = c5451kx0.P;
        long W = c5451kx0.W(0L);
        float e = C7891ui1.e(W);
        float f = C7891ui1.f(W);
        float f2 = ((int) (j2 >> 32)) + e;
        float f3 = ((int) (j2 & 4294967295L)) + f;
        float e2 = C7891ui1.e(j);
        if (e > e2 || e2 > f2) {
            return false;
        }
        float f4 = C7891ui1.f(j);
        return f <= f4 && f4 <= f3;
    }

    public static final C6380of1 b(InterfaceC0543Ff0 interfaceC0543Ff0) {
        C6630pf1 c6630pf1 = new C6630pf1();
        interfaceC0543Ff0.l(c6630pf1);
        boolean z = c6630pf1.b;
        C6130nf1 c6130nf1 = c6630pf1.a;
        c6130nf1.getClass();
        c6130nf1.getClass();
        String str = c6630pf1.d;
        if (str != null) {
            boolean z2 = c6630pf1.e;
            boolean z3 = c6630pf1.f;
            c6130nf1.b = str;
            c6130nf1.a = -1;
            c6130nf1.c = z2;
            c6130nf1.d = z3;
        } else {
            int i = c6630pf1.c;
            boolean z4 = c6630pf1.e;
            boolean z5 = c6630pf1.f;
            c6130nf1.a = i;
            c6130nf1.b = null;
            c6130nf1.c = z4;
            c6130nf1.d = z5;
        }
        String str2 = c6130nf1.b;
        if (str2 == null) {
            return new C6380of1(z, false, c6130nf1.a, c6130nf1.c, c6130nf1.d, c6130nf1.e, c6130nf1.f, c6130nf1.g, c6130nf1.h);
        }
        boolean z6 = c6130nf1.c;
        boolean z7 = c6130nf1.d;
        int i2 = c6130nf1.e;
        int i3 = c6130nf1.f;
        int i4 = c6130nf1.g;
        int i5 = c6130nf1.h;
        int i6 = AbstractC3876ef1.V;
        C6380of1 c6380of1 = new C6380of1(z, false, UJ2.b(str2).hashCode(), z6, z7, i2, i3, i4, i5);
        c6380of1.j = str2;
        return c6380of1;
    }

    public static ArrayList c() {
        List m = TK.m(b, c);
        ArrayList arrayList = new ArrayList();
        Iterator it = m.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (!(((int[]) next).length == 0)) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            int[] iArr = (int[]) it2.next();
            int length = iArr.length;
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                bArr[i] = (byte) (iArr[i] ^ a[i % 16]);
            }
            arrayList2.add(bArr);
        }
        return arrayList2;
    }
}
