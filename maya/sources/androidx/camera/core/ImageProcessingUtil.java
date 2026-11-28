package androidx.camera.core;

import android.graphics.Bitmap;
import android.media.Image;
import android.media.ImageWriter;
import android.util.Log;
import android.view.Surface;
import defpackage.AbstractC9082zT2;
import defpackage.C2466Xs0;
import defpackage.C4937iu0;
import defpackage.InterfaceC7188ru0;
import defpackage.InterfaceC7688tu0;
import defpackage.NM1;
import java.nio.ByteBuffer;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class ImageProcessingUtil {
    public static int a;

    static {
        System.loadLibrary("image_processing_util_jni");
    }

    public static void a(InterfaceC7188ru0 interfaceC7188ru0) {
        if (g(interfaceC7188ru0)) {
            int b = interfaceC7188ru0.b();
            int a2 = interfaceC7188ru0.a();
            int w = interfaceC7188ru0.k()[0].w();
            int w2 = interfaceC7188ru0.k()[1].w();
            int w3 = interfaceC7188ru0.k()[2].w();
            int v = interfaceC7188ru0.k()[0].v();
            int v2 = interfaceC7188ru0.k()[1].v();
            nativeShiftPixel(interfaceC7188ru0.k()[0].r(), w, interfaceC7188ru0.k()[1].r(), w2, interfaceC7188ru0.k()[2].r(), w3, v, v2, b, a2, v, v2, v2);
        }
    }

    public static InterfaceC7188ru0 b(NM1 nm1, byte[] bArr) {
        AbstractC9082zT2.e(nm1.m() == 256);
        bArr.getClass();
        Surface f = nm1.f();
        f.getClass();
        if (nativeWriteJpegToSurface(bArr, f) != 0) {
            return null;
        }
        return nm1.k();
    }

    public static Bitmap c(InterfaceC7188ru0 interfaceC7188ru0) {
        if (interfaceC7188ru0.h() != 35) {
            throw new IllegalArgumentException("Input image format must be YUV_420_888");
        }
        int b = interfaceC7188ru0.b();
        int a2 = interfaceC7188ru0.a();
        int w = interfaceC7188ru0.k()[0].w();
        int w2 = interfaceC7188ru0.k()[1].w();
        int w3 = interfaceC7188ru0.k()[2].w();
        int v = interfaceC7188ru0.k()[0].v();
        int v2 = interfaceC7188ru0.k()[1].v();
        Bitmap createBitmap = Bitmap.createBitmap(interfaceC7188ru0.b(), interfaceC7188ru0.a(), Bitmap.Config.ARGB_8888);
        if (nativeConvertAndroid420ToBitmap(interfaceC7188ru0.k()[0].r(), w, interfaceC7188ru0.k()[1].r(), w2, interfaceC7188ru0.k()[2].r(), w3, v, v2, createBitmap, createBitmap.getRowBytes(), b, a2) == 0) {
            return createBitmap;
        }
        throw new UnsupportedOperationException("YUV to RGB conversion failed");
    }

    public static C2466Xs0 d(InterfaceC7188ru0 interfaceC7188ru0, InterfaceC7688tu0 interfaceC7688tu0, ByteBuffer byteBuffer, int i, boolean z) {
        if (!g(interfaceC7188ru0)) {
            return null;
        }
        System.currentTimeMillis();
        if (i != 0 && i != 90 && i != 180 && i != 270) {
            return null;
        }
        Surface f = interfaceC7688tu0.f();
        int b = interfaceC7188ru0.b();
        int a2 = interfaceC7188ru0.a();
        int w = interfaceC7188ru0.k()[0].w();
        int w2 = interfaceC7188ru0.k()[1].w();
        int w3 = interfaceC7188ru0.k()[2].w();
        int v = interfaceC7188ru0.k()[0].v();
        int v2 = interfaceC7188ru0.k()[1].v();
        if (nativeConvertAndroid420ToABGR(interfaceC7188ru0.k()[0].r(), w, interfaceC7188ru0.k()[1].r(), w2, interfaceC7188ru0.k()[2].r(), w3, v, v2, f, byteBuffer, b, a2, z ? v : 0, z ? v2 : 0, z ? v2 : 0, i) != 0) {
            return null;
        }
        if (Log.isLoggable("MH", 3)) {
            Locale locale = Locale.US;
            System.currentTimeMillis();
            a++;
        }
        InterfaceC7188ru0 k = interfaceC7688tu0.k();
        if (k == null) {
            return null;
        }
        C2466Xs0 c2466Xs0 = new C2466Xs0(k);
        c2466Xs0.c(new C4937iu0(k, interfaceC7188ru0, 0));
        return c2466Xs0;
    }

    public static void e(Bitmap bitmap, ByteBuffer byteBuffer, int i) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, bitmap.getRowBytes(), i, bitmap.getWidth(), bitmap.getHeight(), false);
    }

    public static void f(Bitmap bitmap, ByteBuffer byteBuffer, int i) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, i, bitmap.getRowBytes(), bitmap.getWidth(), bitmap.getHeight(), true);
    }

    public static boolean g(InterfaceC7188ru0 interfaceC7188ru0) {
        return interfaceC7188ru0.h() == 35 && interfaceC7188ru0.k().length == 3;
    }

    public static C2466Xs0 h(InterfaceC7188ru0 interfaceC7188ru0, InterfaceC7688tu0 interfaceC7688tu0, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i) {
        if (!g(interfaceC7188ru0)) {
            return null;
        }
        if ((i == 0 || i == 90 || i == 180 || i == 270) && i > 0) {
            int b = interfaceC7188ru0.b();
            int a2 = interfaceC7188ru0.a();
            int w = interfaceC7188ru0.k()[0].w();
            int w2 = interfaceC7188ru0.k()[1].w();
            int w3 = interfaceC7188ru0.k()[2].w();
            int v = interfaceC7188ru0.k()[1].v();
            Image dequeueInputImage = imageWriter.dequeueInputImage();
            if (dequeueInputImage != null && nativeRotateYUV(interfaceC7188ru0.k()[0].r(), w, interfaceC7188ru0.k()[1].r(), w2, interfaceC7188ru0.k()[2].r(), w3, v, dequeueInputImage.getPlanes()[0].getBuffer(), dequeueInputImage.getPlanes()[0].getRowStride(), dequeueInputImage.getPlanes()[0].getPixelStride(), dequeueInputImage.getPlanes()[1].getBuffer(), dequeueInputImage.getPlanes()[1].getRowStride(), dequeueInputImage.getPlanes()[1].getPixelStride(), dequeueInputImage.getPlanes()[2].getBuffer(), dequeueInputImage.getPlanes()[2].getRowStride(), dequeueInputImage.getPlanes()[2].getPixelStride(), byteBuffer, byteBuffer2, byteBuffer3, b, a2, i) == 0) {
                imageWriter.queueInputImage(dequeueInputImage);
                InterfaceC7188ru0 k = interfaceC7688tu0.k();
                if (k == null) {
                    return null;
                }
                C2466Xs0 c2466Xs0 = new C2466Xs0(k);
                c2466Xs0.c(new C4937iu0(k, interfaceC7188ru0, 1));
                return c2466Xs0;
            }
        }
        return null;
    }

    public static void i(byte[] bArr, Surface surface) {
        surface.getClass();
        nativeWriteJpegToSurface(bArr, surface);
    }

    private static native int nativeConvertAndroid420ToABGR(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, int i5, Surface surface, ByteBuffer byteBuffer4, int i6, int i7, int i8, int i9, int i10, int i11);

    private static native int nativeConvertAndroid420ToBitmap(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, int i5, Bitmap bitmap, int i6, int i7, int i8);

    private static native int nativeCopyBetweenByteBufferAndBitmap(Bitmap bitmap, ByteBuffer byteBuffer, int i, int i2, int i3, int i4, boolean z);

    private static native int nativeRotateYUV(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, ByteBuffer byteBuffer4, int i5, int i6, ByteBuffer byteBuffer5, int i7, int i8, ByteBuffer byteBuffer6, int i9, int i10, ByteBuffer byteBuffer7, ByteBuffer byteBuffer8, ByteBuffer byteBuffer9, int i11, int i12, int i13);

    private static native int nativeShiftPixel(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10);

    private static native int nativeWriteJpegToSurface(byte[] bArr, Surface surface);
}
