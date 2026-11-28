package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import com.getmaya.android.core.MayaForegroundService;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class WZ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MayaForegroundService R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WZ0(CS cs, MayaForegroundService mayaForegroundService, String str) {
        super(2, cs);
        this.R = mayaForegroundService;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((WZ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new WZ0(cs, this.R, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        byte[] byteArray;
        LX2.c(obj);
        Uri parse = Uri.parse(this.S);
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        MayaForegroundService mayaForegroundService = this.R;
        mayaForegroundService.getClass();
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            InputStream openInputStream = mayaForegroundService.getContentResolver().openInputStream(parse);
            if (openInputStream != null) {
                try {
                    BitmapFactory.decodeStream(openInputStream, null, options);
                    PZ2.s(openInputStream, null);
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            int i = 1;
            while (true) {
                int i2 = i * 2;
                if (Math.max(options.outWidth, options.outHeight) / i2 < 1024) {
                    break;
                }
                i = i2;
            }
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inSampleSize = i;
            openInputStream = mayaForegroundService.getContentResolver().openInputStream(parse);
            if (openInputStream == null) {
                return null;
            }
            try {
                Bitmap decodeStream = BitmapFactory.decodeStream(openInputStream, null, options2);
                if (decodeStream == null) {
                    byteArray = null;
                } else {
                    float min = Math.min(1.0f, 1024 / Math.max(decodeStream.getWidth(), decodeStream.getHeight()));
                    if (min < 1.0f) {
                        decodeStream = Bitmap.createScaledBitmap(decodeStream, (int) (decodeStream.getWidth() * min), (int) (decodeStream.getHeight() * min), true);
                    }
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        decodeStream.compress(Bitmap.CompressFormat.JPEG, 85, byteArrayOutputStream);
                        byteArray = byteArrayOutputStream.toByteArray();
                        PZ2.s(byteArrayOutputStream, null);
                    } finally {
                    }
                }
                PZ2.s(openInputStream, null);
                return byteArray;
            } finally {
            }
        } catch (Exception unused) {
            return null;
        } catch (OutOfMemoryError unused2) {
            W5.c("IMAGE decode OOM for shared picture");
            return null;
        }
    }
}
