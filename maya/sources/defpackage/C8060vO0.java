package defpackage;

import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* renamed from: vO0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8060vO0 {
    public static final Set g;
    public static final LinkedHashSet h;
    public final int a;
    public final int[][] b;
    public final int c;
    public final int d;
    public final int e;
    public final Set f;

    static {
        Set h2 = AbstractC7835uU1.h(8, 21, 34, 47);
        g = h2;
        h = AbstractC7835uU1.f(h2, AbstractC7835uU1.h(0, 13, 26, 39));
    }

    public C8060vO0(int i, int[][] iArr, int i2, int i3, int i4, Set set) {
        this.a = i;
        this.b = iArr;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = set;
    }

    public final C1727Qp1 a(C5307kN0 c5307kN0) {
        boolean z;
        boolean z2;
        boolean e = e();
        boolean z3 = c5307kN0.c;
        int i = c5307kN0.a;
        int i2 = c5307kN0.b;
        if (e || 1 > i || i >= 7) {
            z = false;
        } else {
            List h2 = h(i);
            z = z3 ? h2.isEmpty() : h2.contains(Integer.valueOf(i2));
        }
        if (!z) {
            return null;
        }
        int i3 = this.d;
        int i4 = this.c;
        if (z3) {
            boolean z4 = i == 6 && i3 >= 2;
            int i5 = i(i4);
            return new C1727Qp1(new C8060vO0(this.a, d(), i5, 0, -1, this.f), new C5807mN0(i4, c5307kN0, -2, -2, H30.N, i5, false, z4, false));
        }
        int[][] d = d();
        int i6 = d[i4][i2];
        int intValue = C0555Fi0.u(i6, i).intValue();
        d[i4][i2] = intValue;
        ArrayList arrayList = new ArrayList();
        int i7 = 51;
        int i8 = -1;
        if (intValue >= 0 && intValue < 51) {
            int a = C0555Fi0.a(c(i4), intValue);
            if (!h.contains(Integer.valueOf(a))) {
                int i9 = 0;
                while (i9 < this.a) {
                    if (i9 != i4) {
                        int i10 = 0;
                        while (i10 < 4) {
                            int i11 = d[i9][i10];
                            if ((i11 >= 0 && i11 < i7) && C0555Fi0.a(c(i9), i11) == a) {
                                d[i9][i10] = i8;
                                arrayList.add(new C1727Qp1(Integer.valueOf(i9), Integer.valueOf(i10)));
                            }
                            i10++;
                            i7 = 51;
                            i8 = -1;
                        }
                    }
                    i9++;
                    i7 = 51;
                    i8 = -1;
                }
            }
        }
        int[] iArr = d[i4];
        int length = iArr.length;
        int i12 = 0;
        while (true) {
            if (i12 >= length) {
                z2 = true;
                break;
            }
            if (!(iArr[i12] == 56)) {
                z2 = false;
                break;
            }
            i12++;
        }
        boolean z5 = !z2 && (i == 6 || (arrayList.isEmpty() ^ true) || intValue == 56);
        int i13 = (z2 || z5) ? i4 : i(i4);
        return new C1727Qp1(new C8060vO0(this.a, d, i13, (z5 && i == 6) ? i3 + 1 : 0, z2 ? i4 : -1, this.f), new C5807mN0(i4, c5307kN0, i6, intValue, arrayList, i13, z5, false, z2));
    }

    public final String b() {
        StringBuilder sb = new StringBuilder("ludo|");
        int i = this.a;
        sb.append(i);
        sb.append("|t");
        sb.append(this.c);
        sb.append("|s");
        sb.append(this.d);
        sb.append("|w");
        int i2 = this.e;
        sb.append(i2 >= 0 ? String.valueOf(i2) : "-");
        for (int i3 = 0; i3 < i; i3++) {
            sb.append('|');
            sb.append(c(i3).N);
            sb.append(':');
            int[] iArr = this.b[i3];
            StringBuilder sb2 = new StringBuilder();
            sb2.append((CharSequence) "");
            int i4 = 0;
            for (int i5 : iArr) {
                i4++;
                if (i4 > 1) {
                    sb2.append((CharSequence) ",");
                }
                sb2.append((CharSequence) String.valueOf(i5));
            }
            sb2.append((CharSequence) "");
            sb.append(sb2.toString());
        }
        return sb.toString();
    }

    public final PM0 c(int i) {
        return (PM0) C0555Fi0.g(this.a).get(i);
    }

    public final int[][] d() {
        int i = this.a;
        int[][] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int[] iArr2 = this.b[i2];
            iArr[i2] = Arrays.copyOf(iArr2, iArr2.length);
        }
        return iArr;
    }

    public final boolean e() {
        return this.e >= 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C8060vO0) {
            C8060vO0 c8060vO0 = (C8060vO0) obj;
            if (c8060vO0.b().equals(b()) && TX2.b(c8060vO0.f, this.f)) {
                return true;
            }
        }
        return false;
    }

    public final String f() {
        byte[] digest = MessageDigest.getInstance("SHA-256").digest(b().getBytes(GC.a));
        StringBuilder sb = new StringBuilder(16);
        int i = 0;
        while (i < 8) {
            byte b = digest[i];
            sb.append("0123456789abcdef".charAt((b & 255) >> 4));
            i = AbstractC5894mj.c("0123456789abcdef", b & 15, sb, i, 1);
        }
        return sb.toString();
    }

    public final int g(int i) {
        int i2 = 0;
        for (int i3 : this.b[i]) {
            if (i3 == 56) {
                i2++;
            }
        }
        return i2;
    }

    public final List h(int i) {
        if (1 > i || i >= 7) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        boolean e = e();
        H30 h30 = H30.N;
        if (e) {
            return h30;
        }
        if (i == 6 && this.d >= 2) {
            return h30;
        }
        ArrayList arrayList = new ArrayList(4);
        for (int i2 = 0; i2 < 4; i2++) {
            if (C0555Fi0.u(this.b[this.c][i2], i) != null) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        return arrayList;
    }

    public final int hashCode() {
        return b().hashCode();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int i(int i) {
        int i2 = 1;
        int i3 = this.a;
        if (1 <= i3) {
            while (true) {
                int i4 = (i + i2) % i3;
                if (this.f.contains(Integer.valueOf(i4)) && i4 != i) {
                    if (i2 == i3) {
                        break;
                    }
                    i2++;
                } else {
                    break;
                }
            }
        }
        return i;
    }

    public final int j(int i, int i2) {
        return this.b[i][i2];
    }

    public final C8060vO0 k(int i) {
        if (i >= 0 && i < this.a) {
            Integer valueOf = Integer.valueOf(i);
            Set set = this.f;
            if (!set.contains(valueOf)) {
                LinkedHashSet g2 = AbstractC7835uU1.g(set, Integer.valueOf(i));
                int i2 = this.c;
                if (i2 != i) {
                    return new C8060vO0(this.a, d(), this.c, this.d, this.e, g2);
                }
                int[][] iArr = this.b;
                int i3 = this.a;
                return new C8060vO0(i3, d(), new C8060vO0(i3, iArr, i2, 0, this.e, g2).i(i), 0, this.e, g2);
            }
        }
        return this;
    }

    public final String toString() {
        Set set = this.f;
        if (set.isEmpty()) {
            return b();
        }
        return b() + " left=" + SK.j0(set);
    }
}
