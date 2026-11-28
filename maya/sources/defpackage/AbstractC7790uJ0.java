package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: uJ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7790uJ0 implements PY1 {
    public static final Method j0;
    public static final Method k0;
    public final Context N;
    public ListAdapter O;
    public C3748e91 P;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public boolean V;
    public C4583hU X;
    public View Y;
    public AdapterView.OnItemClickListener Z;
    public final Handler e0;
    public Rect g0;
    public boolean h0;
    public final C4376gf i0;
    public int Q = -2;
    public int W = 0;
    public final RunnableC7040rJ0 a0 = new RunnableC7040rJ0(this, 1);
    public final ViewOnTouchListenerC7540tJ0 b0 = new ViewOnTouchListenerC7540tJ0(this);
    public final C7290sJ0 c0 = new C7290sJ0(this);
    public final RunnableC7040rJ0 d0 = new RunnableC7040rJ0(this, 0);
    public final Rect f0 = new Rect();

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                j0 = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
            }
            try {
                k0 = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [android.widget.PopupWindow, gf] */
    public AbstractC7790uJ0(Context context, int i, int i2) {
        int resourceId;
        this.N = context;
        this.e0 = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC8521xE1.k, i, i2);
        this.R = obtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.S = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.T = true;
        }
        obtainStyledAttributes.recycle();
        ?? popupWindow = new PopupWindow(context, (AttributeSet) null, i, i2);
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(null, AbstractC8521xE1.o, i, i2);
        if (obtainStyledAttributes2.hasValue(2)) {
            AbstractC3255cB1.c(popupWindow, obtainStyledAttributes2.getBoolean(2, false));
        }
        popupWindow.setBackgroundDrawable((!obtainStyledAttributes2.hasValue(0) || (resourceId = obtainStyledAttributes2.getResourceId(0, 0)) == 0) ? obtainStyledAttributes2.getDrawable(0) : AbstractC9082zT2.j(context, resourceId));
        obtainStyledAttributes2.recycle();
        this.i0 = popupWindow;
        popupWindow.setInputMethodMode(1);
    }

    @Override // defpackage.PY1
    public final void a() {
        int i;
        C3748e91 c3748e91;
        C3748e91 c3748e912 = this.P;
        C4376gf c4376gf = this.i0;
        Context context = this.N;
        if (c3748e912 == null) {
            C3748e91 c3748e913 = new C3748e91(context, !this.h0);
            c3748e913.setHoverListener((C3999f91) this);
            this.P = c3748e913;
            c3748e913.setAdapter(this.O);
            this.P.setOnItemClickListener(this.Z);
            this.P.setFocusable(true);
            this.P.setFocusableInTouchMode(true);
            this.P.setOnItemSelectedListener(new C6291oJ0(this, r0));
            this.P.setOnScrollListener(this.c0);
            c4376gf.setContentView(this.P);
        }
        Drawable background = c4376gf.getBackground();
        Rect rect = this.f0;
        if (background != null) {
            background.getPadding(rect);
            int i2 = rect.top;
            i = rect.bottom + i2;
            if (!this.T) {
                this.S = -i2;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        int a = AbstractC6541pJ0.a(c4376gf, this.Y, this.S, c4376gf.getInputMethodMode() == 2);
        int i3 = this.Q;
        int a2 = this.P.a(i3 != -2 ? i3 != -1 ? View.MeasureSpec.makeMeasureSpec(i3, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE), a);
        int paddingBottom = a2 + (a2 > 0 ? this.P.getPaddingBottom() + this.P.getPaddingTop() + i : 0);
        this.i0.getInputMethodMode();
        AbstractC3255cB1.d(c4376gf, 1002);
        if (c4376gf.isShowing()) {
            View view = this.Y;
            Field field = AbstractC3941ev2.a;
            if (view.isAttachedToWindow()) {
                int i4 = this.Q;
                if (i4 == -1) {
                    i4 = -1;
                } else if (i4 == -2) {
                    i4 = this.Y.getWidth();
                }
                c4376gf.setOutsideTouchable(true);
                c4376gf.update(this.Y, this.R, this.S, i4 < 0 ? -1 : i4, paddingBottom < 0 ? -1 : paddingBottom);
                return;
            }
            return;
        }
        int i5 = this.Q;
        if (i5 == -1) {
            i5 = -1;
        } else if (i5 == -2) {
            i5 = this.Y.getWidth();
        }
        c4376gf.setWidth(i5);
        c4376gf.setHeight(paddingBottom);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = j0;
            if (method != null) {
                try {
                    method.invoke(c4376gf, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        } else {
            AbstractC6791qJ0.b(c4376gf, true);
        }
        c4376gf.setOutsideTouchable(true);
        c4376gf.setTouchInterceptor(this.b0);
        if (this.V) {
            AbstractC3255cB1.c(c4376gf, this.U);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = k0;
            if (method2 != null) {
                try {
                    method2.invoke(c4376gf, this.g0);
                } catch (Exception unused2) {
                }
            }
        } else {
            AbstractC6791qJ0.a(c4376gf, this.g0);
        }
        c4376gf.showAsDropDown(this.Y, this.R, this.S, this.W);
        this.P.setSelection(-1);
        if ((!this.h0 || this.P.isInTouchMode()) && (c3748e91 = this.P) != null) {
            c3748e91.setListSelectionHidden(true);
            c3748e91.requestLayout();
        }
        if (this.h0) {
            return;
        }
        this.e0.post(this.d0);
    }

    public final void b(ListAdapter listAdapter) {
        C4583hU c4583hU = this.X;
        if (c4583hU == null) {
            this.X = new C4583hU(this, 1);
        } else {
            ListAdapter listAdapter2 = this.O;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(c4583hU);
            }
        }
        this.O = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.X);
        }
        C3748e91 c3748e91 = this.P;
        if (c3748e91 != null) {
            c3748e91.setAdapter(this.O);
        }
    }

    @Override // defpackage.PY1
    public final void dismiss() {
        C4376gf c4376gf = this.i0;
        c4376gf.dismiss();
        c4376gf.setContentView(null);
        this.P = null;
        this.e0.removeCallbacks(this.a0);
    }

    @Override // defpackage.PY1
    public final ListView f() {
        return this.P;
    }

    @Override // defpackage.PY1
    public final boolean k() {
        return this.i0.isShowing();
    }
}
