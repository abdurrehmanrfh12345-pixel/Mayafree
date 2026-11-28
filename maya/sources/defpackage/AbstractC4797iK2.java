package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: iK2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4797iK2 {
    public static final R50 a = new R50("CONDITION_FALSE", 2);
    public static C1854Rv0 b;

    /* JADX WARN: Failed to find 'out' block for switch in B:28:0x0057. Please report as an issue. */
    public static String a(String str) {
        String normalize = Normalizer.normalize(str, Normalizer.Form.NFC);
        StringBuilder sb = new StringBuilder(normalize.length());
        int length = normalize.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char charAt = normalize.charAt(i);
            if (charAt != 173 && charAt != 65279) {
                switch (charAt) {
                    case 8203:
                    case 8204:
                    case 8205:
                        break;
                    default:
                        if (!AbstractC5857mZ2.c(charAt) && charAt != 160 && charAt != 8239) {
                            if (z) {
                                sb.append(' ');
                                z = false;
                            }
                            if (charAt != 8216 && charAt != 8217) {
                                if (charAt != 8223) {
                                    if (charAt != 8230) {
                                        if (charAt != 8242) {
                                            if (charAt != 8243) {
                                                switch (charAt) {
                                                    case 8208:
                                                    case 8209:
                                                    case 8210:
                                                    case 8211:
                                                    case 8212:
                                                        sb.append('-');
                                                        break;
                                                    default:
                                                        switch (charAt) {
                                                            case 8219:
                                                                break;
                                                            case 8220:
                                                            case 8221:
                                                                break;
                                                            default:
                                                                sb.append(Character.toLowerCase(charAt));
                                                                break;
                                                        }
                                                }
                                            }
                                        }
                                    } else {
                                        sb.append("...");
                                        break;
                                    }
                                }
                                sb.append('\"');
                                break;
                            }
                            sb.append('\'');
                            break;
                        } else if (sb.length() > 0) {
                            z = true;
                            break;
                        } else {
                            z = false;
                            break;
                        }
                        break;
                }
            }
        }
        return sb.toString();
    }

    public static boolean b(String str, String str2, boolean z) {
        int i;
        int i2;
        String a2 = a(str2);
        if (a2.length() == 0) {
            return true;
        }
        String str3 = str == null ? "" : str;
        String a3 = a(str3);
        if (z) {
            if (a3.equals(a2)) {
                return true;
            }
            return str3.length() > 0 && str3.codePointCount(0, str3.length()) == str2.codePointCount(0, str2.length());
        }
        if (a3.length() == 0) {
            return false;
        }
        if (a3.equals(a2) || AbstractC1564Pa2.x(a3, a2, false)) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < a3.length(); i3++) {
            char charAt = a3.charAt(i3);
            if (charAt != ' ') {
                sb.append(charAt);
            }
        }
        String sb2 = sb.toString();
        StringBuilder sb3 = new StringBuilder();
        for (int i4 = 0; i4 < a2.length(); i4++) {
            char charAt2 = a2.charAt(i4);
            if (charAt2 != ' ') {
                sb3.append(charAt2);
            }
        }
        String sb4 = sb3.toString();
        if (sb4.length() > 0 && AbstractC1564Pa2.x(sb2, sb4, false)) {
            return true;
        }
        int length = str2.length();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (i5 < length) {
                char charAt3 = str2.charAt(i5);
                if (Character.isDigit(charAt3)) {
                    i6++;
                } else if (charAt3 != ' ' && charAt3 != '+' && charAt3 != '-' && charAt3 != '(' && charAt3 != ')' && charAt3 != '.') {
                    break;
                }
                i5++;
            } else if (i6 >= 4) {
                StringBuilder sb5 = new StringBuilder();
                int length2 = a3.length();
                for (int i7 = 0; i7 < length2; i7++) {
                    char charAt4 = a3.charAt(i7);
                    if (Character.isDigit(charAt4)) {
                        sb5.append(charAt4);
                    }
                }
                String sb6 = sb5.toString();
                StringBuilder sb7 = new StringBuilder();
                int length3 = a2.length();
                for (int i8 = 0; i8 < length3; i8++) {
                    char charAt5 = a2.charAt(i8);
                    if (Character.isDigit(charAt5)) {
                        sb7.append(charAt5);
                    }
                }
                String sb8 = sb7.toString();
                if (sb8.length() > 0 && AbstractC1564Pa2.x(sb6, sb8, false)) {
                    return true;
                }
            }
        }
        if (a3.length() < a2.length() * 0.9d) {
            return false;
        }
        if (a3.length() > 2000 || a2.length() > 2000) {
            int min = Math.min(a3.length(), a2.length());
            ArrayList arrayList = new ArrayList(min);
            for (int i9 = 0; i9 < min; i9++) {
                arrayList.add(new C1727Qp1(Character.valueOf(a3.charAt(i9)), Character.valueOf(a2.charAt(i9))));
            }
            if (arrayList.isEmpty()) {
                i = 0;
            } else {
                Iterator it = arrayList.iterator();
                i = 0;
                while (it.hasNext()) {
                    C1727Qp1 c1727Qp1 = (C1727Qp1) it.next();
                    if (((Character) c1727Qp1.N).charValue() == ((Character) c1727Qp1.O).charValue() && (i = i + 1) < 0) {
                        TK.r();
                        throw null;
                    }
                }
            }
            if (i >= a2.length() * 0.9d) {
                return true;
            }
        } else {
            int max = Math.max(a3.length(), a2.length());
            if (a3.length() == 0) {
                i2 = a2.length();
            } else if (a2.length() == 0) {
                i2 = a3.length();
            } else {
                int length4 = a2.length() + 1;
                int[] iArr = new int[length4];
                for (int i10 = 0; i10 < length4; i10++) {
                    iArr[i10] = i10;
                }
                int[] iArr2 = new int[a2.length() + 1];
                int length5 = a3.length();
                if (1 <= length5) {
                    int i11 = 1;
                    while (true) {
                        iArr2[0] = i11;
                        int length6 = a2.length();
                        if (1 <= length6) {
                            int i12 = 1;
                            while (true) {
                                int i13 = i12 - 1;
                                iArr2[i12] = Math.min(iArr2[i13] + 1, Math.min(iArr[i12] + 1, iArr[i13] + (a3.charAt(i11 + (-1)) == a2.charAt(i13) ? 0 : 1)));
                                if (i12 == length6) {
                                    break;
                                }
                                i12++;
                            }
                        }
                        AbstractC6140ni.j(0, 0, 14, iArr2, iArr);
                        if (i11 == length5) {
                            break;
                        }
                        i11++;
                    }
                }
                i2 = iArr[a2.length()];
            }
            if (1.0d - (i2 / max) >= 0.9d) {
                return true;
            }
        }
        return false;
    }

    public static Bitmap c(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() != null) {
                return (72 == bitmapDrawable.getBitmap().getWidth() && 72 == bitmapDrawable.getBitmap().getHeight()) ? bitmapDrawable.getBitmap() : Bitmap.createScaledBitmap(bitmapDrawable.getBitmap(), 72, 72, true);
            }
            throw new IllegalArgumentException("bitmap is null");
        }
        Rect bounds = drawable.getBounds();
        int i = bounds.left;
        int i2 = bounds.top;
        int i3 = bounds.right;
        int i4 = bounds.bottom;
        Bitmap createBitmap = Bitmap.createBitmap(72, 72, Bitmap.Config.ARGB_8888);
        drawable.setBounds(0, 0, 72, 72);
        drawable.draw(new Canvas(createBitmap));
        drawable.setBounds(i, i2, i3, i4);
        return createBitmap;
    }
}
