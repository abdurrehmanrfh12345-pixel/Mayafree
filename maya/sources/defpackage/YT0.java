package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* loaded from: classes.dex */
public final class YT0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC7329sT P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ C5129jf1 R;
    public final /* synthetic */ C5218k10 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YT0(InterfaceC7329sT interfaceC7329sT, C5218k10 c5218k10, C5129jf1 c5129jf1, String str) {
        super(0);
        this.O = 21;
        this.Q = str;
        this.R = c5129jf1;
        this.P = interfaceC7329sT;
        this.S = c5218k10;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        InterfaceC0439Ef0 interfaceC0439Ef0;
        switch (this.O) {
            case 0:
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                C3160bo0.f();
                L7.k(this.P, this.Q, this.R, this.S, "settings_personal");
                return C0589Fq2.a;
            case 1:
                C3160bo0 c3160bo02 = MayaForegroundService.p5;
                M92 m92 = MayaForegroundService.V6;
                EnumC2859ab2 enumC2859ab2 = EnumC2859ab2.N;
                m92.getClass();
                m92.j(null, enumC2859ab2);
                L7.k(this.P, this.Q, this.R, this.S, "settings_maya");
                return C0589Fq2.a;
            case 2:
                L7.k(this.P, this.Q, this.R, this.S, "settings_search");
                return C0589Fq2.a;
            case 3:
                L7.k(this.P, this.Q, this.R, this.S, "settings_accessibility");
                return C0589Fq2.a;
            case 4:
                L7.k(this.P, this.Q, this.R, this.S, "settings");
                return C0589Fq2.a;
            case 5:
                L7.k(this.P, this.Q, this.R, this.S, "maya_rules");
                return C0589Fq2.a;
            case 6:
                L7.k(this.P, this.Q, this.R, this.S, "pc_hub");
                return C0589Fq2.a;
            case 7:
                L7.k(this.P, this.Q, this.R, this.S, "privacy");
                return C0589Fq2.a;
            case 8:
                L7.k(this.P, this.Q, this.R, this.S, "about");
                return C0589Fq2.a;
            case 9:
                L7.k(this.P, this.Q, this.R, this.S, "license");
                return C0589Fq2.a;
            case 10:
                L7.k(this.P, this.Q, this.R, this.S, "notices");
                return C0589Fq2.a;
            case 11:
                L7.k(this.P, this.Q, this.R, this.S, "home");
                return C0589Fq2.a;
            case 12:
                L7.k(this.P, this.Q, this.R, this.S, "maya_home");
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                L7.k(this.P, this.Q, this.R, this.S, "markets");
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                L7.k(this.P, this.Q, this.R, this.S, "marketing");
                return C0589Fq2.a;
            case 15:
                L7.k(this.P, this.Q, this.R, this.S, "documents");
                return C0589Fq2.a;
            case 16:
                L7.k(this.P, this.Q, this.R, this.S, "my_pictures");
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                L7.k(this.P, this.Q, this.R, this.S, "code_projects");
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                L7.k(this.P, this.Q, this.R, this.S, "terminal");
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                L7.k(this.P, this.Q, this.R, this.S, "games");
                return C0589Fq2.a;
            case 20:
                L7.k(this.P, this.Q, this.R, this.S, "notices");
                return C0589Fq2.a;
            case 21:
                if (TX2.b(this.Q, "whiteboard")) {
                    L7.c(this.P, this.S, this.R, this.Q);
                } else if (!TX2.b(this.Q, "chess") || (interfaceC0439Ef0 = AbstractC8106vZ2.a) == null || !((Boolean) interfaceC0439Ef0.a()).booleanValue()) {
                    this.R.k();
                }
                return C0589Fq2.a;
            case 22:
                L7.k(this.P, this.Q, this.R, this.S, "notices");
                return C0589Fq2.a;
            case 23:
                L7.k(this.P, this.Q, this.R, this.S, "license");
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                L7.e(this.P, this.Q, this.R, this.S, "play_room");
                return C0589Fq2.a;
            case 25:
                L7.k(this.P, this.Q, this.R, this.S, "terminal");
                return C0589Fq2.a;
            case 26:
                L7.k(this.P, this.Q, this.R, this.S, "settings_accessibility");
                return C0589Fq2.a;
            case 27:
                L7.e(this.P, this.Q, this.R, this.S, "settings_app_lock");
                return C0589Fq2.a;
            case 28:
                L7.e(this.P, this.Q, this.R, this.S, "settings_optional");
                return C0589Fq2.a;
            default:
                L7.e(this.P, this.Q, this.R, this.S, "settings_battery");
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ YT0(InterfaceC7329sT interfaceC7329sT, String str, C5129jf1 c5129jf1, C5218k10 c5218k10, int i) {
        super(0);
        this.O = i;
        this.P = interfaceC7329sT;
        this.Q = str;
        this.R = c5129jf1;
        this.S = c5218k10;
    }
}
