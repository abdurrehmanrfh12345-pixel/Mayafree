package defpackage;

import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.List;

/* renamed from: ju1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5189ju1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ MayaAccessibilityService P;
    public final /* synthetic */ int Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5189ju1(MayaAccessibilityService mayaAccessibilityService, int i, int i2) {
        super(0);
        this.O = i2;
        this.P = mayaAccessibilityService;
        this.Q = i;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                List q = C7939uu1.q(this.P, this.Q);
                if (!q.isEmpty()) {
                    return q;
                }
                return null;
            default:
                List q2 = C7939uu1.q(this.P, this.Q);
                if (!q2.isEmpty()) {
                    return q2;
                }
                return null;
        }
    }
}
