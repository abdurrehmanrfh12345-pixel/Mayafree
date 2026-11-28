package defpackage;

import android.app.Dialog;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;
import com.getmaya.android.R;

/* renamed from: gM, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractDialogC4300gM extends Dialog implements InterfaceC9036zI0, InterfaceC3892ej1, InterfaceC7057rN1 {
    public BI0 N;
    public final C4862ib O;
    public final C3642dj1 P;

    public AbstractDialogC4300gM(ContextThemeWrapper contextThemeWrapper) {
        super(contextThemeWrapper, 0);
        this.O = new C4862ib(this);
        this.P = new C3642dj1(new Q9(this, 15));
    }

    public static void c(AbstractDialogC4300gM abstractDialogC4300gM) {
        super.onBackPressed();
    }

    @Override // defpackage.InterfaceC3892ej1
    public final C3642dj1 a() {
        return this.P;
    }

    @Override // android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        e();
        super.addContentView(view, layoutParams);
    }

    @Override // defpackage.InterfaceC7057rN1
    public final H50 b() {
        return (H50) this.O.Q;
    }

    public final BI0 d() {
        BI0 bi0 = this.N;
        if (bi0 != null) {
            return bi0;
        }
        BI0 bi02 = new BI0(this);
        this.N = bi02;
        return bi02;
    }

    public final void e() {
        AbstractC6829qS2.e(getWindow().getDecorView(), this);
        getWindow().getDecorView().setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        AbstractC7578tS2.h(getWindow().getDecorView(), this);
    }

    @Override // defpackage.InterfaceC9036zI0
    public final BI0 f() {
        return d();
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.P.d();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            C3642dj1 c3642dj1 = this.P;
            c3642dj1.e = onBackInvokedDispatcher;
            c3642dj1.e(c3642dj1.g);
        }
        this.O.s(bundle);
        d().d(EnumC5787mI0.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle onSaveInstanceState = super.onSaveInstanceState();
        this.O.t(onSaveInstanceState);
        return onSaveInstanceState;
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        d().d(EnumC5787mI0.ON_RESUME);
    }

    @Override // android.app.Dialog
    public final void onStop() {
        d().d(EnumC5787mI0.ON_DESTROY);
        this.N = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public final void setContentView(int i) {
        e();
        super.setContentView(i);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view) {
        e();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        e();
        super.setContentView(view, layoutParams);
    }
}
