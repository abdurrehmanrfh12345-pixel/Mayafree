package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import defpackage.AbstractC2652Zm2;
import defpackage.AbstractC6971r2;
import defpackage.AbstractC8521xE1;
import defpackage.C7127rf;
import defpackage.InterfaceC5752m91;
import defpackage.InterfaceC8221w2;
import defpackage.O81;
import defpackage.P81;
import defpackage.U81;
import defpackage.ViewOnTouchListenerC6722q2;

/* loaded from: classes.dex */
public class ActionMenuItemView extends C7127rf implements InterfaceC5752m91, View.OnClickListener, InterfaceC8221w2 {
    public U81 U;
    public CharSequence V;
    public Drawable W;
    public O81 a0;
    public ViewOnTouchListenerC6722q2 b0;
    public AbstractC6971r2 c0;
    public boolean d0;
    public boolean e0;
    public final int f0;
    public int g0;
    public final int h0;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.d0 = g();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC8521xE1.c, 0, 0);
        this.f0 = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.recycle();
        this.h0 = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.g0 = -1;
        setSaveEnabled(false);
    }

    @Override // defpackage.InterfaceC5752m91
    public final void a(U81 u81) {
        this.U = u81;
        setIcon(u81.getIcon());
        setTitle(u81.getTitleCondensed());
        setId(u81.a);
        setVisibility(u81.isVisible() ? 0 : 8);
        setEnabled(u81.isEnabled());
        if (u81.hasSubMenu() && this.b0 == null) {
            this.b0 = new ViewOnTouchListenerC6722q2(this);
        }
    }

    @Override // defpackage.InterfaceC8221w2
    public final boolean b() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // defpackage.InterfaceC8221w2
    public final boolean c() {
        return (TextUtils.isEmpty(getText()) ^ true) && this.U.getIcon() == null;
    }

    public final boolean g() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        return i >= 480 || (i >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // defpackage.InterfaceC5752m91
    public U81 getItemData() {
        return this.U;
    }

    public final void h() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.V);
        if (this.W != null && ((this.U.y & 4) != 4 || (!this.d0 && !this.e0))) {
            z = false;
        }
        boolean z3 = z2 & z;
        setText(z3 ? this.V : null);
        CharSequence charSequence = this.U.q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z3 ? null : this.U.e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.U.r;
        if (TextUtils.isEmpty(charSequence2)) {
            AbstractC2652Zm2.a(this, z3 ? null : this.U.e);
        } else {
            AbstractC2652Zm2.a(this, charSequence2);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        O81 o81 = this.a0;
        if (o81 != null) {
            o81.a(this.U);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.d0 = g();
        h();
    }

    @Override // defpackage.C7127rf, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        boolean z = !TextUtils.isEmpty(getText());
        if (z && (i3 = this.g0) >= 0) {
            super.setPadding(i3, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int measuredWidth = getMeasuredWidth();
        int i4 = this.f0;
        int min = mode == Integer.MIN_VALUE ? Math.min(size, i4) : i4;
        if (mode != 1073741824 && i4 > 0 && measuredWidth < min) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), i2);
        }
        if (z || this.W == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.W.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewOnTouchListenerC6722q2 viewOnTouchListenerC6722q2;
        if (this.U.hasSubMenu() && (viewOnTouchListenerC6722q2 = this.b0) != null && viewOnTouchListenerC6722q2.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    public void setExpandedFormat(boolean z) {
        if (this.e0 != z) {
            this.e0 = z;
            U81 u81 = this.U;
            if (u81 != null) {
                P81 p81 = u81.n;
                p81.k = true;
                p81.o(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.W = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.h0;
            if (intrinsicWidth > i) {
                intrinsicHeight = (int) (intrinsicHeight * (i / intrinsicWidth));
                intrinsicWidth = i;
            }
            if (intrinsicHeight > i) {
                intrinsicWidth = (int) (intrinsicWidth * (i / intrinsicHeight));
            } else {
                i = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i);
        }
        setCompoundDrawables(drawable, null, null, null);
        h();
    }

    public void setItemInvoker(O81 o81) {
        this.a0 = o81;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.g0 = i;
        super.setPadding(i, i2, i3, i4);
    }

    public void setPopupCallback(AbstractC6971r2 abstractC6971r2) {
        this.c0 = abstractC6971r2;
    }

    public void setTitle(CharSequence charSequence) {
        this.V = charSequence;
        h();
    }
}
