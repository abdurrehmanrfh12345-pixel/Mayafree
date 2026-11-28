package defpackage;

import java.nio.charset.Charset;
import java.util.Map;

/* renamed from: tA0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C7504tA0 implements InterfaceC2527Yh1 {
    public static final C7504tA0 b = new C7504tA0(0);
    public static final /* synthetic */ C7504tA0 c = new C7504tA0(1);
    public static final /* synthetic */ C7504tA0 d = new C7504tA0(2);
    public final /* synthetic */ int a;

    public /* synthetic */ C7504tA0(int i) {
        this.a = i;
    }

    @Override // defpackage.U30
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                C8004vA0 c8004vA0 = C8254wA0.R;
                throw new RuntimeException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                InterfaceC2631Zh1 interfaceC2631Zh1 = (InterfaceC2631Zh1) obj2;
                Charset charset = KI2.f;
                interfaceC2631Zh1.a(KI2.g, entry.getKey());
                interfaceC2631Zh1.a(KI2.h, entry.getValue());
                return;
            case 2:
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 3:
                Map.Entry entry2 = (Map.Entry) obj;
                InterfaceC2631Zh1 interfaceC2631Zh12 = (InterfaceC2631Zh1) obj2;
                interfaceC2631Zh12.a(CN2.g, entry2.getKey());
                interfaceC2631Zh12.a(CN2.h, entry2.getValue());
                return;
            default:
                throw new RuntimeException("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
