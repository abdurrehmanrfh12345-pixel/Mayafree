package defpackage;

import android.graphics.ImageDecoder;
import android.util.Size;

/* renamed from: ut0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C7934ut0 implements ImageDecoder.OnHeaderDecodedListener {
    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        Size size;
        Size size2;
        C1727Qp1 c1727Qp1;
        Size size3;
        Size size4;
        imageDecoder.setAllocator(1);
        size = imageInfo.getSize();
        int width = size.getWidth();
        size2 = imageInfo.getSize();
        int height = size2.getHeight();
        if (width <= 0 || height <= 0) {
            c1727Qp1 = new C1727Qp1(1, 1);
        } else {
            int max = Math.max(width, height);
            if (max <= 1536) {
                c1727Qp1 = new C1727Qp1(Integer.valueOf(width), Integer.valueOf(height));
            } else {
                float f = 1536 / max;
                int i = (int) (width * f);
                if (i < 1) {
                    i = 1;
                }
                int i2 = (int) (height * f);
                c1727Qp1 = new C1727Qp1(Integer.valueOf(i), Integer.valueOf(i2 >= 1 ? i2 : 1));
            }
        }
        int intValue = ((Number) c1727Qp1.N).intValue();
        int intValue2 = ((Number) c1727Qp1.O).intValue();
        size3 = imageInfo.getSize();
        if (intValue == size3.getWidth()) {
            size4 = imageInfo.getSize();
            if (intValue2 == size4.getHeight()) {
                return;
            }
        }
        imageDecoder.setTargetSize(intValue, intValue2);
    }
}
