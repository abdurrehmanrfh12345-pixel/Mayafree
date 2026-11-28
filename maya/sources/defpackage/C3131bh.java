package defpackage;

import com.getmaya.android.ui.browser.BrowserActivity;
import java.util.List;
import java.util.Set;

/* renamed from: bh, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3131bh extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3131bh(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, int i) {
        super(0);
        this.O = i;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                this.P.setValue(Boolean.FALSE);
                this.Q.setValue(Boolean.TRUE);
                return C0589Fq2.a;
            case 1:
                this.P.setValue(null);
                this.Q.setValue(Boolean.TRUE);
                return C0589Fq2.a;
            case 2:
                this.P.setValue(null);
                this.Q.setValue(null);
                return C0589Fq2.a;
            case 3:
                BrowserActivity.p(this.P, false);
                this.Q.setValue(Boolean.TRUE);
                return C0589Fq2.a;
            case 4:
                Set set = BrowserActivity.p0;
                this.P.setValue(Boolean.FALSE);
                this.Q.setValue(Boolean.TRUE);
                return C0589Fq2.a;
            case 5:
                this.P.setValue(null);
                this.Q.setValue("");
                return C0589Fq2.a;
            case 6:
                this.P.setValue(Boolean.TRUE);
                this.Q.setValue(null);
                return C0589Fq2.a;
            case 7:
                this.P.setValue(null);
                this.Q.setValue(Boolean.TRUE);
                return C0589Fq2.a;
            case 8:
                this.P.setValue(Boolean.FALSE);
                this.Q.setValue("");
                return C0589Fq2.a;
            case 9:
                this.P.setValue(null);
                this.Q.setValue(GA2.Q);
                return C0589Fq2.a;
            case 10:
                this.P.setValue(null);
                this.Q.setValue(GA2.O);
                return C0589Fq2.a;
            case 11:
                this.P.setValue(null);
                this.Q.setValue(GA2.P);
                return C0589Fq2.a;
            case 12:
                C9169zp1 c9169zp1 = AbstractC5466l02.a;
                this.Q.setValue((C5856mZ1) this.P.getValue());
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                if (!((Boolean) this.P.getValue()).booleanValue()) {
                    this.Q.setValue(null);
                }
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                if (!((Boolean) this.P.getValue()).booleanValue()) {
                    this.Q.setValue(null);
                }
                return C0589Fq2.a;
            case 15:
                this.P.setValue(Boolean.FALSE);
                this.Q.setValue(null);
                return C0589Fq2.a;
            case 16:
                this.P.setValue(Boolean.TRUE);
                this.Q.setValue(null);
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                this.P.setValue("");
                this.Q.setValue(Boolean.TRUE);
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                C2172Uw2 c2172Uw2 = C2172Uw2.a;
                float e = AS2.e(this.P);
                C2172Uw2.p();
                C2172Uw2.q = BU2.k(e, 0.1f, 0.9f);
                C2172Uw2.h();
                C2172Uw2.T();
                this.Q.setValue(Float.valueOf(C2172Uw2.u()));
                return C0589Fq2.a;
            default:
                String str = (String) SK.M((List) this.P.getValue());
                this.Q.setValue(new DJ1("", "", str == null ? "" : str, "", true));
                return C0589Fq2.a;
        }
    }
}
