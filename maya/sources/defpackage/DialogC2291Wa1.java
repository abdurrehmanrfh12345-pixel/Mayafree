package defpackage;

import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.getmaya.android.R;
import java.util.UUID;

/* renamed from: Wa1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class DialogC2291Wa1 extends AbstractDialogC4300gM {
    public InterfaceC0439Ef0 Q;
    public C6364ob1 R;
    public final View S;
    public final C2083Ua1 T;

    public DialogC2291Wa1(InterfaceC0439Ef0 interfaceC0439Ef0, C6364ob1 c6364ob1, View view, HD0 hd0, PW pw, UUID uuid, C1569Pc c1569Pc, AS as, boolean z) {
        super(new ContextThemeWrapper(view.getContext(), R.style.EdgeToEdgeFloatingDialogWindowTheme));
        this.Q = interfaceC0439Ef0;
        this.R = c6364ob1;
        this.S = view;
        float f = 8;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window".toString());
        }
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        TT2.e(window, false);
        C2083Ua1 c2083Ua1 = new C2083Ua1(getContext(), this.R.a, this.Q, c1569Pc, as);
        c2083Ua1.setTag(R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
        c2083Ua1.setClipChildren(false);
        c2083Ua1.setElevation(pw.B(f));
        c2083Ua1.setOutlineProvider(new C4599hY(1));
        this.T = c2083Ua1;
        setContentView(c2083Ua1);
        AbstractC6829qS2.e(c2083Ua1, AbstractC6829qS2.b(view));
        AbstractC8078vS2.b(c2083Ua1, AbstractC8078vS2.a(view));
        AbstractC7578tS2.h(c2083Ua1, AbstractC7578tS2.d(view));
        g(this.Q, this.R, hd0);
        C2258Vs0 c2258Vs0 = new C2258Vs0(window.getDecorView());
        VT2 c6023nE2 = Build.VERSION.SDK_INT >= 30 ? new C6023nE2(window, c2258Vs0) : new C5773mE2(window, c2258Vs0);
        boolean z2 = !z;
        c6023nE2.d(z2);
        c6023nE2.c(z2);
        JO2.b(this.P, this, new C2187Va1(this, 0));
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }

    public final void g(InterfaceC0439Ef0 interfaceC0439Ef0, C6364ob1 c6364ob1, HD0 hd0) {
        this.Q = interfaceC0439Ef0;
        this.R = c6364ob1;
        c6364ob1.getClass();
        ViewGroup.LayoutParams layoutParams = this.S.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        int i = 0;
        getWindow().setFlags(layoutParams2 != null && (layoutParams2.flags & 8192) != 0 ? 8192 : -8193, 8192);
        int ordinal = hd0.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                throw new RuntimeException();
            }
            i = 1;
        }
        this.T.setLayoutDirection(i);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setSoftInputMode(Build.VERSION.SDK_INT >= 30 ? 48 : 16);
        }
    }

    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if (onTouchEvent) {
            this.Q.a();
        }
        return onTouchEvent;
    }
}
