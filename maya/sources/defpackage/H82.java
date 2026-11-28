package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.getmaya.android.R;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public final class H82 extends X81 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public final Context O;
    public final P81 P;
    public final L81 Q;
    public final boolean R;
    public final int S;
    public final int T;
    public final int U;
    public final C3999f91 V;
    public PopupWindow.OnDismissListener Y;
    public View Z;
    public View a0;
    public InterfaceC4752i91 b0;
    public ViewTreeObserver c0;
    public boolean d0;
    public boolean e0;
    public int f0;
    public boolean h0;
    public final OB W = new OB(this, 1);
    public final ViewOnAttachStateChangeListenerC5107ja X = new ViewOnAttachStateChangeListenerC5107ja(this, 2);
    public int g0 = 0;

    /* JADX WARN: Type inference failed for: r8v1, types: [uJ0, f91] */
    public H82(int i, int i2, P81 p81, Context context, View view, boolean z) {
        this.O = context;
        this.P = p81;
        this.R = z;
        this.Q = new L81(p81, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.T = i;
        this.U = i2;
        Resources resources = context.getResources();
        this.S = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.Z = view;
        this.V = new AbstractC7790uJ0(context, i, i2);
        p81.b(this, context);
    }

    @Override // defpackage.PY1
    public final void a() {
        View view;
        if (k()) {
            return;
        }
        if (this.d0 || (view = this.Z) == null) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
        this.a0 = view;
        C3999f91 c3999f91 = this.V;
        c3999f91.i0.setOnDismissListener(this);
        c3999f91.Z = this;
        c3999f91.h0 = true;
        c3999f91.i0.setFocusable(true);
        View view2 = this.a0;
        boolean z = this.c0 == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.c0 = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.W);
        }
        view2.addOnAttachStateChangeListener(this.X);
        c3999f91.Y = view2;
        c3999f91.W = this.g0;
        boolean z2 = this.e0;
        Context context = this.O;
        L81 l81 = this.Q;
        if (!z2) {
            this.f0 = X81.m(l81, context, this.S);
            this.e0 = true;
        }
        int i = this.f0;
        Drawable background = c3999f91.i0.getBackground();
        if (background != null) {
            Rect rect = c3999f91.f0;
            background.getPadding(rect);
            c3999f91.Q = rect.left + rect.right + i;
        } else {
            c3999f91.Q = i;
        }
        c3999f91.i0.setInputMethodMode(2);
        Rect rect2 = this.N;
        c3999f91.g0 = rect2 != null ? new Rect(rect2) : null;
        c3999f91.a();
        C3748e91 c3748e91 = c3999f91.P;
        c3748e91.setOnKeyListener(this);
        if (this.h0) {
            P81 p81 = this.P;
            if (p81.l != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) c3748e91, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(p81.l);
                }
                frameLayout.setEnabled(false);
                c3748e91.addHeaderView(frameLayout, null, false);
            }
        }
        c3999f91.b(l81);
        c3999f91.a();
    }

    @Override // defpackage.InterfaceC5001j91
    public final void c(InterfaceC4752i91 interfaceC4752i91) {
        this.b0 = interfaceC4752i91;
    }

    @Override // defpackage.PY1
    public final void dismiss() {
        if (k()) {
            this.V.dismiss();
        }
    }

    @Override // defpackage.InterfaceC5001j91
    public final void e() {
        this.e0 = false;
        L81 l81 = this.Q;
        if (l81 != null) {
            l81.notifyDataSetChanged();
        }
    }

    @Override // defpackage.PY1
    public final ListView f() {
        return this.V.P;
    }

    @Override // defpackage.InterfaceC5001j91
    public final void g(P81 p81, boolean z) {
        if (p81 != this.P) {
            return;
        }
        dismiss();
        InterfaceC4752i91 interfaceC4752i91 = this.b0;
        if (interfaceC4752i91 != null) {
            interfaceC4752i91.g(p81, z);
        }
    }

    @Override // defpackage.InterfaceC5001j91
    public final boolean i(SubMenuC0633Gb2 subMenuC0633Gb2) {
        if (subMenuC0633Gb2.hasVisibleItems()) {
            C2746a91 c2746a91 = new C2746a91(this.T, this.U, subMenuC0633Gb2, this.O, this.a0, this.R);
            InterfaceC4752i91 interfaceC4752i91 = this.b0;
            c2746a91.i = interfaceC4752i91;
            X81 x81 = c2746a91.j;
            if (x81 != null) {
                x81.c(interfaceC4752i91);
            }
            boolean u = X81.u(subMenuC0633Gb2);
            c2746a91.h = u;
            X81 x812 = c2746a91.j;
            if (x812 != null) {
                x812.o(u);
            }
            c2746a91.k = this.Y;
            this.Y = null;
            this.P.c(false);
            C3999f91 c3999f91 = this.V;
            int i = c3999f91.R;
            int i2 = !c3999f91.T ? 0 : c3999f91.S;
            int i3 = this.g0;
            View view = this.Z;
            Field field = AbstractC3941ev2.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i += this.Z.getWidth();
            }
            if (!c2746a91.b()) {
                if (c2746a91.f != null) {
                    c2746a91.d(i, i2, true, true);
                }
            }
            InterfaceC4752i91 interfaceC4752i912 = this.b0;
            if (interfaceC4752i912 != null) {
                interfaceC4752i912.u(subMenuC0633Gb2);
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.InterfaceC5001j91
    public final boolean j() {
        return false;
    }

    @Override // defpackage.PY1
    public final boolean k() {
        return !this.d0 && this.V.i0.isShowing();
    }

    @Override // defpackage.X81
    public final void l(P81 p81) {
    }

    @Override // defpackage.X81
    public final void n(View view) {
        this.Z = view;
    }

    @Override // defpackage.X81
    public final void o(boolean z) {
        this.Q.P = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.d0 = true;
        this.P.c(true);
        ViewTreeObserver viewTreeObserver = this.c0;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.c0 = this.a0.getViewTreeObserver();
            }
            this.c0.removeGlobalOnLayoutListener(this.W);
            this.c0 = null;
        }
        this.a0.removeOnAttachStateChangeListener(this.X);
        PopupWindow.OnDismissListener onDismissListener = this.Y;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // defpackage.X81
    public final void p(int i) {
        this.g0 = i;
    }

    @Override // defpackage.X81
    public final void q(int i) {
        this.V.R = i;
    }

    @Override // defpackage.X81
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.Y = onDismissListener;
    }

    @Override // defpackage.X81
    public final void s(boolean z) {
        this.h0 = z;
    }

    @Override // defpackage.X81
    public final void t(int i) {
        C3999f91 c3999f91 = this.V;
        c3999f91.S = i;
        c3999f91.T = true;
    }
}
