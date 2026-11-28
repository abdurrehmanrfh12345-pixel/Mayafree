package defpackage;

import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;

/* renamed from: Yl2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2544Yl2 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1367Nd1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2544Yl2(InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(0);
        this.O = i;
        this.P = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.P;
        switch (this.O) {
            case 0:
                interfaceC1367Nd1.setValue(Boolean.TRUE);
                return c0589Fq2;
            case 1:
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                return c0589Fq2;
            case 2:
                interfaceC1367Nd1.setValue(null);
                return c0589Fq2;
            case 3:
                interfaceC1367Nd1.setValue(Boolean.valueOf(!((Boolean) interfaceC1367Nd1.getValue()).booleanValue()));
                return c0589Fq2;
            case 4:
                ArrayList arrayList = AbstractC1444Nw2.a;
                InterfaceC1974Sz0 interfaceC1974Sz0 = (InterfaceC1974Sz0) interfaceC1367Nd1.getValue();
                if (interfaceC1974Sz0 != null) {
                    interfaceC1974Sz0.g(null);
                }
                return c0589Fq2;
            case 5:
                C7198rw2.c(interfaceC1367Nd1, true);
                return c0589Fq2;
            case 6:
                C7198rw2.c(interfaceC1367Nd1, false);
                return c0589Fq2;
            case 7:
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                return c0589Fq2;
            case 8:
                interfaceC1367Nd1.setValue(Boolean.TRUE);
                return c0589Fq2;
            case 9:
                interfaceC1367Nd1.setValue(null);
                return c0589Fq2;
            case 10:
                interfaceC1367Nd1.setValue(null);
                return c0589Fq2;
            case 11:
                interfaceC1367Nd1.setValue(0);
                return c0589Fq2;
            case 12:
                interfaceC1367Nd1.setValue(0);
                return c0589Fq2;
            case TYPE_UINT32_VALUE:
                interfaceC1367Nd1.setValue(null);
                return c0589Fq2;
            case TYPE_ENUM_VALUE:
                interfaceC1367Nd1.setValue(null);
                return c0589Fq2;
            case 15:
                interfaceC1367Nd1.setValue(Boolean.valueOf(!((Boolean) interfaceC1367Nd1.getValue()).booleanValue()));
                return c0589Fq2;
            case 16:
                interfaceC1367Nd1.setValue(1);
                return c0589Fq2;
            case TYPE_SINT32_VALUE:
                interfaceC1367Nd1.setValue(Integer.valueOf(((Number) interfaceC1367Nd1.getValue()).intValue() + 60));
                return c0589Fq2;
            case TYPE_SINT64_VALUE:
                interfaceC1367Nd1.setValue(null);
                return c0589Fq2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                interfaceC1367Nd1.setValue(null);
                return c0589Fq2;
            case 20:
                interfaceC1367Nd1.setValue(null);
                return c0589Fq2;
            case 21:
                interfaceC1367Nd1.setValue(null);
                return c0589Fq2;
            case 22:
                interfaceC1367Nd1.setValue(null);
                return c0589Fq2;
            default:
                interfaceC1367Nd1.setValue(null);
                return c0589Fq2;
        }
    }
}
