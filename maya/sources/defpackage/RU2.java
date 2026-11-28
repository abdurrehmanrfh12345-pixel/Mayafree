package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import java.io.ByteArrayOutputStream;
import java.util.Base64;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class RU2 {
    public static C1854Rv0 a;

    public static C1727Qp1 a(byte[] bArr) {
        Bitmap bitmap;
        C1727Qp1 c1727Qp1 = null;
        try {
            bitmap = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        } catch (Throwable unused) {
            bitmap = null;
        }
        if (bitmap == null) {
            return null;
        }
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            byte[] b = b(bitmap);
            if (b != null && width > 0 && height > 0) {
                c1727Qp1 = new C1727Qp1(b, new C6216o02(width, height, "custom", width + "x" + height));
            }
        } catch (Throwable unused2) {
        }
        bitmap.recycle();
        return c1727Qp1;
    }

    public static byte[] b(Bitmap bitmap) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((bitmap.getWidth() * bitmap.getHeight()) / 4);
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 92, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                PZ2.s(byteArrayOutputStream, null);
                return byteArray;
            } finally {
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Bitmap c(Bitmap bitmap, C6216o02 c6216o02) {
        Rect rect;
        Rect rect2;
        int width = bitmap.getWidth();
        int i = c6216o02.d;
        int i2 = c6216o02.c;
        if (width == i2 && bitmap.getHeight() == i) {
            return bitmap;
        }
        double width2 = bitmap.getWidth() / bitmap.getHeight();
        double b = c6216o02.b();
        if (Math.abs(width2 - b) < 0.001d) {
            rect2 = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        } else {
            if (width2 > b) {
                int height = (int) (bitmap.getHeight() * b);
                int width3 = bitmap.getWidth();
                if (height > width3) {
                    height = width3;
                }
                int width4 = (bitmap.getWidth() - height) / 2;
                rect = new Rect(width4, 0, height + width4, bitmap.getHeight());
            } else {
                int width5 = (int) (bitmap.getWidth() / b);
                int height2 = bitmap.getHeight();
                if (width5 > height2) {
                    width5 = height2;
                }
                int height3 = bitmap.getHeight() - width5;
                int i3 = i > i2 ? (int) (height3 * 0.35d) : height3 / 2;
                rect = new Rect(0, i3, bitmap.getWidth(), width5 + i3);
            }
            rect2 = rect;
        }
        Bitmap createBitmap = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
        new Canvas(createBitmap).drawBitmap(bitmap, rect2, new Rect(0, 0, i2, i), new Paint(3));
        return createBitmap;
    }

    public static byte[] d(byte[] bArr, C6216o02 c6216o02) {
        Bitmap bitmap;
        try {
            bitmap = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        } catch (Throwable unused) {
            bitmap = null;
        }
        if (bitmap == null) {
            return null;
        }
        try {
            Bitmap c = c(bitmap, c6216o02);
            byte[] b = b(c);
            if (c != bitmap) {
                c.recycle();
            }
            bitmap.recycle();
            return b;
        } catch (Throwable unused2) {
            bitmap.recycle();
            return null;
        }
    }

    public static String e(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (!AbstractC5857mZ2.c(charAt)) {
                sb.append(charAt);
            }
        }
        return sb.toString().toUpperCase(Locale.ROOT);
    }

    public static String f(String str) {
        Object rk1;
        List d0;
        if (str == null) {
            return null;
        }
        try {
            d0 = AbstractC1564Pa2.d0(str, new char[]{'.'}, 0, 6);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (d0.size() < 2) {
            return null;
        }
        String optString = new JSONObject(new String(Base64.getUrlDecoder().decode(AbstractC1564Pa2.T(((((String) d0.get(1)).length() + 3) / 4) * 4, (String) d0.get(1))), GC.a)).optString("sub");
        boolean z = !AbstractC2396Xa2.p(optString);
        rk1 = optString;
        if (!z) {
            rk1 = null;
        }
        return (String) (rk1 instanceof RK1 ? null : rk1);
    }

    public static void g(int i, int i2) {
        String m;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                m = TU2.m("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    throw new IllegalArgumentException(AbstractC4244g8.j("negative size: ", i2));
                }
                m = TU2.m("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(m);
        }
    }

    public static void h(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException((i < 0 || i > i3) ? j(i, "start index", i3) : (i2 < 0 || i2 > i3) ? j(i2, "end index", i3) : TU2.m("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    public static void i(String str, boolean z) {
        if (!z) {
            throw new IllegalStateException(str);
        }
    }

    public static String j(int i, String str, int i2) {
        if (i < 0) {
            return TU2.m("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return TU2.m("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        throw new IllegalArgumentException(AbstractC4244g8.j("negative size: ", i2));
    }
}
