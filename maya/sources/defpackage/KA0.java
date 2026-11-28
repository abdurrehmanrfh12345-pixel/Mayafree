package defpackage;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class KA0 implements Closeable, Flushable {
    public static final String[] U = new String[128];
    public final Writer N;
    public int[] O;
    public int P;
    public final String Q;
    public boolean R;
    public String S;
    public final boolean T;

    static {
        for (int i = 0; i <= 31; i++) {
            U[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = U;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public KA0(Writer writer) {
        int[] iArr = new int[32];
        this.O = iArr;
        this.P = 0;
        if (iArr.length == 0) {
            this.O = Arrays.copyOf(iArr, 0);
        }
        int[] iArr2 = this.O;
        int i = this.P;
        this.P = i + 1;
        iArr2[i] = 6;
        this.Q = ":";
        this.T = true;
        if (writer == null) {
            throw new NullPointerException("out == null");
        }
        this.N = writer;
    }

    public KA0 D() {
        if (this.S != null) {
            if (!this.T) {
                this.S = null;
                return this;
            }
            c0();
        }
        c();
        this.N.write("null");
        return this;
    }

    public final int G() {
        int i = this.P;
        if (i != 0) {
            return this.O[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I(String str) {
        int i;
        String str2;
        String[] strArr = U;
        Writer writer = this.N;
        writer.write(34);
        int length = str.length();
        int i2 = 0;
        while (i < length) {
            char charAt = str.charAt(i);
            if (charAt < 128) {
                str2 = strArr[charAt];
                i = str2 == null ? i + 1 : 0;
                if (i2 < i) {
                    writer.write(str, i2, i - i2);
                }
                writer.write(str2);
                i2 = i + 1;
            } else {
                if (charAt == 8232) {
                    str2 = "\\u2028";
                } else if (charAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i2 < i) {
                }
                writer.write(str2);
                i2 = i + 1;
            }
        }
        if (i2 < length) {
            writer.write(str, i2, length - i2);
        }
        writer.write(34);
    }

    public void J(long j) {
        c0();
        c();
        this.N.write(Long.toString(j));
    }

    public void P(Boolean bool) {
        if (bool == null) {
            D();
            return;
        }
        c0();
        c();
        this.N.write(bool.booleanValue() ? "true" : "false");
    }

    public void R(Number number) {
        if (number == null) {
            D();
            return;
        }
        c0();
        String obj = number.toString();
        if (this.R || !(obj.equals("-Infinity") || obj.equals("Infinity") || obj.equals("NaN"))) {
            c();
            this.N.append((CharSequence) obj);
        } else {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
        }
    }

    public void V(String str) {
        if (str == null) {
            D();
            return;
        }
        c0();
        c();
        I(str);
    }

    public void W(boolean z) {
        c0();
        c();
        this.N.write(z ? "true" : "false");
    }

    public final void c() {
        int G = G();
        if (G == 1) {
            this.O[this.P - 1] = 2;
            return;
        }
        Writer writer = this.N;
        if (G == 2) {
            writer.append(',');
            return;
        }
        if (G == 4) {
            writer.append((CharSequence) this.Q);
            this.O[this.P - 1] = 5;
            return;
        }
        if (G != 6) {
            if (G != 7) {
                throw new IllegalStateException("Nesting problem.");
            }
            if (!this.R) {
                throw new IllegalStateException("JSON must have only one top-level value.");
            }
        }
        this.O[this.P - 1] = 7;
    }

    public final void c0() {
        if (this.S != null) {
            int G = G();
            if (G == 5) {
                this.N.write(44);
            } else if (G != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            this.O[this.P - 1] = 4;
            I(this.S);
            this.S = null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.N.close();
        int i = this.P;
        if (i > 1 || (i == 1 && this.O[i - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.P = 0;
    }

    public void d() {
        c0();
        c();
        int i = this.P;
        int[] iArr = this.O;
        if (i == iArr.length) {
            this.O = Arrays.copyOf(iArr, i * 2);
        }
        int[] iArr2 = this.O;
        int i2 = this.P;
        this.P = i2 + 1;
        iArr2[i2] = 1;
        this.N.write(91);
    }

    public void flush() {
        if (this.P == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.N.flush();
    }

    public void g() {
        c0();
        c();
        int i = this.P;
        int[] iArr = this.O;
        if (i == iArr.length) {
            this.O = Arrays.copyOf(iArr, i * 2);
        }
        int[] iArr2 = this.O;
        int i2 = this.P;
        this.P = i2 + 1;
        iArr2[i2] = 3;
        this.N.write(123);
    }

    public final void m(int i, int i2, char c) {
        int G = G();
        if (G != i2 && G != i) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.S == null) {
            this.P--;
            this.N.write(c);
        } else {
            throw new IllegalStateException("Dangling name: " + this.S);
        }
    }

    public void w() {
        m(1, 2, ']');
    }

    public void y() {
        m(3, 5, '}');
    }

    public void z(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.S != null) {
            throw new IllegalStateException();
        }
        if (this.P == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.S = str;
    }
}
