package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.getmaya.android.R;

/* renamed from: df, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3624df extends ImageButton {
    public final C2872af N;
    public final C3874ef O;
    public boolean P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3624df(Context context) {
        super(context, null, R.attr.toolbarNavigationButtonStyle);
        AbstractC4658hm2.a(context);
        this.P = false;
        AbstractC0153Bl2.a(this, getContext());
        C2872af c2872af = new C2872af(this);
        this.N = c2872af;
        c2872af.k(null, R.attr.toolbarNavigationButtonStyle);
        C3874ef c3874ef = new C3874ef(this);
        this.O = c3874ef;
        c3874ef.j(R.attr.toolbarNavigationButtonStyle);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C2872af c2872af = this.N;
        if (c2872af != null) {
            c2872af.i();
        }
        C3874ef c3874ef = this.O;
        if (c3874ef != null) {
            c3874ef.d();
        }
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

    public ColorStateList getSupportImageTintList() {
        C8813yP c8813yP;
        C3874ef c3874ef = this.O;
        if (c3874ef == null || (c8813yP = (C8813yP) c3874ef.Q) == null) {
            return null;
        }
        return (ColorStateList) c8813yP.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        C8813yP c8813yP;
        C3874ef c3874ef = this.O;
        if (c3874ef == null || (c8813yP = (C8813yP) c3874ef.Q) == null) {
            return null;
        }
        return (PorterDuff.Mode) c8813yP.d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return ((((ImageView) this.O.P).getBackground() instanceof RippleDrawable) ^ true) && super.hasOverlappingRendering();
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

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C3874ef c3874ef = this.O;
        if (c3874ef != null) {
            c3874ef.d();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        C3874ef c3874ef = this.O;
        if (c3874ef != null && drawable != null && !this.P) {
            c3874ef.O = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (c3874ef != null) {
            c3874ef.d();
            if (this.P) {
                return;
            }
            ImageView imageView = (ImageView) c3874ef.P;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(c3874ef.O);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.P = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        C3874ef c3874ef = this.O;
        ImageView imageView = (ImageView) c3874ef.P;
        if (i != 0) {
            Drawable j = AbstractC9082zT2.j(imageView.getContext(), i);
            if (j != null) {
                AbstractC4216g10.a(j);
            }
            imageView.setImageDrawable(j);
        } else {
            imageView.setImageDrawable(null);
        }
        c3874ef.d();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C3874ef c3874ef = this.O;
        if (c3874ef != null) {
            c3874ef.d();
        }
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

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C3874ef c3874ef = this.O;
        if (c3874ef != null) {
            if (((C8813yP) c3874ef.Q) == null) {
                c3874ef.Q = new Object();
            }
            C8813yP c8813yP = (C8813yP) c3874ef.Q;
            c8813yP.c = colorStateList;
            c8813yP.b = true;
            c3874ef.d();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C3874ef c3874ef = this.O;
        if (c3874ef != null) {
            if (((C8813yP) c3874ef.Q) == null) {
                c3874ef.Q = new Object();
            }
            C8813yP c8813yP = (C8813yP) c3874ef.Q;
            c8813yP.d = mode;
            c8813yP.a = true;
            c3874ef.d();
        }
    }
}
