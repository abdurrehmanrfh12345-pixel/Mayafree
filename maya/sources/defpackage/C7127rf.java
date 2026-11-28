package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* renamed from: rf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C7127rf extends TextView {
    public final C2872af N;
    public final C6378of O;
    public final WW P;
    public C3373cf Q;
    public boolean R;
    public CP S;
    public Future T;

    public C7127rf(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    private C3373cf getEmojiTextViewHelper() {
        if (this.Q == null) {
            this.Q = new C3373cf(this);
        }
        return this.Q;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C2872af c2872af = this.N;
        if (c2872af != null) {
            c2872af.i();
        }
        C6378of c6378of = this.O;
        if (c6378of != null) {
            c6378of.b();
        }
    }

    public final void f() {
        Future future = this.T;
        if (future == null) {
            return;
        }
        try {
            this.T = null;
            AbstractC8232w42.l(future.get());
            if (Build.VERSION.SDK_INT >= 29) {
                throw null;
            }
            WO2.g(this);
            throw null;
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (AbstractC1752Qv2.a) {
            return super.getAutoSizeMaxTextSize();
        }
        C6378of c6378of = this.O;
        if (c6378of != null) {
            return Math.round(c6378of.i.e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (AbstractC1752Qv2.a) {
            return super.getAutoSizeMinTextSize();
        }
        C6378of c6378of = this.O;
        if (c6378of != null) {
            return Math.round(c6378of.i.d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (AbstractC1752Qv2.a) {
            return super.getAutoSizeStepGranularity();
        }
        C6378of c6378of = this.O;
        if (c6378of != null) {
            return Math.round(c6378of.i.c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (AbstractC1752Qv2.a) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C6378of c6378of = this.O;
        return c6378of != null ? c6378of.i.f : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (AbstractC1752Qv2.a) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C6378of c6378of = this.O;
        if (c6378of != null) {
            return c6378of.i.a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        ActionMode.Callback customSelectionActionModeCallback = super.getCustomSelectionActionModeCallback();
        return customSelectionActionModeCallback instanceof ActionModeCallbackC8654xl2 ? ((ActionModeCallbackC8654xl2) customSelectionActionModeCallback).a : customSelectionActionModeCallback;
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public InterfaceC6628pf getSuperCaller() {
        if (this.S == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                this.S = new C6878qf(this);
            } else {
                this.S = new CP(this, 8);
            }
        }
        return this.S;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C8813yP c8813yP;
        C2872af c2872af = this.N;
        if (c2872af == null || (c8813yP = (C8813yP) c2872af.e) == null) {
            return null;
        }
        return (ColorStateList) c8813yP.c;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C8813yP c8813yP;
        C2872af c2872af = this.N;
        if (c2872af == null || (c8813yP = (C8813yP) c2872af.e) == null) {
            return null;
        }
        return (PorterDuff.Mode) c8813yP.d;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        C8813yP c8813yP = this.O.h;
        if (c8813yP != null) {
            return (ColorStateList) c8813yP.c;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        C8813yP c8813yP = this.O.h;
        if (c8813yP != null) {
            return (PorterDuff.Mode) c8813yP.d;
        }
        return null;
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        f();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        WW ww;
        if (Build.VERSION.SDK_INT >= 28 || (ww = this.P) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) ww.P;
        return textClassifier == null ? AbstractC4627hf.a((TextView) ww.O) : textClassifier;
    }

    public C5510lB1 getTextMetricsParamsCompat() {
        return WO2.g(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.O.getClass();
        if (Build.VERSION.SDK_INT < 30 && onCreateInputConnection != null) {
            VN2.b(editorInfo, getText());
        }
        if (onCreateInputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
            }
        }
        return onCreateInputConnection;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C6378of c6378of = this.O;
        if (c6378of == null || AbstractC1752Qv2.a) {
            return;
        }
        c6378of.i.a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        f();
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        C6378of c6378of = this.O;
        if (c6378of == null || AbstractC1752Qv2.a) {
            return;
        }
        C8877yf c8877yf = c6378of.i;
        if (c8877yf.a != 0) {
            c8877yf.a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        ((HO2) getEmojiTextViewHelper().b.O).j(z);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (AbstractC1752Qv2.a) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        C6378of c6378of = this.O;
        if (c6378of != null) {
            C8877yf c8877yf = c6378of.i;
            DisplayMetrics displayMetrics = c8877yf.j.getResources().getDisplayMetrics();
            c8877yf.i(TypedValue.applyDimension(i4, i, displayMetrics), TypedValue.applyDimension(i4, i2, displayMetrics), TypedValue.applyDimension(i4, i3, displayMetrics));
            if (c8877yf.g()) {
                c8877yf.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (AbstractC1752Qv2.a) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        C6378of c6378of = this.O;
        if (c6378of != null) {
            C8877yf c8877yf = c6378of.i;
            c8877yf.getClass();
            int length = iArr.length;
            if (length > 0) {
                int[] iArr2 = new int[length];
                if (i == 0) {
                    iArr2 = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = c8877yf.j.getResources().getDisplayMetrics();
                    for (int i2 = 0; i2 < length; i2++) {
                        iArr2[i2] = Math.round(TypedValue.applyDimension(i, iArr[i2], displayMetrics));
                    }
                }
                c8877yf.f = C8877yf.b(iArr2);
                if (!c8877yf.h()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                c8877yf.g = false;
            }
            if (c8877yf.g()) {
                c8877yf.a();
            }
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (AbstractC1752Qv2.a) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        C6378of c6378of = this.O;
        if (c6378of != null) {
            C8877yf c8877yf = c6378of.i;
            if (i == 0) {
                c8877yf.a = 0;
                c8877yf.d = -1.0f;
                c8877yf.e = -1.0f;
                c8877yf.c = -1.0f;
                c8877yf.f = new int[0];
                c8877yf.b = false;
                return;
            }
            if (i != 1) {
                c8877yf.getClass();
                throw new IllegalArgumentException(AbstractC4244g8.j("Unknown auto-size text type: ", i));
            }
            DisplayMetrics displayMetrics = c8877yf.j.getResources().getDisplayMetrics();
            c8877yf.i(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (c8877yf.g()) {
                c8877yf.a();
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C2872af c2872af = this.N;
        if (c2872af != null) {
            c2872af.a = -1;
            c2872af.n(null);
            c2872af.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C2872af c2872af = this.N;
        if (c2872af != null) {
            c2872af.m(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C6378of c6378of = this.O;
        if (c6378of != null) {
            c6378of.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C6378of c6378of = this.O;
        if (c6378of != null) {
            c6378of.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C6378of c6378of = this.O;
        if (c6378of != null) {
            c6378of.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C6378of c6378of = this.O;
        if (c6378of != null) {
            c6378of.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        if (Build.VERSION.SDK_INT <= 27 && !(callback instanceof ActionModeCallbackC8654xl2) && callback != null) {
            callback = new ActionModeCallbackC8654xl2(callback, this);
        }
        super.setCustomSelectionActionModeCallback(callback);
    }

    public void setEmojiCompatEnabled(boolean z) {
        ((HO2) getEmojiTextViewHelper().b.O).k(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((HO2) getEmojiTextViewHelper().b.O).d(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().j(i);
        } else {
            WO2.k(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().b(i);
        } else {
            WO2.l(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        if (i != getPaint().getFontMetricsInt(null)) {
            setLineSpacing(i - r0, 1.0f);
        }
    }

    public void setPrecomputedText(AbstractC5760mB1 abstractC5760mB1) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        WO2.g(this);
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C2872af c2872af = this.N;
        if (c2872af != null) {
            c2872af.o(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C2872af c2872af = this.N;
        if (c2872af != null) {
            c2872af.p(mode);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [yP, java.lang.Object] */
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C6378of c6378of = this.O;
        if (c6378of.h == null) {
            c6378of.h = new Object();
        }
        C8813yP c8813yP = c6378of.h;
        c8813yP.c = colorStateList;
        c8813yP.b = colorStateList != null;
        c6378of.b = c8813yP;
        c6378of.c = c8813yP;
        c6378of.d = c8813yP;
        c6378of.e = c8813yP;
        c6378of.f = c8813yP;
        c6378of.g = c8813yP;
        c6378of.b();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [yP, java.lang.Object] */
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C6378of c6378of = this.O;
        if (c6378of.h == null) {
            c6378of.h = new Object();
        }
        C8813yP c8813yP = c6378of.h;
        c8813yP.d = mode;
        c8813yP.a = mode != null;
        c6378of.b = c8813yP;
        c6378of.c = c8813yP;
        c6378of.d = c8813yP;
        c6378of.e = c8813yP;
        c6378of.f = c8813yP;
        c6378of.g = c8813yP;
        c6378of.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C6378of c6378of = this.O;
        if (c6378of != null) {
            c6378of.e(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        WW ww;
        if (Build.VERSION.SDK_INT >= 28 || (ww = this.P) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            ww.P = textClassifier;
        }
    }

    public void setTextFuture(Future<AbstractC5760mB1> future) {
        this.T = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(C5510lB1 c5510lB1) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = c5510lB1.b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i = 7;
            }
        }
        setTextDirection(i);
        getPaint().set(c5510lB1.a);
        AbstractC7904ul2.e(this, c5510lB1.c);
        AbstractC7904ul2.h(this, c5510lB1.d);
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        boolean z = AbstractC1752Qv2.a;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        C6378of c6378of = this.O;
        if (c6378of == null || z) {
            return;
        }
        C8877yf c8877yf = c6378of.i;
        if (c8877yf.a != 0) {
            return;
        }
        c8877yf.f(f, i);
    }

    @Override // android.widget.TextView
    public final void setTypeface(Typeface typeface, int i) {
        Typeface typeface2;
        if (this.R) {
            return;
        }
        if (typeface == null || i <= 0) {
            typeface2 = null;
        } else {
            Context context = getContext();
            AbstractC6571pQ2 abstractC6571pQ2 = AbstractC1624Pp2.a;
            if (context == null) {
                throw new IllegalArgumentException("Context cannot be null");
            }
            typeface2 = Typeface.create(typeface, i);
        }
        this.R = true;
        if (typeface2 != null) {
            typeface = typeface2;
        }
        try {
            super.setTypeface(typeface, i);
        } finally {
            this.R = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7127rf(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        AbstractC4658hm2.a(context);
        this.R = false;
        this.S = null;
        AbstractC0153Bl2.a(this, getContext());
        C2872af c2872af = new C2872af(this);
        this.N = c2872af;
        c2872af.k(attributeSet, i);
        C6378of c6378of = new C6378of(this);
        this.O = c6378of;
        c6378of.d(attributeSet, i);
        c6378of.b();
        WW ww = new WW(2, false);
        ww.O = this;
        this.P = ww;
        C3373cf emojiTextViewHelper = getEmojiTextViewHelper();
        TypedArray obtainStyledAttributes = emojiTextViewHelper.a.getContext().obtainStyledAttributes(attributeSet, AbstractC8521xE1.g, i, 0);
        try {
            boolean z = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
            obtainStyledAttributes.recycle();
            ((HO2) emojiTextViewHelper.b.O).k(z);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i != 0 ? AbstractC9082zT2.j(context, i) : null, i2 != 0 ? AbstractC9082zT2.j(context, i2) : null, i3 != 0 ? AbstractC9082zT2.j(context, i3) : null, i4 != 0 ? AbstractC9082zT2.j(context, i4) : null);
        C6378of c6378of = this.O;
        if (c6378of != null) {
            c6378of.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i != 0 ? AbstractC9082zT2.j(context, i) : null, i2 != 0 ? AbstractC9082zT2.j(context, i2) : null, i3 != 0 ? AbstractC9082zT2.j(context, i3) : null, i4 != 0 ? AbstractC9082zT2.j(context, i4) : null);
        C6378of c6378of = this.O;
        if (c6378of != null) {
            c6378of.b();
        }
    }
}
