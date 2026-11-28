package defpackage;

import com.google.android.gms.common.api.Status;

/* renamed from: me, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C5874me extends Exception {
    public final Status N;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C5874me(Status status) {
        super(r0 + ": " + (r1 == null ? "" : r1));
        int i = status.N;
        String str = status.O;
        this.N = status;
    }
}
