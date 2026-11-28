package defpackage;

import java.util.HashMap;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class P90 {
    public static final Set d = AbstractC7835uU1.h("needs_input", "needs_permission", "blocked_by_os", "blocked_by_policy", "ambiguous", "nothing_to_do", "unlicensed");
    public static final List e = TK.m("CONFIRM_REQUIRED", "DRAFT_READY");
    public final long a = 180000;
    public final HashMap b = new HashMap();
    public long c = Long.MIN_VALUE;

    public final void a(long j, long j2) {
        long j3 = this.c;
        HashMap hashMap = this.b;
        if (j != j3) {
            hashMap.clear();
            this.c = j;
        }
        YK.x(hashMap.entrySet(), new C1537Ou(j2, this, 2));
    }
}
