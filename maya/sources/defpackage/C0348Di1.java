package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: Di1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0348Di1 {
    public final OutputStream a;
    public final int b;
    public int c;
    public final ArrayList d = new ArrayList();
    public int e;
    public int f;
    public long g;

    public C0348Di1(FileOutputStream fileOutputStream, int i, int i2) {
        this.a = fileOutputStream;
        this.b = i;
        int[] iArr = AbstractC0452Ei1.a;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(19);
        Charset charset = GC.b;
        byteArrayOutputStream.write("OpusHead".getBytes(charset));
        byteArrayOutputStream.write(1);
        byteArrayOutputStream.write(1);
        byteArrayOutputStream.write(i2 & 255);
        byteArrayOutputStream.write((i2 >>> 8) & 255);
        AbstractC0452Ei1.c(byteArrayOutputStream, 24000);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(0);
        b(2, 0L, Collections.singletonList(byteArrayOutputStream.toByteArray()));
        byte[] bytes = "maya".getBytes(GC.a);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(bytes.length + 16);
        byteArrayOutputStream2.write("OpusTags".getBytes(charset));
        AbstractC0452Ei1.c(byteArrayOutputStream2, bytes.length);
        byteArrayOutputStream2.write(bytes);
        AbstractC0452Ei1.c(byteArrayOutputStream2, 0L);
        b(0, 0L, Collections.singletonList(byteArrayOutputStream2.toByteArray()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0056, code lost:
    
        if (r4 < 5761) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(byte[] bArr) {
        int i;
        int i2;
        int[] iArr = AbstractC0452Ei1.a;
        if (bArr.length != 0) {
            byte b = bArr[0];
            int i3 = (b & 255) >>> 3;
            int i4 = i3 < 12 ? new int[]{480, 960, 1920, 2880}[i3 & 3] : i3 < 16 ? new int[]{480, 960}[i3 & 1] : new int[]{120, 240, 480, 960}[i3 & 3];
            int i5 = b & 3;
            if (i5 != 0) {
                i = 2;
                if (i5 != 1 && i5 != 2) {
                    if (bArr.length >= 2) {
                        i = bArr[1] & 63;
                    }
                }
            } else {
                i = 1;
            }
            i2 = i4 * i;
            if (1 <= i2) {
            }
        }
        i2 = 0;
        if (i2 == 0) {
            return false;
        }
        int length = (bArr.length / 255) + 1;
        int i6 = this.e + length;
        ArrayList arrayList = this.d;
        if ((i6 > 255 || this.f >= 48000) && !arrayList.isEmpty()) {
            b(0, this.g, SK.q0(arrayList));
            arrayList.clear();
            this.e = 0;
            this.f = 0;
        }
        arrayList.add(bArr);
        this.e += length;
        this.f += i2;
        this.g += i2;
        return true;
    }

    public final void b(int i, long j, List list) {
        int[] iArr = AbstractC0452Ei1.a;
        int i2 = this.c;
        this.c = i2 + 1;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Iterator it = list.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            byte[] bArr = (byte[]) it.next();
            int length = bArr.length;
            while (length >= 255) {
                byteArrayOutputStream.write(255);
                length -= 255;
            }
            byteArrayOutputStream.write(length);
            i3 += bArr.length;
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (byteArray.length > 255) {
            throw new IllegalArgumentException("too many segments for one page".toString());
        }
        byte[] bArr2 = new byte[byteArray.length + 27 + i3];
        AbstractC6140ni.k("OggS".getBytes(GC.b), bArr2, 0, 0, 0, 12);
        bArr2[4] = 0;
        bArr2[5] = (byte) i;
        for (int i4 = 0; i4 < 8; i4++) {
            bArr2[6 + i4] = (byte) ((j >>> (i4 * 8)) & 255);
        }
        AbstractC0452Ei1.e(bArr2, this.b & 4294967295L, 14);
        AbstractC0452Ei1.e(bArr2, i2 & 4294967295L, 18);
        bArr2[26] = (byte) byteArray.length;
        AbstractC6140ni.k(byteArray, bArr2, 27, 0, 0, 12);
        int length2 = byteArray.length + 27;
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            byte[] bArr3 = (byte[]) it2.next();
            AbstractC6140ni.k(bArr3, bArr2, length2, 0, 0, 12);
            length2 += bArr3.length;
        }
        AbstractC0452Ei1.e(bArr2, AbstractC0452Ei1.a(bArr2) & 4294967295L, 22);
        this.a.write(bArr2);
    }
}
