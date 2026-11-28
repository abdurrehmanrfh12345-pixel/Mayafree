package defpackage;

import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: k60, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5239k60 extends FilterOutputStream {
    public static final byte[] T = "Exif\u0000\u0000".getBytes(Z50.d);
    public final C3485d60 N;
    public final byte[] O;
    public final ByteBuffer P;
    public int Q;
    public int R;
    public int S;

    public C5239k60(ByteArrayOutputStream byteArrayOutputStream, C3485d60 c3485d60) {
        super(new BufferedOutputStream(byteArrayOutputStream, 65536));
        this.O = new byte[1];
        this.P = ByteBuffer.allocate(4);
        this.Q = 0;
        this.N = c3485d60;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x036f, code lost:
    
        ((java.io.FilterOutputStream) r18).out.write(r19, r5, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0374, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x036d, code lost:
    
        if (r6 <= 0) goto L161;
     */
    @Override // java.io.FilterOutputStream, java.io.OutputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void write(byte[] bArr, int i, int i2) {
        C3485d60 c3485d60;
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        int i7 = 1;
        int i8 = i;
        int i9 = i2;
        while (true) {
            int i10 = this.R;
            if ((i10 > 0 || this.S > 0 || this.Q != 2) && i9 > 0) {
                if (i10 > 0) {
                    int min = Math.min(i9, i10);
                    i9 -= min;
                    this.R -= min;
                    i8 += min;
                }
                int i11 = this.S;
                if (i11 > 0) {
                    int min2 = Math.min(i9, i11);
                    ((FilterOutputStream) this).out.write(bArr, i8, min2);
                    i9 -= min2;
                    this.S -= min2;
                    i8 += min2;
                }
                if (i9 == 0) {
                    return;
                }
                int i12 = this.Q;
                int i13 = 4;
                ByteBuffer byteBuffer = this.P;
                if (i12 != 0) {
                    if (i12 == i7) {
                        int min3 = Math.min(i9, 4 - byteBuffer.position());
                        byteBuffer.put(bArr, i8, min3);
                        i8 += min3;
                        i9 -= min3;
                        if (byteBuffer.position() == 2 && byteBuffer.getShort() == -39) {
                            ((FilterOutputStream) this).out.write(byteBuffer.array(), i6, 2);
                            byteBuffer.rewind();
                        }
                        if (byteBuffer.position() < 4) {
                            return;
                        }
                        byteBuffer.rewind();
                        short s = byteBuffer.getShort();
                        if (s == -31) {
                            this.R = (byteBuffer.getShort() & 65535) - 2;
                            this.Q = 2;
                        } else if (s >= -64 && s <= -49 && s != -60 && s != -56 && s != -52) {
                            ((FilterOutputStream) this).out.write(byteBuffer.array(), i6, 4);
                            this.Q = 2;
                        } else {
                            ((FilterOutputStream) this).out.write(byteBuffer.array(), i6, 4);
                            this.S = (byteBuffer.getShort() & 65535) - 2;
                        }
                        byteBuffer.rewind();
                    }
                    i5 = i6;
                    i4 = i7;
                } else {
                    int min4 = Math.min(i9, 2 - byteBuffer.position());
                    byteBuffer.put(bArr, i8, min4);
                    i8 += min4;
                    i9 -= min4;
                    if (byteBuffer.position() < 2) {
                        return;
                    }
                    byteBuffer.rewind();
                    if (byteBuffer.getShort() == -40) {
                        ((FilterOutputStream) this).out.write(byteBuffer.array(), i6, 2);
                        this.Q = i7;
                        byteBuffer.rewind();
                        C2157Ut c2157Ut = new C2157Ut(((FilterOutputStream) this).out, ByteOrder.BIG_ENDIAN, i6);
                        c2157Ut.g((short) -31);
                        int[] iArr = new int[4];
                        int[] iArr2 = new int[4];
                        C5489l60[] c5489l60Arr = C3485d60.c;
                        int i14 = i6;
                        while (true) {
                            c3485d60 = this.N;
                            if (i14 >= i13) {
                                break;
                            }
                            C5489l60 c5489l60 = c5489l60Arr[i14];
                            int i15 = i6;
                            while (true) {
                                C5489l60[] c5489l60Arr2 = C3485d60.c;
                                if (i15 < i13) {
                                    c3485d60.a(i15).remove(c5489l60.b);
                                    i15 += i7;
                                    i13 = 4;
                                }
                            }
                            i14 += i7;
                            i13 = 4;
                        }
                        boolean isEmpty = c3485d60.a(i7).isEmpty();
                        ByteOrder byteOrder = c3485d60.b;
                        if (!isEmpty) {
                            c3485d60.a(i6).put(C3485d60.c[i7].b, Z50.a(0L, byteOrder));
                        }
                        if (!c3485d60.a(2).isEmpty()) {
                            c3485d60.a(i6).put(C3485d60.c[2].b, Z50.a(0L, byteOrder));
                        }
                        if (!c3485d60.a(3).isEmpty()) {
                            c3485d60.a(i7).put(C3485d60.c[3].b, Z50.a(0L, byteOrder));
                        }
                        int i16 = i6;
                        while (true) {
                            C5489l60[] c5489l60Arr3 = C3485d60.c;
                            if (i16 >= 4) {
                                break;
                            }
                            Iterator it = c3485d60.a(i16).entrySet().iterator();
                            int i17 = i6;
                            while (it.hasNext()) {
                                Z50 z50 = (Z50) ((Map.Entry) it.next()).getValue();
                                int i18 = Z50.f[z50.a] * z50.b;
                                if (i18 > 4) {
                                    i17 += i18;
                                }
                            }
                            iArr2[i16] = iArr2[i16] + i17;
                            i16 += i7;
                            i6 = 0;
                        }
                        int i19 = 0;
                        int i20 = 8;
                        while (true) {
                            C5489l60[] c5489l60Arr4 = C3485d60.c;
                            if (i19 >= 4) {
                                break;
                            }
                            if (!c3485d60.a(i19).isEmpty()) {
                                iArr[i19] = i20;
                                i20 += (c3485d60.a(i19).size() * 12) + 6 + iArr2[i19];
                            }
                            i19 += i7;
                        }
                        int i21 = i20 + 8;
                        if (!c3485d60.a(i7).isEmpty()) {
                            c3485d60.a(0).put(C3485d60.c[i7].b, Z50.a(iArr[i7], byteOrder));
                        }
                        if (c3485d60.a(2).isEmpty()) {
                            i3 = i21;
                        } else {
                            i3 = i21;
                            c3485d60.a(0).put(C3485d60.c[2].b, Z50.a(iArr[2], byteOrder));
                        }
                        if (!c3485d60.a(3).isEmpty()) {
                            c3485d60.a(i7).put(C3485d60.c[3].b, Z50.a(iArr[3], byteOrder));
                        }
                        c2157Ut.g((short) i3);
                        c2157Ut.write(T);
                        c2157Ut.g(byteOrder == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
                        c2157Ut.P = byteOrder;
                        c2157Ut.g((short) 42);
                        c2157Ut.d((int) 8);
                        int i22 = 0;
                        while (true) {
                            C5489l60[] c5489l60Arr5 = C3485d60.c;
                            if (i22 >= 4) {
                                break;
                            }
                            if (!c3485d60.a(i22).isEmpty()) {
                                c2157Ut.g((short) c3485d60.a(i22).size());
                                int size = (c3485d60.a(i22).size() * 12) + iArr[i22] + 2 + 4;
                                for (Map.Entry entry : c3485d60.a(i22).entrySet()) {
                                    C5489l60 c5489l602 = (C5489l60) ((HashMap) C3234c60.f.get(i22)).get(entry.getKey());
                                    AbstractC9082zT2.g(c5489l602, "Tag not supported: " + ((String) entry.getKey()) + ". Tag needs to be ported from ExifInterface to ExifData.");
                                    Z50 z502 = (Z50) entry.getValue();
                                    int i23 = Z50.f[z502.a];
                                    int i24 = z502.b;
                                    int i25 = i23 * i24;
                                    c2157Ut.g((short) c5489l602.a);
                                    c2157Ut.g((short) z502.a);
                                    c2157Ut.d(i24);
                                    if (i25 > 4) {
                                        c2157Ut.d(size);
                                        size += i25;
                                    } else {
                                        c2157Ut.write(z502.c);
                                        if (i25 < 4) {
                                            for (int i26 = 4; i25 < i26; i26 = 4) {
                                                c2157Ut.O.write(0);
                                                i25++;
                                            }
                                        }
                                    }
                                }
                                c2157Ut.d((int) 0);
                                Iterator it2 = c3485d60.a(i22).entrySet().iterator();
                                while (it2.hasNext()) {
                                    byte[] bArr2 = ((Z50) ((Map.Entry) it2.next()).getValue()).c;
                                    if (bArr2.length > 4) {
                                        c2157Ut.write(bArr2, 0, bArr2.length);
                                    }
                                }
                            }
                            i22++;
                            i7 = 1;
                        }
                        i4 = i7;
                        i5 = 0;
                        c2157Ut.P = ByteOrder.BIG_ENDIAN;
                    } else {
                        throw new IOException("Not a valid jpeg image, cannot write exif");
                    }
                }
                i7 = i4;
                i6 = i5;
            }
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i) {
        byte[] bArr = this.O;
        bArr[0] = (byte) (i & 255);
        write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }
}
