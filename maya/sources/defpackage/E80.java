package defpackage;

import android.net.Uri;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class E80 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1367Nd1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ E80(InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(1);
        this.O = i;
        this.P = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.P;
        switch (this.O) {
            case 0:
                return Boolean.valueOf(!((Set) interfaceC1367Nd1.getValue()).contains(((C1381Nh) obj).a));
            case 1:
                interfaceC1367Nd1.setValue((InterfaceC0439Ef0) obj);
                return c0589Fq2;
            case 2:
                String p0 = AbstractC1564Pa2.p0(40, (String) obj);
                List list = I90.b;
                interfaceC1367Nd1.setValue(p0);
                return c0589Fq2;
            case 3:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                List list2 = I90.b;
                interfaceC1367Nd1.setValue(bool);
                return c0589Fq2;
            case 4:
                interfaceC1367Nd1.setValue(AbstractC1564Pa2.p0(20, (String) obj));
                return c0589Fq2;
            case 5:
                interfaceC1367Nd1.setValue(AbstractC1564Pa2.p0(40, (String) obj));
                return c0589Fq2;
            case 6:
                interfaceC1367Nd1.setValue((String) obj);
                return c0589Fq2;
            case 7:
                WD0 wd0 = (WD0) obj;
                if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                    wd0.b();
                }
                return c0589Fq2;
            case 8:
                interfaceC1367Nd1.setValue((String) obj);
                return c0589Fq2;
            case 9:
                Uri uri = (Uri) obj;
                if (uri != null) {
                    interfaceC1367Nd1.setValue(uri);
                }
                return c0589Fq2;
            case 10:
                interfaceC1367Nd1.setValue(Float.valueOf(C7891ui1.f(((GD0) obj).g(0L))));
                return c0589Fq2;
            case 11:
                interfaceC1367Nd1.setValue(Float.valueOf(C7891ui1.f(((GD0) obj).g(0L))));
                return c0589Fq2;
            case 12:
                interfaceC1367Nd1.setValue((String) obj);
                return c0589Fq2;
            case TYPE_UINT32_VALUE:
                interfaceC1367Nd1.setValue((String) obj);
                return c0589Fq2;
            case TYPE_ENUM_VALUE:
                interfaceC1367Nd1.setValue((String) obj);
                return c0589Fq2;
            case 15:
                interfaceC1367Nd1.setValue((String) obj);
                return c0589Fq2;
            case 16:
                String p02 = AbstractC1564Pa2.p0(400, (String) obj);
                Map map = SG0.a;
                interfaceC1367Nd1.setValue(p02);
                return c0589Fq2;
            case TYPE_SINT32_VALUE:
                interfaceC1367Nd1.setValue((String) obj);
                return c0589Fq2;
            case TYPE_SINT64_VALUE:
                interfaceC1367Nd1.setValue((String) obj);
                return c0589Fq2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                interfaceC1367Nd1.setValue((EnumC2308We2) obj);
                return c0589Fq2;
            case 20:
                interfaceC1367Nd1.setValue((String) obj);
                return c0589Fq2;
            case 21:
                interfaceC1367Nd1.setValue((String) obj);
                return c0589Fq2;
            case 22:
                interfaceC1367Nd1.setValue((String) obj);
                return c0589Fq2;
            case 23:
                interfaceC1367Nd1.setValue((Integer) obj);
                return c0589Fq2;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                interfaceC1367Nd1.setValue((String) obj);
                return c0589Fq2;
            case 25:
                interfaceC1367Nd1.setValue((String) obj);
                return c0589Fq2;
            case 26:
                String p03 = AbstractC1564Pa2.p0(120, (String) obj);
                Map map2 = WR0.a;
                interfaceC1367Nd1.setValue(p03);
                return c0589Fq2;
            case 27:
                Map map3 = WR0.a;
                interfaceC1367Nd1.setValue((C7571tR) obj);
                return c0589Fq2;
            case 28:
                Map map4 = WR0.a;
                interfaceC1367Nd1.setValue((C7571tR) obj);
                return c0589Fq2;
            default:
                String p04 = AbstractC1564Pa2.p0(120, (String) obj);
                Map map5 = WR0.a;
                interfaceC1367Nd1.setValue(p04);
                return c0589Fq2;
        }
    }
}
