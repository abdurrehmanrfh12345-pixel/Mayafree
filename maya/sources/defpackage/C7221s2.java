package defpackage;

import android.content.Context;
import android.view.View;
import com.getmaya.android.R;

/* renamed from: s2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7221s2 extends C2746a91 {
    public final /* synthetic */ int m = 0;
    public final /* synthetic */ C7971v2 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7221s2(C7971v2 c7971v2, Context context, P81 p81, View view) {
        super(R.attr.actionOverflowMenuStyle, 0, p81, context, view, true);
        this.n = c7971v2;
        this.g = 8388613;
        C4804iM1 c4804iM1 = c7971v2.i0;
        this.i = c4804iM1;
        X81 x81 = this.j;
        if (x81 != null) {
            x81.c(c4804iM1);
        }
    }

    @Override // defpackage.C2746a91
    public final void c() {
        switch (this.m) {
            case 0:
                this.n.f0 = null;
                super.c();
                return;
            default:
                C7971v2 c7971v2 = this.n;
                P81 p81 = c7971v2.P;
                if (p81 != null) {
                    p81.c(true);
                }
                c7971v2.e0 = null;
                super.c();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7221s2(C7971v2 c7971v2, Context context, SubMenuC0633Gb2 subMenuC0633Gb2, View view) {
        super(R.attr.actionOverflowMenuStyle, 0, subMenuC0633Gb2, context, view, false);
        this.n = c7971v2;
        if (!subMenuC0633Gb2.w.d()) {
            View view2 = c7971v2.U;
            this.f = view2 == null ? c7971v2.T : view2;
        }
        C4804iM1 c4804iM1 = c7971v2.i0;
        this.i = c4804iM1;
        X81 x81 = this.j;
        if (x81 != null) {
            x81.c(c4804iM1);
        }
    }
}
