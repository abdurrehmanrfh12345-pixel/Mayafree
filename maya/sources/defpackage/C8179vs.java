package defpackage;

import com.getmaya.android.ui.browser.BrowserActivity;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* renamed from: vs, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8179vs extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ J92 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8179vs(J92 j92, int i) {
        super(0);
        this.O = i;
        this.P = j92;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        J92 j92 = this.P;
        switch (this.O) {
            case 0:
                Set set = BrowserActivity.p0;
                return Float.valueOf(BU2.l(((C8838yV0) j92.getValue()).d, 0, 100) / 100.0f);
            case 1:
                Boolean bool = (Boolean) ((InterfaceC1367Nd1) j92).getValue();
                bool.booleanValue();
                return bool;
            case 2:
                return new C8270wE0((InterfaceC0543Ff0) j92.getValue());
            case 3:
                return (InterfaceC4022fF0) ((InterfaceC0439Ef0) j92.getValue()).a();
            case 4:
                return new C9024zF0((InterfaceC0543Ff0) j92.getValue());
            case 5:
                List list = (List) j92.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (TX2.b(((C1995Te1) obj).O.N, "composable")) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            case 6:
                return (C5300kL1) j92.getValue();
            case 7:
                return new C7891ui1(((C7891ui1) j92.getValue()).a);
            case 8:
                C7119rd c7119rd = AbstractC7577tS1.a;
                return new C7891ui1(((C7891ui1) j92.getValue()).a);
            case 9:
                return Boolean.valueOf(((Number) j92.getValue()).floatValue() > 0.0f);
            default:
                return Boolean.valueOf(((Number) j92.getValue()).floatValue() > 0.0f);
        }
    }
}
