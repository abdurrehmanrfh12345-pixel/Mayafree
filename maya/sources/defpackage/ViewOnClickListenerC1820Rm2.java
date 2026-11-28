package defpackage;

import android.view.View;
import androidx.appcompat.widget.Toolbar;

/* renamed from: Rm2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnClickListenerC1820Rm2 implements View.OnClickListener {
    public final /* synthetic */ int N = 1;
    public final /* synthetic */ Object O;

    public ViewOnClickListenerC1820Rm2(C2444Xm2 c2444Xm2) {
        this.O = c2444Xm2;
        c2444Xm2.a.getContext();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.N) {
            case 0:
                C2028Tm2 c2028Tm2 = ((Toolbar) this.O).z0;
                U81 u81 = c2028Tm2 == null ? null : c2028Tm2.O;
                if (u81 != null) {
                    u81.collapseActionView();
                    return;
                }
                return;
            default:
                C2444Xm2 c2444Xm2 = (C2444Xm2) this.O;
                if (c2444Xm2.k != null) {
                    c2444Xm2.getClass();
                    return;
                }
                return;
        }
    }

    public ViewOnClickListenerC1820Rm2(Toolbar toolbar) {
        this.O = toolbar;
    }
}
