package defpackage;

import androidx.security.crypto.MasterKey;
import com.getmaya.android.data.memory.search.MemEmbedNative;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.security.GeneralSecurityException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: rO2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7062rO2 {
    public static final byte[] a = {77, 86, 80, 49};
    public static C1854Rv0 b;

    public static float[] a(float[] fArr) {
        double d = 0.0d;
        for (int i = 0; i < 256; i++) {
            double d2 = fArr[i];
            d += d2 * d2;
        }
        double sqrt = Math.sqrt(d);
        if (sqrt == 0.0d) {
            return new float[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
        }
        float[] fArr2 = new float[MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE];
        for (int i2 = 0; i2 < 256; i2++) {
            fArr2[i2] = (float) (fArr[i2] / sqrt);
        }
        return fArr2;
    }

    public static boolean b(File file) {
        return new File(file, "model.onnx").isFile() && new File(file, "model.onnx_data").isFile() && new File(file, "tokenizer.bin").isFile();
    }

    public static final C9119zd c(C0669Gk2 c0669Gk2) {
        C9119zd c9119zd = c0669Gk2.a;
        c9119zd.getClass();
        long j = c0669Gk2.b;
        return c9119zd.subSequence(C4904il2.e(j), C4904il2.d(j));
    }

    public static final C9119zd d(C0669Gk2 c0669Gk2, int i) {
        C9119zd c9119zd = c0669Gk2.a;
        long j = c0669Gk2.b;
        return c9119zd.subSequence(C4904il2.d(j), Math.min(C4904il2.d(j) + i, c0669Gk2.a.N.length()));
    }

    public static final C9119zd e(C0669Gk2 c0669Gk2, int i) {
        C9119zd c9119zd = c0669Gk2.a;
        long j = c0669Gk2.b;
        return c9119zd.subSequence(Math.max(0, C4904il2.e(j) - i), C4904il2.e(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v23 */
    public static InterfaceC4669hp1 f(BufferedInputStream bufferedInputStream, byte[] bArr, String str, long j, N2 n2) {
        Throwable th;
        byte[] bArr2;
        GeneralSecurityException generalSecurityException;
        byte[] bArr3;
        byte[] bArr4;
        byte[] bArr5;
        byte[] bArr6;
        IOException iOException;
        byte[] bArr7;
        byte[] bArr8;
        byte[] bArr9;
        BufferedInputStream bufferedInputStream2 = bufferedInputStream;
        if (bArr.length != 32) {
            return new C4167fp1(8, AbstractC5894mj.i("key is ", bArr.length, " bytes"));
        }
        Inflater inflater = new Inflater();
        byte[] bArr10 = 28;
        try {
            try {
                byte[] bArr11 = new byte[28];
                if (!i(bufferedInputStream2, bArr11, 28)) {
                    C4167fp1 c4167fp1 = new C4167fp1(1, "shorter than a header");
                    inflater.end();
                    return c4167fp1;
                }
                for (int i = 0; i < 4; i++) {
                    if (bArr11[i] != a[i]) {
                        C4167fp1 c4167fp12 = new C4167fp1(1, "no magic");
                        inflater.end();
                        return c4167fp12;
                    }
                }
                int i2 = bArr11[4] & 255;
                int i3 = bArr11[5] & 255;
                if (i2 != 1) {
                    C4167fp1 c4167fp13 = new C4167fp1(2, "format " + i2);
                    inflater.end();
                    return c4167fp13;
                }
                if (i3 != 1) {
                    C4167fp1 c4167fp14 = new C4167fp1(2, "method " + i3);
                    inflater.end();
                    return c4167fp14;
                }
                int k = k(bArr11);
                long l = l(8, bArr11);
                long m = m(bArr11);
                if (k >= 1 && k <= 1023 && l >= 1024 && l <= 4194304 && m > 0) {
                    int i4 = k + 28;
                    byte[] bArr12 = new byte[i4];
                    System.arraycopy(bArr11, 0, bArr12, 0, 28);
                    byte[] bArr13 = new byte[k];
                    if (!i(bufferedInputStream2, bArr13, k)) {
                        C4167fp1 c4167fp15 = new C4167fp1(1, "truncated name");
                        inflater.end();
                        return c4167fp15;
                    }
                    System.arraycopy(bArr13, 0, bArr12, 28, k);
                    String str2 = new String(bArr13, GC.a);
                    if (!TX2.b(str2, str)) {
                        C4167fp1 c4167fp16 = new C4167fp1(3, "is '" + AbstractC1564Pa2.p0(60, str2) + "'");
                        inflater.end();
                        return c4167fp16;
                    }
                    if (m != j) {
                        C4167fp1 c4167fp17 = new C4167fp1(3, "plaintext size " + m);
                        inflater.end();
                        return c4167fp17;
                    }
                    int i5 = (int) l;
                    long j2 = i5;
                    long j3 = ((m + j2) - 1) / j2;
                    int i6 = i5 + (i5 >> 8) + 80;
                    byte[] bArr14 = new byte[i6];
                    byte[] bArr15 = new byte[i6];
                    long j4 = j2;
                    try {
                        byte[] bArr16 = new byte[Math.min(i5, 262144)];
                        try {
                            try {
                                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
                                byte[] bArr17 = new byte[12];
                                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                                byte[] bArr18 = bArr14;
                                SecretKeySpec secretKeySpec2 = secretKeySpec;
                                System.arraycopy(bArr11, 20, bArr17, 0, 8);
                                byte[] bArr19 = new byte[k + 33];
                                System.arraycopy(bArr12, 0, bArr19, 0, i4);
                                byte[] bArr20 = new byte[4];
                                long j5 = 0;
                                long j6 = 0;
                                while (j5 < j3) {
                                    long j7 = j3 - 1;
                                    int i7 = i4;
                                    byte b2 = j5 == j7 ? (byte) 1 : (byte) 0;
                                    if (!i(bufferedInputStream2, bArr20, 4)) {
                                        C4167fp1 c4167fp18 = new C4167fp1(5, "ends before chunk " + j5 + " of " + j3);
                                        AbstractC6140ni.o(bArr15);
                                        AbstractC6140ni.o(bArr16);
                                        inflater.end();
                                        return c4167fp18;
                                    }
                                    long j8 = j3;
                                    byte[] bArr21 = bArr17;
                                    long l2 = l(0, bArr20);
                                    byte[] bArr22 = bArr20;
                                    if (l2 < 16 || l2 > i6) {
                                        C4167fp1 c4167fp19 = new C4167fp1(5, "chunk " + j5 + " length " + l2);
                                        AbstractC6140ni.o(bArr15);
                                        AbstractC6140ni.o(bArr16);
                                        inflater.end();
                                        return c4167fp19;
                                    }
                                    int i8 = (int) l2;
                                    byte[] bArr23 = bArr18;
                                    if (!i(bufferedInputStream2, bArr23, i8)) {
                                        C4167fp1 c4167fp110 = new C4167fp1(5, "chunk " + j5 + " is cut short");
                                        AbstractC6140ni.o(bArr15);
                                        AbstractC6140ni.o(bArr16);
                                        inflater.end();
                                        return c4167fp110;
                                    }
                                    byte[] bArr24 = bArr21;
                                    h(bArr24, j5, 8);
                                    h(bArr19, j5, i7);
                                    bArr19[k + 32] = b2;
                                    try {
                                        int i9 = i6;
                                        int i10 = k;
                                        Cipher cipher2 = cipher;
                                        SecretKeySpec secretKeySpec3 = secretKeySpec2;
                                        cipher2.init(2, secretKeySpec3, new GCMParameterSpec(128, bArr24));
                                        cipher2.updateAAD(bArr19);
                                        int doFinal = cipher2.doFinal(bArr23, 0, i8, bArr15, 0);
                                        long j9 = j4;
                                        long j10 = b2 != 0 ? m - (j9 * j7) : j9;
                                        inflater.reset();
                                        inflater.setInput(bArr15, 0, doFinal);
                                        byte[] bArr25 = bArr23;
                                        long j11 = 0;
                                        while (true) {
                                            if (inflater.finished()) {
                                                bArr9 = bArr25;
                                                break;
                                            }
                                            bArr9 = bArr25;
                                            try {
                                                int inflate = inflater.inflate(bArr16);
                                                if (inflate != 0) {
                                                    Cipher cipher3 = cipher2;
                                                    byte[] bArr26 = bArr24;
                                                    j11 += inflate;
                                                    if (j11 > j10) {
                                                        C4167fp1 c4167fp111 = new C4167fp1(5, "chunk " + j5 + " inflates past its size");
                                                        AbstractC6140ni.o(bArr15);
                                                        AbstractC6140ni.o(bArr16);
                                                        inflater.end();
                                                        return c4167fp111;
                                                    }
                                                    try {
                                                        n2.g(inflate, bArr16);
                                                        bArr25 = bArr9;
                                                        bArr24 = bArr26;
                                                        cipher2 = cipher3;
                                                    } catch (Exception e) {
                                                        C4167fp1 c4167fp112 = new C4167fp1(6, e.getClass().getSimpleName());
                                                        AbstractC6140ni.o(bArr15);
                                                        AbstractC6140ni.o(bArr16);
                                                        inflater.end();
                                                        return c4167fp112;
                                                    }
                                                } else {
                                                    if (inflater.needsInput() || inflater.needsDictionary()) {
                                                        break;
                                                    }
                                                    bArr25 = bArr9;
                                                }
                                            } catch (DataFormatException unused) {
                                                C4167fp1 c4167fp113 = new C4167fp1(5, "chunk " + j5 + " does not inflate");
                                                AbstractC6140ni.o(bArr15);
                                                AbstractC6140ni.o(bArr16);
                                                inflater.end();
                                                return c4167fp113;
                                            }
                                        }
                                        Cipher cipher4 = cipher2;
                                        byte[] bArr27 = bArr24;
                                        if (inflater.finished() && j11 == j10 && inflater.getRemaining() == 0) {
                                            j6 += j11;
                                            j5++;
                                            bufferedInputStream2 = bufferedInputStream;
                                            secretKeySpec2 = secretKeySpec3;
                                            bArr19 = bArr19;
                                            bArr17 = bArr27;
                                            i6 = i9;
                                            k = i10;
                                            i4 = i7;
                                            cipher = cipher4;
                                            j3 = j8;
                                            bArr20 = bArr22;
                                            bArr18 = bArr9;
                                            j4 = j9;
                                        }
                                        C4167fp1 c4167fp114 = new C4167fp1(5, "chunk " + j5 + " is " + j11 + " bytes, not " + j10);
                                        AbstractC6140ni.o(bArr15);
                                        AbstractC6140ni.o(bArr16);
                                        inflater.end();
                                        return c4167fp114;
                                    } catch (AEADBadTagException unused2) {
                                        C4167fp1 c4167fp115 = new C4167fp1(4, "chunk " + j5 + " of " + j8);
                                        AbstractC6140ni.o(bArr15);
                                        AbstractC6140ni.o(bArr16);
                                        inflater.end();
                                        return c4167fp115;
                                    }
                                }
                                long j12 = j6;
                                if (bufferedInputStream.read() != -1) {
                                    C4167fp1 c4167fp116 = new C4167fp1(5, "bytes after the last chunk");
                                    AbstractC6140ni.o(bArr15);
                                    AbstractC6140ni.o(bArr16);
                                    inflater.end();
                                    return c4167fp116;
                                }
                                InterfaceC4669hp1 c4418gp1 = j12 == m ? new C4418gp1(j12) : new C4167fp1(5, j12 + " of " + m + " bytes");
                                AbstractC6140ni.o(bArr15);
                                AbstractC6140ni.o(bArr16);
                                inflater.end();
                                return c4418gp1;
                            } catch (IOException e2) {
                                iOException = e2;
                                bArr8 = bArr15;
                                bArr7 = bArr16;
                                C4167fp1 c4167fp117 = new C4167fp1(7, iOException.getClass().getSimpleName());
                                if (bArr8 != null) {
                                    AbstractC6140ni.o(bArr8);
                                }
                                if (bArr7 != null) {
                                    AbstractC6140ni.o(bArr7);
                                }
                                inflater.end();
                                return c4167fp117;
                            } catch (GeneralSecurityException e3) {
                                generalSecurityException = e3;
                                bArr4 = bArr15;
                                bArr3 = bArr16;
                                C4167fp1 c4167fp118 = new C4167fp1(8, generalSecurityException.getClass().getSimpleName());
                                if (bArr4 != null) {
                                    AbstractC6140ni.o(bArr4);
                                }
                                if (bArr3 != null) {
                                    AbstractC6140ni.o(bArr3);
                                }
                                inflater.end();
                                return c4167fp118;
                            }
                        } catch (OutOfMemoryError unused3) {
                            bArr6 = bArr15;
                            bArr5 = bArr16;
                            C4167fp1 c4167fp119 = new C4167fp1(6, "out of memory");
                            if (bArr6 != null) {
                                AbstractC6140ni.o(bArr6);
                            }
                            if (bArr5 != null) {
                                AbstractC6140ni.o(bArr5);
                            }
                            inflater.end();
                            return c4167fp119;
                        } catch (Throwable th2) {
                            th = th2;
                            bArr2 = bArr15;
                            bArr10 = bArr16;
                            if (bArr2 != null) {
                                AbstractC6140ni.o(bArr2);
                            }
                            if (bArr10 != 0) {
                                AbstractC6140ni.o(bArr10);
                            }
                            inflater.end();
                            throw th;
                        }
                    } catch (IOException e4) {
                        iOException = e4;
                        bArr8 = bArr15;
                        bArr7 = null;
                    } catch (OutOfMemoryError unused4) {
                        bArr6 = bArr15;
                        bArr5 = null;
                    } catch (GeneralSecurityException e5) {
                        generalSecurityException = e5;
                        bArr4 = bArr15;
                        bArr3 = null;
                    } catch (Throwable th3) {
                        th = th3;
                        bArr2 = bArr15;
                        bArr10 = 0;
                    }
                }
                C4167fp1 c4167fp120 = new C4167fp1(1, "header out of range");
                inflater.end();
                return c4167fp120;
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (IOException e6) {
            iOException = e6;
            bArr7 = null;
            bArr8 = null;
        } catch (OutOfMemoryError unused5) {
            bArr5 = null;
            bArr6 = null;
        } catch (GeneralSecurityException e7) {
            generalSecurityException = e7;
            bArr3 = null;
            bArr4 = null;
        } catch (Throwable th5) {
            th = th5;
            bArr10 = 0;
            bArr2 = null;
        }
    }

    public static AbstractC8312wO2 g(File file, int i) {
        if (!b(file)) {
            return Z20.b;
        }
        if (!MemEmbedNative.INSTANCE.getAvailable()) {
            return Z20.c;
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(new File(file, "tokenizer.bin"), "r");
            try {
                C0863Ih0 c0863Ih0 = new C0863Ih0(randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, randomAccessFile.length()));
                PZ2.s(randomAccessFile, null);
                long nativeOpen = MemEmbedNative.nativeOpen(new File(file, "model.onnx").getAbsolutePath(), i);
                if (nativeOpen == 0) {
                    String nativeLastError = MemEmbedNative.nativeLastError();
                    if (nativeLastError == null) {
                        nativeLastError = "?";
                    }
                    return new Y20("model: ".concat(AbstractC1564Pa2.p0(120, nativeLastError)));
                }
                if (MemEmbedNative.nativeDims(nativeOpen) < 256) {
                    MemEmbedNative.nativeClose(nativeOpen);
                    return new Y20("model dims");
                }
                String p0 = AbstractC1564Pa2.p0(12, c0863Ih0.d);
                long length = new File(file, "model.onnx").length();
                long length2 = new File(file, "model.onnx_data").length();
                StringBuilder n = AbstractC8195vw.n("eg2-q4:256:tok-", p0, ":", length);
                n.append(":");
                n.append(length2);
                return new C2721a30(new C2972b30(c0863Ih0, nativeOpen, n.toString()));
            } finally {
            }
        } catch (Throwable th) {
            return new Y20("tokenizer ".concat(th.getClass().getSimpleName()));
        }
    }

    public static void h(byte[] bArr, long j, int i) {
        bArr[i] = (byte) (j >> 24);
        bArr[i + 1] = (byte) (j >> 16);
        bArr[i + 2] = (byte) (j >> 8);
        bArr[i + 3] = (byte) j;
    }

    public static boolean i(BufferedInputStream bufferedInputStream, byte[] bArr, int i) {
        int i2;
        int i3 = 0;
        while (i3 < i) {
            try {
                i2 = bufferedInputStream.read(bArr, i3, i - i3);
            } catch (EOFException unused) {
                i2 = -1;
            }
            if (i2 < 0) {
                return false;
            }
            i3 += i2;
        }
        return true;
    }

    public static String j(File file) {
        if (!b(file)) {
            return null;
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(new File(file, "tokenizer.bin"), "r");
            try {
                byte[] bArr = new byte[32];
                randomAccessFile.seek(randomAccessFile.length() - 32);
                randomAccessFile.readFully(bArr);
                String str = "eg2-q4:256:tok-" + AbstractC1564Pa2.p0(12, AbstractC6140ni.y(bArr, "", null, null, C4718i10.R, 30)) + ":" + new File(file, "model.onnx").length() + ":" + new File(file, "model.onnx_data").length();
                PZ2.s(randomAccessFile, null);
                return str;
            } finally {
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int k(byte[] bArr) {
        return (bArr[7] & 255) | ((bArr[6] & 255) << 8);
    }

    public static long l(int i, byte[] bArr) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    public static long m(byte[] bArr) {
        return (l(12, bArr) << 32) | l(16, bArr);
    }
}
