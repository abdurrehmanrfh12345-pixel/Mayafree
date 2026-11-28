package defpackage;

import android.accessibilityservice.InputMethod;
import android.view.inputmethod.SurroundingText;

/* renamed from: fw0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4194fw0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C4696hw0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4194fw0(C4696hw0 c4696hw0, CS cs) {
        super(2, cs);
        this.S = c4696hw0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4194fw0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4194fw0 c4194fw0 = new C4194fw0(this.S, cs);
        c4194fw0.R = obj;
        return c4194fw0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0010, code lost:
    
        r3 = r3.getCurrentInputConnection();
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        r3 = r3.getSurroundingText(4000, 4000, 0);
     */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object rk1;
        InputMethod.AccessibilityInputConnection currentInputConnection;
        SurroundingText surroundingText;
        LX2.c(obj);
        try {
            InputMethod g = this.S.g();
            rk1 = (g == null || currentInputConnection == null || surroundingText == null) ? null : surroundingText.getText();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            return null;
        }
        return rk1;
    }
}
