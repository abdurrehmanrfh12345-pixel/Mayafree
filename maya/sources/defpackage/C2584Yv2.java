package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: Yv2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2584Yv2 {
    public final InterfaceC0543Ff0 a;
    public final ExecutorService b = Executors.newSingleThreadExecutor(new ThreadFactoryC2720a3(15));
    public final ConcurrentLinkedQueue c = new ConcurrentLinkedQueue();
    public final AtomicBoolean d = new AtomicBoolean(false);
    public final AtomicBoolean e = new AtomicBoolean(false);
    public float[] f = new float[0];
    public final ArrayList g = new ArrayList(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
    public volatile boolean h;
    public volatile long i;
    public volatile long j;
    public volatile boolean k;
    public volatile boolean l;

    public C2584Yv2(C2893ak0 c2893ak0) {
        this.a = c2893ak0;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0119 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(byte[] bArr) {
        float[] fArr;
        float[] fArr2;
        float f;
        float f2;
        int i = 2;
        int length = bArr.length / 2;
        float[] fArr3 = new float[length];
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            fArr3[i3] = ((short) ((bArr[i2] & 255) | (bArr[i2 + 1] << 8))) / 32768.0f;
            i2 += 2;
        }
        float[] fArr4 = this.f;
        if (fArr4.length != 0) {
            int length2 = fArr4.length;
            float[] copyOf = Arrays.copyOf(fArr4, length2 + length);
            System.arraycopy(fArr3, 0, copyOf, length2, length);
            fArr3 = copyOf;
        }
        int i4 = 512;
        float[] fArr5 = new float[512];
        int i5 = 0;
        while (true) {
            int i6 = i5 + 512;
            if (i6 > fArr3.length) {
                break;
            }
            System.arraycopy(fArr3, i5, fArr5, 0, i4);
            float f3 = 0.0f;
            for (int i7 = 0; i7 < i4; i7++) {
                f3 += fArr5[i7];
            }
            float f4 = f3 / i4;
            float f5 = 0.0f;
            for (int i8 = 0; i8 < i4; i8++) {
                float f6 = fArr5[i8] - f4;
                f5 += f6 * f6;
            }
            if (((float) Math.sqrt(f5 / r8)) >= 0.01f) {
                float f7 = 16000;
                int i9 = (int) (f7 / 500.0f);
                if (i9 < i) {
                    i9 = i;
                }
                int i10 = (int) (f7 / 70.0f);
                if (i10 > 256) {
                    i10 = 256;
                }
                if (i10 > i9) {
                    float[] fArr6 = new float[i10 + 1];
                    if (i9 <= i10) {
                        f = 0.0f;
                        int i11 = i9;
                        while (true) {
                            int i12 = 512 - i11;
                            float f8 = 0.0f;
                            float f9 = 0.0f;
                            float f10 = 0.0f;
                            for (int i13 = 0; i13 < i12; i13++) {
                                float f11 = fArr5[i13] - f4;
                                float f12 = fArr5[i13 + i11] - f4;
                                f10 = (f11 * f12) + f10;
                                f8 = (f11 * f11) + f8;
                                f9 = (f12 * f12) + f9;
                            }
                            float f13 = f8 * f9;
                            fArr2 = fArr3;
                            float sqrt = (float) Math.sqrt(f13);
                            float f14 = sqrt > 0.0f ? f10 / sqrt : 0.0f;
                            fArr6[i11] = f14;
                            if (f14 > f) {
                                f = f14;
                            }
                            if (i11 == i10) {
                                break;
                            }
                            i11++;
                            fArr3 = fArr2;
                        }
                    } else {
                        fArr2 = fArr3;
                        f = 0.0f;
                    }
                    if (f >= 0.45f) {
                        float f15 = f * 0.95f;
                        if (i9 <= i10) {
                            while (fArr6[i9] < f15) {
                                if (i9 != i10) {
                                    i9++;
                                }
                            }
                            if (i9 != 0) {
                                f2 = f7 / i9;
                                if (f2 > 0.0f) {
                                    synchronized (this) {
                                        if (this.g.size() < 600) {
                                            this.g.add(Float.valueOf(f2));
                                        }
                                    }
                                }
                                i5 = i6;
                                fArr3 = fArr2;
                                i4 = 512;
                                i = 2;
                            }
                        }
                        i9 = 0;
                        if (i9 != 0) {
                        }
                    }
                    f2 = 0.0f;
                    if (f2 > 0.0f) {
                    }
                    i5 = i6;
                    fArr3 = fArr2;
                    i4 = 512;
                    i = 2;
                }
            }
            fArr2 = fArr3;
            f2 = 0.0f;
            if (f2 > 0.0f) {
            }
            i5 = i6;
            fArr3 = fArr2;
            i4 = 512;
            i = 2;
        }
        float[] fArr7 = fArr3;
        if (i5 < fArr7.length) {
            int length3 = fArr7.length;
            PT2.a(length3, fArr7.length);
            fArr = Arrays.copyOfRange(fArr7, i5, length3);
        } else {
            fArr = new float[0];
        }
        this.f = fArr;
    }

    public final void b(long j) {
        synchronized (this) {
            this.g.clear();
            this.f = new float[0];
        }
        this.c.clear();
        this.i = System.currentTimeMillis() + j;
        this.h = true;
    }
}
