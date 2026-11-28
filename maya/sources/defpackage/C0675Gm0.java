package defpackage;

import java.util.Arrays;
import java.util.Iterator;

/* renamed from: Gm0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0675Gm0 implements Iterable, PA0 {
    public final String[] N;

    public C0675Gm0(String[] strArr) {
        this.N = strArr;
    }

    public final String d(String str) {
        String[] strArr = this.N;
        int length = strArr.length - 2;
        int b = RT2.b(length, 0, -2);
        if (b <= length) {
            while (!AbstractC2396Xa2.o(str, strArr[length])) {
                if (length != b) {
                    length -= 2;
                }
            }
            return strArr[length + 1];
        }
        return null;
    }

    public final String e(int i) {
        return this.N[i * 2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0675Gm0) {
            if (Arrays.equals(this.N, ((C0675Gm0) obj).N)) {
                return true;
            }
        }
        return false;
    }

    public final C0622Fz f() {
        C0622Fz c0622Fz = new C0622Fz(2, false);
        c0622Fz.a.addAll(Arrays.asList(this.N));
        return c0622Fz;
    }

    public final String h(int i) {
        return this.N[(i * 2) + 1];
    }

    public final int hashCode() {
        return Arrays.hashCode(this.N);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int size = size();
        C1727Qp1[] c1727Qp1Arr = new C1727Qp1[size];
        for (int i = 0; i < size; i++) {
            c1727Qp1Arr[i] = new C1727Qp1(e(i), h(i));
        }
        return new C2957b0(c1727Qp1Arr, 1);
    }

    public final int size() {
        return this.N.length / 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i = 0; i < size; i++) {
            String e = e(i);
            String h = h(i);
            sb.append(e);
            sb.append(": ");
            if (AbstractC1013Js2.q(e)) {
                h = "██";
            }
            sb.append(h);
            sb.append("\n");
        }
        return sb.toString();
    }
}
