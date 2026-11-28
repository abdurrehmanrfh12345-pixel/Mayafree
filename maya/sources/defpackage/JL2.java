package defpackage;

import androidx.security.crypto.MasterKey;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.InputStream;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class JL2 implements Iterable, Serializable {
    public static final HL2 O = new HL2(XM2.b);
    public int N = 0;

    static {
        int i = AbstractC6551pL2.a;
    }

    public static JL2 f(Iterator it, int i) {
        JL2 jl2;
        if (i <= 0) {
            throw new IllegalArgumentException(AbstractC5894mj.i("length (", i, ") must be >= 1"));
        }
        if (i == 1) {
            return (JL2) it.next();
        }
        int i2 = i >>> 1;
        JL2 f = f(it, i2);
        JL2 f2 = f(it, i - i2);
        if (Reader.READ_DONE - f.g() < f2.g()) {
            throw new IllegalArgumentException(AbstractC3637di0.k(f.g(), f2.g(), "ByteString would be too long: ", "+"));
        }
        if (f2.g() == 0) {
            return f;
        }
        if (f.g() == 0) {
            return f2;
        }
        int g = f2.g() + f.g();
        if (g < 128) {
            int g2 = f.g();
            int g3 = f2.g();
            int i3 = g2 + g3;
            byte[] bArr = new byte[i3];
            q(0, g2, f.g());
            q(0, g2, i3);
            if (g2 > 0) {
                f.h(0, bArr, 0, g2);
            }
            q(0, g3, f2.g());
            q(g2, i3, i3);
            if (g3 > 0) {
                f2.h(0, bArr, g2, g3);
            }
            return new HL2(bArr);
        }
        if (f instanceof CO2) {
            CO2 co2 = (CO2) f;
            JL2 jl22 = co2.R;
            int g4 = f2.g() + jl22.g();
            JL2 jl23 = co2.Q;
            if (g4 < 128) {
                int g5 = jl22.g();
                int g6 = f2.g();
                int i4 = g5 + g6;
                byte[] bArr2 = new byte[i4];
                q(0, g5, jl22.g());
                q(0, g5, i4);
                if (g5 > 0) {
                    jl22.h(0, bArr2, 0, g5);
                }
                q(0, g6, f2.g());
                q(g5, i4, i4);
                if (g6 > 0) {
                    f2.h(0, bArr2, g5, g6);
                }
                jl2 = new CO2(jl23, new HL2(bArr2));
                return jl2;
            }
            if (jl23.i() > jl22.i() && co2.T > f2.i()) {
                return new CO2(jl23, new CO2(jl22, f2));
            }
        }
        if (g >= CO2.v(Math.max(f.i(), f2.i()) + 1)) {
            jl2 = new CO2(f, f2);
        } else {
            C9126ze2 c9126ze2 = new C9126ze2(16, (byte) 0);
            c9126ze2.r(f);
            c9126ze2.r(f2);
            ArrayDeque arrayDeque = (ArrayDeque) c9126ze2.O;
            jl2 = (JL2) arrayDeque.pop();
            while (!arrayDeque.isEmpty()) {
                jl2 = new CO2((JL2) arrayDeque.pop(), jl2);
            }
        }
        return jl2;
    }

    public static int q(int i, int i2, int i3) {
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

    public static HL2 s(byte[] bArr, int i, int i2) {
        q(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new HL2(bArr2);
    }

    public static JL2 t(InputStream inputStream) {
        ArrayList arrayList = new ArrayList();
        int i = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
        while (true) {
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = inputStream.read(bArr, i2, i - i2);
                if (read == -1) {
                    break;
                }
                i2 += read;
            }
            HL2 s = i2 == 0 ? null : s(bArr, 0, i2);
            if (s == null) {
                break;
            }
            arrayList.add(s);
            i = Math.min(i + i, 8192);
        }
        int size = arrayList.size();
        return size == 0 ? O : f(arrayList.iterator(), size);
    }

    public static void u(int i, int i2) {
        if (((i2 - (i + 1)) | i) < 0) {
            if (i >= 0) {
                throw new ArrayIndexOutOfBoundsException(AbstractC3637di0.k(i, i2, "Index > length: ", ", "));
            }
            throw new ArrayIndexOutOfBoundsException(AbstractC4244g8.j("Index < 0: ", i));
        }
    }

    public abstract byte d(int i);

    public abstract byte e(int i);

    public abstract boolean equals(Object obj);

    public abstract int g();

    public abstract void h(int i, byte[] bArr, int i2, int i3);

    public final int hashCode() {
        int i = this.N;
        if (i == 0) {
            int g = g();
            i = k(g, 0, g);
            if (i == 0) {
                i = 1;
            }
            this.N = i;
        }
        return i;
    }

    public abstract int i();

    public abstract boolean j();

    public abstract int k(int i, int i2, int i3);

    public abstract int l(int i, int i2, int i3);

    public abstract JL2 m(int i, int i2);

    public abstract String n();

    public abstract void o(ZU2 zu2);

    public abstract boolean p();

    @Override // java.lang.Iterable
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public AbstractC4789iI2 iterator() {
        return new C8550xL2(this);
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        return AbstractC6454oy.g(AbstractC5894mj.q("<ByteString@", g(), hexString, " size=", " contents=\""), g() <= 50 ? AbstractC7098rX2.h(this) : AbstractC7098rX2.h(m(0, 47)).concat("..."), "\">");
    }
}
