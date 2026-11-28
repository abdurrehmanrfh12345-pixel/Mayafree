package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* renamed from: zU0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9084zU0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC7329sT P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ C5129jf1 R;
    public final /* synthetic */ C5218k10 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9084zU0(InterfaceC7329sT interfaceC7329sT, String str, C5129jf1 c5129jf1, C5218k10 c5218k10, int i) {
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
                L7.e(this.P, this.Q, this.R, this.S, "settings_voice_engine");
                return C0589Fq2.a;
            case 1:
                L7.e(this.P, this.Q, this.R, this.S, "settings_social");
                return C0589Fq2.a;
            case 2:
                L7.e(this.P, this.Q, this.R, this.S, "settings_backup");
                return C0589Fq2.a;
            case 3:
                L7.e(this.P, this.Q, this.R, this.S, "advanced");
                return C0589Fq2.a;
            case 4:
                L7.e(this.P, this.Q, this.R, this.S, "settings_app_lock");
                return C0589Fq2.a;
            case 5:
                L7.e(this.P, this.Q, this.R, this.S, "settings_search");
                return C0589Fq2.a;
            case 6:
                L7.e(this.P, this.Q, this.R, this.S, "settings_personal");
                return C0589Fq2.a;
            case 7:
                L7.e(this.P, this.Q, this.R, this.S, "settings_maya");
                return C0589Fq2.a;
            case 8:
                L7.e(this.P, this.Q, this.R, this.S, "settings_secret");
                return C0589Fq2.a;
            case 9:
                L7.e(this.P, this.Q, this.R, this.S, "settings_subagents");
                return C0589Fq2.a;
            case 10:
                L7.e(this.P, this.Q, this.R, this.S, "settings_skills");
                return C0589Fq2.a;
            case 11:
                L7.e(this.P, this.Q, this.R, this.S, "settings_email");
                return C0589Fq2.a;
            case 12:
                L7.e(this.P, this.Q, this.R, this.S, "settings_autoreply");
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                L7.e(this.P, this.Q, this.R, this.S, "settings_connectors");
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                L7.e(this.P, this.Q, this.R, this.S, "key_setup");
                return C0589Fq2.a;
            case 15:
                L7.k(this.P, this.Q, this.R, this.S, "home");
                return C0589Fq2.a;
            case 16:
                L7.e(this.P, this.Q, this.R, this.S, "settings_secret");
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                L7.e(this.P, this.Q, this.R, this.S, "settings_voice_engine");
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                L7.e(this.P, this.Q, this.R, this.S, "settings_autoreply");
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                L7.e(this.P, this.Q, this.R, this.S, "settings_sos");
                return C0589Fq2.a;
            case 20:
                L7.e(this.P, this.Q, this.R, this.S, "settings_touch_guard");
                return C0589Fq2.a;
            case 21:
                L7.e(this.P, this.Q, this.R, this.S, "settings_awareness");
                return C0589Fq2.a;
            case 22:
                L7.e(this.P, this.Q, this.R, this.S, "settings_theme");
                return C0589Fq2.a;
            case 23:
                L7.e(this.P, this.Q, this.R, this.S, "permissions");
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                L7.e(this.P, this.Q, this.R, this.S, "awareness_log");
                return C0589Fq2.a;
            case 25:
                L7.e(this.P, this.Q, this.R, this.S, "event_triggers");
                return C0589Fq2.a;
            case 26:
                L7.e(this.P, this.Q, this.R, this.S, "settings_screen_lock");
                return C0589Fq2.a;
            case 27:
                L7.e(this.P, this.Q, this.R, this.S, "settings_appearance");
                return C0589Fq2.a;
            case 28:
                L7.e(this.P, this.Q, this.R, this.S, "settings_behaviour");
                return C0589Fq2.a;
            default:
                L7.e(this.P, this.Q, this.R, this.S, "settings_typing");
                return C0589Fq2.a;
        }
    }
}
