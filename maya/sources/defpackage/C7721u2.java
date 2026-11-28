package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.getmaya.android.R;

/* renamed from: u2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7721u2 extends C4125ff implements InterfaceC8221w2 {
    public final /* synthetic */ C7971v2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7721u2(C7971v2 c7971v2, Context context) {
        super(context, R.attr.actionOverflowButtonStyle);
        this.Q = c7971v2;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        AbstractC2652Zm2.a(this, getContentDescription());
        setOnTouchListener(new ViewOnTouchListenerC6722q2(this, this));
    }

    @Override // defpackage.InterfaceC8221w2
    public final boolean b() {
        return false;
    }

    @Override // defpackage.InterfaceC8221w2
    public final boolean c() {
        return false;
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.Q.k();
        return true;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (drawable != null && background != null) {
            int width = getWidth();
            int height = getHeight();
            int max = Math.max(width, height) / 2;
            int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
            int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
            AbstractC3965f10.f(background, paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
        }
        return frame;
    }
}
