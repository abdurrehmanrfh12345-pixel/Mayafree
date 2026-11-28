package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import com.getmaya.android.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* renamed from: uK1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7795uK1 {
    public static C7795uK1 g;
    public WeakHashMap a;
    public final WeakHashMap b = new WeakHashMap(0);
    public TypedValue c;
    public boolean d;
    public C4911in1 e;
    public static final PorterDuff.Mode f = PorterDuff.Mode.SRC_IN;
    public static final C7545tK1 h = new C0899Iq0(6);

    public static synchronized C7795uK1 c() {
        C7795uK1 c7795uK1;
        synchronized (C7795uK1.class) {
            try {
                if (g == null) {
                    g = new C7795uK1();
                }
                c7795uK1 = g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c7795uK1;
    }

    public static synchronized PorterDuffColorFilter g(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        synchronized (C7795uK1.class) {
            C7545tK1 c7545tK1 = h;
            c7545tK1.getClass();
            int i2 = (31 + i) * 31;
            porterDuffColorFilter = (PorterDuffColorFilter) c7545tK1.a(Integer.valueOf(mode.hashCode() + i2));
            if (porterDuffColorFilter == null) {
                porterDuffColorFilter = new PorterDuffColorFilter(i, mode);
            }
        }
        return porterDuffColorFilter;
    }

    public final synchronized void a(Context context, long j, Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                C6553pM0 c6553pM0 = (C6553pM0) this.b.get(context);
                if (c6553pM0 == null) {
                    c6553pM0 = new C6553pM0((Object) null);
                    this.b.put(context, c6553pM0);
                }
                c6553pM0.c(j, new WeakReference(constantState));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final Drawable b(Context context, int i) {
        if (this.c == null) {
            this.c = new TypedValue();
        }
        TypedValue typedValue = this.c;
        context.getResources().getValue(i, typedValue, true);
        long j = (typedValue.assetCookie << 32) | typedValue.data;
        Drawable d = d(j, context);
        if (d != null) {
            return d;
        }
        LayerDrawable layerDrawable = null;
        if (this.e != null) {
            if (i == R.drawable.abc_cab_background_top_material) {
                layerDrawable = new LayerDrawable(new Drawable[]{e(context, R.drawable.abc_cab_background_internal_bg), e(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
            } else if (i == R.drawable.abc_ratingbar_material) {
                layerDrawable = C4911in1.k(this, context, R.dimen.abc_star_big);
            } else if (i == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawable = C4911in1.k(this, context, R.dimen.abc_star_medium);
            } else if (i == R.drawable.abc_ratingbar_small_material) {
                layerDrawable = C4911in1.k(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawable != null) {
            layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
            a(context, j, layerDrawable);
        }
        return layerDrawable;
    }

    public final synchronized Drawable d(long j, Context context) {
        Object obj;
        C6553pM0 c6553pM0 = (C6553pM0) this.b.get(context);
        if (c6553pM0 == null) {
            return null;
        }
        int b = AbstractC3539dJ2.b(c6553pM0.O, c6553pM0.Q, j);
        if (b < 0 || (obj = c6553pM0.P[b]) == AbstractC5297kK2.a) {
            obj = null;
        }
        WeakReference weakReference = (WeakReference) obj;
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            c6553pM0.d(j);
        }
        return null;
    }

    public final synchronized Drawable e(Context context, int i) {
        return f(context, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0050, code lost:
    
        defpackage.AbstractC3965f10.i(r0, r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized Drawable f(Context context, int i) {
        Drawable b;
        if (!this.d) {
            this.d = true;
            Drawable e = e(context, R.drawable.abc_vector_test);
            if (e == null || (!(e instanceof AbstractC8186vt2) && !"android.graphics.drawable.VectorDrawable".equals(e.getClass().getName()))) {
                this.d = false;
                throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
            }
        }
        b = b(context, i);
        if (b == null) {
            b = AbstractC4324gS.b(context, i);
        }
        if (b != null) {
            ColorStateList h2 = h(context, i);
            if (h2 != null) {
                int[] iArr = AbstractC4216g10.a;
                b = b.mutate();
                AbstractC3965f10.h(b, h2);
                PorterDuff.Mode mode = null;
                if (this.e != null && i == R.drawable.abc_switch_thumb_material) {
                    mode = PorterDuff.Mode.MULTIPLY;
                }
            } else {
                if (this.e != null) {
                    if (i == R.drawable.abc_seekbar_track_material) {
                        LayerDrawable layerDrawable = (LayerDrawable) b;
                        Drawable findDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                        int c = AbstractC0153Bl2.c(context, R.attr.colorControlNormal);
                        PorterDuff.Mode mode2 = C3123bf.b;
                        C4911in1.r(findDrawableByLayerId, c);
                        C4911in1.r(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), AbstractC0153Bl2.c(context, R.attr.colorControlNormal));
                        C4911in1.r(layerDrawable.findDrawableByLayerId(android.R.id.progress), AbstractC0153Bl2.c(context, R.attr.colorControlActivated));
                    } else if (i == R.drawable.abc_ratingbar_material || i == R.drawable.abc_ratingbar_indicator_material || i == R.drawable.abc_ratingbar_small_material) {
                        LayerDrawable layerDrawable2 = (LayerDrawable) b;
                        Drawable findDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                        int b2 = AbstractC0153Bl2.b(context, R.attr.colorControlNormal);
                        PorterDuff.Mode mode3 = C3123bf.b;
                        C4911in1.r(findDrawableByLayerId2, b2);
                        C4911in1.r(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), AbstractC0153Bl2.c(context, R.attr.colorControlActivated));
                        C4911in1.r(layerDrawable2.findDrawableByLayerId(android.R.id.progress), AbstractC0153Bl2.c(context, R.attr.colorControlActivated));
                    }
                }
                i(context, i, b);
            }
        }
        if (b != null) {
            AbstractC4216g10.a(b);
        }
        return b;
    }

    public final synchronized ColorStateList h(Context context, int i) {
        ColorStateList colorStateList;
        C8494x72 c8494x72;
        WeakHashMap weakHashMap = this.a;
        ColorStateList colorStateList2 = null;
        colorStateList = (weakHashMap == null || (c8494x72 = (C8494x72) weakHashMap.get(context)) == null) ? null : (ColorStateList) c8494x72.d(i);
        if (colorStateList == null) {
            C4911in1 c4911in1 = this.e;
            if (c4911in1 != null) {
                colorStateList2 = c4911in1.m(context, i);
            }
            if (colorStateList2 != null) {
                if (this.a == null) {
                    this.a = new WeakHashMap();
                }
                C8494x72 c8494x722 = (C8494x72) this.a.get(context);
                if (c8494x722 == null) {
                    c8494x722 = new C8494x72();
                    this.a.put(context, c8494x722);
                }
                c8494x722.a(i, colorStateList2);
            }
            colorStateList = colorStateList2;
        }
        return colorStateList;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Context context, int i, Drawable drawable) {
        int i2;
        boolean z;
        int round;
        PorterDuffColorFilter g2;
        C4911in1 c4911in1 = this.e;
        if (c4911in1 == null) {
            return false;
        }
        PorterDuff.Mode mode = C3123bf.b;
        if (C4911in1.e(i, (int[]) c4911in1.a)) {
            i2 = R.attr.colorControlNormal;
        } else if (C4911in1.e(i, (int[]) c4911in1.c)) {
            i2 = R.attr.colorControlActivated;
        } else {
            if (C4911in1.e(i, (int[]) c4911in1.d)) {
                mode = PorterDuff.Mode.MULTIPLY;
            } else {
                if (i == R.drawable.abc_list_divider_mtrl_alpha) {
                    z = true;
                    round = Math.round(40.8f);
                    i2 = 16842800;
                    if (!z) {
                        return false;
                    }
                    int[] iArr = AbstractC4216g10.a;
                    Drawable mutate = drawable.mutate();
                    int c = AbstractC0153Bl2.c(context, i2);
                    synchronized (C3123bf.class) {
                        g2 = g(c, mode);
                    }
                    mutate.setColorFilter(g2);
                    if (round != -1) {
                        mutate.setAlpha(round);
                    }
                    return true;
                }
                if (i != R.drawable.abc_dialog_material_background) {
                    i2 = 0;
                    z = false;
                    round = -1;
                    if (!z) {
                    }
                }
            }
            i2 = 16842801;
        }
        z = true;
        round = -1;
        if (!z) {
        }
    }
}
