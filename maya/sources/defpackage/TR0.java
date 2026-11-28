package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class TR0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1367Nd1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TR0(InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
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
                String p0 = AbstractC1564Pa2.p0(200, (String) obj);
                Map map = WR0.a;
                interfaceC1367Nd1.setValue(p0);
                return c0589Fq2;
            case 1:
                String p02 = AbstractC1564Pa2.p0(300, (String) obj);
                Map map2 = WR0.a;
                interfaceC1367Nd1.setValue(p02);
                return c0589Fq2;
            case 2:
                interfaceC1367Nd1.setValue((String) obj);
                return c0589Fq2;
            case 3:
                interfaceC1367Nd1.setValue((String) obj);
                return c0589Fq2;
            case 4:
                interfaceC1367Nd1.setValue((String) obj);
                return c0589Fq2;
            case 5:
                interfaceC1367Nd1.setValue((String) obj);
                return c0589Fq2;
            case 6:
                interfaceC1367Nd1.setValue((String) obj);
                return c0589Fq2;
            case 7:
                String str = (String) interfaceC1367Nd1.getValue();
                if (str != null) {
                    M92 m92 = OY1.c;
                    m92.getClass();
                    m92.j(null, str);
                }
                return new O2(str, 12);
            case 8:
                String p03 = AbstractC1564Pa2.p0(60, (String) obj);
                List list = AbstractC2111Uh1.a;
                interfaceC1367Nd1.setValue(p03);
                return c0589Fq2;
            case 9:
                String p04 = AbstractC1564Pa2.p0(30, (String) obj);
                List list2 = AbstractC2111Uh1.a;
                interfaceC1367Nd1.setValue(p04);
                return c0589Fq2;
            case 10:
                interfaceC1367Nd1.setValue(((C5908mm1) obj).b);
                return c0589Fq2;
            case 11:
                interfaceC1367Nd1.setValue((String) obj);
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
                interfaceC1367Nd1.setValue(AbstractC1564Pa2.p0(520, (String) obj));
                return c0589Fq2;
            case TYPE_SINT32_VALUE:
                interfaceC1367Nd1.setValue(AbstractC1564Pa2.p0(520, (String) obj));
                return c0589Fq2;
            case TYPE_SINT64_VALUE:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                interfaceC1367Nd1.setValue(bool);
                return c0589Fq2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                interfaceC1367Nd1.setValue(bool2);
                return c0589Fq2;
            case 20:
                interfaceC1367Nd1.setValue(Float.valueOf(((Number) obj).floatValue()));
                return c0589Fq2;
            case 21:
                interfaceC1367Nd1.setValue(Float.valueOf(((Number) obj).floatValue()));
                return c0589Fq2;
            case 22:
                interfaceC1367Nd1.setValue(Integer.valueOf(AbstractC4078fT0.e(((Number) obj).floatValue())));
                return c0589Fq2;
            case 23:
                interfaceC1367Nd1.setValue((EnumC7725u3) obj);
                return c0589Fq2;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                interfaceC1367Nd1.setValue((WR1) obj);
                return c0589Fq2;
            case 25:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                interfaceC1367Nd1.setValue(bool3);
                return c0589Fq2;
            case 26:
                interfaceC1367Nd1.setValue(AbstractC1564Pa2.p0(80, (String) obj));
                return c0589Fq2;
            case 27:
                interfaceC1367Nd1.setValue((String) obj);
                return c0589Fq2;
            case 28:
                Boolean bool4 = (Boolean) obj;
                bool4.booleanValue();
                interfaceC1367Nd1.setValue(bool4);
                return c0589Fq2;
            default:
                C9169zp1 c9169zp1 = AbstractC5466l02.a;
                interfaceC1367Nd1.setValue((String) obj);
                return c0589Fq2;
        }
    }
}
