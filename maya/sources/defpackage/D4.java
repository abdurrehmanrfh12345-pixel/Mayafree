package defpackage;

import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* loaded from: classes.dex */
public final class D4 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0439Ef0 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D4(InterfaceC0439Ef0 interfaceC0439Ef0, int i) {
        super(0);
        this.O = i;
        this.P = interfaceC0439Ef0;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC0439Ef0 interfaceC0439Ef0 = this.P;
        switch (this.O) {
            case 0:
                interfaceC0439Ef0.a();
                return c0589Fq2;
            case 1:
                interfaceC0439Ef0.a();
                return c0589Fq2;
            case 2:
                interfaceC0439Ef0.a();
                return c0589Fq2;
            case 3:
                interfaceC0439Ef0.a();
                return c0589Fq2;
            case 4:
                Y80.a();
                interfaceC0439Ef0.a();
                return c0589Fq2;
            case 5:
                try {
                    return (List) interfaceC0439Ef0.a();
                } catch (SSLPeerUnverifiedException unused) {
                    return H30.N;
                }
            case 6:
                interfaceC0439Ef0.a();
                return c0589Fq2;
            case 7:
                interfaceC0439Ef0.a();
                return c0589Fq2;
            case 8:
                interfaceC0439Ef0.a();
                return c0589Fq2;
            case 9:
                interfaceC0439Ef0.a();
                return Boolean.TRUE;
            case 10:
                interfaceC0439Ef0.a();
                return Boolean.TRUE;
            case 11:
                interfaceC0439Ef0.a();
                return Boolean.TRUE;
            case 12:
                interfaceC0439Ef0.a();
                return c0589Fq2;
            case TYPE_UINT32_VALUE:
                File file = (File) interfaceC0439Ef0.a();
                if (AbstractC1250Ma0.g(file).equals("preferences_pb")) {
                    String str = C5173jq1.O;
                    return C3180bt0.q(file.getAbsoluteFile());
                }
                throw new IllegalStateException(("File extension for file: " + file + " does not match required extension for Preferences file: preferences_pb").toString());
            case TYPE_ENUM_VALUE:
                return Float.valueOf(BU2.k(((Number) interfaceC0439Ef0.a()).floatValue(), 0.0f, 1.0f));
            case 15:
                interfaceC0439Ef0.a();
                return c0589Fq2;
            case 16:
                Y80.b();
                interfaceC0439Ef0.a();
                return c0589Fq2;
            case TYPE_SINT32_VALUE:
                interfaceC0439Ef0.a();
                return c0589Fq2;
            case TYPE_SINT64_VALUE:
                interfaceC0439Ef0.a();
                return c0589Fq2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                interfaceC0439Ef0.a();
                return c0589Fq2;
            case 20:
                interfaceC0439Ef0.a();
                return c0589Fq2;
            case 21:
                interfaceC0439Ef0.a();
                return c0589Fq2;
            case 22:
                interfaceC0439Ef0.a();
                return c0589Fq2;
            case 23:
                interfaceC0439Ef0.a();
                return c0589Fq2;
            default:
                interfaceC0439Ef0.a();
                return c0589Fq2;
        }
    }
}
