package defpackage;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityService$TakeScreenshotCallback;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.hardware.HardwareBuffer;
import java.io.ByteArrayOutputStream;

/* renamed from: qT0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6831qT0 implements AccessibilityService$TakeScreenshotCallback {
    public final /* synthetic */ InterfaceC1761Qy a;
    public final /* synthetic */ int b;

    public C6831qT0(C1865Ry c1865Ry, int i) {
        this.a = c1865Ry;
        this.b = i;
    }

    public final void onFailure(int i) {
        if (this.a.c()) {
            this.a.k(null);
        }
    }

    public final void onSuccess(AccessibilityService.ScreenshotResult screenshotResult) {
        HardwareBuffer hardwareBuffer;
        ColorSpace colorSpace;
        Bitmap wrapHardwareBuffer;
        Bitmap copy;
        byte[] bArr = null;
        try {
            hardwareBuffer = screenshotResult.getHardwareBuffer();
            try {
                colorSpace = screenshotResult.getColorSpace();
                wrapHardwareBuffer = Bitmap.wrapHardwareBuffer(hardwareBuffer, colorSpace);
                if (wrapHardwareBuffer != null) {
                    try {
                        copy = wrapHardwareBuffer.copy(Bitmap.Config.ARGB_8888, false);
                    } finally {
                        wrapHardwareBuffer.recycle();
                    }
                } else {
                    copy = null;
                }
                if (wrapHardwareBuffer != null) {
                }
                try {
                    hardwareBuffer.close();
                } catch (Throwable unused) {
                }
                if (copy != null) {
                    int i = this.b;
                    float max = 768 / Math.max(copy.getWidth(), copy.getHeight());
                    int width = (int) (copy.getWidth() * max);
                    if (width < 2) {
                        width = 2;
                    }
                    int i2 = (width / 2) * 2;
                    int height = (int) (copy.getHeight() * max);
                    if (height < 2) {
                        height = 2;
                    }
                    int i3 = (height / 2) * 2;
                    Bitmap createScaledBitmap = Bitmap.createScaledBitmap(copy, i2, i3, true);
                    if (createScaledBitmap != copy) {
                        copy.recycle();
                    }
                    if (XO.j == 0 && i2 > 0 && i3 > 0) {
                        XO.j = i2;
                        XO.k = i3;
                    }
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    createScaledBitmap.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
                    createScaledBitmap.recycle();
                    bArr = byteArrayOutputStream.toByteArray();
                }
            } catch (Throwable th) {
                try {
                    hardwareBuffer.close();
                } catch (Throwable unused2) {
                }
                throw th;
            }
        } catch (Exception unused3) {
        }
        if (this.a.c()) {
            this.a.k(bArr);
        }
    }
}
