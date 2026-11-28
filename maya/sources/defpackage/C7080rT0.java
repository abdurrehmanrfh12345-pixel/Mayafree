package defpackage;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityService$TakeScreenshotCallback;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.hardware.HardwareBuffer;
import java.io.ByteArrayOutputStream;

/* renamed from: rT0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7080rT0 implements AccessibilityService$TakeScreenshotCallback {
    public final /* synthetic */ InterfaceC1761Qy a;

    public C7080rT0(C1865Ry c1865Ry) {
        this.a = c1865Ry;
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
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    copy.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    copy.recycle();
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
