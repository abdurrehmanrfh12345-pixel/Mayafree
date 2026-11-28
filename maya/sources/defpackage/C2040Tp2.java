package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.ParcelFileDescriptor;
import java.io.IOException;

/* renamed from: Tp2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2040Tp2 extends AbstractC6571pQ2 {
    public static Font m(FontFamily fontFamily, int i) {
        FontStyle fontStyle = new FontStyle((i & 1) != 0 ? 700 : 400, (i & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int n = n(fontStyle, font.getStyle());
        for (int i2 = 1; i2 < fontFamily.getSize(); i2++) {
            Font font2 = fontFamily.getFont(i2);
            int n2 = n(fontStyle, font2.getStyle());
            if (n2 < n) {
                font = font2;
                n = n2;
            }
        }
        return font;
    }

    public static int n(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    @Override // defpackage.AbstractC6571pQ2
    public final Typeface e(Context context, C1886Sd0 c1886Sd0, Resources resources, int i) {
        try {
            FontFamily.Builder builder = null;
            for (C1990Td0 c1990Td0 : c1886Sd0.a) {
                try {
                    Font build = new Font.Builder(resources, c1990Td0.f).setWeight(c1990Td0.b).setSlant(c1990Td0.c ? 1 : 0).setTtcIndex(c1990Td0.e).setFontVariationSettings(c1990Td0.d).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(build);
                    } else {
                        builder.addFont(build);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily build2 = builder.build();
            return new Typeface.CustomFallbackBuilder(build2).setStyle(m(build2, i).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // defpackage.AbstractC6571pQ2
    public final Typeface f(Context context, C3871ee0[] c3871ee0Arr, int i) {
        int i2;
        ParcelFileDescriptor openFileDescriptor;
        ContentResolver contentResolver = context.getContentResolver();
        try {
            int length = c3871ee0Arr.length;
            FontFamily.Builder builder = null;
            while (i2 < length) {
                C3871ee0 c3871ee0 = c3871ee0Arr[i2];
                try {
                    openFileDescriptor = contentResolver.openFileDescriptor(c3871ee0.a, "r", null);
                } catch (IOException unused) {
                }
                if (openFileDescriptor != null) {
                    try {
                        Font build = new Font.Builder(openFileDescriptor).setWeight(c3871ee0.c).setSlant(c3871ee0.d ? 1 : 0).setTtcIndex(c3871ee0.b).build();
                        if (builder == null) {
                            builder = new FontFamily.Builder(build);
                        } else {
                            builder.addFont(build);
                        }
                    } catch (Throwable th) {
                        try {
                            openFileDescriptor.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                        break;
                    }
                } else {
                    i2 = openFileDescriptor == null ? i2 + 1 : 0;
                }
                openFileDescriptor.close();
            }
            if (builder == null) {
                return null;
            }
            FontFamily build2 = builder.build();
            return new Typeface.CustomFallbackBuilder(build2).setStyle(m(build2, i).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // defpackage.AbstractC6571pQ2
    public final Typeface g(Context context, Resources resources, int i, String str, int i2) {
        try {
            Font build = new Font.Builder(resources, i).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(build).build()).setStyle(build.getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // defpackage.AbstractC6571pQ2
    public final C3871ee0 i(C3871ee0[] c3871ee0Arr, int i) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }
}
