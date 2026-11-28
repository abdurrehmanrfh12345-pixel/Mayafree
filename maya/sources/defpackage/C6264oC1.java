package defpackage;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Rational;
import android.util.Size;
import android.view.Display;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.widget.FrameLayout;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: oC1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6264oC1 extends FrameLayout {
    public EnumC5264kC1 N;
    public AbstractC6514pC1 O;
    public final CE0 P;
    public boolean Q;
    public final C7371sd1 R;
    public final AtomicReference S;
    public final C6764qC1 T;
    public InterfaceC0822Hx U;
    public final C5013jC1 V;
    public final ViewOnLayoutChangeListenerC4764iC1 W;
    public final C0123Be0 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [sd1, OJ0] */
    /* JADX WARN: Type inference failed for: r0v6, types: [iC1] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, CE0] */
    public C6264oC1(Context context) {
        super(context, null, 0, 0);
        this.N = EnumC5264kC1.PERFORMANCE;
        ?? obj = new Object();
        obj.h = EnumC5764mC1.FILL_CENTER;
        this.P = obj;
        this.Q = true;
        this.R = new OJ0(EnumC6014nC1.N);
        this.S = new AtomicReference();
        this.T = new C6764qC1(obj);
        this.V = new C5013jC1(this);
        this.W = new View.OnLayoutChangeListener() { // from class: iC1
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                C6264oC1 c6264oC1 = C6264oC1.this;
                c6264oC1.getClass();
                if (i3 - i == i7 - i5 && i4 - i2 == i8 - i6) {
                    return;
                }
                c6264oC1.a();
                AbstractC2811aP2.a();
                c6264oC1.getViewPort();
            }
        };
        this.a0 = new C0123Be0(this, 20);
        AbstractC2811aP2.a();
        Resources.Theme theme = context.getTheme();
        int[] iArr = AbstractC8021vE1.a;
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(null, iArr, 0, 0);
        AbstractC3941ev2.c(this, context, iArr, null, obtainStyledAttributes, 0);
        try {
            int integer = obtainStyledAttributes.getInteger(1, ((EnumC5764mC1) obj.h).N);
            for (EnumC5764mC1 enumC5764mC1 : EnumC5764mC1.values()) {
                if (enumC5764mC1.N == integer) {
                    setScaleType(enumC5764mC1);
                    int integer2 = obtainStyledAttributes.getInteger(0, 0);
                    for (EnumC5264kC1 enumC5264kC1 : EnumC5264kC1.values()) {
                        if (enumC5264kC1.N == integer2) {
                            setImplementationMode(enumC5264kC1);
                            obtainStyledAttributes.recycle();
                            new ScaleGestureDetector(context, new C5514lC1(this));
                            if (getBackground() == null) {
                                setBackgroundColor(AbstractC4575hS.a(getContext(), R.color.black));
                                return;
                            }
                            return;
                        }
                    }
                    throw new IllegalArgumentException("Unknown implementation mode id " + integer2);
                }
            }
            throw new IllegalArgumentException("Unknown scale type id " + integer);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static boolean b(C5373kd2 c5373kd2, EnumC5264kC1 enumC5264kC1) {
        boolean equals = c5373kd2.e.h().f().equals("androidx.camera.camera2.legacy");
        C6522pE1 c6522pE1 = LX.a;
        boolean z = (c6522pE1.b(C6873qd2.class) == null && c6522pE1.b(C6623pd2.class) == null) ? false : true;
        if (equals || z) {
            return true;
        }
        int ordinal = enumC5264kC1.ordinal();
        if (ordinal == 0) {
            return false;
        }
        if (ordinal == 1) {
            return true;
        }
        throw new IllegalArgumentException("Invalid implementation mode: " + enumC5264kC1);
    }

    private DisplayManager getDisplayManager() {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        return (DisplayManager) context.getApplicationContext().getSystemService("display");
    }

    private int getViewPortScaleType() {
        int ordinal = getScaleType().ordinal();
        if (ordinal == 0) {
            return 0;
        }
        int i = 1;
        if (ordinal != 1) {
            i = 2;
            if (ordinal != 2) {
                i = 3;
                if (ordinal != 3 && ordinal != 4 && ordinal != 5) {
                    throw new IllegalStateException("Unexpected scale type: " + getScaleType());
                }
            }
        }
        return i;
    }

    public final void a() {
        Display display;
        InterfaceC0822Hx interfaceC0822Hx;
        AbstractC2811aP2.a();
        if (this.O != null) {
            if (this.Q && (display = getDisplay()) != null && (interfaceC0822Hx = this.U) != null) {
                int h = interfaceC0822Hx.h(display.getRotation());
                int rotation = display.getRotation();
                CE0 ce0 = this.P;
                if (ce0.d) {
                    ce0.a = h;
                    ce0.b = rotation;
                }
            }
            this.O.f();
        }
        C6764qC1 c6764qC1 = this.T;
        Size size = new Size(getWidth(), getHeight());
        int layoutDirection = getLayoutDirection();
        c6764qC1.getClass();
        AbstractC2811aP2.a();
        synchronized (c6764qC1) {
            try {
                if (size.getWidth() != 0 && size.getHeight() != 0) {
                    c6764qC1.a.c(size, layoutDirection);
                }
            } finally {
            }
        }
    }

    public Bitmap getBitmap() {
        Bitmap b;
        AbstractC2811aP2.a();
        AbstractC6514pC1 abstractC6514pC1 = this.O;
        if (abstractC6514pC1 == null || (b = abstractC6514pC1.b()) == null) {
            return null;
        }
        FrameLayout frameLayout = abstractC6514pC1.b;
        Size size = new Size(frameLayout.getWidth(), frameLayout.getHeight());
        int layoutDirection = frameLayout.getLayoutDirection();
        CE0 ce0 = abstractC6514pC1.c;
        if (!ce0.h()) {
            return b;
        }
        Matrix f = ce0.f();
        RectF g = ce0.g(size, layoutDirection);
        Bitmap createBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), b.getConfig());
        Canvas canvas = new Canvas(createBitmap);
        Matrix matrix = new Matrix();
        matrix.postConcat(f);
        matrix.postScale(g.width() / ((Size) ce0.e).getWidth(), g.height() / ((Size) ce0.e).getHeight());
        matrix.postTranslate(g.left, g.top);
        canvas.drawBitmap(b, matrix, new Paint(7));
        return createBitmap;
    }

    public AbstractC8449wx getController() {
        AbstractC2811aP2.a();
        return null;
    }

    public EnumC5264kC1 getImplementationMode() {
        AbstractC2811aP2.a();
        return this.N;
    }

    public H91 getMeteringPointFactory() {
        AbstractC2811aP2.a();
        return this.T;
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [Fo1, java.lang.Object] */
    public C0580Fo1 getOutputTransform() {
        Matrix matrix;
        CE0 ce0 = this.P;
        AbstractC2811aP2.a();
        try {
            matrix = ce0.e(new Size(getWidth(), getHeight()), getLayoutDirection());
        } catch (IllegalStateException unused) {
            matrix = null;
        }
        Rect rect = (Rect) ce0.f;
        if (matrix == null || rect == null) {
            return null;
        }
        RectF rectF = AbstractC0373Do2.a;
        RectF rectF2 = new RectF(rect);
        Matrix matrix2 = new Matrix();
        matrix2.setRectToRect(AbstractC0373Do2.a, rectF2, Matrix.ScaleToFit.FILL);
        matrix.preConcat(matrix2);
        if (this.O instanceof C9154zl2) {
            matrix.postConcat(getMatrix());
        } else {
            getMatrix().isIdentity();
        }
        new Size(rect.width(), rect.height());
        return new Object();
    }

    public OJ0 getPreviewStreamState() {
        return this.R;
    }

    public EnumC5764mC1 getScaleType() {
        AbstractC2811aP2.a();
        return (EnumC5764mC1) this.P.h;
    }

    public Matrix getSensorToViewTransform() {
        AbstractC2811aP2.a();
        Size size = new Size(getWidth(), getHeight());
        int layoutDirection = getLayoutDirection();
        CE0 ce0 = this.P;
        if (!ce0.h()) {
            return null;
        }
        Matrix matrix = new Matrix((Matrix) ce0.g);
        matrix.postConcat(ce0.e(size, layoutDirection));
        return matrix;
    }

    public YB1 getSurfaceProvider() {
        AbstractC2811aP2.a();
        return this.a0;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [Iv2, java.lang.Object] */
    public C0921Iv2 getViewPort() {
        AbstractC2811aP2.a();
        if (getDisplay() == null) {
            return null;
        }
        int rotation = getDisplay().getRotation();
        AbstractC2811aP2.a();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        Rational rational = new Rational(getWidth(), getHeight());
        int viewPortScaleType = getViewPortScaleType();
        int layoutDirection = getLayoutDirection();
        ?? obj = new Object();
        obj.a = viewPortScaleType;
        obj.b = rational;
        obj.c = rotation;
        obj.d = layoutDirection;
        return obj;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        DisplayManager displayManager = getDisplayManager();
        if (displayManager != null) {
            displayManager.registerDisplayListener(this.V, new Handler(Looper.getMainLooper()));
        }
        addOnLayoutChangeListener(this.W);
        AbstractC6514pC1 abstractC6514pC1 = this.O;
        if (abstractC6514pC1 != null) {
            abstractC6514pC1.c();
        }
        AbstractC2811aP2.a();
        getViewPort();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeOnLayoutChangeListener(this.W);
        AbstractC6514pC1 abstractC6514pC1 = this.O;
        if (abstractC6514pC1 != null) {
            abstractC6514pC1.d();
        }
        DisplayManager displayManager = getDisplayManager();
        if (displayManager == null) {
            return;
        }
        displayManager.unregisterDisplayListener(this.V);
    }

    public void setController(AbstractC8449wx abstractC8449wx) {
        AbstractC2811aP2.a();
        AbstractC2811aP2.a();
        getViewPort();
    }

    public void setImplementationMode(EnumC5264kC1 enumC5264kC1) {
        AbstractC2811aP2.a();
        this.N = enumC5264kC1;
    }

    public void setScaleType(EnumC5764mC1 enumC5764mC1) {
        AbstractC2811aP2.a();
        this.P.h = enumC5764mC1;
        a();
        AbstractC2811aP2.a();
        getViewPort();
    }
}
