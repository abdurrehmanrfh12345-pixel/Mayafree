package defpackage;

import com.getmaya.android.ui.browser.BrowserActivity;
import java.util.Set;

/* renamed from: Vn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2237Vn extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2237Vn(int i, Object obj, InterfaceC0751Hf0 interfaceC0751Hf0, int i2, int i3) {
        super(2);
        this.O = i3;
        this.P = i;
        this.R = obj;
        this.S = interfaceC0751Hf0;
        this.Q = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        int i = this.Q;
        Object obj3 = this.S;
        Object obj4 = this.R;
        int i2 = this.P;
        int i3 = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i3) {
            case 0:
                String str = (String) obj4;
                VU2.c(str, i2, (String) obj3, to, LU2.h(i | 1));
                return c0589Fq2;
            case 1:
                int h = LU2.h(i | 1);
                Set set = BrowserActivity.p0;
                ((BrowserActivity) obj4).l(i2, (InterfaceC0439Ef0) obj3, to, h);
                return c0589Fq2;
            case 2:
                GZ2.h(i2, (A1) ((InterfaceC0543Ff0) obj4), (InterfaceC0439Ef0) obj3, to, LU2.h(i | 1));
                return c0589Fq2;
            case 3:
                ((C8520xE0) obj4).c(i2, obj3, to, LU2.h(i | 1));
                return c0589Fq2;
            case 4:
                ((AF0) obj4).c(i2, obj3, to, LU2.h(i | 1));
                return c0589Fq2;
            case 5:
                InterfaceC0216Cb1 interfaceC0216Cb1 = (InterfaceC0216Cb1) obj4;
                AbstractC7102rY2.g(i2, interfaceC0216Cb1, (C0858Ig) ((InterfaceC0543Ff0) obj3), to, LU2.h(i | 1));
                return c0589Fq2;
            case 6:
                AbstractC2842aX1.c((InterfaceC0439Ef0) obj4, (InterfaceC0216Cb1) obj3, to, LU2.h(i2 | 1), i);
                return c0589Fq2;
            default:
                BP2.c((InterfaceC0216Cb1) obj4, (InterfaceC0959Jf0) obj3, to, LU2.h(i2 | 1), i);
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2237Vn(Object obj, int i, Object obj2, int i2, int i3) {
        super(2);
        this.O = i3;
        this.R = obj;
        this.P = i;
        this.S = obj2;
        this.Q = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2237Vn(Object obj, Object obj2, int i, int i2, int i3) {
        super(2);
        this.O = i3;
        this.R = obj;
        this.S = obj2;
        this.P = i;
        this.Q = i2;
    }
}
