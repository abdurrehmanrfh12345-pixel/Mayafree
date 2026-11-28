package defpackage;

import androidx.security.crypto.MasterKey;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.zip.CRC32;

/* renamed from: Et2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0497Et2 {
    public final File a;
    public final String c;
    public int j;
    public int l;
    public FileOutputStream m;
    public final int b = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
    public long[] d = new long[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
    public long[] e = new long[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
    public float[] f = new float[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
    public float[] g = new float[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
    public byte[] h = new byte[65536];
    public boolean[] i = new boolean[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
    public final HashMap k = new HashMap();

    public C0497Et2(File file, String str) {
        this.a = file;
        this.c = str;
    }

    public final void a() {
        int i;
        int i2 = this.l;
        if (i2 < 256 || i2 < this.k.size()) {
            return;
        }
        int i3 = this.b;
        try {
            FileOutputStream fileOutputStream = this.m;
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
        } catch (Throwable unused) {
        }
        this.m = null;
        File file = this.a;
        File file2 = new File(file.getParentFile(), AbstractC5894mj.j(file.getName(), ".tmp"));
        FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
        try {
            fileOutputStream2.write(AbstractC8324wR2.g(i3, this.c));
            int i4 = this.j;
            int i5 = 0;
            while (i5 < i4) {
                if (this.i[i5]) {
                    i = i5;
                    fileOutputStream2.write(d(1, this.d[i5], this.e[i5], this.f[i5], AbstractC6140ni.m(this.h, i5 * i3, (i5 + 1) * i3)));
                } else {
                    i = i5;
                }
                i5 = i + 1;
            }
            fileOutputStream2.flush();
            try {
                fileOutputStream2.getFD().sync();
            } catch (Throwable unused2) {
            }
            PZ2.s(fileOutputStream2, null);
            if (!file2.renameTo(file)) {
                AbstractC1250Ma0.e(file2, file, true);
                file2.delete();
            }
            this.l = 0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                PZ2.s(fileOutputStream2, th);
                throw th2;
            }
        }
    }

    public final C1727Qp1 b(float[] fArr) {
        int length = fArr.length;
        int i = this.b;
        if (length != i) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        HashMap hashMap = this.k;
        long[] jArr = new long[hashMap.size()];
        double[] dArr = new double[hashMap.size()];
        int i2 = this.j;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            if (this.i[i4]) {
                int i5 = i4 * i;
                float f = 0.0f;
                for (int i6 = 0; i6 < i; i6++) {
                    f += fArr[i6] * this.h[i5 + i6];
                }
                jArr[i3] = this.d[i4];
                dArr[i3] = f * this.g[i4];
                i3++;
            }
        }
        return new C1727Qp1(jArr, dArr);
    }

    public final void c(long j, long j2, float f, byte[] bArr) {
        int i;
        HashMap hashMap = this.k;
        Integer num = (Integer) hashMap.get(Long.valueOf(j));
        int i2 = this.b;
        if (num != null) {
            i = num.intValue();
        } else {
            int i3 = this.j;
            long[] jArr = this.d;
            if (i3 == jArr.length) {
                int length = jArr.length * 2;
                this.d = Arrays.copyOf(jArr, length);
                this.e = Arrays.copyOf(this.e, length);
                this.f = Arrays.copyOf(this.f, length);
                this.g = Arrays.copyOf(this.g, length);
                this.i = Arrays.copyOf(this.i, length);
                this.h = Arrays.copyOf(this.h, length * i2);
            }
            i = this.j;
            this.j = i + 1;
        }
        if (num != null) {
            this.l++;
        }
        this.d[i] = j;
        this.e[i] = j2;
        this.f[i] = f;
        System.arraycopy(bArr, 0, this.h, i * i2, i2);
        long j3 = 0;
        for (byte b : bArr) {
            j3 += b * b;
        }
        this.g[i] = j3 == 0 ? 0.0f : (float) (1.0d / Math.sqrt(j3));
        this.i[i] = true;
        hashMap.put(Long.valueOf(j), Integer.valueOf(i));
    }

    public final byte[] d(int i, long j, long j2, float f, byte[] bArr) {
        int i2 = i == 1 ? this.b + 25 : 13;
        ByteBuffer order = ByteBuffer.allocate(i2).order(ByteOrder.LITTLE_ENDIAN);
        order.put((byte) i).putLong(j);
        if (i == 1) {
            order.putLong(j2).putFloat(f).put(bArr);
        }
        CRC32 crc32 = new CRC32();
        crc32.update(order.array(), 0, i2 - 4);
        order.putInt((int) crc32.getValue());
        return order.array();
    }

    public final void e(long j) {
        Long valueOf = Long.valueOf(j);
        HashMap hashMap = this.k;
        if (hashMap.containsKey(valueOf)) {
            byte[] d = d(2, j, 0L, 0.0f, null);
            FileOutputStream fileOutputStream = this.m;
            if (fileOutputStream == null) {
                fileOutputStream = new FileOutputStream(this.a, true);
                this.m = fileOutputStream;
            }
            fileOutputStream.write(d);
            Integer num = (Integer) hashMap.remove(Long.valueOf(j));
            if (num != null) {
                this.i[num.intValue()] = false;
            }
            this.l++;
        }
    }
}
