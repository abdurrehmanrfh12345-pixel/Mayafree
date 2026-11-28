package com.google.android.libraries.barhopper;

import android.graphics.Bitmap;
import defpackage.AbstractC1815Rl1;
import defpackage.C3054bN2;
import defpackage.C3809eO2;
import defpackage.C4303gM2;
import defpackage.C7663to;
import defpackage.C7913uo;
import defpackage.PL2;
import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class BarhopperV3 implements Closeable {
    public long N;

    private native void closeNative(long j);

    private native long createNativeWithClientOptions(byte[] bArr);

    private native byte[] recognizeBitmapNative(long j, Bitmap bitmap, RecognitionOptions recognitionOptions);

    private native byte[] recognizeBufferNative(long j, int i, int i2, ByteBuffer byteBuffer, RecognitionOptions recognitionOptions);

    private native byte[] recognizeNative(long j, int i, int i2, byte[] bArr, RecognitionOptions recognitionOptions);

    public static C7663to w(byte[] bArr) {
        bArr.getClass();
        try {
            C4303gM2 c4303gM2 = C4303gM2.b;
            C3809eO2 c3809eO2 = C3809eO2.c;
            return C7663to.n(bArr, C4303gM2.b);
        } catch (C3054bN2 e) {
            throw new IllegalStateException("Received unexpected BarhopperResponse buffer: {0}", e);
        }
    }

    public final void c(C7913uo c7913uo) {
        if (this.N != 0) {
            return;
        }
        try {
            int c = c7913uo.c();
            byte[] bArr = new byte[c];
            PL2 pl2 = new PL2(bArr, c);
            c7913uo.l(pl2);
            if (c - pl2.e != 0) {
                throw new IllegalStateException("Did not write as much data as expected.");
            }
            long createNativeWithClientOptions = createNativeWithClientOptions(bArr);
            this.N = createNativeWithClientOptions;
            if (createNativeWithClientOptions == 0) {
                throw new IllegalArgumentException("Failed to create native pointer with client options.");
            }
        } catch (IOException e) {
            throw new RuntimeException(AbstractC1815Rl1.g("Serializing ", C7913uo.class.getName(), " to a byte array threw an IOException (should never happen)."), e);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j = this.N;
        if (j != 0) {
            closeNative(j);
            this.N = 0L;
        }
    }

    public final C7663to d(int i, int i2, ByteBuffer byteBuffer, RecognitionOptions recognitionOptions) {
        long j = this.N;
        if (j != 0) {
            return w(recognizeBufferNative(j, i, i2, byteBuffer, recognitionOptions));
        }
        throw new IllegalStateException("Native pointer does not exist.");
    }

    public final C7663to g(int i, int i2, byte[] bArr, RecognitionOptions recognitionOptions) {
        long j = this.N;
        if (j != 0) {
            return w(recognizeNative(j, i, i2, bArr, recognitionOptions));
        }
        throw new IllegalStateException("Native pointer does not exist.");
    }

    public final C7663to m(Bitmap bitmap, RecognitionOptions recognitionOptions) {
        if (this.N == 0) {
            throw new IllegalStateException("Native pointer does not exist.");
        }
        Bitmap.Config config = bitmap.getConfig();
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        if (config != config2) {
            "Input bitmap config is not ARGB_8888. Converting it to ARGB_8888 from ".concat(String.valueOf(bitmap.getConfig()));
            bitmap = bitmap.copy(config2, bitmap.isMutable());
        }
        return w(recognizeBitmapNative(this.N, bitmap, recognitionOptions));
    }
}
