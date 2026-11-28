package defpackage;

import android.view.View;
import java.util.List;

/* renamed from: Bc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0114Bc implements I61 {
    public final /* synthetic */ AbstractC0530Fc a;
    public final /* synthetic */ UD0 b;

    public C0114Bc(C6445ov2 c6445ov2, UD0 ud0) {
        this.a = c6445ov2;
        this.b = ud0;
    }

    @Override // defpackage.I61
    public final int a(InterfaceC5459kz0 interfaceC5459kz0, List list, int i) {
        AbstractC0530Fc abstractC0530Fc = this.a;
        abstractC0530Fc.measure(AbstractC0530Fc.k(abstractC0530Fc, 0, i, abstractC0530Fc.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return abstractC0530Fc.getMeasuredHeight();
    }

    @Override // defpackage.I61
    public final int b(InterfaceC5459kz0 interfaceC5459kz0, List list, int i) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        AbstractC0530Fc abstractC0530Fc = this.a;
        abstractC0530Fc.measure(makeMeasureSpec, AbstractC0530Fc.k(abstractC0530Fc, 0, i, abstractC0530Fc.getLayoutParams().height));
        return abstractC0530Fc.getMeasuredWidth();
    }

    @Override // defpackage.I61
    public final J61 f(K61 k61, List list, long j) {
        AbstractC0530Fc abstractC0530Fc = this.a;
        int childCount = abstractC0530Fc.getChildCount();
        I30 i30 = I30.N;
        if (childCount == 0) {
            return k61.o(JQ.k(j), JQ.j(j), i30, C2085Ub.R);
        }
        if (JQ.k(j) != 0) {
            abstractC0530Fc.getChildAt(0).setMinimumWidth(JQ.k(j));
        }
        if (JQ.j(j) != 0) {
            abstractC0530Fc.getChildAt(0).setMinimumHeight(JQ.j(j));
        }
        abstractC0530Fc.measure(AbstractC0530Fc.k(abstractC0530Fc, JQ.k(j), JQ.i(j), abstractC0530Fc.getLayoutParams().width), AbstractC0530Fc.k(abstractC0530Fc, JQ.j(j), JQ.h(j), abstractC0530Fc.getLayoutParams().height));
        return k61.o(abstractC0530Fc.getMeasuredWidth(), abstractC0530Fc.getMeasuredHeight(), i30, new C9115zc(abstractC0530Fc, this.b, 1));
    }

    @Override // defpackage.I61
    public final int g(InterfaceC5459kz0 interfaceC5459kz0, List list, int i) {
        AbstractC0530Fc abstractC0530Fc = this.a;
        abstractC0530Fc.measure(AbstractC0530Fc.k(abstractC0530Fc, 0, i, abstractC0530Fc.getLayoutParams().width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return abstractC0530Fc.getMeasuredHeight();
    }

    @Override // defpackage.I61
    public final int i(InterfaceC5459kz0 interfaceC5459kz0, List list, int i) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        AbstractC0530Fc abstractC0530Fc = this.a;
        abstractC0530Fc.measure(makeMeasureSpec, AbstractC0530Fc.k(abstractC0530Fc, 0, i, abstractC0530Fc.getLayoutParams().height));
        return abstractC0530Fc.getMeasuredWidth();
    }
}
