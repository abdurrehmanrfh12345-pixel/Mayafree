package defpackage;

import java.util.HashMap;

/* renamed from: zc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9115zc extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ AbstractC0530Fc P;
    public final /* synthetic */ UD0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9115zc(AbstractC0530Fc abstractC0530Fc, UD0 ud0, int i) {
        super(1);
        this.O = i;
        this.P = abstractC0530Fc;
        this.Q = ud0;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                InterfaceC1723Qo1 interfaceC1723Qo1 = (InterfaceC1723Qo1) obj;
                C4105fa c4105fa = interfaceC1723Qo1 instanceof C4105fa ? (C4105fa) interfaceC1723Qo1 : null;
                AbstractC0530Fc abstractC0530Fc = this.P;
                if (c4105fa != null) {
                    HashMap<AbstractC0530Fc, UD0> holderToLayoutNode = c4105fa.getAndroidViewsHandler$ui_release().getHolderToLayoutNode();
                    UD0 ud0 = this.Q;
                    holderToLayoutNode.put(abstractC0530Fc, ud0);
                    c4105fa.getAndroidViewsHandler$ui_release().addView(abstractC0530Fc);
                    c4105fa.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().put(ud0, abstractC0530Fc);
                    abstractC0530Fc.setImportantForAccessibility(1);
                    AbstractC3941ev2.d(abstractC0530Fc, new S9(c4105fa, ud0, c4105fa));
                }
                if (abstractC0530Fc.getView().getParent() != abstractC0530Fc) {
                    abstractC0530Fc.addView(abstractC0530Fc.getView());
                }
                return C0589Fq2.a;
            case 1:
                AbstractC7204ry0.a(this.P, this.Q);
                return C0589Fq2.a;
            default:
                AbstractC0530Fc abstractC0530Fc2 = this.P;
                AbstractC7204ry0.a(abstractC0530Fc2, this.Q);
                ((C4105fa) abstractC0530Fc2.P).k0 = true;
                return C0589Fq2.a;
        }
    }
}
