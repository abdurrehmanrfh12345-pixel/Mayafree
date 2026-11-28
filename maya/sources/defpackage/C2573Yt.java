package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* renamed from: Yt, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C2573Yt implements Iterable, Serializable {
    public static final C2573Yt P = new C2573Yt(AbstractC1866Ry0.b);
    public static final InterfaceC2469Xt Q;
    public int N = 0;
    public final byte[] O;

    static {
        Q = A9.a() ? new C7562tO2(21) : new C7363sb1(21, (byte) 0);
    }

    public C2573Yt(byte[] bArr) {
        bArr.getClass();
        this.O = bArr;
    }

    public static int e(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException(AbstractC5894mj.i("Beginning index: ", i, " < 0"));
        }
        if (i2 < i) {
            throw new IndexOutOfBoundsException(AbstractC3637di0.k(i, i2, "Beginning index larger than ending index: ", ", "));
        }
        throw new IndexOutOfBoundsException(AbstractC3637di0.k(i2, i3, "End index: ", " >= "));
    }

    public static C2573Yt f(byte[] bArr, int i, int i2) {
        e(i, i + i2, bArr.length);
        return new C2573Yt(Q.copyFrom(bArr, i, i2));
    }

    public byte d(int i) {
        return this.O[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2573Yt) || size() != ((C2573Yt) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof C2573Yt)) {
            return obj.equals(this);
        }
        C2573Yt c2573Yt = (C2573Yt) obj;
        int i = this.N;
        int i2 = c2573Yt.N;
        if (i != 0 && i2 != 0 && i != i2) {
            return false;
        }
        int size = size();
        if (size > c2573Yt.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > c2573Yt.size()) {
            StringBuilder h = AbstractC1815Rl1.h("Ran off end of other: 0, ", size, ", ");
            h.append(c2573Yt.size());
            throw new IllegalArgumentException(h.toString());
        }
        int h2 = h() + size;
        int h3 = h();
        int h4 = c2573Yt.h();
        while (h3 < h2) {
            if (this.O[h3] != c2573Yt.O[h4]) {
                return false;
            }
            h3++;
            h4++;
        }
        return true;
    }

    public void g(int i, byte[] bArr) {
        System.arraycopy(this.O, 0, bArr, 0, i);
    }

    public int h() {
        return 0;
    }

    public final int hashCode() {
        int i = this.N;
        if (i == 0) {
            int size = size();
            int h = h();
            int i2 = size;
            for (int i3 = h; i3 < h + size; i3++) {
                i2 = (i2 * 31) + this.O[i3];
            }
            i = i2 == 0 ? 1 : i2;
            this.N = i;
        }
        return i;
    }

    public byte i(int i) {
        return this.O[i];
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C2261Vt(this);
    }

    public int size() {
        return this.O.length;
    }

    public final String toString() {
        C2573Yt c2365Wt;
        String sb;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            sb = AbstractC8312wO2.b(this);
        } else {
            StringBuilder sb2 = new StringBuilder();
            int e = e(0, 47, size());
            if (e == 0) {
                c2365Wt = P;
            } else {
                c2365Wt = new C2365Wt(this.O, h(), e);
            }
            sb2.append(AbstractC8312wO2.b(c2365Wt));
            sb2.append("...");
            sb = sb2.toString();
        }
        return AbstractC6454oy.g(AbstractC5894mj.q("<ByteString@", size, hexString, " size=", " contents=\""), sb, "\">");
    }
}
