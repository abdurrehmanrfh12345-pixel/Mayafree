package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public abstract class YR2 {
    public static C1854Rv0 a;

    public static String a(String str) {
        byte[] digest = MessageDigest.getInstance("SHA-256").digest(AbstractC1564Pa2.s0(str).toString().getBytes(GC.a));
        StringBuilder sb = new StringBuilder("k:");
        for (int i = 0; i < 4; i++) {
            byte b = digest[i];
            char[] cArr = C1898Sg0.f;
            sb.append(cArr[(b & 255) >>> 4]);
            sb.append(cArr[b & 15]);
        }
        return sb.toString();
    }

    public static Bitmap b(int i, Context context, String str) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            int i2 = 1;
            options.inJustDecodeBounds = true;
            InputStream d = d(context, str);
            if (d != null) {
                try {
                    BitmapFactory.decodeStream(d, null, options);
                    PZ2.s(d, null);
                } finally {
                }
            }
            if (options.outWidth > 0 && options.outHeight > 0) {
                while (true) {
                    int i3 = i2 * 2;
                    if (Math.max(options.outWidth, options.outHeight) / i3 < i) {
                        break;
                    }
                    i2 = i3;
                }
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inSampleSize = i2;
                d = d(context, str);
                if (d == null) {
                    return null;
                }
                try {
                    Bitmap decodeStream = BitmapFactory.decodeStream(d, null, options2);
                    PZ2.s(d, null);
                    return decodeStream;
                } finally {
                }
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static S7 c(String str) {
        String v0 = AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(str).toString(), '/');
        for (S7 s7 : S7.values()) {
            if (TX2.b(s7.O, v0)) {
                return s7;
            }
        }
        return null;
    }

    public static InputStream d(Context context, String str) {
        if (AbstractC2396Xa2.u(str, "content://", false)) {
            return context.getContentResolver().openInputStream(Uri.parse(str));
        }
        File file = new File(str);
        if (!file.isFile()) {
            file = null;
        }
        if (file != null) {
            return new FileInputStream(file);
        }
        return null;
    }
}
