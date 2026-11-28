package defpackage;

import android.widget.TextView;

/* loaded from: classes.dex */
public final class B01 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C5251k90 R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B01(C5251k90 c5251k90, boolean z, String str, CS cs) {
        super(2, cs);
        this.R = c5251k90;
        this.S = z;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        B01 b01 = (B01) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        b01.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new B01(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C5251k90 c5251k90 = this.R;
        boolean z = this.S;
        String str = this.T;
        c5251k90.p = true;
        c5251k90.f();
        C3246c90 c3246c90 = c5251k90.f;
        if (c3246c90 != null) {
            c3246c90.setScanning(false);
            c3246c90.setProgress(1.0f);
            c3246c90.setVerdict(z ? "MATCH FOUND" : "NO MATCH");
        }
        TextView textView = c5251k90.g;
        if (textView != null) {
            textView.setText(str);
        }
        c5251k90.c.removeCallbacks(c5251k90.v);
        c5251k90.c.postDelayed(c5251k90.v, 2500L);
        return C0589Fq2.a;
    }
}
