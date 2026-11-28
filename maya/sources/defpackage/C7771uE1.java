package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.Typeface;
import com.getmaya.android.R;
import java.util.Iterator;
import java.util.List;

/* renamed from: uE1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7771uE1 {
    public static final C7771uE1 a = new Object();
    public static final List b = TK.m(new C1727Qp1(-14996918, -11567873), new C1727Qp1(-13952182, -7643914), new C1727Qp1(-11920598, -38037), new C1727Qp1(-15716053, -13773633), new C1727Qp1(-12966896, -680437), new C1727Qp1(-15460836, -11840157));

    public static Bitmap a(C7771uE1 c7771uE1, Context context, Bitmap bitmap, String str, String str2, String str3, EnumC7521tE1 enumC7521tE1, C6216o02 c6216o02, float f, int i) {
        Bitmap bitmap2;
        EnumC7521tE1 enumC7521tE12;
        String str4;
        int i2;
        Object rk1;
        Object rk12;
        Typeface typeface;
        float f2;
        Typeface typeface2;
        Float valueOf;
        String str5 = str;
        String str6 = (i & 8) != 0 ? "" : str2;
        float f3 = (i & 128) != 0 ? 0.1f : f;
        c7771uE1.getClass();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        int i3 = c6216o02.c;
        int i4 = c6216o02.d;
        Bitmap createBitmap = Bitmap.createBitmap(i3, i4, config);
        Canvas canvas = new Canvas(createBitmap);
        EnumC7521tE1 enumC7521tE13 = bitmap == null ? EnumC7521tE1.R : enumC7521tE1;
        if (enumC7521tE13 == EnumC7521tE1.R) {
            int hashCode = str.hashCode();
            List list = b;
            C1727Qp1 c1727Qp1 = (C1727Qp1) list.get(Math.floorMod(hashCode, list.size()));
            int intValue = ((Number) c1727Qp1.N).intValue();
            int intValue2 = ((Number) c1727Qp1.O).intValue();
            Paint paint = new Paint(1);
            float f4 = i3;
            float f5 = i4;
            paint.setShader(new LinearGradient(0.0f, 0.0f, f4, f5, intValue, intValue2, Shader.TileMode.CLAMP));
            bitmap2 = createBitmap;
            canvas.drawRect(0.0f, 0.0f, f4, f5, paint);
            str4 = str6;
            enumC7521tE12 = enumC7521tE13;
            i2 = 1;
        } else {
            bitmap2 = createBitmap;
            EnumC7521tE1 enumC7521tE14 = enumC7521tE13;
            canvas.drawBitmap(RU2.c(bitmap, c6216o02), 0.0f, 0.0f, (Paint) null);
            float f6 = i3;
            float f7 = i4;
            EnumC7521tE1 enumC7521tE15 = EnumC7521tE1.Q;
            int i5 = enumC7521tE14 == enumC7521tE15 ? -1 : -16777216;
            float f8 = enumC7521tE14 == enumC7521tE15 ? 0.55f : 0.44f;
            Paint paint2 = new Paint();
            paint2.setColor(i5);
            paint2.setAlpha((int) (255 * f8));
            int i6 = i5;
            enumC7521tE12 = enumC7521tE14;
            str4 = str6;
            canvas.drawRect(0.0f, 0.0f, f6, f7, paint2);
            float f9 = f7 * 0.45f;
            Paint paint3 = new Paint(1);
            paint3.setShader(new LinearGradient(0.0f, f9, 0.0f, f7, b(i6, 0), b(i6, 127), Shader.TileMode.CLAMP));
            i2 = 1;
            canvas.drawRect(0.0f, f9, f6, f7, paint3);
        }
        int i7 = enumC7521tE12 == EnumC7521tE1.Q ? -15460836 : -1;
        float f10 = i3;
        float f11 = i4;
        float f12 = f3 * f10;
        float f13 = f10 - (2 * f12);
        try {
            rk1 = AbstractC8795yK1.a(context, R.font.inter_bold);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = rk1;
        if (obj instanceof RK1) {
            obj = null;
        }
        Typeface typeface3 = (Typeface) obj;
        if (typeface3 == null) {
            typeface3 = Typeface.DEFAULT_BOLD;
        }
        try {
            rk12 = AbstractC8795yK1.a(context, R.font.inter_medium);
        } catch (Throwable th2) {
            rk12 = new RK1(th2);
        }
        if (rk12 instanceof RK1) {
            rk12 = null;
        }
        Typeface typeface4 = (Typeface) rk12;
        if (typeface4 == null) {
            typeface4 = Typeface.DEFAULT_BOLD;
        }
        Paint paint4 = new Paint(i2);
        paint4.setColor(i7);
        paint4.setTypeface(typeface3);
        paint4.setShadowLayer(0.012f * f10, 0.0f, 0.004f * f10, b(-16777216, 120));
        float f14 = 0.58f * f11;
        float f15 = 0.038f * f10;
        float f16 = 0.115f * f10;
        K k = new K(paint4, 28);
        C7021rE1 c7021rE1 = new C7021rE1(f15, AbstractC6087nU2.d(str5, f13, new C7271sE1(k, f15, 1)));
        float f17 = f15;
        int i8 = 0;
        while (i8 < 7) {
            float f18 = (f17 + f16) / 2.0f;
            float f19 = f17;
            float f20 = f16;
            List d = AbstractC6087nU2.d(str5, f13, new C7271sE1(k, f18, 0));
            float size = d.size() * f18 * 1.3f;
            Iterator it = d.iterator();
            if (it.hasNext()) {
                f2 = f12;
                float floatValue = ((Number) k.j((String) it.next(), Float.valueOf(f18))).floatValue();
                while (it.hasNext()) {
                    floatValue = Math.max(floatValue, ((Number) k.j((String) it.next(), Float.valueOf(f18))).floatValue());
                    typeface4 = typeface4;
                }
                typeface2 = typeface4;
                valueOf = Float.valueOf(floatValue);
            } else {
                typeface2 = typeface4;
                f2 = f12;
                valueOf = null;
            }
            float floatValue2 = valueOf != null ? valueOf.floatValue() : 0.0f;
            if (size > f14 || floatValue2 > f13) {
                f17 = f19;
                f16 = f18;
            } else {
                f16 = f20;
                c7021rE1 = new C7021rE1(f18, d);
                f17 = f18;
            }
            i8++;
            f12 = f2;
            str5 = str;
            typeface4 = typeface2;
        }
        Typeface typeface5 = typeface4;
        float f21 = f12;
        float f22 = c7021rE1.a;
        paint4.setTextSize(f22);
        float f23 = 1.3f * f22;
        float size2 = ((0.85f * f22) + ((f11 - (r2.size() * f23)) / 2.0f)) - (f11 * 0.03f);
        for (String str7 : c7021rE1.b) {
            canvas.drawText(str7, (f10 - paint4.measureText(str7)) / 2.0f, size2, paint4);
            size2 += f23;
        }
        if (!AbstractC2396Xa2.p(str4)) {
            Paint paint5 = new Paint(1);
            paint5.setColor(b(i7, 215));
            typeface = typeface5;
            paint5.setTypeface(typeface);
            paint5.setTextSize(f22 * 0.42f);
            paint5.setShadowLayer(0.008f * f10, 0.0f, 0.003f * f10, b(-16777216, 100));
            String s = AbstractC5894mj.s("— ", AbstractC1564Pa2.s0(AbstractC1564Pa2.X("—", AbstractC1564Pa2.s0(str4).toString())).toString());
            canvas.drawText(s, (f10 - paint5.measureText(s)) / 2.0f, (f23 * 0.5f) + size2, paint5);
        } else {
            typeface = typeface5;
        }
        if (!AbstractC2396Xa2.p(str3)) {
            Paint paint6 = new Paint(1);
            paint6.setColor(b(i7, 165));
            paint6.setTypeface(typeface);
            paint6.setTextSize(0.03f * f10);
            String obj2 = AbstractC1564Pa2.s0(str3).toString();
            canvas.drawText(obj2, (f10 - paint6.measureText(obj2)) / 2.0f, f11 - (f21 * 0.55f), paint6);
        }
        return bitmap2;
    }

    public static int b(int i, int i2) {
        return Color.argb(i2, Color.red(i), Color.green(i), Color.blue(i));
    }
}
