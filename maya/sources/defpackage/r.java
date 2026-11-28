package defpackage;

import com.getmaya.android.ui.browser.BrowserActivity;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class r extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1367Nd1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(0);
        this.O = i;
        this.P = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        EnumC7113rb1 enumC7113rb1 = EnumC7113rb1.N;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.P;
        switch (this.O) {
            case 0:
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                return c0589Fq2;
            case 1:
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                return c0589Fq2;
            case 2:
                interfaceC1367Nd1.setValue(Boolean.TRUE);
                return c0589Fq2;
            case 3:
                interfaceC1367Nd1.setValue(Boolean.TRUE);
                return c0589Fq2;
            case 4:
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                return c0589Fq2;
            case 5:
                interfaceC1367Nd1.setValue(null);
                return c0589Fq2;
            case 6:
                interfaceC1367Nd1.setValue(null);
                return c0589Fq2;
            case 7:
                interfaceC1367Nd1.setValue(EnumC7113rb1.Q);
                return c0589Fq2;
            case 8:
                interfaceC1367Nd1.setValue(enumC7113rb1);
                return c0589Fq2;
            case 9:
                interfaceC1367Nd1.setValue(enumC7113rb1);
                return c0589Fq2;
            case 10:
                interfaceC1367Nd1.setValue(enumC7113rb1);
                return c0589Fq2;
            case 11:
                interfaceC1367Nd1.setValue(enumC7113rb1);
                return c0589Fq2;
            case 12:
                interfaceC1367Nd1.setValue(EnumC7113rb1.O);
                return c0589Fq2;
            case TYPE_UINT32_VALUE:
                interfaceC1367Nd1.setValue(EnumC7113rb1.P);
                return c0589Fq2;
            case TYPE_ENUM_VALUE:
                interfaceC1367Nd1.setValue(AbstractC1564Pa2.B(1, (String) interfaceC1367Nd1.getValue()));
                return c0589Fq2;
            case 15:
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                return c0589Fq2;
            case 16:
                interfaceC1367Nd1.setValue(Boolean.TRUE);
                return c0589Fq2;
            case TYPE_SINT32_VALUE:
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                return c0589Fq2;
            case TYPE_SINT64_VALUE:
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                return c0589Fq2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                return c0589Fq2;
            case 20:
                if (interfaceC1367Nd1 != null) {
                    return (List) interfaceC1367Nd1.getValue();
                }
                return null;
            case 21:
                Set set = BrowserActivity.p0;
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                return c0589Fq2;
            case 22:
                Set set2 = BrowserActivity.p0;
                interfaceC1367Nd1.setValue(Boolean.TRUE);
                return c0589Fq2;
            case 23:
                BrowserActivity.p(interfaceC1367Nd1, true);
                return c0589Fq2;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                BrowserActivity.p(interfaceC1367Nd1, false);
                return c0589Fq2;
            case 25:
                Set set3 = BrowserActivity.p0;
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                return c0589Fq2;
            case 26:
                Set set4 = BrowserActivity.p0;
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                return c0589Fq2;
            case 27:
                Set set5 = BrowserActivity.p0;
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                return c0589Fq2;
            case 28:
                Set set6 = BrowserActivity.p0;
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                return c0589Fq2;
            default:
                interfaceC1367Nd1.setValue(Boolean.TRUE);
                return c0589Fq2;
        }
    }
}
