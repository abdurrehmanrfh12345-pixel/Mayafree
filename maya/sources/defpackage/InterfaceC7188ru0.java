package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.Image;
import androidx.camera.core.ImageProcessingUtil;
import java.nio.ByteBuffer;

/* renamed from: ru0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC7188ru0 extends AutoCloseable {
    default Bitmap A() {
        int h = h();
        if (h == 1) {
            Bitmap createBitmap = Bitmap.createBitmap(b(), a(), Bitmap.Config.ARGB_8888);
            k()[0].r().rewind();
            ImageProcessingUtil.f(createBitmap, k()[0].r(), k()[0].w());
            return createBitmap;
        }
        if (h == 35) {
            return ImageProcessingUtil.c(this);
        }
        if (h != 256) {
            throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + h() + ", only ImageFormat.YUV_420_888 and PixelFormat.RGBA_8888 are supported");
        }
        if (h() != 256) {
            throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + h());
        }
        ByteBuffer r = k()[0].r();
        int capacity = r.capacity();
        byte[] bArr = new byte[capacity];
        r.rewind();
        r.get(bArr);
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, capacity, null);
        if (decodeByteArray != null) {
            return decodeByteArray;
        }
        throw new UnsupportedOperationException("Decode jpeg byte array failed");
    }

    Image N();

    int a();

    int b();

    int h();

    CP[] k();

    InterfaceC3434cu0 p();
}
