package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.List;

/* renamed from: y62, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8740y62 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ E62 S;
    public final /* synthetic */ MayaAccessibilityService T;
    public final /* synthetic */ C5491l62 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8740y62(E62 e62, MayaAccessibilityService mayaAccessibilityService, C5491l62 c5491l62, CS cs) {
        super(2, cs);
        this.S = e62;
        this.T = mayaAccessibilityService;
        this.U = c5491l62;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8740y62) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8740y62(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i != 0 && i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        LX2.c(obj);
        do {
            C5491l62 c5491l62 = this.U;
            List list = c5491l62.e;
            this.S.getClass();
            AccessibilityNodeInfo h = E62.h(this.T, c5491l62, list);
            if (h != null) {
                return h;
            }
            this.R = 1;
        } while (AbstractC4040fJ2.d(400L, this) != enumC7579tT);
        return enumC7579tT;
    }
}
