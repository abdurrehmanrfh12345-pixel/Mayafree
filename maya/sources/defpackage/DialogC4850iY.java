package defpackage;

import android.content.Context;
import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.getmaya.android.R;
import java.util.UUID;

/* renamed from: iY, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class DialogC4850iY extends AbstractDialogC4300gM {
    public InterfaceC0439Ef0 Q;
    public C4097fY R;
    public final View S;
    public final C3345cY T;
    public final int U;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DialogC4850iY(InterfaceC0439Ef0 interfaceC0439Ef0, C4097fY c4097fY, View view, HD0 hd0, PW pw, UUID uuid) {
        super(new ContextThemeWrapper(r1, R.style.DialogWindowTheme));
        Context context = view.getContext();
        if (Build.VERSION.SDK_INT < 31) {
            c4097fY.getClass();
        }
        this.Q = interfaceC0439Ef0;
        this.R = c4097fY;
        this.S = view;
        float f = 8;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window".toString());
        }
        this.U = window.getAttributes().softInputMode & 240;
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        this.R.getClass();
        TT2.e(window, true);
        C3345cY c3345cY = new C3345cY(getContext(), window);
        c3345cY.setTag(R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
        c3345cY.setClipChildren(false);
        c3345cY.setElevation(pw.B(f));
        c3345cY.setOutlineProvider(new C4599hY(0));
        this.T = c3345cY;
        View decorView = window.getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            g(viewGroup);
        }
        setContentView(c3345cY);
        AbstractC6829qS2.e(c3345cY, AbstractC6829qS2.b(view));
        AbstractC8078vS2.b(c3345cY, AbstractC8078vS2.a(view));
        AbstractC7578tS2.h(c3345cY, AbstractC7578tS2.d(view));
        h(this.Q, this.R, hd0);
        JO2.b(this.P, this, new C1146La(this, 1));
    }

    public static final void g(ViewGroup viewGroup) {
        viewGroup.setClipChildren(false);
        if (viewGroup instanceof C3345cY) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            if (viewGroup2 != null) {
                g(viewGroup2);
            }
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }

    public final void h(InterfaceC0439Ef0 interfaceC0439Ef0, C4097fY c4097fY, HD0 hd0) {
        Window window;
        Window window2;
        this.Q = interfaceC0439Ef0;
        this.R = c4097fY;
        c4097fY.getClass();
        boolean b = AbstractC2293Wb.b(this.S);
        int i = 1;
        int C = AbstractC8195vw.C(1);
        if (C != 0) {
            if (C == 1) {
                b = true;
            } else {
                if (C != 2) {
                    throw new RuntimeException();
                }
                b = false;
            }
        }
        getWindow().setFlags(b ? 8192 : -8193, 8192);
        int ordinal = hd0.ordinal();
        if (ordinal == 0) {
            i = 0;
        } else if (ordinal != 1) {
            throw new RuntimeException();
        }
        C3345cY c3345cY = this.T;
        c3345cY.setLayoutDirection(i);
        boolean z = c4097fY.c;
        if (z && !c3345cY.a0 && (window2 = getWindow()) != null) {
            window2.setLayout(-2, -2);
        }
        c3345cY.a0 = z;
        if (Build.VERSION.SDK_INT >= 31 || (window = getWindow()) == null) {
            return;
        }
        window.setSoftInputMode(this.U);
    }

    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if (onTouchEvent && this.R.b) {
            this.Q.a();
        }
        return onTouchEvent;
    }
}
