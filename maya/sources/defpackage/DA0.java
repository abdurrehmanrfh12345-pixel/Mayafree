package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class DA0 implements Closeable {
    public final Reader N;
    public long V;
    public int W;
    public String X;
    public int[] Y;
    public String[] a0;
    public int[] b0;
    public boolean O = false;
    public final char[] P = new char[1024];
    public int Q = 0;
    public int R = 0;
    public int S = 0;
    public int T = 0;
    public int U = 0;
    public int Z = 1;

    public DA0(Reader reader) {
        int[] iArr = new int[32];
        this.Y = iArr;
        iArr[0] = 6;
        this.a0 = new String[32];
        this.b0 = new int[32];
        if (reader == null) {
            throw new NullPointerException("in == null");
        }
        this.N = reader;
    }

    public String D() {
        StringBuilder sb = new StringBuilder("$");
        int i = this.Z;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.Y[i2];
            if (i3 == 1 || i3 == 2) {
                sb.append('[');
                sb.append(this.b0[i2]);
                sb.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append('.');
                String str = this.a0[i2];
                if (str != null) {
                    sb.append(str);
                }
            }
        }
        return sb.toString();
    }

    public boolean G() {
        int i = this.U;
        if (i == 0) {
            i = m();
        }
        return (i == 2 || i == 4) ? false : true;
    }

    public final boolean I(char c) {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (c != '/' && c != '=') {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        g();
        return false;
    }

    final String J() {
        StringBuilder p = AbstractC5894mj.p(this.S + 1, (this.Q - this.T) + 1, " at line ", " column ", " path ");
        p.append(D());
        return p.toString();
    }

    public boolean P() {
        int i = this.U;
        if (i == 0) {
            i = m();
        }
        if (i == 5) {
            this.U = 0;
            int[] iArr = this.b0;
            int i2 = this.Z - 1;
            iArr[i2] = iArr[i2] + 1;
            return true;
        }
        if (i != 6) {
            throw new IllegalStateException("Expected a boolean but was " + s0() + J());
        }
        this.U = 0;
        int[] iArr2 = this.b0;
        int i3 = this.Z - 1;
        iArr2[i3] = iArr2[i3] + 1;
        return false;
    }

    public int R() {
        int i = this.U;
        if (i == 0) {
            i = m();
        }
        if (i == 15) {
            long j = this.V;
            int i2 = (int) j;
            if (j != i2) {
                throw new NumberFormatException("Expected an int but was " + this.V + J());
            }
            this.U = 0;
            int[] iArr = this.b0;
            int i3 = this.Z - 1;
            iArr[i3] = iArr[i3] + 1;
            return i2;
        }
        if (i == 16) {
            this.X = new String(this.P, this.Q, this.W);
            this.Q += this.W;
        } else {
            if (i != 8 && i != 9 && i != 10) {
                throw new IllegalStateException("Expected an int but was " + s0() + J());
            }
            if (i == 10) {
                this.X = r0();
            } else {
                this.X = f0(i == 8 ? '\'' : '\"');
            }
            try {
                int parseInt = Integer.parseInt(this.X);
                this.U = 0;
                int[] iArr2 = this.b0;
                int i4 = this.Z - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return parseInt;
            } catch (NumberFormatException unused) {
            }
        }
        this.U = 11;
        double parseDouble = Double.parseDouble(this.X);
        int i5 = (int) parseDouble;
        if (i5 != parseDouble) {
            throw new NumberFormatException("Expected an int but was " + this.X + J());
        }
        this.X = null;
        this.U = 0;
        int[] iArr3 = this.b0;
        int i6 = this.Z - 1;
        iArr3[i6] = iArr3[i6] + 1;
        return i5;
    }

    public String V() {
        String f0;
        int i = this.U;
        if (i == 0) {
            i = m();
        }
        if (i == 14) {
            f0 = r0();
        } else if (i == 12) {
            f0 = f0('\'');
        } else {
            if (i != 13) {
                throw new IllegalStateException("Expected a name but was " + s0() + J());
            }
            f0 = f0('\"');
        }
        this.U = 0;
        this.a0[this.Z - 1] = f0;
        return f0;
    }

    public final int W(boolean z) {
        int i = this.Q;
        int i2 = this.R;
        while (true) {
            if (i == i2) {
                this.Q = i;
                if (!z(1)) {
                    if (!z) {
                        return -1;
                    }
                    throw new EOFException("End of input" + J());
                }
                i = this.Q;
                i2 = this.R;
            }
            int i3 = i + 1;
            char[] cArr = this.P;
            char c = cArr[i];
            if (c == '\n') {
                this.S++;
                this.T = i3;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c == '/') {
                    this.Q = i3;
                    if (i3 == i2) {
                        this.Q = i;
                        boolean z2 = z(2);
                        this.Q++;
                        if (!z2) {
                            return c;
                        }
                    }
                    g();
                    int i4 = this.Q;
                    char c2 = cArr[i4];
                    if (c2 == '*') {
                        this.Q = i4 + 1;
                        while (true) {
                            if (this.Q + 2 > this.R && !z(2)) {
                                v0("Unterminated comment");
                                throw null;
                            }
                            int i5 = this.Q;
                            if (cArr[i5] != '\n') {
                                for (int i6 = 0; i6 < 2; i6++) {
                                    if (cArr[this.Q + i6] != "*/".charAt(i6)) {
                                        break;
                                    }
                                }
                                i = this.Q + 2;
                                i2 = this.R;
                                break;
                            }
                            this.S++;
                            this.T = i5 + 1;
                            this.Q++;
                        }
                    } else {
                        if (c2 != '/') {
                            return c;
                        }
                        this.Q = i4 + 1;
                        u0();
                        i = this.Q;
                        i2 = this.R;
                    }
                } else {
                    if (c != '#') {
                        this.Q = i3;
                        return c;
                    }
                    this.Q = i3;
                    g();
                    u0();
                    i = this.Q;
                    i2 = this.R;
                }
            }
            i = i3;
        }
    }

    public void c() {
        int i = this.U;
        if (i == 0) {
            i = m();
        }
        if (i == 3) {
            t0(1);
            this.b0[this.Z - 1] = 0;
            this.U = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_ARRAY but was " + s0() + J());
        }
    }

    public void c0() {
        int i = this.U;
        if (i == 0) {
            i = m();
        }
        if (i != 7) {
            throw new IllegalStateException("Expected null but was " + s0() + J());
        }
        this.U = 0;
        int[] iArr = this.b0;
        int i2 = this.Z - 1;
        iArr[i2] = iArr[i2] + 1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.U = 0;
        this.Y[0] = 8;
        this.Z = 1;
        this.N.close();
    }

    public void d() {
        int i = this.U;
        if (i == 0) {
            i = m();
        }
        if (i == 1) {
            t0(3);
            this.U = 0;
        } else {
            throw new IllegalStateException("Expected BEGIN_OBJECT but was " + s0() + J());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0113, code lost:
    
        if (r1 != null) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0115, code lost:
    
        r1 = new java.lang.StringBuilder(java.lang.Math.max((r2 - r3) * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0123, code lost:
    
        r1.append(r7, r3, r2 - r3);
        r11.Q = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        r11.Q = r8;
        r8 = r8 - r3;
        r2 = r8 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
    
        if (r1 != null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0036, code lost:
    
        r1 = new java.lang.StringBuilder(java.lang.Math.max(r8 * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        r1.append(r7, r3, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004a, code lost:
    
        if (r11.Q != r11.R) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
    
        if (z(1) == false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        v0("Unterminated escape sequence");
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0056, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0057, code lost:
    
        r2 = r11.Q;
        r3 = r2 + 1;
        r11.Q = r3;
        r6 = r7[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005f, code lost:
    
        if (r6 == '\n') goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0063, code lost:
    
        if (r6 == '\"') goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0067, code lost:
    
        if (r6 == '\'') goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006b, code lost:
    
        if (r6 == '/') goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006d, code lost:
    
        if (r6 == '\\') goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0071, code lost:
    
        if (r6 == 'b') goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0075, code lost:
    
        if (r6 == 'f') goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0079, code lost:
    
        if (r6 == 'n') goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007d, code lost:
    
        if (r6 == 'r') goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0081, code lost:
    
        if (r6 == 't') goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0085, code lost:
    
        if (r6 != 'u') goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x008c, code lost:
    
        if ((r2 + 5) <= r11.R) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0092, code lost:
    
        if (z(4) == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0095, code lost:
    
        v0("Unterminated escape sequence");
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0098, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0099, code lost:
    
        r2 = r11.Q;
        r4 = r2 + 4;
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x009f, code lost:
    
        if (r2 >= r4) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00a1, code lost:
    
        r5 = r7[r2];
        r8 = (char) (r9 << 4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00a8, code lost:
    
        if (r5 < '0') goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00ac, code lost:
    
        if (r5 > '9') goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ae, code lost:
    
        r5 = r5 - '0';
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00b0, code lost:
    
        r9 = (char) (r5 + r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c8, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00b6, code lost:
    
        if (r5 < 'a') goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00b8, code lost:
    
        if (r5 > 'f') goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00ba, code lost:
    
        r5 = r5 - 'W';
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00bf, code lost:
    
        if (r5 < 'A') goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00c3, code lost:
    
        if (r5 > 'F') goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00c5, code lost:
    
        r5 = r5 - '7';
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00dd, code lost:
    
        throw new java.lang.NumberFormatException("\\u".concat(new java.lang.String(r7, r11.Q, 4)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00de, code lost:
    
        r11.Q += 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x00e4, code lost:
    
        v0("Invalid escape sequence");
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x00e9, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x00ea, code lost:
    
        r9 = '\t';
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x00ed, code lost:
    
        r9 = '\r';
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x00fe, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x00f0, code lost:
    
        r9 = '\f';
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x00f3, code lost:
    
        r9 = '\b';
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x00fd, code lost:
    
        r9 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x00f6, code lost:
    
        r11.S++;
        r11.T = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String f0(char c) {
        char c2;
        StringBuilder sb = null;
        loop0: do {
            int i = this.Q;
            int i2 = this.R;
            while (true) {
                int i3 = i2;
                int i4 = i;
                while (true) {
                    char[] cArr = this.P;
                    if (i >= i3) {
                        break;
                    }
                    int i5 = i + 1;
                    char c3 = cArr[i];
                    if (c3 == c) {
                        this.Q = i5;
                        int i6 = (i5 - i4) - 1;
                        if (sb == null) {
                            return new String(cArr, i4, i6);
                        }
                        sb.append(cArr, i4, i6);
                        return sb.toString();
                    }
                    c2 = '\n';
                    if (c3 == '\\') {
                        break;
                    }
                    if (c3 == '\n') {
                        this.S++;
                        this.T = i5;
                    }
                    i = i5;
                }
                sb.append(c2);
                i = this.Q;
                i2 = this.R;
            }
        } while (z(1));
        v0("Unterminated string");
        throw null;
    }

    public final void g() {
        if (this.O) {
            return;
        }
        v0("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    public String g0() {
        String str;
        int i = this.U;
        if (i == 0) {
            i = m();
        }
        if (i == 10) {
            str = r0();
        } else if (i == 8) {
            str = f0('\'');
        } else if (i == 9) {
            str = f0('\"');
        } else if (i == 11) {
            str = this.X;
            this.X = null;
        } else if (i == 15) {
            str = Long.toString(this.V);
        } else {
            if (i != 16) {
                throw new IllegalStateException("Expected a string but was " + s0() + J());
            }
            str = new String(this.P, this.Q, this.W);
            this.Q += this.W;
        }
        this.U = 0;
        int[] iArr = this.b0;
        int i2 = this.Z - 1;
        iArr[i2] = iArr[i2] + 1;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x0211, code lost:
    
        if (I(r1) != false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0198, code lost:
    
        r1 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0214, code lost:
    
        if (r9 != 2) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0216, code lost:
    
        if (r13 == false) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x021c, code lost:
    
        if (r14 != Long.MIN_VALUE) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x021e, code lost:
    
        if (r16 == 0) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0225, code lost:
    
        if (r14 != 0) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0227, code lost:
    
        if (r16 != 0) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0229, code lost:
    
        if (r16 == 0) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x022c, code lost:
    
        r14 = -r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x022d, code lost:
    
        r20.V = r14;
        r20.Q += r10;
        r9 = 15;
        r20.U = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0221, code lost:
    
        r1 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0239, code lost:
    
        if (r9 == r1) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x023c, code lost:
    
        if (r9 == 4) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x023f, code lost:
    
        if (r9 != 7) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0241, code lost:
    
        r20.W = r10;
        r9 = 16;
        r20.U = 16;
     */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0179 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0279 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m() {
        int W;
        int i;
        int W2;
        int i2;
        String str;
        String str2;
        int i3;
        char c;
        int i4;
        int i5;
        int i6;
        int[] iArr = this.Y;
        int i7 = 1;
        int i8 = this.Z - 1;
        int i9 = iArr[i8];
        char[] cArr = this.P;
        if (i9 == 1) {
            iArr[i8] = 2;
        } else if (i9 == 2) {
            int W3 = W(true);
            if (W3 != 44) {
                if (W3 != 59) {
                    if (W3 == 93) {
                        this.U = 4;
                        return 4;
                    }
                    v0("Unterminated array");
                    throw null;
                }
                g();
            }
        } else {
            if (i9 == 3 || i9 == 5) {
                iArr[i8] = 4;
                if (i9 == 5 && (W = W(true)) != 44) {
                    if (W != 59) {
                        if (W == 125) {
                            this.U = 2;
                            return 2;
                        }
                        v0("Unterminated object");
                        throw null;
                    }
                    g();
                }
                int W4 = W(true);
                if (W4 == 34) {
                    this.U = 13;
                    return 13;
                }
                if (W4 == 39) {
                    g();
                    this.U = 12;
                    return 12;
                }
                if (W4 == 125) {
                    if (i9 != 5) {
                        this.U = 2;
                        return 2;
                    }
                    v0("Expected name");
                    throw null;
                }
                g();
                this.Q--;
                if (I((char) W4)) {
                    this.U = 14;
                    return 14;
                }
                v0("Expected name");
                throw null;
            }
            if (i9 == 4) {
                iArr[i8] = 5;
                int W5 = W(true);
                if (W5 != 58) {
                    if (W5 != 61) {
                        v0("Expected ':'");
                        throw null;
                    }
                    g();
                    if (this.Q < this.R || z(1)) {
                        int i10 = this.Q;
                        if (cArr[i10] == '>') {
                            this.Q = i10 + 1;
                        }
                    }
                }
            } else {
                if (i9 != 6) {
                    if (i9 == 7) {
                        i = 0;
                        if (W(false) == -1) {
                            this.U = 17;
                            return 17;
                        }
                        g();
                        this.Q--;
                    } else {
                        i = 0;
                        if (i9 == 8) {
                            throw new IllegalStateException("JsonReader is closed");
                        }
                    }
                    W2 = W(true);
                    if (W2 != 34) {
                        this.U = 9;
                        return 9;
                    }
                    if (W2 == 39) {
                        g();
                        this.U = 8;
                        return 8;
                    }
                    if (W2 == 44 || W2 == 59) {
                        i2 = 1;
                    } else {
                        if (W2 == 91) {
                            this.U = 3;
                            return 3;
                        }
                        if (W2 == 93) {
                            i2 = 1;
                            if (i9 == 1) {
                                this.U = 4;
                                return 4;
                            }
                        } else {
                            if (W2 == 123) {
                                this.U = 1;
                                return 1;
                            }
                            int i11 = this.Q - 1;
                            this.Q = i11;
                            char c2 = cArr[i11];
                            if (c2 == 't' || c2 == 'T') {
                                str = "true";
                                str2 = "TRUE";
                                i3 = 5;
                            } else if (c2 == 'f' || c2 == 'F') {
                                str = "false";
                                str2 = "FALSE";
                                i3 = 6;
                            } else {
                                if (c2 == 'n' || c2 == 'N') {
                                    str = "null";
                                    str2 = "NULL";
                                    i3 = 7;
                                }
                                i3 = i;
                                if (i3 == 0) {
                                    return i3;
                                }
                                int i12 = this.Q;
                                int i13 = this.R;
                                int i14 = i;
                                int i15 = i14;
                                int i16 = i15;
                                boolean z = true;
                                long j = 0;
                                while (true) {
                                    if (i12 + i15 == i13) {
                                        if (i15 == cArr.length) {
                                            break;
                                        }
                                        if (!z(i15 + 1)) {
                                            break;
                                        }
                                        int i17 = this.Q;
                                        i13 = this.R;
                                        i12 = i17;
                                    }
                                    char c3 = cArr[i12 + i15];
                                    if (c3 != '+') {
                                        if (c3 == 'E' || c3 == 'e') {
                                            i4 = i13;
                                            i5 = 6;
                                            if (i14 != 2 && i14 != 4) {
                                                break;
                                            }
                                            i14 = 5;
                                            i15++;
                                            i13 = i4;
                                            i7 = 1;
                                        } else if (c3 == '-') {
                                            i4 = i13;
                                            i5 = 6;
                                            if (i14 == 0) {
                                                i14 = 1;
                                                i16 = 1;
                                                i15++;
                                                i13 = i4;
                                                i7 = 1;
                                            } else {
                                                if (i14 != 5) {
                                                    break;
                                                }
                                                i14 = i5;
                                                i15++;
                                                i13 = i4;
                                                i7 = 1;
                                            }
                                        } else if (c3 == '.') {
                                            i4 = i13;
                                            i5 = 6;
                                            if (i14 != 2) {
                                                break;
                                            }
                                            i14 = 3;
                                            i15++;
                                            i13 = i4;
                                            i7 = 1;
                                        } else {
                                            if (c3 < '0' || c3 > '9') {
                                                break;
                                            }
                                            if (i14 == i7 || i14 == 0) {
                                                i4 = i13;
                                                i5 = 6;
                                                j = -(c3 - '0');
                                                i14 = 2;
                                            } else if (i14 != 2) {
                                                i4 = i13;
                                                if (i14 == 3) {
                                                    i5 = 6;
                                                    i14 = 4;
                                                } else {
                                                    i5 = 6;
                                                    if (i14 == 5 || i14 == 6) {
                                                        i14 = 7;
                                                    }
                                                }
                                            } else {
                                                if (j == 0) {
                                                    break;
                                                }
                                                i4 = i13;
                                                long j2 = (10 * j) - (c3 - '0');
                                                z &= j > -922337203685477580L || (j == -922337203685477580L && j2 < j);
                                                j = j2;
                                                i5 = 6;
                                            }
                                            i15++;
                                            i13 = i4;
                                            i7 = 1;
                                        }
                                        if (i6 == 0) {
                                            return i6;
                                        }
                                        if (!I(cArr[this.Q])) {
                                            v0("Expected value");
                                            throw null;
                                        }
                                        g();
                                        this.U = 10;
                                        return 10;
                                    }
                                    i4 = i13;
                                    i5 = 6;
                                    if (i14 != 5) {
                                        break;
                                    }
                                    i14 = i5;
                                    i15++;
                                    i13 = i4;
                                    i7 = 1;
                                }
                                i6 = 0;
                                if (i6 == 0) {
                                }
                            }
                            int length = str.length();
                            int i18 = 1;
                            while (true) {
                                if (i18 < length) {
                                    if ((this.Q + i18 >= this.R && !z(i18 + 1)) || ((c = cArr[this.Q + i18]) != str.charAt(i18) && c != str2.charAt(i18))) {
                                        break;
                                    }
                                    i18++;
                                } else if ((this.Q + length >= this.R && !z(length + 1)) || !I(cArr[this.Q + length])) {
                                    this.Q += length;
                                    this.U = i3;
                                }
                            }
                            i3 = i;
                            if (i3 == 0) {
                            }
                        }
                    }
                    if (i9 != i2 && i9 != 2) {
                        v0("Unexpected value");
                        throw null;
                    }
                    g();
                    this.Q -= i2;
                    this.U = 7;
                    return 7;
                }
                if (this.O) {
                    W(true);
                    int i19 = this.Q;
                    int i20 = i19 - 1;
                    this.Q = i20;
                    if ((i19 + 4 <= this.R || z(5)) && cArr[i20] == ')' && cArr[i19] == ']' && cArr[i19 + 1] == '}' && cArr[i19 + 2] == '\'' && cArr[i19 + 3] == '\n') {
                        this.Q += 5;
                    }
                }
                this.Y[this.Z - 1] = 7;
            }
        }
        i = 0;
        W2 = W(true);
        if (W2 != 34) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x004a, code lost:
    
        g();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:54:0x0044. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:13:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String r0() {
        char[] cArr;
        String sb;
        StringBuilder sb2 = null;
        int i = 0;
        do {
            int i2 = 0;
            while (true) {
                int i3 = this.Q;
                int i4 = i3 + i2;
                int i5 = this.R;
                cArr = this.P;
                if (i4 < i5) {
                    char c = cArr[i3 + i2];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i2++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (i2 >= cArr.length) {
                    if (sb2 == null) {
                        sb2 = new StringBuilder(Math.max(i2, 16));
                    }
                    sb2.append(cArr, this.Q, i2);
                    this.Q += i2;
                } else if (z(i2 + 1)) {
                }
            }
            i = i2;
            if (sb2 != null) {
                sb = new String(cArr, this.Q, i);
            } else {
                sb2.append(cArr, this.Q, i);
                sb = sb2.toString();
            }
            this.Q += i;
            return sb;
        } while (z(1));
        if (sb2 != null) {
        }
        this.Q += i;
        return sb;
    }

    public EA0 s0() {
        int i = this.U;
        if (i == 0) {
            i = m();
        }
        switch (i) {
            case 1:
                return EA0.P;
            case 2:
                return EA0.Q;
            case 3:
                return EA0.N;
            case 4:
                return EA0.O;
            case 5:
            case 6:
                return EA0.U;
            case 7:
                return EA0.V;
            case 8:
            case 9:
            case 10:
            case 11:
                return EA0.S;
            case 12:
            case TYPE_UINT32_VALUE:
            case TYPE_ENUM_VALUE:
                return EA0.R;
            case 15:
            case 16:
                return EA0.T;
            case TYPE_SINT32_VALUE:
                return EA0.W;
            default:
                throw new AssertionError();
        }
    }

    public final void t0(int i) {
        int i2 = this.Z;
        int[] iArr = this.Y;
        if (i2 == iArr.length) {
            int i3 = i2 * 2;
            this.Y = Arrays.copyOf(iArr, i3);
            this.b0 = Arrays.copyOf(this.b0, i3);
            this.a0 = (String[]) Arrays.copyOf(this.a0, i3);
        }
        int[] iArr2 = this.Y;
        int i4 = this.Z;
        this.Z = i4 + 1;
        iArr2[i4] = i;
    }

    public String toString() {
        return getClass().getSimpleName() + J();
    }

    public final void u0() {
        char c;
        do {
            if (this.Q >= this.R && !z(1)) {
                return;
            }
            int i = this.Q;
            int i2 = i + 1;
            this.Q = i2;
            c = this.P[i];
            if (c == '\n') {
                this.S++;
                this.T = i2;
                return;
            }
        } while (c != '\r');
    }

    public final void v0(String str) {
        throw new IOException(str + J());
    }

    public void w() {
        int i = this.U;
        if (i == 0) {
            i = m();
        }
        if (i != 4) {
            throw new IllegalStateException("Expected END_ARRAY but was " + s0() + J());
        }
        int i2 = this.Z;
        this.Z = i2 - 1;
        int[] iArr = this.b0;
        int i3 = i2 - 2;
        iArr[i3] = iArr[i3] + 1;
        this.U = 0;
    }

    public void y() {
        int i = this.U;
        if (i == 0) {
            i = m();
        }
        if (i != 2) {
            throw new IllegalStateException("Expected END_OBJECT but was " + s0() + J());
        }
        int i2 = this.Z;
        int i3 = i2 - 1;
        this.Z = i3;
        this.a0[i3] = null;
        int[] iArr = this.b0;
        int i4 = i2 - 2;
        iArr[i4] = iArr[i4] + 1;
        this.U = 0;
    }

    public final boolean z(int i) {
        int i2;
        int i3;
        int i4 = this.T;
        int i5 = this.Q;
        this.T = i4 - i5;
        int i6 = this.R;
        char[] cArr = this.P;
        if (i6 != i5) {
            int i7 = i6 - i5;
            this.R = i7;
            System.arraycopy(cArr, i5, cArr, 0, i7);
        } else {
            this.R = 0;
        }
        this.Q = 0;
        do {
            int i8 = this.R;
            int read = this.N.read(cArr, i8, cArr.length - i8);
            if (read == -1) {
                return false;
            }
            i2 = this.R + read;
            this.R = i2;
            if (this.S == 0 && (i3 = this.T) == 0 && i2 > 0 && cArr[0] == 65279) {
                this.Q++;
                this.T = i3 + 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }
}
