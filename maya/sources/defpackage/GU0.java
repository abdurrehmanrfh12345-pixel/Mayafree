package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* loaded from: classes.dex */
public final class GU0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC7329sT P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ C5129jf1 R;
    public final /* synthetic */ C5218k10 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ GU0(InterfaceC7329sT interfaceC7329sT, String str, C5129jf1 c5129jf1, C5218k10 c5218k10, int i) {
        super(0);
        this.O = i;
        this.P = interfaceC7329sT;
        this.Q = str;
        this.R = c5129jf1;
        this.S = c5218k10;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                L7.e(this.P, this.Q, this.R, this.S, "settings_guardian");
                return C0589Fq2.a;
            case 1:
                L7.e(this.P, this.Q, this.R, this.S, "settings_faces");
                return C0589Fq2.a;
            case 2:
                L7.k(this.P, this.Q, this.R, this.S, "license");
                return C0589Fq2.a;
            case 3:
                L7.e(this.P, this.Q, this.R, this.S, "settings_accessibility");
                return C0589Fq2.a;
            case 4:
                L7.e(this.P, this.Q, this.R, this.S, "chess");
                return C0589Fq2.a;
            case 5:
                L7.e(this.P, this.Q, this.R, this.S, "play_friends");
                return C0589Fq2.a;
            case 6:
                L7.e(this.P, this.Q, this.R, this.S, "ludo");
                return C0589Fq2.a;
            case 7:
                L7.e(this.P, this.Q, this.R, this.S, "snakes");
                return C0589Fq2.a;
            case 8:
                L7.e(this.P, this.Q, this.R, this.S, "carrom");
                return C0589Fq2.a;
            case 9:
                L7.e(this.P, this.Q, this.R, this.S, "play_room");
                return C0589Fq2.a;
            case 10:
                C5129jf1 c5129jf1 = this.R;
                if (!c5129jf1.k()) {
                    L7.k(this.P, this.Q, c5129jf1, this.S, "home");
                }
                return C0589Fq2.a;
            case 11:
                C5129jf1 c5129jf12 = this.R;
                if (!c5129jf12.k()) {
                    L7.k(this.P, this.Q, c5129jf12, this.S, "games");
                }
                return C0589Fq2.a;
            case 12:
                L7.k(this.P, this.Q, this.R, this.S, "license");
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                C5129jf1 c5129jf13 = this.R;
                if (!c5129jf13.k()) {
                    L7.k(this.P, this.Q, c5129jf13, this.S, "games");
                }
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                L7.k(this.P, this.Q, this.R, this.S, "license");
                return C0589Fq2.a;
            case 15:
                L7.e(this.P, this.Q, this.R, this.S, "play_friends");
                return C0589Fq2.a;
            case 16:
                C5129jf1 c5129jf14 = this.R;
                if (!c5129jf14.k()) {
                    L7.k(this.P, this.Q, c5129jf14, this.S, "games");
                }
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                L7.k(this.P, this.Q, this.R, this.S, "license");
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                L7.e(this.P, this.Q, this.R, this.S, "play_room");
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C5129jf1 c5129jf15 = this.R;
                if (!c5129jf15.k()) {
                    L7.k(this.P, this.Q, c5129jf15, this.S, "games");
                }
                return C0589Fq2.a;
            case 20:
                L7.k(this.P, this.Q, this.R, this.S, "license");
                return C0589Fq2.a;
            case 21:
                C5129jf1 c5129jf16 = this.R;
                if (!c5129jf16.k()) {
                    L7.k(this.P, this.Q, c5129jf16, this.S, "games");
                }
                return C0589Fq2.a;
            case 22:
                L7.k(this.P, this.Q, this.R, this.S, "license");
                return C0589Fq2.a;
            case 23:
                C5129jf1 c5129jf17 = this.R;
                if (!c5129jf17.k()) {
                    L7.k(this.P, this.Q, c5129jf17, this.S, "play_friends");
                }
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                L7.e(this.P, this.Q, this.R, this.S, "play_room");
                return C0589Fq2.a;
            case 25:
                L7.k(this.P, this.Q, this.R, this.S, "license");
                return C0589Fq2.a;
            case 26:
                L7.e(this.P, this.Q, this.R, this.S, "settings_backup");
                return C0589Fq2.a;
            case 27:
                C5129jf1 c5129jf18 = this.R;
                if (!c5129jf18.k()) {
                    L7.k(this.P, this.Q, c5129jf18, this.S, "games");
                }
                return C0589Fq2.a;
            case 28:
                L7.k(this.P, this.Q, this.R, this.S, "license");
                return C0589Fq2.a;
            default:
                C5129jf1 c5129jf19 = this.R;
                if (!c5129jf19.k()) {
                    L7.k(this.P, this.Q, c5129jf19, this.S, "games");
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ GU0(C5129jf1 c5129jf1, InterfaceC7329sT interfaceC7329sT, String str, C5218k10 c5218k10, int i) {
        super(0);
        this.O = i;
        this.R = c5129jf1;
        this.P = interfaceC7329sT;
        this.Q = str;
        this.S = c5218k10;
    }
}
