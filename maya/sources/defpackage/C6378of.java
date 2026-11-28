package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* renamed from: of, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6378of {
    public final TextView a;
    public C8813yP b;
    public C8813yP c;
    public C8813yP d;
    public C8813yP e;
    public C8813yP f;
    public C8813yP g;
    public C8813yP h;
    public final C8877yf i;
    public int j = 0;
    public int k = -1;
    public Typeface l;
    public boolean m;

    public C6378of(TextView textView) {
        this.a = textView;
        this.i = new C8877yf(textView);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [yP, java.lang.Object] */
    public static C8813yP c(Context context, C3123bf c3123bf, int i) {
        ColorStateList h;
        synchronized (c3123bf) {
            h = c3123bf.a.h(context, i);
        }
        if (h == null) {
            return null;
        }
        ?? obj = new Object();
        obj.b = true;
        obj.c = h;
        return obj;
    }

    public final void a(Drawable drawable, C8813yP c8813yP) {
        if (drawable == null || c8813yP == null) {
            return;
        }
        C3123bf.c(drawable, c8813yP, this.a.getDrawableState());
    }

    public final void b() {
        C8813yP c8813yP = this.b;
        TextView textView = this.a;
        if (c8813yP != null || this.c != null || this.d != null || this.e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.b);
            a(compoundDrawables[1], this.c);
            a(compoundDrawables[2], this.d);
            a(compoundDrawables[3], this.e);
        }
        if (this.f == null && this.g == null) {
            return;
        }
        Drawable[] a = AbstractC5378kf.a(textView);
        a(a[0], this.f);
        a(a[2], this.g);
    }

    public final void d(AttributeSet attributeSet, int i) {
        C3123bf c3123bf;
        boolean z;
        boolean z2;
        String str;
        String str2;
        boolean z3;
        int i2;
        ColorStateList colorStateList;
        int resourceId;
        int i3;
        int resourceId2;
        int i4;
        TextView textView = this.a;
        Context context = textView.getContext();
        PorterDuff.Mode mode = C3123bf.b;
        synchronized (C3123bf.class) {
            try {
                if (C3123bf.c == null) {
                    C3123bf.b();
                }
                c3123bf = C3123bf.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        int[] iArr = AbstractC8521xE1.f;
        C0556Fi1 r = C0556Fi1.r(context, attributeSet, iArr, i, 0);
        TextView textView2 = this.a;
        AbstractC3941ev2.c(textView2, textView2.getContext(), iArr, attributeSet, (TypedArray) r.P, i);
        TypedArray typedArray = (TypedArray) r.P;
        int resourceId3 = typedArray.getResourceId(0, -1);
        if (typedArray.hasValue(3)) {
            this.b = c(context, c3123bf, typedArray.getResourceId(3, 0));
        }
        if (typedArray.hasValue(1)) {
            this.c = c(context, c3123bf, typedArray.getResourceId(1, 0));
        }
        if (typedArray.hasValue(4)) {
            this.d = c(context, c3123bf, typedArray.getResourceId(4, 0));
        }
        if (typedArray.hasValue(2)) {
            this.e = c(context, c3123bf, typedArray.getResourceId(2, 0));
        }
        int i5 = Build.VERSION.SDK_INT;
        if (typedArray.hasValue(5)) {
            this.f = c(context, c3123bf, typedArray.getResourceId(5, 0));
        }
        if (typedArray.hasValue(6)) {
            this.g = c(context, c3123bf, typedArray.getResourceId(6, 0));
        }
        r.v();
        boolean z4 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        int[] iArr2 = AbstractC8521xE1.r;
        if (resourceId3 != -1) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(resourceId3, iArr2);
            C0556Fi1 c0556Fi1 = new C0556Fi1(context, obtainStyledAttributes);
            if (z4 || !obtainStyledAttributes.hasValue(14)) {
                z = false;
                z2 = false;
            } else {
                z2 = obtainStyledAttributes.getBoolean(14, false);
                z = true;
            }
            f(context, c0556Fi1);
            if (obtainStyledAttributes.hasValue(15)) {
                str2 = obtainStyledAttributes.getString(15);
                i4 = 13;
            } else {
                i4 = 13;
                str2 = null;
            }
            str = obtainStyledAttributes.hasValue(i4) ? obtainStyledAttributes.getString(i4) : null;
            c0556Fi1.v();
        } else {
            z = false;
            z2 = false;
            str = null;
            str2 = null;
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i, 0);
        C0556Fi1 c0556Fi12 = new C0556Fi1(context, obtainStyledAttributes2);
        if (z4 || !obtainStyledAttributes2.hasValue(14)) {
            z3 = z2;
        } else {
            z3 = obtainStyledAttributes2.getBoolean(14, false);
            z = true;
        }
        if (obtainStyledAttributes2.hasValue(15)) {
            str2 = obtainStyledAttributes2.getString(15);
        }
        if (obtainStyledAttributes2.hasValue(13)) {
            str = obtainStyledAttributes2.getString(13);
        }
        if (i5 >= 28 && obtainStyledAttributes2.hasValue(0) && obtainStyledAttributes2.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        f(context, c0556Fi12);
        c0556Fi12.v();
        if (!z4 && z) {
            this.a.setAllCaps(z3);
        }
        Typeface typeface = this.l;
        if (typeface != null) {
            if (this.k == -1) {
                textView.setTypeface(typeface, this.j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (str != null) {
            AbstractC5878mf.d(textView, str);
        }
        if (str2 != null) {
            AbstractC5628lf.b(textView, AbstractC5628lf.a(str2));
        }
        int[] iArr3 = AbstractC8521xE1.g;
        C8877yf c8877yf = this.i;
        Context context2 = c8877yf.j;
        TypedArray obtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, iArr3, i, 0);
        TextView textView3 = c8877yf.i;
        AbstractC3941ev2.c(textView3, textView3.getContext(), iArr3, attributeSet, obtainStyledAttributes3, i);
        if (obtainStyledAttributes3.hasValue(5)) {
            c8877yf.a = obtainStyledAttributes3.getInt(5, 0);
        }
        float dimension = obtainStyledAttributes3.hasValue(4) ? obtainStyledAttributes3.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = obtainStyledAttributes3.hasValue(2) ? obtainStyledAttributes3.getDimension(2, -1.0f) : -1.0f;
        float dimension3 = obtainStyledAttributes3.hasValue(1) ? obtainStyledAttributes3.getDimension(1, -1.0f) : -1.0f;
        if (obtainStyledAttributes3.hasValue(3) && (resourceId2 = obtainStyledAttributes3.getResourceId(3, 0)) > 0) {
            TypedArray obtainTypedArray = obtainStyledAttributes3.getResources().obtainTypedArray(resourceId2);
            int length = obtainTypedArray.length();
            int[] iArr4 = new int[length];
            if (length > 0) {
                for (int i6 = 0; i6 < length; i6++) {
                    iArr4[i6] = obtainTypedArray.getDimensionPixelSize(i6, -1);
                }
                c8877yf.f = C8877yf.b(iArr4);
                c8877yf.h();
            }
            obtainTypedArray.recycle();
        }
        obtainStyledAttributes3.recycle();
        if (c8877yf.a == 1) {
            if (!c8877yf.g) {
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    i3 = 2;
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i3 = 2;
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(i3, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                c8877yf.i(dimension2, dimension3, dimension);
            }
            c8877yf.g();
        }
        if (AbstractC1752Qv2.a && c8877yf.a != 0) {
            int[] iArr5 = c8877yf.f;
            if (iArr5.length > 0) {
                if (AbstractC5878mf.a(textView) != -1.0f) {
                    AbstractC5878mf.b(textView, Math.round(c8877yf.d), Math.round(c8877yf.e), Math.round(c8877yf.c), 0);
                } else {
                    AbstractC5878mf.c(textView, iArr5, 0);
                }
            }
        }
        TypedArray obtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, iArr3);
        int resourceId4 = obtainStyledAttributes4.getResourceId(8, -1);
        Drawable a = resourceId4 != -1 ? c3123bf.a(context, resourceId4) : null;
        int resourceId5 = obtainStyledAttributes4.getResourceId(13, -1);
        Drawable a2 = resourceId5 != -1 ? c3123bf.a(context, resourceId5) : null;
        int resourceId6 = obtainStyledAttributes4.getResourceId(9, -1);
        Drawable a3 = resourceId6 != -1 ? c3123bf.a(context, resourceId6) : null;
        int resourceId7 = obtainStyledAttributes4.getResourceId(6, -1);
        Drawable a4 = resourceId7 != -1 ? c3123bf.a(context, resourceId7) : null;
        int resourceId8 = obtainStyledAttributes4.getResourceId(10, -1);
        Drawable a5 = resourceId8 != -1 ? c3123bf.a(context, resourceId8) : null;
        int resourceId9 = obtainStyledAttributes4.getResourceId(7, -1);
        Drawable a6 = resourceId9 != -1 ? c3123bf.a(context, resourceId9) : null;
        if (a5 != null || a6 != null) {
            Drawable[] a7 = AbstractC5378kf.a(textView);
            if (a5 == null) {
                a5 = a7[0];
            }
            if (a2 == null) {
                a2 = a7[1];
            }
            if (a6 == null) {
                a6 = a7[2];
            }
            if (a4 == null) {
                a4 = a7[3];
            }
            AbstractC5378kf.b(textView, a5, a2, a6, a4);
        } else if (a != null || a2 != null || a3 != null || a4 != null) {
            Drawable[] a8 = AbstractC5378kf.a(textView);
            Drawable drawable = a8[0];
            if (drawable == null && a8[2] == null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (a == null) {
                    a = compoundDrawables[0];
                }
                if (a2 == null) {
                    a2 = compoundDrawables[1];
                }
                if (a3 == null) {
                    a3 = compoundDrawables[2];
                }
                if (a4 == null) {
                    a4 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(a, a2, a3, a4);
            } else {
                if (a2 == null) {
                    a2 = a8[1];
                }
                Drawable drawable2 = a8[2];
                if (a4 == null) {
                    a4 = a8[3];
                }
                AbstractC5378kf.b(textView, drawable, a2, drawable2, a4);
            }
        }
        if (obtainStyledAttributes4.hasValue(11)) {
            if (!obtainStyledAttributes4.hasValue(11) || (resourceId = obtainStyledAttributes4.getResourceId(11, 0)) == 0 || (colorStateList = AbstractC9082zT2.i(context, resourceId)) == null) {
                colorStateList = obtainStyledAttributes4.getColorStateList(11);
            }
            AbstractC7904ul2.f(textView, colorStateList);
        }
        if (obtainStyledAttributes4.hasValue(12)) {
            i2 = -1;
            AbstractC7904ul2.g(textView, AbstractC4216g10.b(obtainStyledAttributes4.getInt(12, -1), null));
        } else {
            i2 = -1;
        }
        int dimensionPixelSize = obtainStyledAttributes4.getDimensionPixelSize(15, i2);
        int dimensionPixelSize2 = obtainStyledAttributes4.getDimensionPixelSize(18, i2);
        int dimensionPixelSize3 = obtainStyledAttributes4.getDimensionPixelSize(19, i2);
        obtainStyledAttributes4.recycle();
        if (dimensionPixelSize != i2) {
            WO2.k(textView, dimensionPixelSize);
        }
        if (dimensionPixelSize2 != i2) {
            WO2.l(textView, dimensionPixelSize2);
        }
        if (dimensionPixelSize3 != i2) {
            if (dimensionPixelSize3 < 0) {
                throw new IllegalArgumentException();
            }
            if (dimensionPixelSize3 != textView.getPaint().getFontMetricsInt(null)) {
                textView.setLineSpacing(dimensionPixelSize3 - r0, 1.0f);
            }
        }
    }

    public final void e(Context context, int i) {
        String string;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, AbstractC8521xE1.r);
        C0556Fi1 c0556Fi1 = new C0556Fi1(context, obtainStyledAttributes);
        boolean hasValue = obtainStyledAttributes.hasValue(14);
        TextView textView = this.a;
        if (hasValue) {
            textView.setAllCaps(obtainStyledAttributes.getBoolean(14, false));
        }
        if (obtainStyledAttributes.hasValue(0) && obtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        f(context, c0556Fi1);
        if (obtainStyledAttributes.hasValue(13) && (string = obtainStyledAttributes.getString(13)) != null) {
            AbstractC5878mf.d(textView, string);
        }
        c0556Fi1.v();
        Typeface typeface = this.l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.j);
        }
    }

    public final void f(Context context, C0556Fi1 c0556Fi1) {
        String string;
        int i = this.j;
        TypedArray typedArray = (TypedArray) c0556Fi1.P;
        this.j = typedArray.getInt(2, i);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            int i3 = typedArray.getInt(11, -1);
            this.k = i3;
            if (i3 != -1) {
                this.j &= 2;
            }
        }
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.m = false;
                int i4 = typedArray.getInt(1, 1);
                if (i4 == 1) {
                    this.l = Typeface.SANS_SERIF;
                    return;
                } else if (i4 == 2) {
                    this.l = Typeface.SERIF;
                    return;
                } else {
                    if (i4 != 3) {
                        return;
                    }
                    this.l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.l = null;
        int i5 = typedArray.hasValue(12) ? 12 : 10;
        int i6 = this.k;
        int i7 = this.j;
        if (!context.isRestricted()) {
            try {
                Typeface l = c0556Fi1.l(i5, this.j, new Cif(this, i6, i7, new WeakReference(this.a)));
                if (l != null) {
                    if (i2 < 28 || this.k == -1) {
                        this.l = l;
                    } else {
                        this.l = AbstractC6128nf.a(Typeface.create(l, 0), this.k, (this.j & 2) != 0);
                    }
                }
                this.m = this.l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.l != null || (string = typedArray.getString(i5)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.k == -1) {
            this.l = Typeface.create(string, this.j);
        } else {
            this.l = AbstractC6128nf.a(Typeface.create(string, 0), this.k, (this.j & 2) != 0);
        }
    }
}
