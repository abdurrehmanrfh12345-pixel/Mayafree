package defpackage;

/* renamed from: na0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC6109na0 {
    P("not_linked", false),
    Q("auth", false),
    R("network", true),
    S("not_deployed", false),
    T("no_limits", true),
    U("too_big", false),
    V("account_full", true),
    W("server_full", true),
    X("refused", true),
    Y("hash_mismatch", false),
    Z("gone", false),
    a0("bad_offer", false),
    b0("source_unreadable", false),
    c0("empty_file", false),
    d0("no_space", true),
    e0("save_failed", true),
    f0("cancelled", true),
    g0("relay_offline", true),
    h0("pc_refused", true),
    i0("interrupted", true),
    j0("taken_elsewhere", false);

    public final String N;
    public final boolean O;

    EnumC6109na0(String str, boolean z) {
        this.N = str;
        this.O = z;
    }
}
