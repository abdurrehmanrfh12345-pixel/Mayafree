package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;

/* loaded from: classes.dex */
public final class Z61 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z61(int i, C4007fB1 c4007fB1, int i2) {
        super(1);
        this.O = 2;
        this.P = i;
        this.R = c4007fB1;
        this.Q = i2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                if (!accessibilityNodeInfo.isClickable()) {
                    return Boolean.FALSE;
                }
                ((MayaAccessibilityService) this.R).getClass();
                Rect d = MayaAccessibilityService.d(accessibilityNodeInfo);
                if (d == null) {
                    return Boolean.FALSE;
                }
                double d2 = d.top;
                double d3 = this.P;
                return Boolean.valueOf(d2 > 0.1d * d3 && ((double) d.height()) > d3 * 0.18d && ((double) d.width()) > ((double) this.Q) * 0.6d);
            case 1:
                C1935Sp1 c1935Sp1 = (C1935Sp1) obj;
                C0006Ab c0006Ab = c1935Sp1.a;
                int b = c1935Sp1.b(this.P);
                int b2 = c1935Sp1.b(this.Q);
                CharSequence charSequence = c0006Ab.e;
                if (b < 0 || b > b2 || b2 > charSequence.length()) {
                    StringBuilder p = AbstractC5894mj.p(b, b2, "start(", ") or end(", ") is out of range [0..");
                    p.append(charSequence.length());
                    p.append("], or start > end!");
                    throw new IllegalArgumentException(p.toString().toString());
                }
                Path path = new Path();
                C2124Uk2 c2124Uk2 = c0006Ab.d;
                c2124Uk2.f.getSelectionPath(b, b2, path);
                int i = c2124Uk2.h;
                if (i != 0 && !path.isEmpty()) {
                    path.offset(0.0f, i);
                }
                long a = HO2.a(0.0f, c1935Sp1.f);
                Matrix matrix = new Matrix();
                matrix.setTranslate(C7891ui1.e(a), C7891ui1.f(a));
                path.transform(matrix);
                ((C0526Fb) ((InterfaceC5424kq1) this.R)).a.addPath(path, C7891ui1.e(0L), C7891ui1.f(0L));
                return C0589Fq2.a;
            default:
                int intValue = ((Number) obj).intValue();
                return Boolean.valueOf(((intValue >> 6) & 63) == this.P && (((C4007fB1) this.R).a[intValue & 63] & 7) == this.Q);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Z61(Object obj, int i, int i2, int i3) {
        super(1);
        this.O = i3;
        this.R = obj;
        this.P = i;
        this.Q = i2;
    }
}
