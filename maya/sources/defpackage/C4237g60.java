package defpackage;

import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: g60, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4237g60 {
    public final int a;
    public final int b;
    public final long c;
    public final byte[] d;

    public C4237g60(byte[] bArr, int i, int i2) {
        this(-1L, bArr, i, i2);
    }

    public static C4237g60 a(String str) {
        byte[] bytes = str.concat("\u0000").getBytes(C4988j60.c0);
        return new C4237g60(bytes, 2, bytes.length);
    }

    public static C4237g60 b(long j, ByteOrder byteOrder) {
        return c(new long[]{j}, byteOrder);
    }

    public static C4237g60 c(long[] jArr, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[C4988j60.R[4] * jArr.length]);
        wrap.order(byteOrder);
        for (long j : jArr) {
            wrap.putInt((int) j);
        }
        return new C4237g60(wrap.array(), 4, jArr.length);
    }

    public static C4237g60 d(C4739i60[] c4739i60Arr, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[C4988j60.R[5] * c4739i60Arr.length]);
        wrap.order(byteOrder);
        for (C4739i60 c4739i60 : c4739i60Arr) {
            wrap.putInt((int) c4739i60.a);
            wrap.putInt((int) c4739i60.b);
        }
        return new C4237g60(wrap.array(), 5, c4739i60Arr.length);
    }

    public static C4237g60 e(int i, ByteOrder byteOrder) {
        return f(new int[]{i}, byteOrder);
    }

    public static C4237g60 f(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[C4988j60.R[3] * iArr.length]);
        wrap.order(byteOrder);
        for (int i : iArr) {
            wrap.putShort((short) i);
        }
        return new C4237g60(wrap.array(), 3, iArr.length);
    }

    public final double g(ByteOrder byteOrder) {
        Object j = j(byteOrder);
        if (j == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        }
        if (j instanceof String) {
            return Double.parseDouble((String) j);
        }
        if (j instanceof long[]) {
            if (((long[]) j).length == 1) {
                return r5[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (j instanceof int[]) {
            if (((int[]) j).length == 1) {
                return r5[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (j instanceof double[]) {
            double[] dArr = (double[]) j;
            if (dArr.length == 1) {
                return dArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(j instanceof C4739i60[])) {
            throw new NumberFormatException("Couldn't find a double value");
        }
        C4739i60[] c4739i60Arr = (C4739i60[]) j;
        if (c4739i60Arr.length != 1) {
            throw new NumberFormatException("There are more than one component");
        }
        C4739i60 c4739i60 = c4739i60Arr[0];
        return c4739i60.a / c4739i60.b;
    }

    public final int h(ByteOrder byteOrder) {
        Object j = j(byteOrder);
        if (j == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }
        if (j instanceof String) {
            return Integer.parseInt((String) j);
        }
        if (j instanceof long[]) {
            long[] jArr = (long[]) j;
            if (jArr.length == 1) {
                return (int) jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(j instanceof int[])) {
            throw new NumberFormatException("Couldn't find a integer value");
        }
        int[] iArr = (int[]) j;
        if (iArr.length == 1) {
            return iArr[0];
        }
        throw new NumberFormatException("There are more than one component");
    }

    public final String i(ByteOrder byteOrder) {
        Object j = j(byteOrder);
        if (j == null) {
            return null;
        }
        if (j instanceof String) {
            return (String) j;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if (j instanceof long[]) {
            long[] jArr = (long[]) j;
            while (i < jArr.length) {
                sb.append(jArr[i]);
                i++;
                if (i != jArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (j instanceof int[]) {
            int[] iArr = (int[]) j;
            while (i < iArr.length) {
                sb.append(iArr[i]);
                i++;
                if (i != iArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (j instanceof double[]) {
            double[] dArr = (double[]) j;
            while (i < dArr.length) {
                sb.append(dArr[i]);
                i++;
                if (i != dArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (!(j instanceof C4739i60[])) {
            return null;
        }
        C4739i60[] c4739i60Arr = (C4739i60[]) j;
        while (i < c4739i60Arr.length) {
            sb.append(c4739i60Arr[i].a);
            sb.append('/');
            sb.append(c4739i60Arr[i].b);
            i++;
            if (i != c4739i60Arr.length) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:82|(2:84|(2:85|(2:87|(2:90|91)(1:89))(2:92|93)))|94|(2:96|(6:105|106|107|108|109|110)(3:98|(2:100|101)(2:103|104)|102))|113|107|108|109|110) */
    /* JADX WARN: Type inference failed for: r13v17, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r13v18, types: [long[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r13v19, types: [i60[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r13v20, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r13v21, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r13v22, types: [i60[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r13v23, types: [double[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r13v24, types: [double[], java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable j(ByteOrder byteOrder) {
        C3986f60 c3986f60;
        byte b;
        int i = 0;
        byte[] bArr = this.d;
        C3986f60 c3986f602 = null;
        try {
            c3986f60 = new C3986f60(bArr);
        } catch (IOException unused) {
            c3986f60 = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            c3986f60.O = byteOrder;
            int i2 = this.a;
            int i3 = this.b;
            switch (i2) {
                case 1:
                case 6:
                    if (bArr.length != 1 || (b = bArr[0]) < 0 || b > 1) {
                        String str = new String(bArr, C4988j60.c0);
                        try {
                            c3986f60.close();
                        } catch (IOException unused2) {
                        }
                        return str;
                    }
                    String str2 = new String(new char[]{(char) (b + 48)});
                    try {
                        c3986f60.close();
                    } catch (IOException unused3) {
                    }
                    return str2;
                case 2:
                case 7:
                    if (i3 >= C4988j60.S.length) {
                        int i4 = 0;
                        while (true) {
                            byte[] bArr2 = C4988j60.S;
                            if (i4 >= bArr2.length) {
                                i = bArr2.length;
                            } else if (bArr[i4] == bArr2[i4]) {
                                i4++;
                            }
                        }
                    }
                    StringBuilder sb = new StringBuilder();
                    while (i < i3) {
                        byte b2 = bArr[i];
                        if (b2 == 0) {
                            String sb2 = sb.toString();
                            c3986f60.close();
                            return sb2;
                        }
                        if (b2 >= 32) {
                            sb.append((char) b2);
                        } else {
                            sb.append('?');
                        }
                        i++;
                    }
                    String sb22 = sb.toString();
                    c3986f60.close();
                    return sb22;
                case 3:
                    ?? r13 = new int[i3];
                    while (i < i3) {
                        r13[i] = c3986f60.readUnsignedShort();
                        i++;
                    }
                    try {
                        c3986f60.close();
                    } catch (IOException unused4) {
                    }
                    return r13;
                case 4:
                    ?? r132 = new long[i3];
                    while (i < i3) {
                        r132[i] = c3986f60.readInt() & 4294967295L;
                        i++;
                    }
                    try {
                        c3986f60.close();
                    } catch (IOException unused5) {
                    }
                    return r132;
                case 5:
                    ?? r133 = new C4739i60[i3];
                    while (i < i3) {
                        r133[i] = new C4739i60(c3986f60.readInt() & 4294967295L, c3986f60.readInt() & 4294967295L);
                        i++;
                    }
                    try {
                        c3986f60.close();
                    } catch (IOException unused6) {
                    }
                    return r133;
                case 8:
                    ?? r134 = new int[i3];
                    while (i < i3) {
                        r134[i] = c3986f60.readShort();
                        i++;
                    }
                    try {
                        c3986f60.close();
                    } catch (IOException unused7) {
                    }
                    return r134;
                case 9:
                    ?? r135 = new int[i3];
                    while (i < i3) {
                        r135[i] = c3986f60.readInt();
                        i++;
                    }
                    try {
                        c3986f60.close();
                    } catch (IOException unused8) {
                    }
                    return r135;
                case 10:
                    ?? r136 = new C4739i60[i3];
                    while (i < i3) {
                        r136[i] = new C4739i60(c3986f60.readInt(), c3986f60.readInt());
                        i++;
                    }
                    try {
                        c3986f60.close();
                    } catch (IOException unused9) {
                    }
                    return r136;
                case 11:
                    ?? r137 = new double[i3];
                    while (i < i3) {
                        r137[i] = c3986f60.readFloat();
                        i++;
                    }
                    try {
                        c3986f60.close();
                    } catch (IOException unused10) {
                    }
                    return r137;
                case 12:
                    ?? r138 = new double[i3];
                    while (i < i3) {
                        r138[i] = c3986f60.readDouble();
                        i++;
                    }
                    try {
                        c3986f60.close();
                    } catch (IOException unused11) {
                    }
                    return r138;
                default:
                    try {
                        c3986f60.close();
                    } catch (IOException unused12) {
                    }
                    return null;
            }
        } catch (IOException unused13) {
            if (c3986f60 != null) {
                try {
                    c3986f60.close();
                } catch (IOException unused14) {
                }
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
            c3986f602 = c3986f60;
            if (c3986f602 != null) {
                try {
                    c3986f602.close();
                } catch (IOException unused15) {
                }
            }
            throw th;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(C4988j60.Q[this.a]);
        sb.append(", data length:");
        return AbstractC5894mj.m(sb, this.d.length, ")");
    }

    public C4237g60(long j, byte[] bArr, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = bArr;
    }
}
