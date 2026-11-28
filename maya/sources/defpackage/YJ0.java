package defpackage;

import androidx.security.crypto.MasterKey;

/* loaded from: classes.dex */
public enum YJ0 {
    FAST("models/gemini-3.1-flash-live-preview", false, null, 20000, true, null, false, 448),
    CONVERSATION("models/gemini-2.5-flash-native-audio-preview-12-2025", true, 0, 30000, false, XJ0.a, true, 128),
    LIVE_38("models/gemini-3.8-live", false, null, 20000, true, null, false, 448);

    public final String N;
    public final boolean O;
    public final Integer P;
    public final long Q;
    public final boolean R;
    public final XJ0 S;
    public final String T;
    public final boolean U;

    YJ0(String str, boolean z, Integer num, long j, boolean z2, XJ0 xj0, boolean z3, int i) {
        xj0 = (i & 64) != 0 ? null : xj0;
        z3 = (i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? false : z3;
        this.N = str;
        this.O = z;
        this.P = num;
        this.Q = j;
        this.R = z2;
        this.S = xj0;
        this.T = null;
        this.U = z3;
    }
}
