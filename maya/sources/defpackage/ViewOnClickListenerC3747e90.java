package defpackage;

import android.view.View;

/* renamed from: e90, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC3747e90 implements View.OnClickListener {
    public final /* synthetic */ int N;
    public final /* synthetic */ Object O;

    public /* synthetic */ ViewOnClickListenerC3747e90(Object obj, int i) {
        this.N = i;
        this.O = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.N) {
            case 0:
                ((C5251k90) this.O).e();
                return;
            default:
                ((C3486d61) this.O).hide();
                return;
        }
    }
}
