package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;

/* renamed from: Ze, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2617Ze extends AutoCompleteTextView {
    public static final int[] Q = {R.attr.popupBackground};
    public final C2872af N;
    public final C6378of O;
    public final C4804iM1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2617Ze(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.getmaya.android.R.attr.autoCompleteTextViewStyle);
        AbstractC4658hm2.a(context);
        AbstractC0153Bl2.a(this, getContext());
        C0556Fi1 r = C0556Fi1.r(getContext(), attributeSet, Q, com.getmaya.android.R.attr.autoCompleteTextViewStyle, 0);
        if (((TypedArray) r.P).hasValue(0)) {
            setDropDownBackgroundDrawable(r.k(0));
        }
        r.v();
        C2872af c2872af = new C2872af(this);
        this.N = c2872af;
        c2872af.k(attributeSet, com.getmaya.android.R.attr.autoCompleteTextViewStyle);
        C6378of c6378of = new C6378of(this);
        this.O = c6378of;
        c6378of.d(attributeSet, com.getmaya.android.R.attr.autoCompleteTextViewStyle);
        c6378of.b();
        C4804iM1 c4804iM1 = new C4804iM1(this);
        this.P = c4804iM1;
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC8521xE1.g, com.getmaya.android.R.attr.autoCompleteTextViewStyle, 0);
        try {
            boolean z = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
            obtainStyledAttributes.recycle();
            c4804iM1.C(z);
            KeyListener keyListener = getKeyListener();
            if (!(keyListener instanceof NumberKeyListener)) {
                boolean isFocusable = super.isFocusable();
                boolean isClickable = super.isClickable();
                boolean isLongClickable = super.isLongClickable();
                int inputType = super.getInputType();
                KeyListener z2 = c4804iM1.z(keyListener);
                if (z2 == keyListener) {
                    return;
                }
                super.setKeyListener(z2);
                super.setRawInputType(inputType);
                super.setFocusable(isFocusable);
                super.setClickable(isClickable);
                super.setLongClickable(isLongClickable);
            }
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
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

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        ActionMode.Callback customSelectionActionModeCallback = super.getCustomSelectionActionModeCallback();
        return customSelectionActionModeCallback instanceof ActionModeCallbackC8654xl2 ? ((ActionModeCallbackC8654xl2) customSelectionActionModeCallback).a : customSelectionActionModeCallback;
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

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (onCreateInputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
            }
        }
        CP cp = (CP) this.P.O;
        if (onCreateInputConnection == null) {
            cp.getClass();
            return null;
        }
        C4275gF2 c4275gF2 = (C4275gF2) cp.O;
        c4275gF2.getClass();
        if (!(onCreateInputConnection instanceof C6477p30)) {
            onCreateInputConnection = new C6477p30((EditText) c4275gF2.O, onCreateInputConnection, editorInfo);
        }
        return onCreateInputConnection;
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
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        if (Build.VERSION.SDK_INT <= 27 && !(callback instanceof ActionModeCallbackC8654xl2) && callback != null) {
            callback = new ActionModeCallbackC8654xl2(callback, this);
        }
        super.setCustomSelectionActionModeCallback(callback);
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(AbstractC9082zT2.j(getContext(), i));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.P.C(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.P.z(keyListener));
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
}
