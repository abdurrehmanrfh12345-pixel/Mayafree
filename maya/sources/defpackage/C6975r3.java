package defpackage;

import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.List;

/* renamed from: r3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6975r3 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1367Nd1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6975r3(InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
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
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                interfaceC1367Nd1.setValue(bool);
                return c0589Fq2;
            case 1:
                interfaceC1367Nd1.setValue((List) obj);
                return c0589Fq2;
            case 2:
                interfaceC1367Nd1.setValue((InterfaceC1090Km) obj);
                return c0589Fq2;
            case 3:
                interfaceC1367Nd1.setValue((InterfaceC1090Km) obj);
                return c0589Fq2;
            case 4:
                Configuration configuration = new Configuration((Configuration) obj);
                C4061fP c4061fP = AndroidCompositionLocals_androidKt.a;
                interfaceC1367Nd1.setValue(configuration);
                return c0589Fq2;
            case 5:
                C0030Ah.N.h((String) obj);
                interfaceC1367Nd1.setValue(Boolean.TRUE);
                return c0589Fq2;
            case 6:
                C1808Rj2 c1808Rj2 = (C1808Rj2) obj;
                interfaceC1367Nd1.setValue(c1808Rj2.c ? c1808Rj2.b : c1808Rj2.a);
                return c0589Fq2;
            case 7:
                List list = (List) obj;
                if (interfaceC1367Nd1 != null) {
                    interfaceC1367Nd1.setValue(list);
                }
                return c0589Fq2;
            case 8:
                String p0 = AbstractC1564Pa2.p0(24, (String) obj);
                C6013nC0 c6013nC0 = AbstractC4925ir.a;
                interfaceC1367Nd1.setValue(p0);
                return c0589Fq2;
            case 9:
                String p02 = AbstractC1564Pa2.p0(32, (String) obj);
                C6013nC0 c6013nC02 = AbstractC4925ir.a;
                interfaceC1367Nd1.setValue(p02);
                return c0589Fq2;
            case 10:
                String p03 = AbstractC1564Pa2.p0(32, (String) obj);
                C6013nC0 c6013nC03 = AbstractC4925ir.a;
                interfaceC1367Nd1.setValue(p03);
                return c0589Fq2;
            case 11:
                String p04 = AbstractC1564Pa2.p0(32, (String) obj);
                C6013nC0 c6013nC04 = AbstractC4925ir.a;
                interfaceC1367Nd1.setValue(p04);
                return c0589Fq2;
            case 12:
                String p05 = AbstractC1564Pa2.p0(32, (String) obj);
                C6013nC0 c6013nC05 = AbstractC4925ir.a;
                interfaceC1367Nd1.setValue(p05);
                return c0589Fq2;
            case TYPE_UINT32_VALUE:
                String p06 = AbstractC1564Pa2.p0(32, (String) obj);
                C6013nC0 c6013nC06 = AbstractC4925ir.a;
                interfaceC1367Nd1.setValue(p06);
                return c0589Fq2;
            case TYPE_ENUM_VALUE:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                interfaceC1367Nd1.setValue(bool2);
                return c0589Fq2;
            case 15:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                interfaceC1367Nd1.setValue(bool3);
                return c0589Fq2;
            case 16:
                interfaceC1367Nd1.setValue(Boolean.valueOf(((Number) obj).intValue() == 0));
                return c0589Fq2;
            case TYPE_SINT32_VALUE:
                interfaceC1367Nd1.setValue((String) obj);
                return c0589Fq2;
            case TYPE_SINT64_VALUE:
                Boolean bool4 = (Boolean) obj;
                bool4.booleanValue();
                interfaceC1367Nd1.setValue(bool4);
                return c0589Fq2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                interfaceC1367Nd1.setValue((String) obj);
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
                interfaceC1367Nd1.setValue((String) obj);
                return c0589Fq2;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                Boolean bool5 = (Boolean) obj;
                bool5.booleanValue();
                interfaceC1367Nd1.setValue(bool5);
                return c0589Fq2;
            case 25:
                interfaceC1367Nd1.setValue((String) obj);
                return c0589Fq2;
            case 26:
                Boolean bool6 = (Boolean) obj;
                bool6.booleanValue();
                interfaceC1367Nd1.setValue(bool6);
                return c0589Fq2;
            case 27:
                Boolean bool7 = (Boolean) obj;
                bool7.booleanValue();
                interfaceC1367Nd1.setValue(bool7);
                return c0589Fq2;
            case 28:
                Boolean bool8 = (Boolean) obj;
                bool8.booleanValue();
                interfaceC1367Nd1.setValue(bool8);
                return c0589Fq2;
            default:
                interfaceC1367Nd1.setValue((String) obj);
                return c0589Fq2;
        }
    }
}
